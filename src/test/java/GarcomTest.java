package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GarcomTest {

    Garcom garcom;
    Pedido pedido;

    @BeforeEach
    void setUp() {
        garcom = new Garcom();
        pedido = new Pedido("Cliente João");
    }

    @Test
    void deveConfirmarPedido() {
        Tarefa confirmar = new ConfirmarPedidoTarefa(pedido);
        garcom.executarTarefa(confirmar);

        assertEquals("Pedido confirmado", pedido.getStatus());
    }

    @Test
    void deveCancelarPedido() {
        Tarefa cancelar = new CancelarPedidoTarefa(pedido);
        garcom.executarTarefa(cancelar);

        assertEquals("Pedido cancelado", pedido.getStatus());
    }

    @Test
    void deveDesfazerCancelamentoPedido() {
        Tarefa confirmar = new ConfirmarPedidoTarefa(pedido);
        Tarefa cancelar = new CancelarPedidoTarefa(pedido);

        garcom.executarTarefa(confirmar);
        garcom.executarTarefa(cancelar);

        garcom.cancelarUltimaTarefa();

        assertEquals("Pedido confirmado", pedido.getStatus());
    }
}


