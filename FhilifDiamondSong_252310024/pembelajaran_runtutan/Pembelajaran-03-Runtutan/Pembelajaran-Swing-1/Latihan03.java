import javax.swing.JOptionPane;
import biodata.Biodata;

public class Latihan03 {
    public static void main(String[] args) {
        Biodata bio = new Biodata();

        String fullname = JOptionPane.showInputDialog(null, "Masukkan Fullname:", "Input Data", JOptionPane.QUESTION_MESSAGE);
        String usiaStr = JOptionPane.showInputDialog(null, "Masukkan Usia:", "Input Data", JOptionPane.QUESTION_MESSAGE);
        String alamat = JOptionPane.showInputDialog(null, "Masukkan Alamat:", "Input Data", JOptionPane.QUESTION_MESSAGE);

        bio.setFullname(fullname);
        bio.setUsia(Integer.parseInt(usiaStr));
        bio.setAlamat(alamat);

        String info = "=== DATA BIODATA ===" +
                      "\nNama Lengkap : " + bio.getFullname() +
                      "\nUsia         : " + bio.getUsia() + " tahun" +
                      "\nAlamat       : " + bio.getAlamat();

        JOptionPane.showMessageDialog(null, info, "Informasi Biodata", JOptionPane.INFORMATION_MESSAGE);
    }
}