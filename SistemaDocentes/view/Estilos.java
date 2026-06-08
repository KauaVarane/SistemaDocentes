package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class Estilos {
    public static final Color COR_FUNDO       = new Color(18, 22, 36);
    public static final Color COR_PAINEL      = new Color(28, 34, 52);
    public static final Color COR_CAMPO       = new Color(38, 46, 68);
    public static final Color COR_BORDA       = new Color(60, 80, 140);
    public static final Color COR_PRIMARIA    = new Color(66, 133, 244);
    public static final Color COR_SUCESSO     = new Color(52, 168, 83);
    public static final Color COR_PERIGO      = new Color(234, 67, 53);
    public static final Color COR_TEXTO       = new Color(220, 225, 240);
    public static final Color COR_TEXTO_FRACO = new Color(130, 145, 175);
    public static final Font FONTE_TITULO     = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font FONTE_LABEL      = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONTE_CAMPO      = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONTE_BTN        = new Font("Segoe UI", Font.BOLD, 13);

    public static JTextField criarCampo() {
        JTextField tf = new JTextField();
        tf.setBackground(COR_CAMPO);
        tf.setForeground(COR_TEXTO);
        tf.setCaretColor(COR_PRIMARIA);
        tf.setFont(FONTE_CAMPO);
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_BORDA, 1),
            new EmptyBorder(6, 10, 6, 10)
        ));
        return tf;
    }

    public static JLabel criarLabel(String texto) {
        JLabel l = new JLabel(texto);
        l.setForeground(COR_TEXTO_FRACO);
        l.setFont(FONTE_LABEL);
        return l;
    }

    public static JButton criarBotao(String texto, Color cor) {
        JButton btn = new JButton(texto);
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFont(FONTE_BTN);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(9, 20, 9, 20));
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            Color original = cor;
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(original.brighter());
            }
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(original);
            }
        });
        return btn;
    }

    public static JPanel criarPainelFundo() {
        JPanel p = new JPanel();
        p.setBackground(COR_FUNDO);
        return p;
    }

    public static JPanel criarCard() {
        JPanel p = new JPanel();
        p.setBackground(COR_PAINEL);
        p.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(COR_BORDA, 1),
            new EmptyBorder(20, 20, 20, 20)
        ));
        return p;
    }

    public static void aplicarLookAndFeel() {
        try { UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); }
        catch (Exception ignored) {}
        UIManager.put("OptionPane.background", COR_PAINEL);
        UIManager.put("Panel.background", COR_PAINEL);
        UIManager.put("OptionPane.messageForeground", COR_TEXTO);
    }

    public static void mostrarSucesso(Component pai, String msg) {
        JOptionPane.showMessageDialog(pai, msg, "Sucesso", JOptionPane.INFORMATION_MESSAGE);
    }

    public static void mostrarErro(Component pai, String msg) {
        JOptionPane.showMessageDialog(pai, msg, "Erro", JOptionPane.ERROR_MESSAGE);
    }
}
