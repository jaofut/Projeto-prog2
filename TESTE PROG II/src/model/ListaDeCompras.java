package model;

import java.util.ArrayList;

public class ListaDeCompras {

    private static int proximoId = 1;

    private int id;
    private ArrayList<Produto> produtos;
    private final int ESTOQUE_IDEAL = 5;

    public ListaDeCompras() {

        this.id = proximoId++;
        this.produtos = new ArrayList<>();

    }

    public int getId() {
        return id;
    }

    public ArrayList<Produto> getProdutos() {
        return produtos;
    }

    public void gerarLista(Estoque estoque) {

        produtos.clear();

        for (Produto produto : estoque.getProdutos()) {

            if (produto.estoqueBaixo()) {

                produtos.add(produto);

            }

            if (produto.estaVencido()) {

                produtos.add(produto);

            }

        }

    }

    public void exibirLista() {

        if (produtos.isEmpty()) {

            System.out.println("\nNenhum produto precisa ser comprado.");
            return;

        }

        System.out.println("\n# LISTA DE COMPRAS");

        for (Produto produto : produtos) {

            int comprar = ESTOQUE_IDEAL - produto.getQuantidadeEstoque();

            if (produto.estaVencido()) {

                comprar = ESTOQUE_IDEAL;

            }

            if (comprar < 0) {

                comprar = 0;

            }

            System.out.println("--------------------------------------");
            System.out.println("ID: " + produto.getId());
            System.out.println("Produto: " + produto.getNome());
            System.out.println("Categoria: " + produto.getCategoria());
            System.out.println("Quantidade Atual: " + produto.getQuantidadeEstoque());
            System.out.println("Comprar: " + comprar + " unidade(s)");

        }

    }

    // Limpa a lista
    public void limparLista() {

        produtos.clear();

    }

}