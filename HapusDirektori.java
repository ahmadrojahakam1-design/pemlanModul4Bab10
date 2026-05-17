package pemlanModul4Bab10;

import java.io.File;

public class HapusDirektori {
    public static void main(String[] args) {
        File folder = new File("C:/Users/AHMAD ROJA HAKAM/OneDrive/Dokumen/Tugas Pemlan Inheritence/FolderTest");

        if (folder.exists() && folder.isDirectory()) {
            File[] isiFolder = folder.listFiles();
            if (isiFolder != null) {
                for (File f : isiFolder) {
                    f.delete(); 
                }
            }
            if (folder.delete()) {
                System.out.println("Direktori berhasil dihapus.");
            }
        }
    }
}
