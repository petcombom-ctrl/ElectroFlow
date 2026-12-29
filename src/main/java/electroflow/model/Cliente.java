package electroflow.model;

public class Cliente {
    private int idCliente;
    private String nome, telefone, email;
    public Cliente(int idCliente, String nome, String telefone, String email) {
        this.idCliente=idCliente; this.nome=nome; this.telefone=telefone; this.email=email;
    }
    public int getIdCliente(){return idCliente;}
    public String getNome(){return nome;}
    public String getTelefone(){return telefone;}
    public String getEmail(){return email;}
}
