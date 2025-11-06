package padroescomportamentais.chainofresponsability;

public class ProcessadorFinanceiro extends Processador {

    @Override
    public String processarPedido(Pedido pedido) {
        if (pedido.getTipoPedido().getTipoPedido().equals("Financeiro")) {
            return "Financeiro processado";
        }
        if (proximoProcessador != null) {
            return proximoProcessador.processarPedido(pedido);
        }
        return "Pedido não processado";
    }
}