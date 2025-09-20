package org.jsantostp1.domain.exception;

public class FreteNaoSuportadoException extends RuntimeException {
    public FreteNaoSuportadoException(String tipo) {
        super("Tipo de frete não suportado: " + tipo);
    }
}
