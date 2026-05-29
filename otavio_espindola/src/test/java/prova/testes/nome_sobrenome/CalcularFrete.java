package prova.testes.nome_sobrenome;

import org.junit.jupiter.api.Test;
import prova.testes.otavio_espindola.CalculadoraFrete;

import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

public class CalcularFrete {

    @Test
    public void TestFrete(){

        CalculadoraFrete calculadoraFrete = new CalculadoraFrete();

        double valorCompra = 300.00;
        double esperado = 0.00;

        double resultado = calculadoraFrete.calcularFrete(valorCompra);

        assertEquals(esperado, resultado);
    }
}
