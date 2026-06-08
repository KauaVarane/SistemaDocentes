package service;

import dao.CursoDAO;
import model.Curso;
import util.FilaEncadeada;
import util.ListaEncadeada;
import util.No;

public class CursoService {
    private final CursoDAO dao = new CursoDAO();

    public String inserir(Curso c) {
        if (c.getCodigo().isBlank()) return "Código obrigatório.";
        if (c.getNome().isBlank())   return "Nome obrigatório.";
        if (dao.existeCodigo(c.getCodigo())) return "Código de curso já cadastrado.";
        dao.inserir(c);
        return null;
    }

    public String atualizar(Curso c) {
        if (!dao.existeCodigo(c.getCodigo())) return "Curso não encontrado.";
        dao.atualizar(c);
        return null;
    }

    public String remover(String codigo) {
        if (!dao.existeCodigo(codigo)) return "Curso não encontrado.";
        dao.remover(codigo);
        return null;
    }

    public Curso buscar(String codigo) {
        return dao.buscarPorCodigo(codigo);
    }

    // Retorna fila populada a partir do arquivo (conforme enunciado)
    public FilaEncadeada<Curso> listarComoFila() {
        ListaEncadeada<Curso> lista = dao.listarTodos();
        FilaEncadeada<Curso> fila = new FilaEncadeada<>();
        No<Curso> atual = lista.getCabeca();
        while (atual != null) {
            fila.enfileirar(atual.dado);
            atual = atual.prox;
        }
        return fila;
    }
}
