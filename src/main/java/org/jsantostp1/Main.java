package org.jsantostp1;

import org.jsantostp1.apresentation.GeradorEtiqueta;
import org.jsantostp1.apresentation.GeradorEtiquetaCompleta;
import org.jsantostp1.apresentation.GeradorEtiquetaSimples;
import org.jsantostp1.domain.frete.*;
import org.jsantostp1.domain.model.Entrega;
import org.jsantostp1.domain.model.Pedido;
import org.jsantostp1.domain.promocao.DescontoPorPeso;

public class Main {
    public static void main(String[] args) {

        Entrega entrega1 = new Entrega("Rua das Flores, 123", 12.5, new FreteExpresso());
        Entrega entrega2 = new Entrega("Av. Paulista, 456", 1.5, new FreteEconomico());
        Entrega entrega3 = new Entrega("Praça Central, 789", 7, new FretePadrao());

        Pedido pedido1 = new Pedido("João Silva", entrega1);
        Pedido pedido2 = new Pedido("Maria Souza", entrega2);
        Pedido pedido3 = new Pedido("Carlos Lima", entrega3);

        GeradorEtiqueta geradorSimples = new GeradorEtiquetaSimples();
        GeradorEtiqueta geradorCompleto = new GeradorEtiquetaCompleta();

        System.out.println(geradorSimples.gerarEtiqueta(pedido1));
        System.out.println("--------------");
        System.out.println(geradorSimples.gerarEtiqueta(pedido2));
        System.out.println("--------------");
        System.out.println(geradorSimples.gerarEtiqueta(pedido3));
        System.out.println("--------------");

        FreteStrategy freteComDesconto = new FreteComPromocao(new FreteExpresso(), new DescontoPorPeso());

        Entrega entregaPromo = new Entrega("Rua das Laranjeiras, 101", 11, freteComDesconto);
        Pedido pedidoPromo = new Pedido("Lucas Amaral", entregaPromo);

        System.out.println(geradorCompleto.gerarEtiqueta(pedidoPromo));
    }
}
