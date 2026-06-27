package service;

public class DescontoService {

    public static double aplicarDesconto(double valor) {

        if (valor > 50) {
            return valor * 0.9; // 10% desconto
        }

        return valor;
    }
}