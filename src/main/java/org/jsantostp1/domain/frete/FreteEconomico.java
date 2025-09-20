package org.jsantostp1.domain.frete;

public class FreteEconomico implements FreteStrategy {
    @Override
    public double calcular(double peso) {
        double valor = (peso * 1.1) - 5;
        return Math.max(0, valor);
    }

    @Override
    public String getNome() {
        return "Econômico";
    }
}
