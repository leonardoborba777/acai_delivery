
import decorator.*;
import factory.*;
import model.*;
import service.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // CLIENTE
        Cliente cliente = new Cliente("Leonardo");

        // PEDIDO
        Pedido pedido = new Pedido(1);
        pedido.adicionarObservador(cliente);

        // AÇAÍ BASE
        Acai acai = new AcaiBase();
        acai = new Granola(acai);
        acai = new Nutella(acai);
        acai = new Morango(acai);

        System.out.println("Pedido: " + acai.getDescricao());

        double total = acai.getPreco();

        // DESCONTO
        total = DescontoService.aplicarDesconto(total);

        pedido.setTotal(total);

        System.out.println("Total: " + total);

        // PAGAMENTO
        Pagamento pagamento = PagamentoFactory.criarPagamento("pix");
        pagamento.realizarPagamento(total);

        // STATUS DO PEDIDO (OBSERVER)
        pedido.alterarStatus("EM_PREPARO");
        pedido.alterarStatus("SAIU_PARA_ENTREGA");
        pedido.alterarStatus("ENTREGUE");

        // RELATÓRIO
        List<Pedido> pedidos = new ArrayList<>();
        pedidos.add(pedido);

        RelatorioService.listarPedidos(pedidos);

        System.out.println("Total vendas: " + RelatorioService.totalVendas(pedidos));
    }
}