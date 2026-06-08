package dao;

import model.Inscricao;
import util.ListaEncadeada;
import util.No;

public class InscricaoDAO {
    private static final String ARQUIVO = "inscricoes.csv";

    private ListaEncadeada<String[]> carregarRaw() {
        return CsvUtil.ler(ARQUIVO);
    }

    private void salvarRaw(ListaEncadeada<String[]> lista) {
        CsvUtil.salvar(ARQUIVO, lista);
    }

    public void inserir(Inscricao i) {
        ListaEncadeada<String[]> lista = carregarRaw();
        lista.inserir(i.toArray());
        salvarRaw(lista);
    }

    public boolean atualizar(Inscricao antiga, Inscricao nova) {
        ListaEncadeada<String[]> lista = carregarRaw();
        boolean ok = lista.atualizar(
            a -> a[0].equals(antiga.getCpfProfessor())
              && a[1].equals(antiga.getCodigoDisciplina())
              && a[2].equals(antiga.getCodigoProcesso()),
            nova.toArray()
        );
        if (ok) salvarRaw(lista);
        return ok;
    }

    public boolean remover(String cpf, String codDisc, String codProc) {
        ListaEncadeada<String[]> lista = carregarRaw();
        boolean ok = lista.remover(
            a -> a[0].equals(cpf) && a[1].equals(codDisc) && a[2].equals(codProc)
        );
        if (ok) salvarRaw(lista);
        return ok;
    }

    // Remove todas as inscrições de uma disciplina (cascata)
    public void removerPorDisciplina(String codDisc) {
        ListaEncadeada<String[]> lista = carregarRaw();
        lista.removerTodos(a -> a[1].equals(codDisc));
        salvarRaw(lista);
    }

    public boolean existeDuplicata(String cpf, String codDisc, String codProc) {
        return carregarRaw().buscar(
            a -> a[0].equals(cpf) && a[1].equals(codDisc) && a[2].equals(codProc)
        ) != null;
    }

    public ListaEncadeada<Inscricao> listarTodas() {
        ListaEncadeada<String[]> raw = carregarRaw();
        ListaEncadeada<Inscricao> result = new ListaEncadeada<>();
        No<String[]> atual = raw.getCabeca();
        while (atual != null) {
            result.inserir(Inscricao.fromArray(atual.dado));
            atual = atual.prox;
        }
        return result;
    }

    public ListaEncadeada<Inscricao> listarPorDisciplina(String codDisc) {
        ListaEncadeada<String[]> raw = carregarRaw().filtrar(a -> a[1].equals(codDisc));
        ListaEncadeada<Inscricao> result = new ListaEncadeada<>();
        No<String[]> atual = raw.getCabeca();
        while (atual != null) {
            result.inserir(Inscricao.fromArray(atual.dado));
            atual = atual.prox;
        }
        return result;
    }
}
