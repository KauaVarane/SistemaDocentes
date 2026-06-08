package view;

import model.Curso;
import service.CursoService;
import util.FilaEncadeada;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaCursos extends JFrame {

    private final CursoService service = new CursoService();
    private JTextField tfCodigo, tfNome, tfArea;
    private DefaultTableModel modeloTabela;
    private JTable tabela;

    public TelaCursos() {
        setTitle("Cursos");
        setSize(700, 480);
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

        tfCodigo = Estilos.criarCampo();
        tfNome   = Estilos.criarCampo();
        tfArea   = Estilos.criarCampo();

        String[] labels = {"Código", "Nome", "Área do Conhecimento"};
        JTextField[] campos = {tfCodigo, tfNome, tfArea};
        for (int i = 0; i < labels.length; i++) {
            g.gridx = 0; g.gridy = i; g.weightx = 0;
            form.add(Estilos.criarLabel(labels[i]), g);
            g.gridx = 1; g.weightx = 1;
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

        g.gridx = 0; g.gridy = 3; g.gridwidth = 2;
        form.add(botoes, g);
        fundo.add(form, BorderLayout.NORTH);

        String[] colunas = {"Código", "Nome", "Área"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabela = new JTable(modeloTabela);
        TelaDisciplinas.estilizarTabela(tabela);
        tabela.getSelectionModel().addListSelectionListener(e -> {
            int row = tabela.getSelectedRow();
            if (row < 0) return;
            tfCodigo.setText((String) modeloTabela.getValueAt(row, 0));
            tfNome.setText((String) modeloTabela.getValueAt(row, 1));
            tfArea.setText((String) modeloTabela.getValueAt(row, 2));
        });

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.getViewport().setBackground(Estilos.COR_PAINEL);
        fundo.add(scroll, BorderLayout.CENTER);
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        FilaEncadeada<Curso> fila = service.listarComoFila();
        while (!fila.estaVazia()) {
            Curso c = fila.desenfileirar();
            modeloTabela.addRow(c.toArray());
        }
    }

    private void inserir() {
        String erro = service.inserir(new Curso(tfCodigo.getText().trim(), tfNome.getText().trim(), tfArea.getText().trim()));
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Curso inserido!"); limpar(); carregarTabela();
    }

    private void atualizar() {
        String erro = service.atualizar(new Curso(tfCodigo.getText().trim(), tfNome.getText().trim(), tfArea.getText().trim()));
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Atualizado!"); limpar(); carregarTabela();
    }

    private void remover() {
        String cod = tfCodigo.getText().trim();
        if (cod.isBlank()) { Estilos.mostrarErro(this, "Informe o código."); return; }
        int conf = JOptionPane.showConfirmDialog(this, "Remover curso " + cod + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;
        String erro = service.remover(cod);
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Removido!"); limpar(); carregarTabela();
    }

    private void consultar() {
        Curso c = service.buscar(tfCodigo.getText().trim());
        if (c == null) { Estilos.mostrarErro(this, "Não encontrado."); return; }
        tfNome.setText(c.getNome()); tfArea.setText(c.getArea());
    }

    private void limpar() {
        tfCodigo.setText(""); tfNome.setText(""); tfArea.setText("");
        tabela.clearSelection();
    }
}
