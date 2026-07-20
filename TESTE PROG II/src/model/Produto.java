package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Produto {

    private static int proximoId = 1;

    private int id;
    private String nome;
    private String categoria;
    private int quantidadeEstoque;
    private LocalDate dataValidade;

    // Construtor
    public Produto(String nome,
                   String categoria,
                   int quantidadeEstoque,
                   LocalDate dataValidade) {

        this.id = proximoId++;
        this.nome = nome;
        this.categoria = categoria;
        this.quantidadeEstoque = quantidadeEstoque;
        this.dataValidade = dataValidade;

    }

    // Getters

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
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

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }

    // Produto vencido?

    public boolean estaVencido() {

        return dataValidade.isBefore(LocalDate.now());

    }

    // Estoque baixo?

    public boolean estoqueBaixo() {

        return quantidadeEstoque <= 2;

    }

    // Exibir informações

    public void exibirInformacoes() {

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println("----------------------------------");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Categoria: " + categoria);
        System.out.println("Quantidade: " + quantidadeEstoque);
        System.out.println("Validade: " + dataValidade.format(formato));

        if (estaVencido()) {

            System.out.println("Status: PRODUTO VENCIDO");

        } else if (estoqueBaixo()) {

            System.out.println("Status: ESTOQUE BAIXO");

        } else {

            System.out.println("Status: OK");

        }

    }

}