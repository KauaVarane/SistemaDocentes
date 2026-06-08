package util;

import java.util.function.Predicate;

public class ListaEncadeada<T> {
    private No<T> cabeca;
    private int tamanho;

    public void inserir(T dado) {
        No<T> novo = new No<>(dado);
        if (cabeca == null) {
            cabeca = novo;
        } else {
            No<T> atual = cabeca;
            while (atual.prox != null) atual = atual.prox;
            atual.prox = novo;
        }
        tamanho++;
    }

    public boolean remover(Predicate<T> criterio) {
        if (cabeca == null) return false;
        if (criterio.test(cabeca.dado)) {
            cabeca = cabeca.prox;
            tamanho--;
            return true;
        }
        No<T> atual = cabeca;
        while (atual.prox != null) {
            if (criterio.test(atual.prox.dado)) {
                atual.prox = atual.prox.prox;
                tamanho--;
                return true;
            }
            atual = atual.prox;
        }
        return false;
    }

    public void removerTodos(Predicate<T> criterio) {
        while (cabeca != null && criterio.test(cabeca.dado)) {
            cabeca = cabeca.prox;
            tamanho--;
        }
        if (cabeca == null) return;
        No<T> atual = cabeca;
        while (atual.prox != null) {
            if (criterio.test(atual.prox.dado)) {
                atual.prox = atual.prox.prox;
                tamanho--;
            } else {
                atual = atual.prox;
            }
        }
    }

    public T buscar(Predicate<T> criterio) {
        No<T> atual = cabeca;
        while (atual != null) {
            if (criterio.test(atual.dado)) return atual.dado;
            atual = atual.prox;
        }
        return null;
    }

    public boolean atualizar(Predicate<T> criterio, T novoDado) {
        No<T> atual = cabeca;
        while (atual != null) {
            if (criterio.test(atual.dado)) {
                atual.dado = novoDado;
                return true;
            }
            atual = atual.prox;
        }
        return false;
    }

    public ListaEncadeada<T> filtrar(Predicate<T> criterio) {
        ListaEncadeada<T> resultado = new ListaEncadeada<>();
        No<T> atual = cabeca;
        while (atual != null) {
            if (criterio.test(atual.dado)) resultado.inserir(atual.dado);
            atual = atual.prox;
        }
        return resultado;
    }

    public No<T> getCabeca() { return cabeca; }
    public int getTamanho()  { return tamanho; }

    public Object[] toArray() {
        Object[] arr = new Object[tamanho];
        No<T> atual = cabeca;
        for (int i = 0; i < tamanho; i++) {
            arr[i] = atual.dado;
            atual = atual.prox;
        }
        return arr;
    }
}
