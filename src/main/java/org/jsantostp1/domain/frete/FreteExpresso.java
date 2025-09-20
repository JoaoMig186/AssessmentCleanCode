package org.jsantostp1.domain.frete;

public class FreteExpresso implements FreteStrategy {
    @Override
    public double calcular(double peso) {
        return (peso * 1.5) + 10;
    }

    @Override
    public String getNome() {
        return "Expresso";
    }
}
