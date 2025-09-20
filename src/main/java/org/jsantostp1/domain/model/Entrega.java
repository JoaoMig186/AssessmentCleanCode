package org.jsantostp1.domain.model;

import org.jsantostp1.domain.exception.PesoInvalidoException;
import org.jsantostp1.domain.frete.FreteStrategy;

import java.util.Objects;

public class Entrega {
    private final String enderecoDestino;
    private final double peso;
    private final FreteStrategy frete;

    public Entrega(String enderecoDestino, double peso, FreteStrategy frete) {
        this.enderecoDestino = Objects.requireNonNull(enderecoDestino, "Endereço de destino não pode ser nulo");
        this.frete = Objects.requireNonNull(frete, "Estratégia de frete não pode ser nula");
        if (peso <= 0) {
            throw new PesoInvalidoException(peso);
        }
        this.peso = peso;
    }

    public String getEnderecoDestino() {
        return enderecoDestino;
    }

    public double getPeso() {
        return peso;
    }

    public FreteStrategy getFrete() {
        return frete;
    }

    public double calcularValorFrete() {
        return frete.calcular(peso);
    }

    public String getTipoFrete() {
        return frete.getNome();
    }
}

