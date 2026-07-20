package model;

import java.util.ArrayList;

public class Receita {

    // Geração automática de IDs
    private static int proximoId = 1;

    private int id;
    private String nome;
    private String modoPreparo;
    private ArrayList<Produto> ingredientes;

    // Construtor
    public Receita(String nome, String modoPreparo) {

        this.id = proximoId++;
        this.nome = nome;
        this.modoPreparo = modoPreparo;
        this.ingredientes = new ArrayList<>();

    }

    // Getters

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getModoPreparo() {
        return modoPreparo;
    }

    public ArrayList<Produto> getIngredientes() {
        return ingredientes;
    }

    // Setters

    public void setId(int id) {
        this.id = id;
    }

    public static void atualizarProximoId(int maiorIdEncontrado) {
        proximoId = maiorIdEncontrado + 1;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setModoPreparo(String modoPreparo) {
        this.modoPreparo = modoPreparo;
    }

    // Adicionar ingrediente
    public boolean adicionarIngrediente(Produto produto) {

        if (ingredientes.contains(produto)) {

            System.out.println("Ingrediente já adicionado.");
            return false;

        }

        ingredientes.add(produto);
        return true;

    }

    // Remover ingrediente
    public boolean removerIngrediente(Produto produto) {

        return ingredientes.remove(produto);

    }

    // Listar ingredientes
    public void listarIngredientes() {

        if (ingredientes.isEmpty()) {

            System.out.println("Nenhum ingrediente cadastrado.");
            return;

        }

        System.out.println("\nIngredientes:");

        for (Produto produto : ingredientes) {

            System.out.println("- " + produto.getNome());

        }

    }

    // Exibir receita completa
    public void exibirReceita() {

        System.out.println("\n==================================");
        System.out.println("ID: " + id);
        System.out.println("Receita: " + nome);
        System.out.println("----------------------------------");

        listarIngredientes();

        System.out.println("\nModo de preparo:");
        System.out.println(modoPreparo);

        System.out.println("==================================");

    }

}// falta abater no estoque