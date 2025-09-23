package org.jsantostp1.apresentation;

import org.jsantostp1.domain.model.Pedido;

public class GeradorEtiquetaSimples implements GeradorEtiqueta {
    @Override
    public String gerarEtiqueta(Pedido pedido) {
        return String.format(
                "Destinatário: %s%nEndereço: %s%nTipo de Frete: %s%nValor do Frete: R$ %.2f",
                pedido.getDestinatario(),
                pedido.getEntrega().getEnderecoDestino(),
                pedido.getEntrega().getTipoFrete(),
                pedido.calcularFrete()
        );
    }
}
