package dao;

import model.Curso;
import util.ListaEncadeada;
import util.No;

public class CursoDAO {
    private static final String ARQUIVO = "cursos.csv";

    private ListaEncadeada<String[]> carregarRaw() {
        return CsvUtil.ler(ARQUIVO);
    }

    private void salvarRaw(ListaEncadeada<String[]> lista) {
        CsvUtil.salvar(ARQUIVO, lista);
    }

    public void inserir(Curso c) {
        ListaEncadeada<String[]> lista = carregarRaw();
        lista.inserir(c.toArray());
        salvarRaw(lista);
    }

    public boolean atualizar(Curso c) {
        ListaEncadeada<String[]> lista = carregarRaw();
        boolean ok = lista.atualizar(a -> a[0].equals(c.getCodigo()), c.toArray());
        if (ok) salvarRaw(lista);
        return ok;
    }

    public boolean remover(String codigo) {
        ListaEncadeada<String[]> lista = carregarRaw();
        boolean ok = lista.remover(a -> a[0].equals(codigo));
        if (ok) salvarRaw(lista);
        return ok;
    }

    public Curso buscarPorCodigo(String codigo) {
        String[] arr = carregarRaw().buscar(a -> a[0].equals(codigo));
        return arr != null ? Curso.fromArray(arr) : null;
    }

    public ListaEncadeada<Curso> listarTodos() {
        ListaEncadeada<String[]> raw = carregarRaw();
        ListaEncadeada<Curso> result = new ListaEncadeada<>();
        No<String[]> atual = raw.getCabeca();
        while (atual != null) {
            result.inserir(Curso.fromArray(atual.dado));
            atual = atual.prox;
        }
        return result;
    }

    public boolean existeCodigo(String codigo) {
        return carregarRaw().buscar(a -> a[0].equals(codigo)) != null;
    }
}
