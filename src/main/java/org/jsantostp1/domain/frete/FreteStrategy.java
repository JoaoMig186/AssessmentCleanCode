package org.jsantostp1.domain.frete;

public interface FreteStrategy {
    double calcular(double peso);
    String getNome();
}
