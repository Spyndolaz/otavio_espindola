package prova.testes.otavio_espindola;

public class CalculadoraDesconto {

    public double calcular(Double valor) {

        if (valor > 100.00) {
            return valor * 0.90;
        }
        if (valor < 100.00){
            return valor;
        }
        return valor;}
    }

