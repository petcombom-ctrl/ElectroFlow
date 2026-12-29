package electroflow.model;

public class ItemVenda {
    private int idItem, quantidade;
    private Produto produto;
    private double valorUnitarioPago;
    public ItemVenda(int idItem, Produto produto, int quantidade, double valorUnitarioPago) {
        this.idItem=idItem; this.produto=produto; this.quantidade=quantidade; this.valorUnitarioPago=valorUnitarioPago;
    }
    public double calcularSubtotal(){ return quantidade * valorUnitarioPago; }
    public int getIdItem(){return idItem;}
    public int getQuantidade(){return quantidade;}
    public Produto getProduto(){return produto;}
    public double getValorUnitarioPago(){return valorUnitarioPago;}
}
