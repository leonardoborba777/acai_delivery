package model;

import observer.ObservadorPedido;

public class Cliente implements ObservadorPedido {

    private String nome;

    public Cliente(String nome) {
        this.nome = nome;
    }

    @Override
    public void atualizar(String status) {
        System.out.println(nome + " recebeu atualização: " + status);
    }
}