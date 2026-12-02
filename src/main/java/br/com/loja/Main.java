package br.com.loja;

import br.com.loja.Model.Produto;
import br.com.loja.Service.LojaService;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        final LojaService lojaService = new LojaService();

        Scanner input = new Scanner(System.in);

        int opcao, opcaoAtualizar;

        try {
            do {
                opcao = menu(input);
                input.nextLine();
                System.out.println();

                switch (opcao) {
                    case 1:

                        try {
                            adicionarProduto(input, lojaService);
                        } catch (IllegalArgumentException | SQLException e) {
                            System.out.printf("\n%s \n", e.getMessage());
                        }

                        break;

                    case 2:
                        try {
                            System.out.printf("\n%s \n\n", lojaService.listarProdutos());
                        } catch (SQLException e) {
                            System.out.println(e.getMessage());
                        }
                        break;

                    case 3:
                        try {
                            Produto produto = buscarProdutoPorId(input, lojaService);

                            System.out.format("\nNome = %s | Preço = %s | Estoque = %d | Categoria = %s\n", produto.getNome(), produto.getPreco(), produto.getEstoque(), produto.getCategoria());

                        } catch (IllegalArgumentException | SQLException e) {
                            System.out.printf("\n%s \n\n", e.getMessage());
                        }
                        break;

                    case 4:
                        int id = 0;
                        do {
                            try {

                                Produto produto = buscarProdutoPorId(input, lojaService);

                                id = produto.getId();

                            } catch (IllegalArgumentException | SQLException e) {
                                System.out.printf("\n%s \n\n", e.getMessage());
                            }
                        } while (id == 0);

                        do {
                            opcaoAtualizar = menuAtualizar(input);
                            input.nextLine();

                            switch (opcaoAtualizar) {
                                case 1:
                                    try {
                                        atualizarNome(input, lojaService, id);
                                    } catch (IllegalArgumentException | SQLException e) {
                                        System.out.printf("\n%s \n\n", e.getMessage());
                                    }
                                    break;

                                case 2:
                                    try {
                                        atualizarPreco(input, lojaService, id);
                                    } catch (IllegalArgumentException | SQLException e) {
                                        System.out.printf("\n%s \n\n", e.getMessage());
                                    }
                                    break;

                                case 3:
                                    try {
                                        atualizarEstoque(input, lojaService, id);
                                    } catch (IllegalArgumentException | SQLException e) {
                                        System.out.printf("\n%s \n\n", e.getMessage());
                                    }
                                    break;

                                case 4:
                                    try {
                                        atualizarCategoria(input, lojaService, id);
                                    } catch (IllegalArgumentException | SQLException e) {
                                        System.out.printf("\n%s \n\n", e.getMessage());
                                    }
                                    break;

                                case 0:
                                    System.out.format("\nMenu de atualizar produto encerrado.\n");
                                    break;

                                default:
                                    System.out.println("\nOpção do menu de atualizar produto inválido.\n");
                            }
                        } while (opcaoAtualizar != 0);
                        break;

                    case 5:
                        try {
                            excluirProdutoPorId(input, lojaService);
                        } catch (IllegalArgumentException | SQLException e) {
                            System.out.printf("\n%s \n\n", e.getMessage());
                        }
                        break;

                    case 6:
                        try {
                            System.out.printf("\n%s \n\n", lojaService.listarProdutosComCategoria());
                        } catch (SQLException e) {
                            throw new RuntimeException(e.getMessage());
                        }
                        break;

                    case 0:
                        System.out.format("Programa encerrado.\n");
                        break;

                    default:
                        System.out.println("\nOpção do menu inválido.\n");
                }
            } while (opcao != 0);

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        input.close();
    }

    public static int menu(Scanner input) {
        System.out.println();
        System.out.print("========== SISTEMA LOJA ==========\n");
        System.out.println();
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Buscar produto por ID");
        System.out.println("4 - Atualizar produto");
        System.out.println("5 - Excluir produto");
        System.out.println("6 - Listar produtos com categoria");
        System.out.println("0 - Sair");
        System.out.println();
        System.out.print("Escolha uma opção: ");
        return input.nextInt();
    }

    public static void adicionarProduto(Scanner input, LojaService lojaService) throws IllegalArgumentException, SQLException {
        System.out.print("Nome do produto: ");
        String nomeProduto = input.nextLine();

        System.out.print("Preço: ");
        BigDecimal preco = input.nextBigDecimal();

        System.out.print("Quantidade: ");
        int quantidade = input.nextInt();
        input.nextLine();

        System.out.print("Id da categoria: ");
        Integer categoriaId = input.nextInt();
        input.nextLine();

        if (lojaService.adicionarProduto(nomeProduto, preco, quantidade, categoriaId) > 0) {
            System.out.println("Produto adicionado com sucesso.");
        } else {
            System.out.println("Produto não adicionado.");
        }


    }

    public static Produto buscarProdutoPorId(Scanner input, LojaService lojaService) throws SQLException, IllegalArgumentException {
        System.out.print("ID: ");
        int id = input.nextInt();
        input.nextLine();

        return lojaService.buscarProducePorId(id);

    }

    public static void excluirProdutoPorId(Scanner input, LojaService lojaService) throws SQLException, IllegalArgumentException {
        System.out.print("ID: ");
        int id = input.nextInt();
        input.nextLine();

        if (lojaService.excluirProdutoPorId(id) > 0) {
            System.out.println("Produto excluido com sucesso.");
        } else {
            System.out.println("Produto não encontrado");
        }
    }

    public static int menuAtualizar(Scanner input) {
        System.out.print("========== ATUALIZAR PRODUTO ==========\n");
        System.out.println();
        System.out.println("1 - Atualizar nome");
        System.out.println("2 - Atualizar preço");
        System.out.println("3 - Atualizar estoque");
        System.out.println("4 - Atualizar categoria");
        System.out.println("0 - sair");
        System.out.print("Escolha opção: ");
        return input.nextInt();

    }

    public static void atualizarNome(Scanner input, LojaService lojaService, int id) throws SQLException, IllegalArgumentException {
        System.out.print("Nome: ");
        String nome = input.nextLine();

        if (lojaService.atualizarProduto(id, nome) > 0) {
            System.out.println("Nome Atualizado.");
        } else {
            System.out.println("Não foi possível atualizar o nome.");
        }

    }

    public static void atualizarPreco(Scanner input, LojaService lojaService, int id) throws SQLException, IllegalArgumentException {
        System.out.print("Preço: ");
        BigDecimal preco = input.nextBigDecimal();

        if (lojaService.atualizarProduto(id, preco) > 0) {
            System.out.println("Preço Atualizado.");
        } else {
            System.out.println("Não foi possível atualizar o Preço.");
        }

    }

    public static void atualizarEstoque(Scanner input, LojaService lojaService, int id) throws SQLException, IllegalArgumentException {
        System.out.print("Estoque: ");
        int estoque = input.nextInt();

        if (lojaService.atualizarProduto(id, estoque) > 0) {
            System.out.println("Estoque Atualizado.");
        } else {
            System.out.println("Não foi possível atualizar o Estoque.");
        }

    }

    public static void atualizarCategoria(Scanner input, LojaService lojaService, int id) throws SQLException, IllegalArgumentException {
        System.out.print("ID categoria: ");
        int categoria = input.nextInt();

        if (lojaService.atualizarProduto(id, categoria) > 0) {
            System.out.println("Categoria Atualizado.");
        } else {
            System.out.println("Não foi possível atualizar o categoria.");
        }

    }
}