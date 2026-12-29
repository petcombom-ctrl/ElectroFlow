package electroflow.model;

public class UnidadeEstoque {
    private int idUnidade, idProduto;
    private String numeroSerialImei, statusUnidade;
    public UnidadeEstoque(int idUnidade, int idProduto, String numeroSerialImei, String statusUnidade) {
        this.idUnidade=idUnidade; this.idProduto=idProduto;
        this.numeroSerialImei=numeroSerialImei; this.statusUnidade=statusUnidade;
    }
    public int getIdUnidade(){return idUnidade;}
    public int getIdProduto(){return idProduto;}
    public String getNumeroSerialImei(){return numeroSerialImei;}
    public String getStatusUnidade(){return statusUnidade;}
}
