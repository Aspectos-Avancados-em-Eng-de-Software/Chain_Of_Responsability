package padroescomportamentais.chainofresponsability;

public abstract class Processador {

    protected Processador proximoProcessador;

    public Processador setProximoProcessador(Processador proximoProcessador) {
        this.proximoProcessador = proximoProcessador;
        return proximoProcessador;
    }

    public abstract String processarPedido(Pedido pedido);
}