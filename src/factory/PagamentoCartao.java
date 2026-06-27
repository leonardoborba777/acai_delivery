package factory;

public class PagamentoCartao implements Pagamento {

    @Override
    public void realizarPagamento(double valor) {
        System.out.println("Pagamento no Cartão realizado: R$ " + valor);
    }
}