package padroescomportamentais.chainofresponsability;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PedidoTest {

    Processador processadorEstoque;
    Processador processadorFinanceiro;
    Processador processadorExpedicao;

    @BeforeEach
    void setUp() {
        processadorEstoque = new ProcessadorEstoque();
        processadorFinanceiro = new ProcessadorFinanceiro();
        processadorExpedicao = new ProcessadorExpedicao();

        processadorEstoque.setProximoProcessador(processadorFinanceiro);
        processadorFinanceiro.setProximoProcessador(processadorExpedicao);
    }

    @Test
    void deveProcessarPedidoEstoque() {
        Pedido pedido = new Pedido(new TipoPedidoEstoque());
        assertEquals("Estoque processado", processadorEstoque.processarPedido(pedido));
    }

    @Test
    void deveProcessarPedidoFinanceiro() {
        Pedido pedido = new Pedido(new TipoPedidoFinanceiro());
        assertEquals("Financeiro processado", processadorEstoque.processarPedido(pedido));
    }

    @Test
    void deveProcessarPedidoExpedicao() {
        Pedido pedido = new Pedido(new TipoPedidoExpedicao());
        assertEquals("Expedicao processada", processadorEstoque.processarPedido(pedido));
    }
}