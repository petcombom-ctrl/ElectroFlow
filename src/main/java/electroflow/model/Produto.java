package electroflow.model;

public class Produto {
    private int idProduto;
    private String nome, marca, categoria, serialImei;
    private double precoVenda;
    private int estoqueAtual, estoqueMinimo;

    public Produto(int idProduto, String nome, String marca, String categoria,
                   double precoVenda, int estoqueAtual, int estoqueMinimo, String serialImei) {
        this.idProduto = idProduto; this.nome = nome; this.marca = marca;
        this.categoria = categoria; this.precoVenda = precoVenda;
        this.estoqueAtual = estoqueAtual; this.estoqueMinimo = estoqueMinimo;
        this.serialImei = serialImei;
    }
    public int getIdProduto() { return idProduto; }
    public String getNome() { return nome; }
    public String getMarca() { return marca; }
    public String getCategoria() { return categoria; }
    public double getPrecoVenda() { return precoVenda; }
    public int getEstoqueAtual() { return estoqueAtual; }
    public int getEstoqueMinimo() { return estoqueMinimo; }
    public String getSerialImei() { return serialImei; }
    public void setEstoqueAtual(int estoqueAtual) { this.estoqueAtual = estoqueAtual; }
    @Override public String toString() { return nome + " (" + marca + ")"; }
}
