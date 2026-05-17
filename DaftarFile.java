package pemlanModul4Bab10;

import java.io.File;

public class DaftarFile {
    public static void main(String[] args) {
        File direktori = new File("C:/Users/AHMAD ROJA HAKAM/OneDrive/Dokumen/Tugas Pemlan Inheritence/FolderTest"); 
        
        if (direktori.isDirectory()) {
            String[] daftar = direktori.list();
            System.out.println("Daftar file di direktori " + direktori.getName() + ":");
            for (String nama : daftar) {
                System.out.println("- " + nama);
            }
        } else {
            System.out.println("Bukan sebuah direktori.");
        }
    }
}
