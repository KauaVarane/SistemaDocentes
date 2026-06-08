package dao;

import model.Professor;
import util.ListaEncadeada;
import util.No;

public class ProfessorDAO {
    private static final String ARQUIVO = "professor.csv";

    private ListaEncadeada<String[]> carregarRaw() {
        return CsvUtil.ler(ARQUIVO);
    }

    private void salvarRaw(ListaEncadeada<String[]> lista) {
        CsvUtil.salvar(ARQUIVO, lista);
    }

    public void inserir(Professor p) {
        ListaEncadeada<String[]> lista = carregarRaw();
        lista.inserir(p.toArray());
        salvarRaw(lista);
    }

    public boolean atualizar(Professor p) {
        ListaEncadeada<String[]> lista = carregarRaw();
        boolean ok = lista.atualizar(a -> a[0].equals(p.getCpf()), p.toArray());
        if (ok) salvarRaw(lista);
        return ok;
    }

    public boolean remover(String cpf) {
        ListaEncadeada<String[]> lista = carregarRaw();
        boolean ok = lista.remover(a -> a[0].equals(cpf));
        if (ok) salvarRaw(lista);
        return ok;
    }

    public Professor buscarPorCpf(String cpf) {
        String[] arr = carregarRaw().buscar(a -> a[0].equals(cpf));
        return arr != null ? Professor.fromArray(arr) : null;
    }

    public ListaEncadeada<Professor> listarTodos() {
        ListaEncadeada<String[]> raw = carregarRaw();
        ListaEncadeada<Professor> result = new ListaEncadeada<>();
        No<String[]> atual = raw.getCabeca();
        while (atual != null) {
            result.inserir(Professor.fromArray(atual.dado));
            atual = atual.prox;
        }
        return result;
    }

    public boolean existeCpf(String cpf) {
        return carregarRaw().buscar(a -> a[0].equals(cpf)) != null;
    }
}
