package model;

import java.util.ArrayList;

public class UsuarioVisualizador extends Usuario {

    public UsuarioVisualizador(String nome, String senha) {

        super(nome, senha);

    }

    public void consultarEstoque(Estoque estoque) {

        estoque.listarProdutos();

    }

    public void consultarReceitas(ArrayList<Receita> receitas) {

        if (receitas.isEmpty()) {

            System.out.println("\nNenhuma receita cadastrada.");
            return;

        }

        System.out.println("\n========== RECEITAS ==========");

        for (Receita receita : receitas) {

            receita.exibirReceita();

        }

    }

    public void consultarProdutosEmFalta(Estoque estoque) {

        estoque.listarProdutosEmFalta();

    }

    public void consultarProdutosVencidos(Estoque estoque) {

        estoque.listarProdutosVencidos();

    }

    public void gerarListaCompras(Estoque estoque) {

        ListaDeCompras lista = new ListaDeCompras();

        lista.gerarLista(estoque);

        lista.exibirLista();

    }

}