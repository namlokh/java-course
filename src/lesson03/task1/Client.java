package lesson03.task1;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    private static final File IMAGES_DIR = new File("images");
    private static DefaultListModel<String> listModel;
    private static JList<String> fileList;

    public static void main(String[] args) {
        IMAGES_DIR.mkdirs(); // создаём папку images, если её нет

        JFrame frame = new JFrame("Сервер — приём картинок");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setLayout(new BorderLayout());

        listModel = new DefaultListModel<>();
        fileList = new JList<>(listModel);
        refreshList();

        fileList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selected = fileList.getSelectedValue();
                if (selected != null) showImage(new File(IMAGES_DIR, selected));
            }
        });

        frame.add(new JScrollPane(fileList), BorderLayout.CENTER);
        frame.setVisible(true);

        // поток для приёма подключений
        new Thread(() -> {
            try (ServerSocket server = new ServerSocket(8888)) {
                System.out.println("Сервер запущен на 8888");
                while (true) {
                    Socket client = server.accept();
                    new Thread(() -> handleClient(client)).start();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }

    private static void handleClient(Socket client) {
        try (DataInputStream in = new DataInputStream(client.getInputStream())) {
            String name = in.readUTF();
            long size = in.readLong();

            String ext = name.contains(".") ? name.substring(name.lastIndexOf(".")) : ".jpg";
            String newName = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ext;
            File outFile = new File(IMAGES_DIR, newName);

            try (FileOutputStream fos = new FileOutputStream(outFile)) {
                byte[] buffer = new byte[8192];
                long remaining = size;
                while (remaining > 0) {
                    int read = in.read(buffer, 0, (int) Math.min(buffer.length, remaining));
                    if (read == -1) break;
                    fos.write(buffer, 0, read);
                    remaining -= read;
                }
            }
            System.out.println("Принят файл: " + newName);
            SwingUtilities.invokeLater(Main::refreshList);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void refreshList() {
        listModel.clear();
        File[] files = IMAGES_DIR.listFiles();
        if (files != null) {
            for (File f : files) {
                if (f.isFile()) listModel.addElement(f.getName());
            }
        }
    }

    private static void showImage(File file) {
        JFrame imgFrame = new JFrame(file.getName());
        imgFrame.setSize(600, 500);
        ImageIcon icon = new ImageIcon(file.getAbsolutePath());
        imgFrame.add(new JLabel(icon));
        imgFrame.setVisible(true);
    }
}