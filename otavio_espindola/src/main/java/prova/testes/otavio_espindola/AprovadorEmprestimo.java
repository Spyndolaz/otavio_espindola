package prova.testes.otavio_espindola;

public class AprovadorEmprestimo {

    public boolean aprovar(int idade, double salario) {

        return idade >= 18 && salario >= 2000;
    }
}