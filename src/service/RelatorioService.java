package service;

import java.util.List;
import model.Pedido;

public class RelatorioService {

    public static void listarPedidos(List<Pedido> pedidos) {
        System.out.println("=== PEDIDOS ===");
        for (Pedido p : pedidos) {
            System.out.println("Pedido: " + p.getTotal());
        }
    }

    public static double totalVendas(List<Pedido> pedidos) {
        double total = 0;

        for (Pedido p : pedidos) {
            total += p.getTotal();
        }

        return total;
    }
}