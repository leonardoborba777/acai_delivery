package factory;

public class PagamentoFactory {

    public static Pagamento criarPagamento(String tipo) {

        if (tipo.equalsIgnoreCase("pix")) {
            return new PagamentoPix();
        }

        if (tipo.equalsIgnoreCase("cartao")) {
            return new PagamentoCartao();
        }

        if (tipo.equalsIgnoreCase("dinheiro")) {
            return new PagamentoDinheiro();
        }

        throw new IllegalArgumentException("Tipo inválido");
    }
}