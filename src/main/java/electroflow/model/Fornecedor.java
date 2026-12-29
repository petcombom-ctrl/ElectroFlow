package electroflow.model;

public class Fornecedor {
    private int idFornecedor;
    private String nome, telefone, email;
    public Fornecedor(int idFornecedor, String nome, String telefone, String email) {
        this.idFornecedor=idFornecedor; this.nome=nome; this.telefone=telefone; this.email=email;
    }
    public int getIdFornecedor(){return idFornecedor;}
    public String getNome(){return nome;}
    public String getTelefone(){return telefone;}
    public String getEmail(){return email;}
}
