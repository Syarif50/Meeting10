import java.io.*;
import java.util.Scanner;

public class Main {

    public static void writeData() {
        try {
            FileWriter writer = new FileWriter("data.txt");
            writer.write("Ini adalah isi file data.txt\n");
            writer.write("Tugas Exception Handling dan File I/O\n");
            writer.close();
            System.out.println("Penulisan file selesai.");
        } catch (IOException e) {
            System.out.println("Error saat menulis file: " + e.getMessage());
        }
    }

    public static void readData() {
        try {
            File file = new File("data.txt");
            Scanner reader = new Scanner(file);

            System.out.println("\nIsi file:");
            while (reader.hasNextLine()) {
                System.out.println(reader.nextLine());
            }

            reader.close();
        } catch (FileNotFoundException e) {
            System.out.println("File tidak ditemukan: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        writeData();
        readData();
    }
}
