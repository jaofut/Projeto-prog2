package model;

public class Usuario {

    // Geração automática de IDs
    private static int proximoId = 1;

    private int id;
    private String nome;
    private String senha;

    // Construtor
    public Usuario(String nome, String senha) {

        this.id = proximoId++;
        this.nome = nome;
        setSenha(senha);

    }

    // Setters e Getters

    public void setId(int id) {
        this.id = id;
    }

    public static void atualizarProximoId(int maiorIdEncontrado) {
        proximoId = maiorIdEncontrado + 1;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getSenha() {
        return senha;
    }

    // Setter do nome

    public void setNome(String nome) {

        this.nome = nome;

    }

    // Setter da senha

    public void setSenha(String senha) {

        if (senha.matches("\\d{4}")) {

            this.senha = senha;

        } else {

            throw new IllegalArgumentException(
                    "A senha deve conter exatamente 4 dígitos."
            );

        }

    }

    // Login

    public boolean login(String nome, String senha) {

        return this.nome.equalsIgnoreCase(nome)
                && this.senha.equals(senha);

    }

    // Exibir dados do usuário

    public void exibirInformacoes() {

        System.out.println("----------------------------");
        System.out.println("ID: " + id);
        System.out.println("Nome: " + nome);

    }

}