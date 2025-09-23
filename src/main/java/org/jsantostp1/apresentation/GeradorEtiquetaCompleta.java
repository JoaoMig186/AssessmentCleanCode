package org.jsantostp1.apresentation;

import org.jsantostp1.domain.model.Pedido;

public class GeradorEtiquetaCompleta implements GeradorEtiqueta {
    @Override
    public String gerarEtiqueta(Pedido pedido) {
        return String.format(
                "===== ETIQUETA DE ENVIO =====%n" +
                        "Destinatário: %s%n" +
                        "Endereço: %s%n" +
                        "Tipo de Frete: %s%n" +
                        "Valor do Frete: R$ %.2f%n" +
                        "------------------------------%n" +
                        "Obrigado por escolher nosso site para realizar a compra! Volte sempre!",
                pedido.getDestinatario(),
                pedido.getEntrega().getEnderecoDestino(),
                pedido.getEntrega().getTipoFrete(),
                pedido.calcularFrete()
        );
    }
}
