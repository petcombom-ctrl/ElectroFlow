package electroflow.dao;
import electroflow.database.Database;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

/** Operações persistentes de produtos, clientes, fornecedores e estoque. */
public class CadastroDAO {
    public List<Object[]> listarProdutos(String filtro) throws SQLException {
        String sql="SELECT p.id_produto,p.nome,p.marca,COALESCE(p.categoria,''),p.preco_venda,p.estoque_atual,p.estoque_minimo,COALESCE(f.nome,''),p.ativo FROM produtos p LEFT JOIN fornecedores f ON f.id_fornecedor=p.id_fornecedor WHERE p.ativo=1 AND (p.nome LIKE ? OR p.marca LIKE ? OR CAST(p.id_produto AS CHAR) LIKE ?) ORDER BY p.nome";
        List<Object[]> out=new ArrayList<>(); try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(sql)){String q="%"+(filtro==null?"":filtro.trim())+"%";p.setString(1,q);p.setString(2,q);p.setString(3,q);try(ResultSet r=p.executeQuery()){while(r.next())out.add(new Object[]{r.getInt(1),r.getString(2),r.getString(3),r.getString(4),r.getBigDecimal(5),r.getInt(6),r.getInt(7),r.getString(8),r.getBoolean(9)});}}return out;
    }
    public List<Object[]> listarClientes() throws SQLException {return listar("SELECT id_cliente,nome,COALESCE(telefone,''),COALESCE(email,'') FROM clientes ORDER BY nome");}
    public List<Object[]> listarFornecedores() throws SQLException {return listar("SELECT id_fornecedor,nome,COALESCE(telefone,''),COALESCE(email,'') FROM fornecedores ORDER BY nome");}
    private List<Object[]> listar(String sql)throws SQLException{List<Object[]>o=new ArrayList<>();try(Connection c=Database.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery(sql)){int n=r.getMetaData().getColumnCount();while(r.next()){Object[]a=new Object[n];for(int i=0;i<n;i++)a[i]=r.getObject(i+1);o.add(a);}}return o;}
    public void salvarProduto(Integer id,String nome,String marca,String categoria,BigDecimal preco,int minimo,int estoque,Integer fornecedor)throws SQLException{
        if(nome.isBlank()||marca.isBlank()||preco.signum()<0||minimo<0||estoque<0)throw new IllegalArgumentException("Confira os campos do produto.");
        String sql=id==null?"INSERT INTO produtos(nome,marca,categoria,preco_venda,estoque_minimo,estoque_atual,id_fornecedor) VALUES(?,?,?,?,?,?,?)":"UPDATE produtos SET nome=?,marca=?,categoria=?,preco_venda=?,estoque_minimo=?,estoque_atual=?,id_fornecedor=? WHERE id_produto=?";
        try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(sql)){int i=1;p.setString(i++,nome.trim());p.setString(i++,marca.trim());p.setString(i++,categoria);p.setBigDecimal(i++,preco);p.setInt(i++,minimo);p.setInt(i++,estoque);if(fornecedor==null)p.setNull(i++,Types.INTEGER);else p.setInt(i++,fornecedor);if(id!=null)p.setInt(i,id);p.executeUpdate();}
    }
    public void inativarProduto(int id)throws SQLException{try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("UPDATE produtos SET ativo=0 WHERE id_produto=?")){p.setInt(1,id);p.executeUpdate();}}
    public void salvarCliente(Integer id,String nome,String telefone,String email)throws SQLException{salvarPessoa("clientes","id_cliente",id,nome,telefone,email);}
    public void salvarFornecedor(Integer id,String nome,String telefone,String email)throws SQLException{salvarPessoa("fornecedores","id_fornecedor",id,nome,telefone,email);}
    private void salvarPessoa(String tabela,String chave,Integer id,String nome,String telefone,String email)throws SQLException{if(nome==null||nome.isBlank())throw new IllegalArgumentException("Informe o nome.");String sql=id==null?"INSERT INTO "+tabela+"(nome,telefone,email) VALUES(?,?,?)":"UPDATE "+tabela+" SET nome=?,telefone=?,email=? WHERE "+chave+"=?";try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement(sql)){p.setString(1,nome.trim());p.setString(2,telefone);p.setString(3,email);if(id!=null)p.setInt(4,id);p.executeUpdate();}}
    public void excluirCliente(int id)throws SQLException{try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM clientes WHERE id_cliente=?")){p.setInt(1,id);p.executeUpdate();}}
    public void excluirFornecedor(int id)throws SQLException{try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM fornecedores WHERE id_fornecedor=?")){p.setInt(1,id);p.executeUpdate();}}
    public void entradaEstoque(int id,int quantidade)throws SQLException{if(quantidade<=0)throw new IllegalArgumentException("A quantidade deve ser maior que zero.");try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("UPDATE produtos SET estoque_atual=estoque_atual+? WHERE id_produto=? AND ativo=1")){p.setInt(1,quantidade);p.setInt(2,id);if(p.executeUpdate()!=1)throw new SQLException("Produto não encontrado ou inativo.");}}
}
