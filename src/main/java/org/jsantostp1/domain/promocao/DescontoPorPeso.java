package org.jsantostp1.domain.promocao;

public class DescontoPorPeso implements PromocaoFrete {
    @Override
    public double aplicarDesconto(double valorBase, double peso) {
        if (peso > 10) return valorBase - 5;
        return valorBase;
    }
}
