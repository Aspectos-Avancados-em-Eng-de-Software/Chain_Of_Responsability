package padroescomportamentais.chainofresponsability;

public class TipoPedidoExpedicao implements TipoPedido {
    @Override
    public String getTipoPedido() {
        return "Expedicao";
    }
}

