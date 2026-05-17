package pemlanModul4Bab10;

import java.io.File;

public class UkuranFile {
    public static void main(String[] args) {
        File file = new File("Virtual memory.pptx");
        if (file.exists()) {
            double bytes = file.length();
            double kilobytes = bytes / 1024;
            double megabytes = kilobytes / 1024;

            if (bytes < (1024 * 1024)) { 
                System.out.printf("Ukuran file: %.2f KB\n", kilobytes);
            } else { 
                System.out.printf("Ukuran file: %.2f MB\n", megabytes);
            }
        } else {
            System.out.println("File tidak ditemukan.");
        }
    }
}
