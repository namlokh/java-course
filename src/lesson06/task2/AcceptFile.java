package lesson06.task2;

import java.io.*;
import java.net.Socket;

// тоже tcp, потому что это передача файла
public class AcceptFile {
    public static File save(Socket client, File dir) throws IOException {
        try (DataInputStream in = new DataInputStream(client.getInputStream())) {
            String name = in.readUTF();
            long size = in.readLong();

            String ext = name.substring(name.lastIndexOf("."));
            String newName = System.currentTimeMillis() + ext; // новое имя по времени
            File result = new File(dir, newName);

            try (FileOutputStream out = new FileOutputStream(result)) {
                byte[] buf = new byte[4096];
                long left = size;
                while (left > 0) {
                    int n = in.read(buf, 0, (int) Math.min(buf.length, left));
                    if (n == -1) break;
                    out.write(buf, 0, n);
                    left -= n;
                }
            }
            return result;
        }
    }
}