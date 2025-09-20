package org.jsantostp1.domain.exception;

public class PesoInvalidoException extends RuntimeException {
    public PesoInvalidoException(double peso) {
        super("Peso inválido: " + peso + ". O peso deve ser maior que zero.");
    }
}
