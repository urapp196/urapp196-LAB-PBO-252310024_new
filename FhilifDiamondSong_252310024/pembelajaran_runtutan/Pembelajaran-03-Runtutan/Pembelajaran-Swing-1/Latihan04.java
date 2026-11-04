import javax.swing.JOptionPane;
import biodata.Biodata;

public class Latihan04 {
    public static void main(String[] args) {
        Biodata bio = new Biodata();

        String fullname = JOptionPane.showInputDialog(null, "Masukkan Fullname:", "Input Fullname", JOptionPane.QUESTION_MESSAGE);
        if (fullname == null || fullname.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Field fullname tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String usiaStr = JOptionPane.showInputDialog(null, "Masukkan Usia:", "Input Usia", JOptionPane.QUESTION_MESSAGE);
        if (usiaStr == null || usiaStr.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Field usia tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int usia;
        try {
            usia = Integer.parseInt(usiaStr.trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Isian usia harus angka", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String alamat = JOptionPane.showInputDialog(null, "Masukkan Alamat:", "Input Alamat", JOptionPane.QUESTION_MESSAGE);
        if (alamat == null || alamat.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Field alamat tidak boleh kosong", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (alamat.trim().length() < 10) {
            JOptionPane.showMessageDialog(null, "Masukan alamat minimum 10 karakter", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        bio.setFullname(fullname);
        bio.setUsia(usia);
        bio.setAlamat(alamat);

        String data = "=== BIODATA BERHASIL DISIMPAN ===" +
                      "\nFullname : " + bio.getFullname() +
                      "\nUsia     : " + bio.getUsia() + " tahun" +
                      "\nAlamat   : " + bio.getAlamat();

        JOptionPane.showMessageDialog(null, data, "Info", JOptionPane.INFORMATION_MESSAGE);
    }
}