package lesson06.task1;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class Main extends JFrame {
    private final JLabel show = new JLabel("пока ничего нет", SwingConstants.CENTER);
    private File picked;

    public Main() {
        setTitle("отправка картинки");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JButton btnPick = new JButton("выбрать файл");
        JButton btnSend = new JButton("отправить");

        JPanel top = new JPanel();
        top.add(btnPick);
        top.add(btnSend);

        add(top, BorderLayout.NORTH);
        add(show, BorderLayout.CENTER);

        btnPick.addActionListener(e -> pickFile());
        btnSend.addActionListener(e -> sendFile());
    }

    private void pickFile() {
        JFileChooser fc = new JFileChooser();
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            picked = fc.getSelectedFile();

            ImageIcon icon = new ImageIcon(picked.getAbsolutePath());
            Image img = icon.getImage().getScaledInstance(400, 300, Image.SCALE_SMOOTH);
            show.setIcon(new ImageIcon(img));
            show.setText("");
        }
    }

    private void sendFile() {
        if (picked == null) {
            JOptionPane.showMessageDialog(this, "сначала выбери файл");
            return;
        }

        // отправляю в отдельном потоке, чтобы окно не зависло
        new Thread(() -> {
            try {
                SendFile.send(picked);
                SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(this, "картинка ушла на сервер"));
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() ->
                        JOptionPane.showMessageDialog(this, "не вышло: " + ex.getMessage()));
            }
        }).start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}