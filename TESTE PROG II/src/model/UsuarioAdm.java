package model;

import java.util.ArrayList;

public class UsuarioAdm extends Usuario {

    // Construtor
    public UsuarioAdm(String nome, String senha) {

        super(nome, senha);

    }

    // ===========================
    // PRODUTOS
    // ===========================

    public boolean inserirProduto(Estoque estoque, Produto produto) {

        return estoque.adicionarProduto(produto);

    }

    public boolean excluirProduto(Estoque estoque, int id) {

        return estoque.removerProduto(id);

    }

    // ===========================
    // RECEITAS
    // ===========================

    public boolean inserirReceita(ArrayList<Receita> receitas,
                                  Receita receita) {

        for (Receita r : receitas) {

            if (r.getNome().equalsIgnoreCase(receita.getNome())) {

                System.out.println("\nJá existe uma receita com esse nome.");
                return false;

            }

        }

        receitas.add(receita);

        System.out.println("\nReceita cadastrada com sucesso!");

        return true;

    }

    public boolean excluirReceita(ArrayList<Receita> receitas,
                                  int id) {

        for (Receita receita : receitas) {

            if (receita.getId() == id) {

                receitas.remove(receita);

                System.out.println("\nReceita removida com sucesso!");

                return true;

            }

        }

        System.out.println("\nReceita não encontrada.");

        return false;

    }

    public Receita buscarReceita(ArrayList<Receita> receitas,
                                 String nome) {

        for (Receita receita : receitas) {

            if (receita.getNome().equalsIgnoreCase(nome)) {

                return receita;

            }

        }

        return null;

    }

    public void listarReceitas(ArrayList<Receita> receitas) {

        if (receitas.isEmpty()) {

            System.out.println("\nNenhuma receita cadastrada.");
            return;

        }

        System.out.println("\n========== RECEITAS ==========");

        for (Receita receita : receitas) {

            receita.exibirReceita();

        }

    }

}