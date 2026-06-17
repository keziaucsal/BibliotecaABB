public class Livro {

    private long isbn;
    private String titulo;
    private String autor;
    private String area;
    private int quantidadeDisponivel;

    public Livro(long isbn, String titulo, String autor,
                 String area, int quantidadeDisponivel) {

        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.area = area;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public long getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getArea() {
        return area;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    @Override
    public String toString() {
        return "\nISBN: " + isbn +
               "\nTitulo: " + titulo +
               "\nAutor: " + autor +
               "\nArea: " + area +
               "\nQuantidade Disponivel: " + quantidadeDisponivel;
    }
}