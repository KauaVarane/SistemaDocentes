package view;

import model.Inscricao;
import service.InscricaoService;
import util.ListaEncadeada;
import util.No;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaInscricoes extends JFrame {

    private final InscricaoService service = new InscricaoService();

    // Campos para dados atuais
    private JTextField tfCpf, tfDisc, tfProc;
    // Campos para novos dados (atualização)
    private JTextField tfNovoCpf, tfNovaDisc, tfNovoProc;
    private DefaultTableModel modeloTabela;
    private JTable tabela;

    public TelaInscricoes() {
        setTitle("Inscrições em Processos Seletivos");
        setSize(820, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        construirUI();
        carregarTabela();
    }

    private void construirUI() {
        JPanel fundo = Estilos.criarPainelFundo();
        fundo.setLayout(new BorderLayout(10, 10));
        fundo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setContentPane(fundo);

        // Painel superior com dois cards
        JPanel painelForms = new JPanel(new GridLayout(1, 2, 10, 0));
        painelForms.setOpaque(false);

        // Card: dados da inscrição
        JPanel cardAtual = Estilos.criarCard();
        cardAtual.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL; g.insets = new Insets(5, 5, 5, 5);

        JLabel lblAtual = new JLabel("Inscrição");
        lblAtual.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblAtual.setForeground(Estilos.COR_PRIMARIA);
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2; cardAtual.add(lblAtual, g); g.gridwidth = 1;

        tfCpf  = Estilos.criarCampo();
        tfDisc = Estilos.criarCampo();
        tfProc = Estilos.criarCampo();
        adicionarCampo(cardAtual, g, "CPF Professor", tfCpf, 1);
        adicionarCampo(cardAtual, g, "Cód. Disciplina", tfDisc, 2);
        adicionarCampo(cardAtual, g, "Cód. Processo", tfProc, 3);
        painelForms.add(cardAtual);

        // Card: novos dados (para atualização)
        JPanel cardNovo = Estilos.criarCard();
        cardNovo.setLayout(new GridBagLayout());
        GridBagConstraints g2 = new GridBagConstraints();
        g2.fill = GridBagConstraints.HORIZONTAL; g2.insets = new Insets(5, 5, 5, 5);

        JLabel lblNovo = new JLabel("Novos dados (para Atualizar)");
        lblNovo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblNovo.setForeground(new Color(245, 124, 0));
        g2.gridx = 0; g2.gridy = 0; g2.gridwidth = 2; cardNovo.add(lblNovo, g2); g2.gridwidth = 1;

        tfNovoCpf   = Estilos.criarCampo();
        tfNovaDisc  = Estilos.criarCampo();
        tfNovoProc  = Estilos.criarCampo();
        adicionarCampo(cardNovo, g2, "Novo CPF", tfNovoCpf, 1);
        adicionarCampo(cardNovo, g2, "Nova Disciplina", tfNovaDisc, 2);
        adicionarCampo(cardNovo, g2, "Novo Processo", tfNovoProc, 3);
        painelForms.add(cardNovo);

        fundo.add(painelForms, BorderLayout.NORTH);

        // Botões
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        botoes.setBackground(Estilos.COR_FUNDO);
        JButton btnInserir   = Estilos.criarBotao("Inserir",   Estilos.COR_SUCESSO);
        JButton btnAtualizar = Estilos.criarBotao("Atualizar", Estilos.COR_PRIMARIA);
        JButton btnRemover   = Estilos.criarBotao("Remover",   Estilos.COR_PERIGO);
        JButton btnLimpar    = Estilos.criarBotao("Limpar",    new Color(90, 100, 120));
        btnInserir.addActionListener(e -> inserir());
        btnAtualizar.addActionListener(e -> atualizar());
        btnRemover.addActionListener(e -> remover());
        btnLimpar.addActionListener(e -> limpar());
        botoes.add(btnInserir); botoes.add(btnAtualizar);
        botoes.add(btnRemover); botoes.add(btnLimpar);

        // Tabela
        String[] colunas = {"CPF Professor", "Cód. Disciplina", "Cód. Processo"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabela = new JTable(modeloTabela);
        TelaDisciplinas.estilizarTabela(tabela);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) return;
            tfCpf.setText((String) modeloTabela.getValueAt(row, 0));
            tfDisc.setText((String) modeloTabela.getValueAt(row, 1));
            tfProc.setText((String) modeloTabela.getValueAt(row, 2));
        });

        JPanel centro = new JPanel(new BorderLayout());
        centro.setOpaque(false);
        centro.add(botoes, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabela), BorderLayout.CENTER);
        fundo.add(centro, BorderLayout.CENTER);
    }

    private void adicionarCampo(JPanel p, GridBagConstraints g, String label, JTextField tf, int row) {
        g.gridx = 0; g.gridy = row; g.weightx = 0; p.add(Estilos.criarLabel(label), g);
        g.gridx = 1; g.weightx = 1; p.add(tf, g);
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        ListaEncadeada<Inscricao> lista = service.listarTodas();
        No<Inscricao> atual = lista.getCabeca();
        while (atual != null) {
            Inscricao i = atual.dado;
            modeloTabela.addRow(new Object[]{i.getCpfProfessor(), i.getCodigoDisciplina(), i.getCodigoProcesso()});
            atual = atual.prox;
        }
    }

    private void inserir() {
        Inscricao i = new Inscricao(tfCpf.getText().trim(), tfDisc.getText().trim(), tfProc.getText().trim());
        String erro = service.inserir(i);
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Inscrição realizada!"); limpar(); carregarTabela();
    }

    private void atualizar() {
        Inscricao antiga = new Inscricao(tfCpf.getText().trim(), tfDisc.getText().trim(), tfProc.getText().trim());
        Inscricao nova   = new Inscricao(tfNovoCpf.getText().trim(), tfNovaDisc.getText().trim(), tfNovoProc.getText().trim());
        String erro = service.atualizar(antiga, nova);
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Atualizado!"); limpar(); carregarTabela();
    }

    private void remover() {
        String cpf = tfCpf.getText().trim(), disc = tfDisc.getText().trim(), proc = tfProc.getText().trim();
        int conf = JOptionPane.showConfirmDialog(this, "Remover inscrição?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;
        String erro = service.remover(cpf, disc, proc);
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Removido!"); limpar(); carregarTabela();
    }

    private void limpar() {
        tfCpf.setText(""); tfDisc.setText(""); tfProc.setText("");
        tfNovoCpf.setText(""); tfNovaDisc.setText(""); tfNovoProc.setText("");
        tabela.clearSelection();
    }
}
