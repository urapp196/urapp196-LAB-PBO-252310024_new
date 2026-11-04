import javax.swing.JOptionPane;
import biodata.Biodata;

public class Latihan05 {

    private static boolean cekBatalKeluar(String input) {
        if (input == null) {
            int opsi = JOptionPane.showConfirmDialog(
                null, 
                "Apakah anda ingin keluar ?", 
                "Konfirmasi Keluar", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE
            );
            if (opsi == JOptionPane.YES_OPTION) {
                System.exit(0); 
            }
            return true; 
        }
        return false;
    }

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            Biodata bio = new Biodata();
            String fullname = "";
            int usia = 0;
            String alamat = "";

            while (true) {
                fullname = JOptionPane.showInputDialog(null, "Masukkan Fullname:", "Input Fullname", JOptionPane.QUESTION_MESSAGE);
           
                if (cekBatalKeluar(fullname)) {
                    continue; 
                }

                if (fullname.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Field fullname tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }
                break;
            }

            while (true) {
                String usiaStr = JOptionPane.showInputDialog(null, "Masukkan Usia:", "Input Usia", JOptionPane.QUESTION_MESSAGE);
   
                if (cekBatalKeluar(usiaStr)) {
                    continue; 
                }

                if (usiaStr.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Field usia tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                try {
                    usia = Integer.parseInt(usiaStr.trim());
                    break;
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Isian usia harus angka", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

            while (true) {
                alamat = JOptionPane.showInputDialog(null, "Masukkan Alamat:", "Input Alamat", JOptionPane.QUESTION_MESSAGE);
                
                if (cekBatalKeluar(alamat)) {
                    continue; 
                }

                if (alamat.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Field alamat tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
                    continue;
                }

                if (alamat.trim().length() < 10) {
                    JOptionPane.showMessageDialog(null, "Masukan alamat minimum 10 karakter", "Warning", JOptionPane.WARNING_MESSAGE);
                    continue;
                }
                break;
            }

            bio.setFullname(fullname.trim());
            bio.setUsia(usia);
            bio.setAlamat(alamat.trim());

            String info = "=== BIODATA BERHASIL DISIMPAN ===" +
                          "\nFullname : " + bio.getFullname() +
                          "\nUsia     : " + bio.getUsia() + " tahun" +
                          "\nAlamat   : " + bio.getAlamat();

            JOptionPane.showMessageDialog(null, info, "Info", JOptionPane.INFORMATION_MESSAGE);

            int konfirmasiKeluar = JOptionPane.showConfirmDialog(
                null, 
                "Apakah anda ingin keluar ?", 
                "Konfirmasi", 
                JOptionPane.YES_NO_OPTION, 
                JOptionPane.QUESTION_MESSAGE
            );

            if (konfirmasiKeluar == JOptionPane.YES_OPTION) {
                running = false;
            }
        }
    }
}