package prova.testes.nome_sobrenome;

import org.junit.jupiter.api.Test;
import prova.testes.otavio_espindola.CalculadoraMedia;

import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

public class testeMedia {
    @Test
    void TestMedia(){

        CalculadoraMedia calculadoraMedia = new CalculadoraMedia();

        int media = 7;
        boolean esperado = true;

        boolean resultado = calculadoraMedia.aprovado(media);

        assertEquals(true, resultado, "Reprovado \n" +
                "Estude mais" + esperado);
    }
}