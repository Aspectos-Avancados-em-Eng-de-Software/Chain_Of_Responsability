package padroescomportamentais.chainofresponsability;

public class ProcessadorExpedicao extends Processador {

    @Override
    public String processarPedido(Pedido pedido) {
        if (pedido.getTipoPedido().getTipoPedido().equals("Expedicao")) {
            return "Expedicao processada";
        }
        if (proximoProcessador != null) {
            return proximoProcessador.processarPedido(pedido);
        }
        return "Pedido não processado";
    }
}
