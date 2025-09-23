package org.jsantostp1.apresentation;

import org.jsantostp1.domain.model.Pedido;

public interface GeradorEtiqueta {
    String gerarEtiqueta(Pedido pedido);
}
