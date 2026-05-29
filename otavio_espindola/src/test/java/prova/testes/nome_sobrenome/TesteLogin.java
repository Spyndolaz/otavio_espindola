package prova.testes.nome_sobrenome;

import org.junit.jupiter.api.Test;
import prova.testes.otavio_espindola.ValidadorLogin;
import static org.skyscreamer.jsonassert.JSONAssert.assertEquals;

public class TesteLogin {

    @Test
    public void Login() {

        ValidadorLogin validadorLogin = new ValidadorLogin();

        String usuario = "admin";
        String senha = "9999";

        boolean resultado = validadorLogin.autenticar(usuario, senha);


    }
}
