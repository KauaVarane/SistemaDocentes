package util;

public class FilaEncadeada<T> {
    private No<T> frente;
    private No<T> fim;
    private int tamanho;

    public void enfileirar(T dado) {
        No<T> novo = new No<>(dado);
        if (fim == null) {
            frente = fim = novo;
        } else {
            fim.prox = novo;
            fim = novo;
        }
        tamanho++;
    }

    public T desenfileirar() {
        if (frente == null) return null;
        T dado = frente.dado;
        frente = frente.prox;
        if (frente == null) fim = null;
        tamanho--;
        return dado;
    }

    public T peek() {
        return frente != null ? frente.dado : null;
    }

    public boolean estaVazia() { return frente == null; }
    public int getTamanho()    { return tamanho; }
}
