package app;

import dao.TarefaDAO;
import model.Tarefa;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TarefaDAO dao = new TarefaDAO();
        dao.criar();

        int opcao = -1;
        while (opcao != 5) {
            System.out.println();
            System.out.println("GERENCIADOR DE TAREFAS");
            System.out.println("1. Criar nova tarefa");
            System.out.println("2. Listar tarefas");
            System.out.println("3. Marcar tarefa como concluída");
            System.out.println("4. Remover tarefa");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Digite um número de 1 a 5.");
                continue;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Título: ");
                    String titulo = sc.nextLine().trim();

                    System.out.print("Descrição: ");
                    String descricao = sc.nextLine().trim();

                    if (titulo.isEmpty()) {
                        System.out.println("Título não pode ser vazio.");
                        break;
                    }

                    Tarefa nova = new Tarefa(0, titulo, descricao);
                    dao.inserir(nova);
                    System.out.println("Tarefa salva no banco com sucesso.");
                    break;

                case 2:
                    List<Tarefa> tarefas = dao.listar();
                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {
                        System.out.println("Tarefas:");
                        for (Tarefa t : tarefas) {
                            System.out.println(t);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Digite o ID da tarefa para concluir: ");
                    int idConcluir = lerInteiro(sc);
                    if (idConcluir == -1) break;

                    if (dao.concluir(idConcluir)) {
                        System.out.println("Tarefa marcada como concluída.");
                    } else {
                        System.out.println("Tarefa não encontrada.");
                    }
                    break;

                case 4:
                    System.out.print("Digite o ID da tarefa para remover: ");
                    int idRemover = lerInteiro(sc);
                    if (idRemover == -1) break;

                    if (dao.remover(idRemover)) {
                        System.out.println("Tarefa removida com sucesso.");
                    } else {
                        System.out.println("Tarefa não encontrada.");
                    }
                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida. Digite um número de 1 a 5.");
            }
        }

        sc.close();
    }

    private static int lerInteiro(Scanner scanner) {
        String texto = scanner.nextLine();
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            System.out.println("ID inválido. Digite um número.");
            return -1;
        }
    }
}