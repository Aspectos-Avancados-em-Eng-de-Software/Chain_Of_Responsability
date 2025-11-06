package padroescomportamentais.chainofresponsability;

public class TipoPedidoEstoque implements TipoPedido {
    @Override
    public String getTipoPedido() {
        return "Estoque";
    }
}
