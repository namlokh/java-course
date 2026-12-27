package lesson06.task1;

import java.io.*;
import java.net.Socket;
import java.nio.file.Files;

// беру TCP, потому что в презентации сказано:
// tcp — для сайтов, почты и передачи файлов.
// udp не подходит: пакет может пропасть.
public class SendFile {
    public static void send(File f) throws IOException {
        try (Socket s = new Socket("127.0.0.1", 8888);
             DataOutputStream out = new DataOutputStream(s.getOutputStream())) {

            out.writeUTF(f.getName());   // сначала имя файла
            out.writeLong(f.length());   // потом размер
            Files.copy(f.toPath(), out); // и сами байты
            out.flush();
        }
    }
}