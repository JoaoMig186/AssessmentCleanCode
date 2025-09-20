package org.jsantostp1.domain.frete;

public class FretePadrao implements FreteStrategy {
    @Override
    public double calcular(double peso) {
        return peso * 1.2;
    }

    @Override
    public String getNome() {
        return "Padrão";
    }
}
