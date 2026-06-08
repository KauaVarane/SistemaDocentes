package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class TelaLogin extends JFrame {

    // Credencial fixa (funcionário)
    private static final String USUARIO = "funcionario";
    private static final String SENHA   = "1234";

    private JTextField tfUsuario;
    private JPasswordField pfSenha;

    public TelaLogin() {
        Estilos.aplicarLookAndFeel();
        setTitle("Sistema de Docentes — Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(420, 380);
        setLocationRelativeTo(null);
        setResizable(false);
        construirUI();
    }

    private void construirUI() {
        JPanel fundo = Estilos.criarPainelFundo();
        fundo.setLayout(new GridBagLayout());
        setContentPane(fundo);

        JPanel card = Estilos.criarCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(340, 300));

        JLabel titulo = new JLabel("SISTEMA DE DOCENTES");
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        titulo.setForeground(Estilos.COR_PRIMARIA);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel sub = new JLabel("Acesso restrito a funcionários");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        sub.setForeground(Estilos.COR_TEXTO_FRACO);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(titulo);
        card.add(Box.createVerticalStrut(4));
        card.add(sub);
        card.add(Box.createVerticalStrut(24));

        card.add(Estilos.criarLabel("Usuário"));
        card.add(Box.createVerticalStrut(4));
        tfUsuario = Estilos.criarCampo();
        tfUsuario.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        card.add(tfUsuario);

        card.add(Box.createVerticalStrut(14));
        card.add(Estilos.criarLabel("Senha"));
        card.add(Box.createVerticalStrut(4));
        pfSenha = new JPasswordField();
        pfSenha.setBackground(Estilos.COR_CAMPO);
        pfSenha.setForeground(Estilos.COR_TEXTO);
        pfSenha.setCaretColor(Estilos.COR_PRIMARIA);
        pfSenha.setFont(Estilos.FONTE_CAMPO);
        pfSenha.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Estilos.COR_BORDA),
            new EmptyBorder(6, 10, 6, 10)
        ));
        pfSenha.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        card.add(pfSenha);

        card.add(Box.createVerticalStrut(22));

        JButton btnEntrar = Estilos.criarBotao("Entrar", Estilos.COR_PRIMARIA);
        btnEntrar.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnEntrar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btnEntrar.addActionListener(e -> logar());
        card.add(btnEntrar);

        pfSenha.addActionListener(e -> logar());

        fundo.add(card);
    }

    private void logar() {
        String user = tfUsuario.getText().trim();
        String pass = new String(pfSenha.getPassword()).trim();
        if (USUARIO.equals(user) && SENHA.equals(pass)) {
            dispose();
            new TelaMenu().setVisible(true);
        } else {
            Estilos.mostrarErro(this, "Usuário ou senha incorretos.");
            pfSenha.setText("");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TelaLogin().setVisible(true));
    }
}
