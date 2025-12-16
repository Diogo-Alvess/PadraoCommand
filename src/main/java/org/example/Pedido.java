package org.example;

public class Pedido {

    private String nomeCliente;
    private String status;

    public Pedido(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getStatus() {
        return status;
    }

    public void confirmarPedido() {
        this.status = "Pedido confirmado";
    }

    public void cancelarPedido() {
        this.status = "Pedido cancelado";
    }
}
