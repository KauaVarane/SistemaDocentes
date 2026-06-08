package service;

import dao.CursoDAO;
import dao.DisciplinaDAO;
import dao.InscricaoDAO;
import model.Disciplina;
import util.FilaEncadeada;
import util.ListaEncadeada;
import util.No;

public class DisciplinaService {
    private final DisciplinaDAO dao    = new DisciplinaDAO();
    private final CursoDAO cursoDAO    = new CursoDAO();
    private final InscricaoDAO inscDAO = new InscricaoDAO();

    public String inserir(Disciplina d) {
        if (d.getCodigo().isBlank()) return "Código obrigatório.";
        if (d.getNome().isBlank())   return "Nome obrigatório.";
        if (dao.existeCodigo(d.getCodigo())) return "Código de disciplina já cadastrado.";
        if (cursoDAO.buscarPorCodigo(d.getCodigoCurso()) == null)
            return "Curso não encontrado.";
        dao.inserir(d);
        return null;
    }

    public String atualizar(Disciplina d) {
        if (!dao.existeCodigo(d.getCodigo())) return "Disciplina não encontrada.";
        if (cursoDAO.buscarPorCodigo(d.getCodigoCurso()) == null)
            return "Curso não encontrado.";
        dao.atualizar(d);
        return null;
    }

    public String remover(String codigo) {
        if (!dao.existeCodigo(codigo)) return "Disciplina não encontrada.";
        dao.remover(codigo);
        inscDAO.removerPorDisciplina(codigo); // cascata
        return null;
    }

    public Disciplina buscar(String codigo) {
        return dao.buscarPorCodigo(codigo);
    }

    // Retorna fila populada a partir do arquivo (conforme enunciado)
    public FilaEncadeada<Disciplina> listarComoFila() {
        ListaEncadeada<Disciplina> lista = dao.listarTodas();
        FilaEncadeada<Disciplina> fila = new FilaEncadeada<>();
        No<Disciplina> atual = lista.getCabeca();
        while (atual != null) {
            fila.enfileirar(atual.dado);
            atual = atual.prox;
        }
        return fila;
    }
}
