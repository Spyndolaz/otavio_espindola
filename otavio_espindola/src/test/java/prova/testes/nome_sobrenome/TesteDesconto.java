package prova.testes.nome_sobrenome;

import org.junit.jupiter.api.*;
import prova.testes.otavio_espindola.CalculadoraDesconto;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class TesteDesconto {
    @Test
    public void aplicaDesconto(){

        CalculadoraDesconto calculadoraDesconto = new CalculadoraDesconto();

        double valor = 200.00;
        double esperado = 180.00;

        double resultado = calculadoraDesconto.calcular(valor);

        assertEquals(esperado, resultado, "O valor está errado \n"+
                "Corrija e tente novamente" + resultado);

    }
    }