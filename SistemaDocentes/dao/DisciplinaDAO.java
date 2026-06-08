package dao;

import model.Disciplina;
import util.ListaEncadeada;
import util.No;

public class DisciplinaDAO {
    private static final String ARQUIVO = "disciplinas.csv";

    private ListaEncadeada<String[]> carregarRaw() {
        return CsvUtil.ler(ARQUIVO);
    }

    private void salvarRaw(ListaEncadeada<String[]> lista) {
        CsvUtil.salvar(ARQUIVO, lista);
    }

    public void inserir(Disciplina d) {
        ListaEncadeada<String[]> lista = carregarRaw();
        lista.inserir(d.toArray());
        salvarRaw(lista);
    }

    public boolean atualizar(Disciplina d) {
        ListaEncadeada<String[]> lista = carregarRaw();
        boolean ok = lista.atualizar(a -> a[0].equals(d.getCodigo()), d.toArray());
        if (ok) salvarRaw(lista);
        return ok;
    }

    public boolean remover(String codigo) {
        ListaEncadeada<String[]> lista = carregarRaw();
        boolean ok = lista.remover(a -> a[0].equals(codigo));
        if (ok) salvarRaw(lista);
        return ok;
    }

    public Disciplina buscarPorCodigo(String codigo) {
        String[] arr = carregarRaw().buscar(a -> a[0].equals(codigo));
        return arr != null ? Disciplina.fromArray(arr) : null;
    }

    public ListaEncadeada<Disciplina> listarTodas() {
        ListaEncadeada<String[]> raw = carregarRaw();
        ListaEncadeada<Disciplina> result = new ListaEncadeada<>();
        No<String[]> atual = raw.getCabeca();
        while (atual != null) {
            result.inserir(Disciplina.fromArray(atual.dado));
            atual = atual.prox;
        }
        return result;
    }

    public boolean existeCodigo(String codigo) {
        return carregarRaw().buscar(a -> a[0].equals(codigo)) != null;
    }
}
