package prova.testes.otavio_espindola;

public class ValidadorLogin {

    public boolean autenticar(String usuario, String senha) {

        return usuario.equals("admin") && senha.equals("1234");
    }
}