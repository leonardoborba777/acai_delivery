package factory;

public class PagamentoPix implements Pagamento {

    @Override
    public void realizarPagamento(double valor) {
        System.out.println("Pagamento PIX realizado: R$ " + valor);
    }
}