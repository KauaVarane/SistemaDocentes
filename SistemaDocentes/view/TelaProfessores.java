package view;

import model.Professor;
import service.ProfessorService;
import util.FilaEncadeada;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaProfessores extends JFrame {

    private final ProfessorService service = new ProfessorService();
    private JTextField tfCpf, tfNome, tfArea, tfPontuacao;
    private DefaultTableModel modeloTabela;
    private JTable tabela;

    public TelaProfessores() {
        setTitle("Professores");
        setSize(780, 500);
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

        JPanel form = Estilos.criarCard();
        form.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 5, 5, 5);

        tfCpf       = Estilos.criarCampo();
        tfNome      = Estilos.criarCampo();
        tfArea      = Estilos.criarCampo();
        tfPontuacao = Estilos.criarCampo();

        String[] labels = {"CPF", "Nome", "Área de Inscrição", "Pontuação"};
        JTextField[] campos = {tfCpf, tfNome, tfArea, tfPontuacao};
        for (int i = 0; i < labels.length; i++) {
            g.gridx = (i % 2) * 2; g.gridy = i / 2; g.weightx = 0;
            form.add(Estilos.criarLabel(labels[i]), g);
            g.gridx++; g.weightx = 1;
            form.add(campos[i], g);
        }

        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        botoes.setOpaque(false);
        JButton btnInserir   = Estilos.criarBotao("Inserir",   Estilos.COR_SUCESSO);
        JButton btnAtualizar = Estilos.criarBotao("Atualizar", Estilos.COR_PRIMARIA);
        JButton btnRemover   = Estilos.criarBotao("Remover",   Estilos.COR_PERIGO);
        JButton btnConsultar = Estilos.criarBotao("Consultar", new Color(103, 58, 183));
        JButton btnLimpar    = Estilos.criarBotao("Limpar",    new Color(90, 100, 120));

        btnInserir.addActionListener(e -> inserir());
        btnAtualizar.addActionListener(e -> atualizar());
        btnRemover.addActionListener(e -> remover());
        btnConsultar.addActionListener(e -> consultar());
        btnLimpar.addActionListener(e -> limpar());

        botoes.add(btnInserir); botoes.add(btnAtualizar);
        botoes.add(btnRemover); botoes.add(btnConsultar); botoes.add(btnLimpar);

        g.gridx = 0; g.gridy = 2; g.gridwidth = 4;
        form.add(botoes, g);
        fundo.add(form, BorderLayout.NORTH);

        String[] colunas = {"CPF", "Nome", "Área", "Pontuação"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabela = new JTable(modeloTabela);
        TelaDisciplinas.estilizarTabela(tabela);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) return;
            tfCpf.setText((String) modeloTabela.getValueAt(row, 0));
            tfNome.setText((String) modeloTabela.getValueAt(row, 1));
            tfArea.setText((String) modeloTabela.getValueAt(row, 2));
            tfPontuacao.setText(String.valueOf(modeloTabela.getValueAt(row, 3)));
        });

        fundo.add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    private Professor getProfessorDoForm() {
        double pont = 0;
        try { pont = Double.parseDouble(tfPontuacao.getText().trim()); } catch (Exception ignored) {}
        return new Professor(tfCpf.getText().trim(), tfNome.getText().trim(), tfArea.getText().trim(), pont);
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        FilaEncadeada<Professor> fila = service.listarComoFila();
        while (!fila.estaVazia()) {
            Professor p = fila.desenfileirar();
            modeloTabela.addRow(new Object[]{p.getCpf(), p.getNome(), p.getArea(), p.getPontuacao()});
        }
    }

    private void inserir() {
        String erro = service.inserir(getProfessorDoForm());
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Professor inserido!"); limpar(); carregarTabela();
    }

    private void atualizar() {
        String erro = service.atualizar(getProfessorDoForm());
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Atualizado!"); limpar(); carregarTabela();
    }

    private void remover() {
        String cpf = tfCpf.getText().trim();
        if (cpf.isBlank()) { Estilos.mostrarErro(this, "Informe o CPF."); return; }
        int conf = JOptionPane.showConfirmDialog(this, "Remover professor " + cpf + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;
        String erro = service.remover(cpf);
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Removido!"); limpar(); carregarTabela();
    }

    private void consultar() {
        Professor p = service.buscar(tfCpf.getText().trim());
        if (p == null) { Estilos.mostrarErro(this, "Não encontrado."); return; }
        tfNome.setText(p.getNome());
        tfArea.setText(p.getArea());
        tfPontuacao.setText(String.valueOf(p.getPontuacao()));
    }

    private void limpar() {
        tfCpf.setText(""); tfNome.setText(""); tfArea.setText(""); tfPontuacao.setText("");
        tabela.clearSelection();
    }
}
