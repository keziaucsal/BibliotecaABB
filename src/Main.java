import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    ArvoreBinaria arvore = new ArvoreBinaria();

    int opcao;

    do {

        System.out.println("\n===== BIBLIOTECA ACADEMICA =====");
        System.out.println("1 - Inserir livro");
        System.out.println("2 - Buscar livro");
        System.out.println("3 - Remover livro");
        System.out.println("4 - Exibir livros em ordem");
        System.out.println("5 - Exibir livros em pre-ordem");
        System.out.println("6 - Exibir livros em pos-ordem");
        System.out.println("7 - Mostrar maior ISBN");
        System.out.println("8 - Mostrar menor ISBN");
        System.out.println("9 - Mostrar quantidade de livros");
        System.out.println("10 - Mostrar altura da arvore");
        System.out.println("11 - Encerrar");
        System.out.print("Escolha uma opcao: ");

        opcao = sc.nextInt();
        sc.nextLine();

        switch (opcao) {

            case 1:

                System.out.print("ISBN: ");
                long isbn = sc.nextLong();
                sc.nextLine();

                System.out.print("Titulo: ");
                String titulo = sc.nextLine();

                System.out.print("Autor: ");
                String autor = sc.nextLine();

                System.out.print("Area: ");
                String area = sc.nextLine();

                System.out.print("Quantidade disponivel: ");
                int quantidade = sc.nextInt();
                sc.nextLine();

                Livro livro = new Livro(
                        isbn,
                        titulo,
                        autor,
                        area,
                        quantidade
                );

                arvore.inserir(livro);

                System.out.println("Livro inserido com sucesso!");
                break;

            case 2:

                System.out.print("Informe o ISBN: ");
                long isbnBusca = sc.nextLong();

                Livro encontrado = arvore.buscar(isbnBusca);

                if (encontrado != null) {
                    System.out.println(encontrado);
                } else {
                    System.out.println("Livro nao encontrado.");
                }

                break;

            case 3:

                System.out.print("ISBN para remover: ");
                long isbnRemover = sc.nextLong();

                arvore.remover(isbnRemover);

                System.out.println("Operacao concluida.");
                break;

            case 4:

                arvore.emOrdem();
                break;

            case 5:

                arvore.preOrdem();
                break;

            case 6:

                arvore.posOrdem();
                break;

            case 7:

                System.out.println(arvore.maiorISBN());
                break;

            case 8:

                System.out.println(arvore.menorISBN());
                break;

            case 9:

                System.out.println(
                        "Quantidade de livros: "
                        + arvore.contarLivros()
                );
                break;

            case 10:

                System.out.println(
                        "Altura da arvore: "
                        + arvore.altura()
                );
                break;

            case 11:

                System.out.println("Sistema encerrado.");
                break;

            default:

                System.out.println("Opcao invalida.");
        }

    } while (opcao != 11);

    sc.close();
}

}