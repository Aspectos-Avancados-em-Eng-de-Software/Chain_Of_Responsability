package padroescomportamentais.chainofresponsability;

public class TipoPedidoFinanceiro implements TipoPedido {
    @Override
    public String getTipoPedido() {
        return "Financeiro";
    }
}
