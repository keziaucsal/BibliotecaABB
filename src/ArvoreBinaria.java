public class ArvoreBinaria {

    private No raiz;

    public ArvoreBinaria() {
        raiz = null;
    }

    public void inserir(Livro livro) {
        raiz = inserirRec(raiz, livro);
    }

        private No inserirRec(No atual, Livro livro) {

        if (atual == null) {
            return new No(livro);
        }

        if (livro.getIsbn() < atual.livro.getIsbn()) {
            atual.esquerda = inserirRec(atual.esquerda, livro);
        }
        else if (livro.getIsbn() > atual.livro.getIsbn()) {
            atual.direita = inserirRec(atual.direita, livro);
        }

        return atual;
    }
    public Livro buscar(long isbn) {

    No resultado = buscarRec(raiz, isbn);

    if (resultado != null) {
        return resultado.livro;
    }

    return null;
}

private No buscarRec(No atual, long isbn) {

    if (atual == null || atual.livro.getIsbn() == isbn) {
        return atual;
    }

    if (isbn < atual.livro.getIsbn()) {
        return buscarRec(atual.esquerda, isbn);
    }

    return buscarRec(atual.direita, isbn);
}
public void emOrdem() {
    emOrdemRec(raiz);
}

private void emOrdemRec(No atual) {

    if (atual != null) {

        emOrdemRec(atual.esquerda);

        System.out.println(atual.livro);
        System.out.println("------------------");

        emOrdemRec(atual.direita);
    }
}
public void preOrdem() {
    preOrdemRec(raiz);
}

private void preOrdemRec(No atual) {

    if (atual != null) {

        System.out.println(atual.livro);
        System.out.println("------------------");

        preOrdemRec(atual.esquerda);
        preOrdemRec(atual.direita);
    }
}
public void posOrdem() {
    posOrdemRec(raiz);
}

private void posOrdemRec(No atual) {

    if (atual != null) {

        posOrdemRec(atual.esquerda);
        posOrdemRec(atual.direita);

        System.out.println(atual.livro);
        System.out.println("------------------");
    }
}
public int contarLivros() {
    return contarRec(raiz);
}

private int contarRec(No atual) {

    if (atual == null) {
        return 0;
    }

    return 1 +
           contarRec(atual.esquerda) +
           contarRec(atual.direita);
}
public int altura() {
    return alturaRec(raiz);
}

private int alturaRec(No atual) {

    if (atual == null) {
        return -1;
    }

    int alturaEsquerda = alturaRec(atual.esquerda);
    int alturaDireita = alturaRec(atual.direita);

    return Math.max(alturaEsquerda, alturaDireita) + 1;
}
public Livro maiorISBN() {

    if (raiz == null) {
        return null;
    }

    No atual = raiz;

    while (atual.direita != null) {
        atual = atual.direita;
    }

    return atual.livro;
}
public Livro menorISBN() {

    if (raiz == null) {
        return null;
    }

    No atual = raiz;

    while (atual.esquerda != null) {
        atual = atual.esquerda;
    }

    return atual.livro;
}
public void remover(long isbn) {
    raiz = removerRec(raiz, isbn);
}

private No removerRec(No atual, long isbn) {

    if (atual == null) {
        return null;
    }

    if (isbn < atual.livro.getIsbn()) {
        atual.esquerda = removerRec(atual.esquerda, isbn);
    }
    else if (isbn > atual.livro.getIsbn()) {
        atual.direita = removerRec(atual.direita, isbn);
    }
    else {

        if (atual.esquerda == null && atual.direita == null) {
            return null;
        }

        if (atual.esquerda == null) {
            return atual.direita;
        }

        if (atual.direita == null) {
            return atual.esquerda;
        }

        No sucessor = menorNo(atual.direita);

        atual.livro = sucessor.livro;

        atual.direita = removerRec(
                atual.direita,
                sucessor.livro.getIsbn()
        );
    }

    return atual;
}
private No menorNo(No atual) {

    while (atual.esquerda != null) {
        atual = atual.esquerda;
    }

    return atual;
}
}