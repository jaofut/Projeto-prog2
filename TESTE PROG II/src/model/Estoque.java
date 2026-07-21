package model;

import java.util.ArrayList;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import java.time.LocalDate;

public class Estoque {

    private final String ARQUIVO_CSV = "produtos.csv";
    private ArrayList<Produto> produtos;

    public Estoque() {

        produtos = new ArrayList<>();
        // Carrega automaticamente os dados do CSV ao iniciar o Estoque
        carregarProdutosCSV(ARQUIVO_CSV);

    }

    public boolean adicionarProduto(Produto produto) {

        if (buscarProduto(produto.getNome()) != null) {

            System.out.println("\nProduto já cadastrado.");
            return false;

        }

        produtos.add(produto);
        salvarProdutosCSV(ARQUIVO_CSV); 

        System.out.println("\nProduto cadastrado com sucesso!");

        return true;

    }

    public boolean removerProduto(int id) {

        Produto produto = buscarProduto(id);

        if (produto == null) {

            System.out.println("\nProduto não encontrado.");
            return false;

        }

        produtos.remove(produto);
        salvarProdutosCSV(ARQUIVO_CSV); 

        System.out.println("\nProduto removido com sucesso!");

        return true;

    }

    public Produto buscarProduto(int id) {

        for (Produto produto : produtos) {

            if (produto.getId() == id) {

                return produto;
            }
        }
        return null;
    }

    public Produto buscarProduto(String nome) {

        for (Produto produto : produtos) {

            if (produto.getNome().equalsIgnoreCase(nome)) {
                return produto;
            }
        }
        return null;
    }

    public void listarProdutos() {

        if (produtos.isEmpty()) {

            System.out.println("\nNenhum produto cadastrado.");
            return;

        }

        System.out.println("\n========== ESTOQUE ==========");

        for (Produto produto : produtos) {

            produto.exibirInformacoes();

        }

    }

    public void listarProdutosEmFalta() {

        boolean encontrou = false;

        System.out.println("\n===== PRODUTOS EM FALTA =====");

        for (Produto produto : produtos) {

            if (produto.estoqueBaixo()) {

                produto.exibirInformacoes();

                encontrou = true;

            }

        }

        if (!encontrou) {

            System.out.println("Nenhum produto em falta.");

        }

    }

    public void listarProdutosVencidos() {

        boolean encontrou = false;

        System.out.println("\n===== PRODUTOS VENCIDOS =====");

        for (Produto produto : produtos) {

            if (produto.estaVencido()) {

                produto.exibirInformacoes();

                encontrou = true;

            }

        }

        if (!encontrou) {

            System.out.println("Nenhum produto vencido.");

        }

    }

    public boolean existeProdutoVencido() {

        for (Produto produto : produtos) {

            if (produto.estaVencido()) {

                return true;

            }

        }

        return false;

    }

    public boolean existeProdutoEmFalta() {

        for (Produto produto : produtos) {

            if (produto.estoqueBaixo()) {

                return true;

            }

        }

        return false;

    }

    public int quantidadeProdutos() {

        return produtos.size();

    }

    public ArrayList<Produto> getProdutos() {

        return produtos;

    }

    public void salvarProdutosCSV(String caminhoArquivo) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (Produto p : this.produtos) {
                bw.write(p.getId() + ";" + p.getNome() + ";" + p.getCategoria() + ";"
                        + p.getQuantidadeEstoque() + ";" + p.getDataValidade().toString());
                bw.newLine();
            }
            System.out.println("\nProdutos salvos com sucesso em CSV!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar CSV: " + e.getMessage());
        }
    }

    public void carregarProdutosCSV(String caminhoArquivo) {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            System.out.println("\nArquivo CSV não encontrado. Iniciando estoque vazio.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            int maiorId = 0; 

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");
                int idArquivo = Integer.parseInt(dados[0]); 
                String nome = dados[1];
                String categoria = dados[2];
                int quantidade = Integer.parseInt(dados[3]);
                LocalDate dataValidade = LocalDate.parse(dados[4]);

                Produto p = new Produto(nome, categoria, quantidade, dataValidade);
                p.setId(idArquivo); 
                
                if (idArquivo > maiorId) {
                    maiorId = idArquivo;
                }

                if (buscarProduto(p.getNome()) == null) {
                    this.produtos.add(p);
                }
            }
            
            Produto.atualizarProximoId(maiorId);
            System.out.println("\nProdutos carregados com sucesso do CSV!");
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro ao carregar CSV: " + e.getMessage());
        }
    }

}