package model;

import java.util.ArrayList;
import java.util.List;
import observer.ObservadorPedido;

public class Pedido {

    private int numero;
    private String status;
    private double total;

    private List<ObservadorPedido> observadores = new ArrayList<>();

    public Pedido(int numero) {
        this.numero = numero;
        this.status = "RECEBIDO";
    }

    public void adicionarObservador(ObservadorPedido obs) {
        observadores.add(obs);
    }

    public void removerObservador(ObservadorPedido obs) {
        observadores.remove(obs);
    }

    private void notificar() {
        for (ObservadorPedido o : observadores) {
            o.atualizar(status);
        }
    }

    public void alterarStatus(String status) {
        this.status = status;
        notificar();
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public double getTotal() {
        return total;
    }
}