package app;
import dao.LivroDAO;
import model.Livro;
import java.util.List;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LivroDAO dao = new LivroDAO();
        int opcao = 0;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Listar livros");
            System.out.println("2 - Inserir livro");
            System.out.println("3 - Atualizar livro");
            System.out.println("4 - Deletar livro");
            System.out.println("5 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine(); // leitura de linha

            switch (opcao) {
                case 1: // funciona igual c
                    List<Livro> lista = dao.listar();
                    for (Livro l : lista) {
                        System.out.println(l.getId() + " | " + l.getTitulo() + " | " + l.getAutor() + " | " + l.getAno() + " | " + l.getEditora());
                    }
                    break;

                case 2: // INSERIR
                    Livro novo = new Livro();
                    System.out.print("Título: "); novo.setTitulo(sc.nextLine());
                    System.out.print("Autor: "); novo.setAutor(sc.nextLine());
                    System.out.print("Ano: "); novo.setAno(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Editora: "); novo.setEditora(sc.nextLine());
                    dao.inserir(novo);
                    System.out.println("Livro inserido!");
                    break;

                case 3: // ATUALIZAR
                    Livro atualizar = new Livro();
                    System.out.print("ID do livro: "); atualizar.setId(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Novo título: "); atualizar.setTitulo(sc.nextLine());
                    System.out.print("Novo autor: "); atualizar.setAutor(sc.nextLine());
                    System.out.print("Novo ano: "); atualizar.setAno(sc.nextInt());
                    sc.nextLine();
                    System.out.print("Nova editora: "); atualizar.setEditora(sc.nextLine());
                    dao.atualizar(atualizar);
                    System.out.println("Livro atualizado!");
                    break;

                case 4: // DELETAR
                    System.out.print("ID do livro: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    dao.deletar(id);
                    System.out.println("Livro deletado!");
                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        sc.close();
    }
}