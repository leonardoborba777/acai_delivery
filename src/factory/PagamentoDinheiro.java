package factory;

public class PagamentoDinheiro implements Pagamento {

    @Override
    public void realizarPagamento(double valor) {
        System.out.println("Pagamento em Dinheiro realizado: R$ " + valor);
    }
}