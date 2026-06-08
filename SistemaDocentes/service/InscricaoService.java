package service;

import dao.DisciplinaDAO;
import dao.InscricaoDAO;
import dao.ProfessorDAO;
import model.Disciplina;
import model.Inscricao;
import model.Professor;
import util.ListaEncadeada;
import util.MergeSort;
import util.No;
import util.TabelaHash;

public class InscricaoService {
    private final InscricaoDAO dao       = new InscricaoDAO();
    private final ProfessorDAO profDAO   = new ProfessorDAO();
    private final DisciplinaDAO discDAO  = new DisciplinaDAO();

    public String inserir(Inscricao i) {
        if (i.getCpfProfessor().isBlank())     return "CPF obrigatório.";
        if (i.getCodigoDisciplina().isBlank()) return "Código de disciplina obrigatório.";
        if (i.getCodigoProcesso().isBlank())   return "Código de processo obrigatório.";
        if (profDAO.buscarPorCpf(i.getCpfProfessor()) == null) return "Professor não encontrado.";
        if (discDAO.buscarPorCodigo(i.getCodigoDisciplina()) == null) return "Disciplina não encontrada.";
        if (dao.existeDuplicata(i.getCpfProfessor(), i.getCodigoDisciplina(), i.getCodigoProcesso()))
            return "Inscrição já existe.";
        dao.inserir(i);
        return null;
    }

    public String atualizar(Inscricao antiga, Inscricao nova) {
        if (!dao.existeDuplicata(antiga.getCpfProfessor(), antiga.getCodigoDisciplina(), antiga.getCodigoProcesso()))
            return "Inscrição não encontrada.";
        dao.atualizar(antiga, nova);
        return null;
    }

    public String remover(String cpf, String codDisc, String codProc) {
        if (!dao.existeDuplicata(cpf, codDisc, codProc)) return "Inscrição não encontrada.";
        dao.remover(cpf, codDisc, codProc);
        return null;
    }

    public ListaEncadeada<Inscricao> listarTodas() {
        return dao.listarTodas();
    }

    // Retorna professores ordenados por pontuação (MergeSort) para uma disciplina
    public Professor[] inscritorOrdenadosPorPontuacao(String codDisc) {
        ListaEncadeada<Inscricao> inscritos = dao.listarPorDisciplina(codDisc);
        int tam = inscritos.getTamanho();
        if (tam == 0) return new Professor[0];

        Professor[] arr = new Professor[tam];
        int i = 0;
        No<Inscricao> atual = inscritos.getCabeca();
        while (atual != null) {
            Professor p = profDAO.buscarPorCpf(atual.dado.getCpfProfessor());
            if (p != null) arr[i++] = p;
            atual = atual.prox;
        }
        // Trim caso algum professor não seja encontrado
        if (i < tam) {
            Professor[] trim = new Professor[i];
            System.arraycopy(arr, 0, trim, 0, i);
            arr = trim;
        }
        MergeSort.ordenarPorPontuacao(arr, 0, arr.length - 1);
        return arr;
    }

    // Retorna tabela hash com disciplinas que têm processos abertos
    public TabelaHash disciplinasComProcessoAberto() {
        ListaEncadeada<Inscricao> todas = dao.listarTodas();
        TabelaHash hash = new TabelaHash();
        No<Inscricao> atual = todas.getCabeca();
        while (atual != null) {
            Disciplina d = discDAO.buscarPorCodigo(atual.dado.getCodigoDisciplina());
            if (d != null) hash.inserir(atual.dado.getCodigoProcesso(), d);
            atual = atual.prox;
        }
        return hash;
    }
}
