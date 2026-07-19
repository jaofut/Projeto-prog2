package model;

import java.util.ArrayList;

public class UsuarioVisualizador extends Usuario {

    // Construtor
    public UsuarioVisualizador(String nome, String senha) {

        super(nome, senha);

    }

    // Consultar estoque
    public void consultarEstoque(Estoque estoque) {

        estoque.listarProdutos();

    }

    // Consultar receitas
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

    // Consultar produtos em falta
    public void consultarProdutosEmFalta(Estoque estoque) {

        estoque.listarProdutosEmFalta();

    }

    // Consultar produtos vencidos
    public void consultarProdutosVencidos(Estoque estoque) {

        estoque.listarProdutosVencidos();

    }

    // Gerar lista de compras
    public void gerarListaCompras(Estoque estoque) {

        ListaDeCompras lista = new ListaDeCompras();

        lista.gerarLista(estoque);

        lista.exibirLista();

    }

}