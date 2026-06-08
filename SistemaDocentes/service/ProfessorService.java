package service;

import dao.ProfessorDAO;
import model.Professor;
import util.FilaEncadeada;
import util.ListaEncadeada;
import util.No;

public class ProfessorService {
    private final ProfessorDAO dao = new ProfessorDAO();

    public String inserir(Professor p) {
        if (p.getCpf().isBlank())  return "CPF obrigatório.";
        if (p.getNome().isBlank()) return "Nome obrigatório.";
        if (dao.existeCpf(p.getCpf())) return "CPF já cadastrado.";
        dao.inserir(p);
        return null;
    }

    public String atualizar(Professor p) {
        if (!dao.existeCpf(p.getCpf())) return "Professor não encontrado.";
        dao.atualizar(p);
        return null;
    }

    public String remover(String cpf) {
        if (!dao.existeCpf(cpf)) return "Professor não encontrado.";
        dao.remover(cpf);
        return null;
    }

    public Professor buscar(String cpf) {
        return dao.buscarPorCpf(cpf);
    }

    // Retorna fila populada a partir do arquivo (conforme enunciado)
    public FilaEncadeada<Professor> listarComoFila() {
        ListaEncadeada<Professor> lista = dao.listarTodos();
        FilaEncadeada<Professor> fila = new FilaEncadeada<>();
        No<Professor> atual = lista.getCabeca();
        while (atual != null) {
            fila.enfileirar(atual.dado);
            atual = atual.prox;
        }
        return fila;
    }
}
