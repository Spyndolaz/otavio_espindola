package prova.testes.otavio_espindola;

public class CalculadoraFrete {

    public double calcularFrete(double valorCompra) {

        if (valorCompra > 300.00) {
            return 0.00;
        }
        else return 25.00;
    }
}