import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("data.txt");
            writer.write("Ini adalah isi file data.txt\n");
            writer.write("Tugas Exception Handling dan File I/O\n");
            writer.close();
            System.out.println("File berhasil dibuat dan ditulis!");
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan saat menulis file.");
            System.out.println(e.getMessage());
        }
    }
}
