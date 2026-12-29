package electroflow.model;

public class Usuario {
    private int idUsuario;
    private String nome, email, senhaHash, cargo, statusConta;
    public Usuario(int idUsuario, String nome, String email, String senhaHash, String cargo, String statusConta) {
        this.idUsuario=idUsuario; this.nome=nome; this.email=email;
        this.senhaHash=senhaHash; this.cargo=cargo; this.statusConta=statusConta;
    }
    public int getIdUsuario(){return idUsuario;}
    public String getNome(){return nome;}
    public String getEmail(){return email;}
    public String getCargo(){return cargo;}
    public String getStatusConta(){return statusConta;}
}
