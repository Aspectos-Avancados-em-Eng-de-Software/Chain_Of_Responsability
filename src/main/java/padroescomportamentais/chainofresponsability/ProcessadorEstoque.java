package padroescomportamentais.chainofresponsability;

public class ProcessadorEstoque extends Processador {

    @Override
    public String processarPedido(Pedido pedido) {
        if (pedido.getTipoPedido().getTipoPedido().equals("Estoque")) {
            return "Estoque processado";
        }
        if (proximoProcessador != null) {
            return proximoProcessador.processarPedido(pedido);
        }
        return "Pedido não processado";
    }
}
