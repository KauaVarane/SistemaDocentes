package util;

import model.Disciplina;

public class TabelaHash {
    private static final int CAPACIDADE = 17;
    private No<String[]>[] slots;

    @SuppressWarnings("unchecked")
    public TabelaHash() {
        slots = new No[CAPACIDADE];
    }

    private int hash(String chave) {
        int h = 0;
        for (int i = 0; i < chave.length(); i++) {
            h = (h * 31 + chave.charAt(i)) % CAPACIDADE;
        }
        return Math.abs(h);
    }

    // Insere disciplina indexada pelo código do processo
    public void inserir(String codigoProcesso, Disciplina disc) {
        int idx = hash(codigoProcesso);
        // entry[0] = codigoProcesso, entry[1..] = dados da disciplina
        String[] dados = disc.toArray();
        String[] entry = new String[dados.length + 1];
        entry[0] = codigoProcesso;
        System.arraycopy(dados, 0, entry, 1, dados.length);
        No<String[]> novo = new No<>(entry);
        novo.prox = slots[idx];
        slots[idx] = novo;
    }

    // Retorna lista com todas as disciplinas (sem duplicatas por código de disciplina)
    public ListaEncadeada<Disciplina> todasDisciplinas() {
        ListaEncadeada<Disciplina> resultado = new ListaEncadeada<>();
        ListaEncadeada<String> codigosVistos = new ListaEncadeada<>();

        for (int i = 0; i < CAPACIDADE; i++) {
            No<String[]> atual = slots[i];
            while (atual != null) {
                // entry[1] = código da disciplina
                String codDisc = atual.dado[1];
                if (codigosVistos.buscar(c -> c.equals(codDisc)) == null) {
                    codigosVistos.inserir(codDisc);
                    String[] campos = new String[atual.dado.length - 1];
                    System.arraycopy(atual.dado, 1, campos, 0, campos.length);
                    resultado.inserir(Disciplina.fromArray(campos));
                }
                atual = atual.prox;
            }
        }
        return resultado;
    }

    public boolean estaVazia() {
        for (int i = 0; i < CAPACIDADE; i++) {
            if (slots[i] != null) return false;
        }
        return true;
    }
}
