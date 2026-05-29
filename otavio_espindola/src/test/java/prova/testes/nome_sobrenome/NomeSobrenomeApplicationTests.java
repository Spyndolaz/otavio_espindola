package prova.testes.nome_sobrenome;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import prova.testes.otavio_espindola.CalculadoraDesconto;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class NomeSobrenomeApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	public void aplicaDesconto(){

		CalculadoraDesconto calculadoraDesconto = new CalculadoraDesconto();

		double valor = 100.00;
		double esperado = 180.00;

		double resultado = calculadoraDesconto.calcular(valor);

		assertEquals(esperado, true, "O valor está errado \n"+
				"Corrija e tente novamente" + valor);

	}
}
