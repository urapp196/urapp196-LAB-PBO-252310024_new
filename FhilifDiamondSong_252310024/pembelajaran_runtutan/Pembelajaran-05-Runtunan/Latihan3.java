import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan3 {
    public static void main(String[] args) {
        String[] fields = {"Nama Lengkap", "Alamat", "No Telp"};
        ArrayList<ArrayList<String>> dataList = new ArrayList<>();

        int jumlahData = 3;

        for (int i = 0; i < jumlahData; i++) {
            ArrayList<String> baris = new ArrayList<>();
            for (int j = 0; j < fields.length; j++) {
                String input = JOptionPane.showInputDialog(
                        null,
                        "Masukkan " + fields[j] + " (Data ke-" + (i + 1) + "):",
                        "Input Data " + (i + 1),
                        JOptionPane.QUESTION_MESSAGE
                );
                baris.add(input);
            }
            dataList.add(baris);
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Data Mahasiswa:\n\n");
        for (int i = 0; i < dataList.size(); i++) {
            sb.append("Data ke-").append(i + 1).append(":\n");
            for (int j = 0; j < fields.length; j++) {
                sb.append("  ").append(fields[j]).append(": ").append(dataList.get(i).get(j)).append("\n");
            }
            sb.append("\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Output Data", JOptionPane.INFORMATION_MESSAGE);
    }
}