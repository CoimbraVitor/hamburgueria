package br.com.toninburguer;

import br.com.toninburguer.entrega.DeliveryCalculator;
import br.com.toninburguer.entrega.NeighborhoodDeliveryMode;
import br.com.toninburguer.entrega.PickupMode;
import br.com.toninburguer.pedido.Order;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DeliveryStrategyTest {
    @Test
    void retiradaDeveTerTaxaZero() {
        BigDecimal fee = new DeliveryCalculator(new PickupMode()).fee(new Order("Vitor"));

        assertEquals(BigDecimal.ZERO, fee);
    }

    @Test
    void entregaPorBairroDeveCalcularTaxaPorDistancia() {
        BigDecimal fee = new DeliveryCalculator(new NeighborhoodDeliveryMode(new BigDecimal("4"))).fee(new Order("Vitor"));

        assertEquals(new BigDecimal("10.00"), fee);
    }

    @Test
    void calculadoraDeveTrocarEstrategia() {
        DeliveryCalculator calculator = new DeliveryCalculator(new PickupMode());

        calculator.setMode(new NeighborhoodDeliveryMode(new BigDecimal("2")));

        assertEquals("entrega bairro", calculator.mode());
    }
}
