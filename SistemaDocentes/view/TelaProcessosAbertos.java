package view;

import model.Disciplina;
import service.InscricaoService;
import util.ListaEncadeada;
import util.No;
import util.TabelaHash;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaProcessosAbertos extends JFrame {

    private final InscricaoService service = new InscricaoService();
    private DefaultTableModel modeloTabela;

    public TelaProcessosAbertos() {
        setTitle("Disciplinas com Processos Abertos — Tabela Hash");
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        construirUI();
        carregar();
    }

    private void construirUI() {
        JPanel fundo = Estilos.criarPainelFundo();
        fundo.setLayout(new BorderLayout(10, 10));
        fundo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setContentPane(fundo);

        // Cabeçalho
        JPanel topo = Estilos.criarCard();
        topo.setLayout(new BorderLayout());
        topo.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel titulo = new JLabel("Disciplinas com Processos Abertos");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(new Color(56, 142, 60));

        JLabel sub = new JLabel("Populado via Tabela Hash — chave: código do processo");
        sub.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        sub.setForeground(Estilos.COR_TEXTO_FRACO);

        JPanel info = new JPanel();
        info.setOpaque(false);
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));
        info.add(titulo);
        info.add(sub);
        topo.add(info, BorderLayout.CENTER);

        JButton btnAtualizar = Estilos.criarBotao("Atualizar", new Color(56, 142, 60));
        btnAtualizar.addActionListener(e -> carregar());
        topo.add(btnAtualizar, BorderLayout.EAST);

        fundo.add(topo, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {"Código", "Nome", "Dia", "Hora Início", "Hrs/Dia", "Cód. Curso"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modeloTabela);
        TelaDisciplinas.estilizarTabela(tabela);
        fundo.add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    private void carregar() {
        modeloTabela.setRowCount(0);
        TabelaHash hash = service.disciplinasComProcessoAberto();
        if (hash.estaVazia()) {
            JOptionPane.showMessageDialog(this, "Nenhuma disciplina com processo aberto.");
            return;
        }
        ListaEncadeada<Disciplina> disciplinas = hash.todasDisciplinas();
        No<Disciplina> atual = disciplinas.getCabeca();
        while (atual != null) {
            modeloTabela.addRow(atual.dado.toArray());
            atual = atual.prox;
        }
    }
}
