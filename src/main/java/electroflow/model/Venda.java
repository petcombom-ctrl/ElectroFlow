package electroflow.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Venda {
    private int idVenda;
    private Usuario vendedor;
    private Cliente cliente;
    private LocalDateTime dataVenda;
    private double valorTotal;
    private String metodoPagamento, statusVenda;
    private final List<ItemVenda> itens = new ArrayList<>();

    public Venda(int idVenda, Usuario vendedor, Cliente cliente, String metodoPagamento) {
        this.idVenda=idVenda; this.vendedor=vendedor; this.cliente=cliente;
        this.metodoPagamento=metodoPagamento; this.dataVenda=LocalDateTime.now();
        this.statusVenda="Concluída";
    }
    public void adicionarItem(ItemVenda item){ itens.add(item); calcularTotal(); }
    public double calcularTotal(){ valorTotal=itens.stream().mapToDouble(ItemVenda::calcularSubtotal).sum(); return valorTotal; }
    public int getIdVenda(){return idVenda;}
    public Usuario getVendedor(){return vendedor;}
    public Cliente getCliente(){return cliente;}
    public LocalDateTime getDataVenda(){return dataVenda;}
    public double getValorTotal(){return valorTotal;}
    public String getMetodoPagamento(){return metodoPagamento;}
    public String getStatusVenda(){return statusVenda;}
    public List<ItemVenda> getItens(){return itens;}
}
