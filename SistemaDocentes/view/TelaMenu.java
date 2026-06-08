package view;

import javax.swing.*;
import java.awt.*;

public class TelaMenu extends JFrame {

    public TelaMenu() {
        setTitle("Sistema de Docentes — Menu Principal");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(520, 440);
        setLocationRelativeTo(null);
        setResizable(false);
        construirUI();
    }

    private void construirUI() {
        JPanel fundo = Estilos.criarPainelFundo();
        fundo.setLayout(new BorderLayout());
        setContentPane(fundo);

        // Cabeçalho
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Estilos.COR_PAINEL);
        header.setBorder(BorderFactory.createEmptyBorder(20, 28, 20, 28));
        JLabel titulo = new JLabel("SISTEMA DE DOCENTES");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Estilos.COR_PRIMARIA);
        JLabel sub = new JLabel("Chamada Pública para Docentes Temporários");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(Estilos.COR_TEXTO_FRACO);
        JPanel titulos = new JPanel();
        titulos.setOpaque(false);
        titulos.setLayout(new BoxLayout(titulos, BoxLayout.Y_AXIS));
        titulos.add(titulo);
        titulos.add(sub);
        header.add(titulos, BorderLayout.WEST);
        fundo.add(header, BorderLayout.NORTH);

        // Grid de botões
        JPanel grid = new JPanel(new GridLayout(3, 2, 14, 14));
        grid.setBackground(Estilos.COR_FUNDO);
        grid.setBorder(BorderFactory.createEmptyBorder(24, 28, 14, 28));

        grid.add(criarCard("Cursos", "Gerenciar cursos e áreas", new Color(103, 58, 183),
        	    e -> new TelaCursos().setVisible(true)));
        	grid.add(criarCard("Disciplinas", "Gerenciar disciplinas disponíveis", Estilos.COR_PRIMARIA,
        	    e -> new TelaDisciplinas().setVisible(true)));
        	grid.add(criarCard("Professores", "Gerenciar cadastro de professores", new Color(0, 150, 136),
        	    e -> new TelaProfessores().setVisible(true)));
        	grid.add(criarCard("Inscrições", "Gerenciar inscrições em processos", new Color(245, 124, 0),
        	    e -> new TelaInscricoes().setVisible(true)));
        	grid.add(criarCard("Inscritos por Disciplina", "Ranking por pontuação (MergeSort)", new Color(194, 24, 91),
        	    e -> new TelaInscritos().setVisible(true)));
        	grid.add(criarCard("Processos Abertos", "Disciplinas via tabela hash", new Color(56, 142, 60),
        	    e -> new TelaProcessosAbertos().setVisible(true)));

        fundo.add(grid, BorderLayout.CENTER);

        // Rodapé
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        footer.setBackground(Estilos.COR_FUNDO);
        footer.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 14));
        JButton btnSair = Estilos.criarBotao("Sair do sistema", Estilos.COR_PERIGO);
        btnSair.addActionListener(e -> System.exit(0));
        footer.add(btnSair);
        fundo.add(footer, BorderLayout.SOUTH);
    }

	    private JPanel criarCard(String titulo, String desc, Color cor,
	            java.awt.event.ActionListener acao) {
	JPanel card = new JPanel();
	card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
	card.setBackground(Estilos.COR_PAINEL);
	card.setBorder(BorderFactory.createCompoundBorder(
	BorderFactory.createLineBorder(cor.darker(), 1),
	BorderFactory.createEmptyBorder(12, 14, 12, 14)
	));
	card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	
	JLabel lTitulo = new JLabel(titulo);
	lTitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
	lTitulo.setForeground(cor);
	lTitulo.setAlignmentX(Component.LEFT_ALIGNMENT);
	
	JLabel lDesc = new JLabel("<html><p style='width:160px'>" + desc + "</p></html>");
	lDesc.setFont(new Font("Segoe UI", Font.PLAIN, 11));
	lDesc.setForeground(Estilos.COR_TEXTO_FRACO);
	lDesc.setAlignmentX(Component.LEFT_ALIGNMENT);
	
	JButton btn = Estilos.criarBotao("Abrir", cor);
	btn.setAlignmentX(Component.LEFT_ALIGNMENT);
	btn.addActionListener(acao);
	
	card.add(lTitulo);
	card.add(Box.createVerticalStrut(4));
	card.add(lDesc);
	card.add(Box.createVerticalStrut(10));
	card.add(btn);
	
	card.addMouseListener(new java.awt.event.MouseAdapter() {
	    public void mouseClicked(java.awt.event.MouseEvent e) {
	        acao.actionPerformed(null);
	    }
	});
	
	return card;
	}
}
