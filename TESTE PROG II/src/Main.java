import java.util.ArrayList;
import java.util.Scanner;
import model.Estoque;
import model.ListaDeCompras;
import model.Produto;
import model.Receita;
import model.UsuarioAdm;
import model.UsuarioVisualizador;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Estoque estoque = new Estoque();

        ArrayList<Receita> receitas = new ArrayList<>();
        // Carrega as receitas do CSV
        carregarReceitasCSV(receitas, estoque);

        ArrayList<UsuarioAdm> administradores = new ArrayList<>();
        ArrayList<UsuarioVisualizador> usuarios = new ArrayList<>();

        // Carrega os usuários do CSV
        carregarUsuariosCSV(administradores, usuarios);

        // Administrador padrão (cria apenas se o arquivo estava vazio)
        if (administradores.isEmpty()) {
            administradores.add(
                    new UsuarioAdm(
                            "admin",
                            "1234"));
            salvarUsuariosCSV(administradores, usuarios);
        }
        /////////////////////////////////////////////////////////////////////////
        int opcao;

        do {

            System.out.println("\n====================================");
            System.out.println("         MENU INICIAL");
            System.out.println("====================================");
            System.out.println("1 - Login Administrador");
            System.out.println("2 - Login Usuário Visualizador");
            System.out.println("3 - Me cadastrar");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha uma opção: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                case 1:

                    loginAdministrador(
                            entrada,
                            administradores,
                            estoque,
                            receitas);

                    break;

                case 2:

                    loginUsuario(
                            entrada,
                            usuarios,
                            estoque,
                            receitas);

                    break;

                case 3:

                    cadastrarUsuario(
                            entrada,
                            administradores,
                            usuarios);

                    break;

                case 0:

                    System.out.println("\nSistema encerrado com sucesso.");

                    break;

                default:

                    System.out.println("\nOpção inválida.");

            }

        } while (opcao != 0);

        entrada.close();
    }

    //////////////////////////////////////////////////////////////////////////////////////////////////////
    private static void loginAdministrador(
            Scanner entrada,
            ArrayList<UsuarioAdm> administradores,
            Estoque estoque,
            ArrayList<Receita> receitas) {

        System.out.println("\n# LOGIN ADMINISTRADOR");

        System.out.print("Nome: ");
        String nome = entrada.nextLine();

        System.out.print("Senha: ");
        String senha = entrada.nextLine();

        for (UsuarioAdm administrador : administradores) {

            if (administrador.login(nome, senha)) {

                System.out.println("\nLogin realizado com sucesso!");

                // Avisos do sistema
                if (estoque.existeProdutoVencido()) {

                    System.out.println("\nATENÇÃO!");
                    System.out.println("Existem produtos vencidos no estoque.");

                }

                if (estoque.existeProdutoEmFalta()) {

                    System.out.println("\nATENÇÃO!");
                    System.out.println("Existem produtos com estoque baixo.");

                }

                menuAdministrador(
                        entrada,
                        administrador,
                        estoque,
                        receitas);

                return;

            }

        }

        System.out.println("\nNome ou senha incorretos.");

    }

    private static void loginUsuario(
            Scanner entrada,
            ArrayList<UsuarioVisualizador> usuarios,
            Estoque estoque,
            ArrayList<Receita> receitas) {

        System.out.println("\n# LOGIN USUÁRIO");

        if (usuarios.isEmpty()) {

            System.out.println("\nNenhum usuário visualizador cadastrado.");
            return;

        }

        System.out.print("Nome: ");
        String nome = entrada.nextLine();

        System.out.print("Senha: ");
        String senha = entrada.nextLine();

        for (UsuarioVisualizador usuario : usuarios) {

            if (usuario.login(nome, senha)) {

                System.out.println("\nLogin realizado com sucesso!");

                menuUsuario(
                        entrada,
                        usuario,
                        estoque,
                        receitas);

                return;

            }

        }

        System.out.println("\nNome ou senha incorretos.");

    }

    private static void cadastrarUsuario(
            Scanner entrada,
            ArrayList<UsuarioAdm> administradores,
            ArrayList<UsuarioVisualizador> usuarios) {

        int opcao;

        System.out.println("\n# CADASTRO");
        System.out.println("1 - Administrador");
        System.out.println("2 - Usuário Visualizador");
        System.out.println("0 - Voltar");
        System.out.print("Escolha: ");

        opcao = entrada.nextInt();
        entrada.nextLine();

        if (opcao == 0) {

            return;

        }

        if (opcao != 1 && opcao != 2) {

            System.out.println("\nOpção inválida.");
            return;

        }

        System.out.print("\nNome: ");
        String nome = entrada.nextLine();

        // Verifica se o nome já existe entre administradores
        for (UsuarioAdm adm : administradores) {

            if (adm.getNome().equalsIgnoreCase(nome)) {

                System.out.println("\nJá existe um administrador com esse nome.");
                return;

            }

        }

        // Verifica se o nome já existe entre usuários
        for (UsuarioVisualizador usuario : usuarios) {

            if (usuario.getNome().equalsIgnoreCase(nome)) {

                System.out.println("\nJá existe um usuário com esse nome.");
                return;

            }

        }

        String senha;

        do {

            System.out.print("Senha (4 dígitos): ");
            senha = entrada.nextLine();

            if (!senha.matches("\\d{4}")) {

                System.out.println("A senha deve conter exatamente 4 números.");

            }

        } while (!senha.matches("\\d{4}"));

        if (opcao == 1) {

            administradores.add(
                    new UsuarioAdm(
                            nome,
                            senha));
            salvarUsuariosCSV(administradores, usuarios);

            System.out.println("\nAdministrador cadastrado com sucesso!");

        } else {

            usuarios.add(
                    new UsuarioVisualizador(
                            nome,
                            senha));
            salvarUsuariosCSV(administradores, usuarios);

            System.out.println("\nUsuário Visualizador cadastrado com sucesso!");

        }

    }

    ///////////////////////////////////////////////////////////////////////////////
    private static void menuAdministrador(
            Scanner entrada,
            UsuarioAdm administrador,
            Estoque estoque,
            ArrayList<Receita> receitas) {

        int opcao;

        do {

            System.out.println("\n====================================");
            System.out.println("       MENU ADMINISTRADOR");
            System.out.println("====================================");
            System.out.println("1 - Cadastrar Produto");
            System.out.println("2 - Remover Produto");
            System.out.println("3 - Cadastrar Receita");
            System.out.println("4 - Excluir Receita");
            System.out.println("5 - Listar Produtos");
            System.out.println("6 - Listar Receitas");
            System.out.println("7 - Produtos em Falta");
            System.out.println("8 - Produtos Vencidos");
            System.out.println("9 - Gerar Lista de Compras");
            System.out.println("0 - Logout");
            System.out.print("Escolha: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                // ============================
                // CADASTRAR PRODUTO
                // ============================

                case 1:

                    System.out.print("\nNome: ");
                    String nome = entrada.nextLine();

                    System.out.print("Categoria: ");
                    String categoria = entrada.nextLine();

                    System.out.print("Quantidade: ");
                    int quantidade = entrada.nextInt();

                    System.out.print("Ano de validade: ");
                    int ano = entrada.nextInt();

                    System.out.print("Mês: ");
                    int mes = entrada.nextInt();

                    System.out.print("Dia: ");
                    int dia = entrada.nextInt();
                    entrada.nextLine();

                    Produto produto = new Produto(
                            nome,
                            categoria,
                            quantidade,
                            java.time.LocalDate.of(ano, mes, dia));

                    administrador.inserirProduto(
                            estoque,
                            produto);

                    break;

                // ============================
                // REMOVER PRODUTO
                // ============================

                case 2:

                    estoque.listarProdutos();

                    System.out.print("\nID do produto: ");

                    int idProduto = entrada.nextInt();
                    entrada.nextLine();

                    administrador.excluirProduto(
                            estoque,
                            idProduto);

                    break;

                // ============================
                // CADASTRAR RECEITA
                // ============================

                case 3:

                    System.out.print("\nNome da receita: ");
                    String nomeReceita = entrada.nextLine();

                    System.out.println("\nModo de preparo:");

                    String modoPreparo = entrada.nextLine();

                    Receita receita = new Receita(
                            nomeReceita,
                            modoPreparo);

                    if (estoque.getProdutos().isEmpty()) {

                        System.out.println("\nNão existem produtos cadastrados.");

                        break;

                    }

                    String resposta;

                    do {

                        estoque.listarProdutos();

                        System.out.print("\nDigite o nome do ingrediente: ");

                        String ingrediente = entrada.nextLine();

                        Produto p = estoque.buscarProduto(ingrediente);

                        if (p != null) {

                            receita.adicionarIngrediente(p);

                        } else {

                            System.out.println("Produto não encontrado.");

                        }

                        System.out.print("\nAdicionar outro ingrediente? (S/N): ");

                        resposta = entrada.nextLine();

                    } while (resposta.equalsIgnoreCase("S"));

                    administrador.inserirReceita(
                            receitas,
                            receita);

                    salvarReceitasCSV(receitas);

                    break;

                // ============================
                // EXCLUIR RECEITA
                // ============================

                case 4:

                    if (receitas.isEmpty()) {

                        System.out.println("\nNenhuma receita cadastrada.");

                        break;

                    }

                    administrador.listarReceitas(receitas);

                    System.out.print("\nID da receita: ");

                    int idReceita = entrada.nextInt();
                    entrada.nextLine();

                    administrador.excluirReceita(
                            receitas,
                            idReceita);

                    salvarReceitasCSV(receitas);

                    break;

                // ============================
                // LISTAR PRODUTOS
                // ============================

                case 5:

                    estoque.listarProdutos();

                    break;

                // ============================
                // LISTAR RECEITAS
                // ============================

                case 6:

                    administrador.listarReceitas(receitas);

                    break;

                // ============================
                // PRODUTOS EM FALTA
                // ============================

                case 7:

                    estoque.listarProdutosEmFalta();

                    break;

                // ============================
                // PRODUTOS VENCIDOS
                // ============================

                case 8:

                    estoque.listarProdutosVencidos();

                    break;

                // ============================
                // LISTA DE COMPRAS
                // ============================

                case 9:

                    ListaDeCompras lista = new ListaDeCompras();

                    lista.gerarLista(estoque);

                    lista.exibirLista();

                    break;

                case 0:

                    System.out.println("\nLogout realizado.");

                    break;

                default:

                    System.out.println("\nOpção inválida.");

            }

        } while (opcao != 0);

    }

    private static void menuUsuario(
            Scanner entrada,
            UsuarioVisualizador usuario,
            Estoque estoque,
            ArrayList<Receita> receitas) {

        int opcao;

        do {

            System.out.println("\n====================================");
            System.out.println("      MENU USUÁRIO");
            System.out.println("====================================");
            System.out.println("1 - Consultar Estoque");
            System.out.println("2 - Consultar Receitas");
            System.out.println("3 - Produtos em Falta");
            System.out.println("4 - Produtos Vencidos");
            System.out.println("5 - Gerar Lista de Compras");
            System.out.println("0 - Logout");
            System.out.print("Escolha: ");

            opcao = entrada.nextInt();
            entrada.nextLine();

            switch (opcao) {

                // CONSULTAR ESTOQUE
                case 1:

                    usuario.consultarEstoque(estoque);

                    break;

                // CONSULTAR RECEITAS
                case 2:

                    usuario.consultarReceitas(receitas);

                    break;

                // PRODUTOS EM FALTA
                case 3:

                    usuario.consultarProdutosEmFalta(estoque);

                    break;

                // PRODUTOS VENCIDOS
                case 4:

                    usuario.consultarProdutosVencidos(estoque);

                    break;

                // LISTA DE COMPRAS
                case 5:

                    usuario.gerarListaCompras(estoque);

                    break;

                // LOGOUT
                case 0:

                    System.out.println("\nLogout realizado.");

                    break;

                default:

                    System.out.println("\nOpção inválida.");

            }

        } while (opcao != 0);

    }

    //////////////////////////////////////////////////////////////////////////////////////
    private static void salvarUsuariosCSV(ArrayList<UsuarioAdm> administradores,
            ArrayList<UsuarioVisualizador> usuarios) {
        try (java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter("usuarios.csv"))) {
            // Formato: TIPO;id;nome;senha
            for (UsuarioAdm adm : administradores) {
                bw.write("ADM;" + adm.getId() + ";" + adm.getNome() + ";" + adm.getSenha());
                bw.newLine();
            }
            for (UsuarioVisualizador usr : usuarios) {
                bw.write("VIS;" + usr.getId() + ";" + usr.getNome() + ";" + usr.getSenha());
                bw.newLine();
            }
        } catch (java.io.IOException e) {
            System.out.println("Erro ao salvar usuários: " + e.getMessage());
        }
    }

    private static void carregarUsuariosCSV(ArrayList<UsuarioAdm> administradores,
            ArrayList<UsuarioVisualizador> usuarios) {
        java.io.File arquivo = new java.io.File("usuarios.csv");
        if (!arquivo.exists())
            return;

        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(arquivo))) {
            String linha;
            int maiorId = 0;
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");
                String tipo = dados[0];
                int id = Integer.parseInt(dados[1]);
                String nome = dados[2];
                String senha = dados[3];

                if (id > maiorId) {
                    maiorId = id;
                }

                if (tipo.equals("ADM")) {
                    UsuarioAdm adm = new UsuarioAdm(nome, senha);
                    adm.setId(id);
                    administradores.add(adm);
                } else if (tipo.equals("VIS")) {
                    UsuarioVisualizador usr = new UsuarioVisualizador(nome, senha);
                    usr.setId(id);
                    usuarios.add(usr);
                }
            }
            model.Usuario.atualizarProximoId(maiorId);
        } catch (Exception e) {
            System.out.println("Erro ao carregar usuários: " + e.getMessage());
        }
    }

    private static void salvarReceitasCSV(ArrayList<Receita> receitas) {
        try (java.io.BufferedWriter bw = new java.io.BufferedWriter(new java.io.FileWriter("receitas.csv"))) {
            // Formato: id;nome;modoPreparo;idIng1,idIng2,idIng3
            for (Receita receita : receitas) {
                StringBuilder sb = new StringBuilder();
                sb.append(receita.getId()).append(";")
                        .append(receita.getNome()).append(";")
                        .append(receita.getModoPreparo()).append(";");

                ArrayList<Produto> ingredientes = receita.getIngredientes();
                for (int i = 0; i < ingredientes.size(); i++) {
                    sb.append(ingredientes.get(i).getId());
                    if (i < ingredientes.size() - 1)
                        sb.append(",");
                }
                bw.write(sb.toString());
                bw.newLine();
            }
        } catch (java.io.IOException e) {
            System.out.println("Erro ao salvar receitas: " + e.getMessage());
        }
    }

    private static void carregarReceitasCSV(ArrayList<Receita> receitas, Estoque estoque) {
        java.io.File arquivo = new java.io.File("receitas.csv");
        if (!arquivo.exists())
            return;

        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(arquivo))) {
            String linha;
            int maiorId = 0;
            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(";");
                int id = Integer.parseInt(dados[0]);
                String nome = dados[1];
                String modoPreparo = dados[2];

                Receita receita = new Receita(nome, modoPreparo);
                receita.setId(id);

                if (id > maiorId)
                    maiorId = id;

                // Lê os ingredientes se existirem
                if (dados.length > 3 && !dados[3].isEmpty()) {
                    String[] idsIngredientes = dados[3].split(",");
                    for (String idStr : idsIngredientes) {
                        int idIngrediente = Integer.parseInt(idStr);
                        Produto p = estoque.buscarProduto(idIngrediente);
                        if (p != null) {
                            receita.adicionarIngrediente(p);
                        }
                    }
                }
                receitas.add(receita);
            }
            model.Receita.atualizarProximoId(maiorId);
        } catch (Exception e) {
            System.out.println("Erro ao carregar receitas: " + e.getMessage());
        }
    }

}
