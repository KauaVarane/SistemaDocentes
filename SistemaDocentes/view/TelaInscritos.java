package view;

import model.Professor;
import service.InscricaoService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TelaInscritos extends JFrame {

    private final InscricaoService service = new InscricaoService();
    private JTextField tfCodigoDisc;
    private DefaultTableModel modeloTabela;

    public TelaInscritos() {
        setTitle("Inscritos por Disciplina — Ordenado por Pontuação");
        setSize(780, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        construirUI();
    }

    private void construirUI() {
        JPanel fundo = Estilos.criarPainelFundo();
        fundo.setLayout(new BorderLayout(10, 10));
        fundo.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setContentPane(fundo);

        // Topo
        JPanel topo = Estilos.criarCard();
        topo.setLayout(new FlowLayout(FlowLayout.LEFT, 12, 8));

        JLabel lbl = new JLabel("Inscritos por Disciplina");
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lbl.setForeground(Estilos.COR_PRIMARIA);
        topo.add(lbl);

        topo.add(Estilos.criarLabel("Código da Disciplina:"));
        tfCodigoDisc = Estilos.criarCampo();
        tfCodigoDisc.setPreferredSize(new Dimension(160, 34));
        topo.add(tfCodigoDisc);

        JButton btnBuscar = Estilos.criarBotao("Buscar", Estilos.COR_PRIMARIA);
        btnBuscar.addActionListener(e -> buscar());
        topo.add(btnBuscar);

        JLabel lblInfo = new JLabel("  Ordenação: MergeSort por pontuação (decrescente)");
        lblInfo.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        lblInfo.setForeground(Estilos.COR_TEXTO_FRACO);
        topo.add(lblInfo);

        fundo.add(topo, BorderLayout.NORTH);

        // Tabela
        String[] colunas = {"Posição", "CPF", "Nome", "Área", "Pontuação"};
        modeloTabela = new DefaultTableModel(colunas, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable tabela = new JTable(modeloTabela);
        TelaDisciplinas.estilizarTabela(tabela);

        // Destaque para linha 1 (ouro), 2 (prata), 3 (bronze)
        tabela.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(
                JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                setBackground(Estilos.COR_PAINEL);
                setForeground(Estilos.COR_TEXTO);
                if (!sel) {
                    if (row == 0) setBackground(new Color(50, 44, 0));
                    else if (row == 1) setBackground(new Color(40, 44, 50));
                    else if (row == 2) setBackground(new Color(40, 30, 15));
                }
                return this;
            }
        });

        fundo.add(new JScrollPane(tabela), BorderLayout.CENTER);
    }

    private void buscar() {
        String cod = tfCodigoDisc.getText().trim();
        if (cod.isBlank()) { Estilos.mostrarErro(this, "Informe o código da disciplina."); return; }
        Professor[] profs = service.inscritorOrdenadosPorPontuacao(cod);
        modeloTabela.setRowCount(0);
        if (profs.length == 0) {
            Estilos.mostrarErro(this, "Nenhum inscrito para esta disciplina.");
            return;
        }
        for (int i = 0; i < profs.length; i++) {
            Professor p = profs[i];
            modeloTabela.addRow(new Object[]{(i + 1) + "º", p.getCpf(), p.getNome(), p.getArea(), p.getPontuacao()});
        }
    }
}
