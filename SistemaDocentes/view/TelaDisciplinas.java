package view;

import model.Disciplina;
import service.DisciplinaService;
import util.FilaEncadeada;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaDisciplinas extends JFrame {

    private final DisciplinaService service = new DisciplinaService();

    private JTextField tfCodigo, tfNome, tfDia, tfHora, tfHoras, tfCurso;
    private DefaultTableModel modeloTabela;
    private JTable tabela;

    public TelaDisciplinas() {
        setTitle("Disciplinas");
        setSize(820, 560);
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

        // Formulário
        JPanel form = Estilos.criarCard();
        form.setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 5, 5, 5);

        String[] labels = {"Código", "Nome", "Dia da Semana", "Hora Início", "Horas/Dia", "Cód. Curso"};
        tfCodigo = Estilos.criarCampo();
        tfNome   = Estilos.criarCampo();
        tfDia    = Estilos.criarCampo();
        tfHora   = Estilos.criarCampo();
        tfHoras  = Estilos.criarCampo();
        tfCurso  = Estilos.criarCampo();
        JTextField[] campos = {tfCodigo, tfNome, tfDia, tfHora, tfHoras, tfCurso};

        for (int i = 0; i < labels.length; i++) {
            g.gridx = (i % 2) * 2;
            g.gridy = i / 2;
            g.weightx = 0;
            form.add(Estilos.criarLabel(labels[i]), g);
            g.gridx++;
            g.weightx = 1;
            form.add(campos[i], g);
        }

        // Botões
        JPanel botoes = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        botoes.setOpaque(false);
        JButton btnInserir    = Estilos.criarBotao("Inserir",    Estilos.COR_SUCESSO);
        JButton btnAtualizar  = Estilos.criarBotao("Atualizar",  Estilos.COR_PRIMARIA);
        JButton btnRemover    = Estilos.criarBotao("Remover",    Estilos.COR_PERIGO);
        JButton btnConsultar  = Estilos.criarBotao("Consultar",  new Color(103, 58, 183));
        JButton btnLimpar     = Estilos.criarBotao("Limpar",     new Color(90, 100, 120));

        btnInserir.addActionListener(e -> inserir());
        btnAtualizar.addActionListener(e -> atualizar());
        btnRemover.addActionListener(e -> remover());
        btnConsultar.addActionListener(e -> consultar());
        btnLimpar.addActionListener(e -> limpar());

        botoes.add(btnInserir); botoes.add(btnAtualizar);
        botoes.add(btnRemover); botoes.add(btnConsultar); botoes.add(btnLimpar);

        g.gridx = 0; g.gridy = 3; g.gridwidth = 4; g.weightx = 0;
        form.add(botoes, g);

        fundo.add(form, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {"Código", "Nome", "Dia", "Hora", "Hrs/Dia", "Cód. Curso"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tabela = new JTable(modeloTabela);
        estilizarTabela(tabela);
        tabela.getSelectionModel().addListSelectionListener(e -> preencherFormulario());

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.setBackground(Estilos.COR_FUNDO);
        scroll.getViewport().setBackground(Estilos.COR_PAINEL);
        fundo.add(scroll, BorderLayout.CENTER);
    }

    private void carregarTabela() {
        modeloTabela.setRowCount(0);
        FilaEncadeada<Disciplina> fila = service.listarComoFila();
        while (!fila.estaVazia()) {
            Disciplina d = fila.desenfileirar();
            modeloTabela.addRow(d.toArray());
        }
    }

    private void inserir() {
        String erro = service.inserir(getDisciplinaDoForm());
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Disciplina inserida!");
        limpar(); carregarTabela();
    }

    private void atualizar() {
        if (tfCodigo.getText().isBlank()) { Estilos.mostrarErro(this, "Selecione ou informe um código."); return; }
        String erro = service.atualizar(getDisciplinaDoForm());
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Atualizado!");
        limpar(); carregarTabela();
    }

    private void remover() {
        String cod = tfCodigo.getText().trim();
        if (cod.isBlank()) { Estilos.mostrarErro(this, "Informe o código."); return; }
        int conf = JOptionPane.showConfirmDialog(this,
            "Remover disciplina e inscrições vinculadas?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (conf != JOptionPane.YES_OPTION) return;
        String erro = service.remover(cod);
        if (erro != null) { Estilos.mostrarErro(this, erro); return; }
        Estilos.mostrarSucesso(this, "Removido (e inscrições em cascata)!");
        limpar(); carregarTabela();
    }

    private void consultar() {
        String cod = tfCodigo.getText().trim();
        if (cod.isBlank()) { Estilos.mostrarErro(this, "Informe o código."); return; }
        Disciplina d = service.buscar(cod);
        if (d == null) { Estilos.mostrarErro(this, "Disciplina não encontrada."); return; }
        preencherCampos(d);
    }

    private void preencherFormulario() {
        int row = tabela.getSelectedRow();
        if (row < 0) return;
        tfCodigo.setText((String) modeloTabela.getValueAt(row, 0));
        tfNome.setText((String) modeloTabela.getValueAt(row, 1));
        tfDia.setText((String) modeloTabela.getValueAt(row, 2));
        tfHora.setText((String) modeloTabela.getValueAt(row, 3));
        tfHoras.setText((String) modeloTabela.getValueAt(row, 4));
        tfCurso.setText((String) modeloTabela.getValueAt(row, 5));
    }

    private void preencherCampos(Disciplina d) {
        tfCodigo.setText(d.getCodigo());
        tfNome.setText(d.getNome());
        tfDia.setText(d.getDiaSemana());
        tfHora.setText(d.getHoraInicio());
        tfHoras.setText(d.getHorasDiarias());
        tfCurso.setText(d.getCodigoCurso());
    }

    private Disciplina getDisciplinaDoForm() {
        return new Disciplina(
            tfCodigo.getText().trim(), tfNome.getText().trim(),
            tfDia.getText().trim(), tfHora.getText().trim(),
            tfHoras.getText().trim(), tfCurso.getText().trim()
        );
    }

    private void limpar() {
        tfCodigo.setText(""); tfNome.setText(""); tfDia.setText("");
        tfHora.setText(""); tfHoras.setText(""); tfCurso.setText("");
        tabela.clearSelection();
    }

    static void estilizarTabela(JTable t) {
        t.setBackground(Estilos.COR_PAINEL);
        t.setForeground(Estilos.COR_TEXTO);
        t.setGridColor(Estilos.COR_BORDA);
        t.setFont(Estilos.FONTE_CAMPO);
        t.setRowHeight(28);
        t.setSelectionBackground(Estilos.COR_PRIMARIA.darker());
        t.setSelectionForeground(Color.WHITE);
        t.getTableHeader().setBackground(Estilos.COR_CAMPO);
        t.getTableHeader().setForeground(Estilos.COR_TEXTO);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
    }
}
