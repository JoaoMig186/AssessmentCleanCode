package org.jsantostp1.domain.frete;

import org.jsantostp1.domain.promocao.PromocaoFrete;

public class FreteComPromocao implements FreteStrategy {
    private final FreteStrategy freteBase;
    private final PromocaoFrete promocao;

    public FreteComPromocao(FreteStrategy freteBase, PromocaoFrete promocao) {
        this.freteBase = freteBase;
        this.promocao = promocao;
    }

    @Override
    public double calcular(double peso) {
        double valorBase = freteBase.calcular(peso);
        return promocao.aplicarDesconto(valorBase, peso);
    }

    @Override
    public String getNome() {
        return freteBase.getNome() + " com promoção";
    }
}
