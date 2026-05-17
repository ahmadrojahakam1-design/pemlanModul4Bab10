package pemlanModul4Bab10;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class TulisFile1 {

    public static void main(String[] args) {
        var Keyboard = new Scanner (System.in);

        System.out.print("Masukkan Teks Yang Akan DiSimpan: ");
        var text = Keyboard.nextLine();

        try (var writer = new FileWriter("test.txt", true)) {
            writer.write(text);
        } catch (IOException e) {
            System.err.println("Gagal menulis ke file");
        }
    }

}
