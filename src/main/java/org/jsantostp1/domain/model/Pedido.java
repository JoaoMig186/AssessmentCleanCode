package org.jsantostp1.domain.model;

import java.util.Objects;

public class Pedido {
    private final String destinatario;
    private final Entrega entrega;

    public Pedido(String destinatario, Entrega entrega) {
        this.destinatario = Objects.requireNonNull(destinatario, "Destinatário não pode ser nulo");
        this.entrega = Objects.requireNonNull(entrega, "Entrega não pode ser nula");
    }

    public String getDestinatario() {
        return destinatario;
    }

    public Entrega getEntrega() {
        return entrega;
    }

    public double calcularFrete() {
        return entrega.calcularValorFrete();
    }
}
