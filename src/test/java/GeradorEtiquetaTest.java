import org.jsantostp1.apresentation.GeradorEtiqueta;
import org.jsantostp1.apresentation.GeradorEtiquetaCompleta;
import org.jsantostp1.apresentation.GeradorEtiquetaSimples;
import org.jsantostp1.domain.frete.*;
import org.jsantostp1.domain.model.Entrega;
import org.jsantostp1.domain.model.Pedido;
import org.jsantostp1.domain.promocao.DescontoPorPeso;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GeradorEtiquetaTest {
    GeradorEtiquetaSimples geradorSimples = new GeradorEtiquetaSimples();
    GeradorEtiqueta geradorCompleto = new GeradorEtiquetaCompleta();

    @Test
    void deveGerarEtiquetaParaFreteExpresso() {
        Entrega entrega = new Entrega("Rua das Flores, 123", 12.5, new FreteExpresso());
        Pedido pedido = new Pedido("João Silva", entrega);


        String etiqueta = geradorSimples.gerarEtiqueta(pedido);

        assertTrue(etiqueta.contains("Destinatário: João Silva"));
        assertTrue(etiqueta.contains("Endereço: Rua das Flores, 123"));
        assertTrue(etiqueta.contains("Tipo de Frete: Frete Expresso"));
    }

    @Test
    void deveGerarEtiquetaParaFreteEconomico() {
        Entrega entrega = new Entrega("Av. Paulista, 456", 1.5, new FreteEconomico());
        Pedido pedido = new Pedido("Maria Souza", entrega);

        String etiqueta = geradorCompleto.gerarEtiqueta(pedido);

        assertTrue(etiqueta.contains("Destinatário: Maria Souza"));
        assertTrue(etiqueta.contains("Endereço: Av. Paulista, 456"));
        assertTrue(etiqueta.contains("Tipo de Frete: Econômico"));
    }

    @Test
    void deveAplicarDescontoNoFreteExpressoComPromocao() {
        FreteStrategy freteComDesconto = new FreteComPromocao(new FreteExpresso(), new DescontoPorPeso());
        Entrega entrega = new Entrega("Rua das Laranjeiras, 101", 15, freteComDesconto);
        Pedido pedido = new Pedido("Lucas Amaral", entrega);

        double valorComDesconto = pedido.calcularFrete();

        assertTrue(valorComDesconto < new FreteExpresso().calcular(15));
    }
}
