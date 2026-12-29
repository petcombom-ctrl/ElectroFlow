package electroflow.dao;
import electroflow.database.Database;
import electroflow.security.PasswordUtil;
import java.sql.*;
public class UsuarioDAO {
    public Usuario autenticar(String email, String senha) throws SQLException {
        String sql="SELECT id_usuario,nome,email,senha,cargo,status_conta FROM usuarios WHERE email=?";
        try(Connection c=Database.getConnection(); PreparedStatement p=c.prepareStatement(sql)) {
            p.setString(1,email.trim()); try(ResultSet r=p.executeQuery()) {
                if(!r.next() || !"Ativo".equals(r.getString("status_conta")) || !PasswordUtil.verify(senha,r.getString("senha"))) return null;
                return new Usuario(r.getInt("id_usuario"),r.getString("nome"),r.getString("email"),r.getString("cargo"));
            }
        }
    }
    public record Usuario(int id,String nome,String email,String cargo) {}
}
