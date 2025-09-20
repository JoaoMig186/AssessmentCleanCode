package org.jsantostp1;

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

        System.out.println(GeradorEtiqueta.gerarEtiqueta(pedido1));
        System.out.println("--------------");
        System.out.println(GeradorEtiqueta.gerarEtiqueta(pedido2));
        System.out.println("--------------");
        System.out.println(GeradorEtiqueta.gerarEtiqueta(pedido3));
        System.out.println("--------------");

        FreteStrategy freteComDesconto = new FreteComPromocao(new FreteExpresso(), new DescontoPorPeso());

        Entrega entregaPromo = new Entrega("Rua das Laranjeiras, 101", 15, freteComDesconto);
        Pedido pedidoPromo = new Pedido("Lucas Amaral", entregaPromo);

        System.out.println(GeradorEtiqueta.gerarEtiqueta(pedidoPromo));
    }
}
