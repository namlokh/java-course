package lesson06.task2;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.net.ServerSocket;
import java.net.Socket;

public class Main extends JFrame {
    private final File folder = new File("images");
    private final DefaultListModel<String> model = new DefaultListModel<>();
    private final JList<String> list = new JList<>(model);

    public Main() {
        folder.mkdirs();

        setTitle("сервер для картинок");
        setSize(400, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        refresh();
        list.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && list.getSelectedValue() != null) {
                showPic(new File(folder, list.getSelectedValue()));
            }
        });

        add(new JScrollPane(list), BorderLayout.CENTER);

        // сервер слушает в отдельном потоке
        new Thread(() -> {
            try (ServerSocket server = new ServerSocket(8888)) {
                System.out.println("сервер запустился");
                while (true) {
                    Socket client = server.accept();
                    // на каждого клиента — свой поток
                    new Thread(() -> {
                        try {
                            File saved = AcceptFile.save(client, folder);
                            System.out.println("сохранено " + saved.getName());
                            SwingUtilities.invokeLater(this::refresh);
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }).start();
                }
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    private void refresh() {
        model.clear();
        File[] files = folder.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isFile()) model.addElement(f.getName());
            }
        }
    }

    private void showPic(File f) {
        JFrame w = new JFrame(f.getName());
        w.setSize(500, 500);
        w.add(new JLabel(new ImageIcon(f.getAbsolutePath())));
        w.setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}