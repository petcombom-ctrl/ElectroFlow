package electroflow.dao;
import electroflow.database.Database;
import java.math.BigDecimal;
import java.sql.*;
import java.util.*;
public class VendaDAO {
    public int registrar(int vendedor,Integer cliente,int produto,int quantidade,String pagamento)throws SQLException{
        if(quantidade<=0)throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        try(Connection c=Database.getConnection()) {c.setAutoCommit(false);try{
            BigDecimal preco;int estoque;
            try(PreparedStatement p=c.prepareStatement("SELECT preco_venda,estoque_atual FROM produtos WHERE id_produto=? AND ativo=1 FOR UPDATE")){p.setInt(1,produto);try(ResultSet r=p.executeQuery()){if(!r.next())throw new SQLException("Produto não encontrado ou inativo.");preco=r.getBigDecimal(1);estoque=r.getInt(2);}}
            if(estoque<quantidade)throw new SQLException("Estoque insuficiente. Disponível: "+estoque);
            BigDecimal total=preco.multiply(BigDecimal.valueOf(quantidade));int id;
            try(PreparedStatement p=c.prepareStatement("INSERT INTO vendas(id_vendedor,id_cliente,valor_total,metodo_pagamento) VALUES(?,?,?,?)",Statement.RETURN_GENERATED_KEYS)){p.setInt(1,vendedor);if(cliente==null)p.setNull(2,Types.INTEGER);else p.setInt(2,cliente);p.setBigDecimal(3,total);p.setString(4,pagamento);p.executeUpdate();try(ResultSet k=p.getGeneratedKeys()){if(!k.next())throw new SQLException("Falha ao obter número da venda.");id=k.getInt(1);}}
            try(PreparedStatement p=c.prepareStatement("INSERT INTO itens_venda(id_venda,id_produto,quantidade,valor_unitario_pago) VALUES(?,?,?,?)")){p.setInt(1,id);p.setInt(2,produto);p.setInt(3,quantidade);p.setBigDecimal(4,preco);p.executeUpdate();}
            try(PreparedStatement p=c.prepareStatement("UPDATE produtos SET estoque_atual=estoque_atual-? WHERE id_produto=?")){p.setInt(1,quantidade);p.setInt(2,produto);p.executeUpdate();}
            c.commit();return id;
        }catch(Exception ex){c.rollback();if(ex instanceof SQLException se)throw se;throw new SQLException("Não foi possível registrar a venda.",ex);}finally{c.setAutoCommit(true);}}
    }
    public List<Object[]> historico()throws SQLException{String sql="SELECT v.id_venda,v.data_venda,u.nome,COALESCE(c.nome,'Consumidor não identificado'),v.metodo_pagamento,v.valor_total,GROUP_CONCAT(CONCAT(p.nome,' (',i.quantidade,')') SEPARATOR ', ') FROM vendas v JOIN usuarios u ON u.id_usuario=v.id_vendedor LEFT JOIN clientes c ON c.id_cliente=v.id_cliente JOIN itens_venda i ON i.id_venda=v.id_venda JOIN produtos p ON p.id_produto=i.id_produto GROUP BY v.id_venda,v.data_venda,u.nome,c.nome,v.metodo_pagamento,v.valor_total ORDER BY v.data_venda DESC";List<Object[]>out=new ArrayList<>();try(Connection c=Database.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery(sql)){while(r.next())out.add(new Object[]{r.getInt(1),r.getTimestamp(2),r.getString(3),r.getString(4),r.getString(5),r.getBigDecimal(6),r.getString(7)});}return out;}
}
