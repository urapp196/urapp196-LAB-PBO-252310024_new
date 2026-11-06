import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan10 {
    public static void main(String[] args) {
        String[] field = {"Nama Lengkap", "Alamat", "No Telp"};
        ArrayList<String> dataList = new ArrayList<>();

        for (int i = 0; i < field.length; i++) {
            String input = JOptionPane.showInputDialog(
                    null,
                    "Masukan " + field[i] + ":",
                    "Data array ke-" + i,
                    JOptionPane.QUESTION_MESSAGE
            );
            dataList.add(input);
        }

        StringBuilder hasil = new StringBuilder();
        for (int i = 0; i < field.length; i++) {
            hasil.append(field[i]).append(": ").append(dataList.get(i));
            if (i < field.length - 1) {
                hasil.append("\n");
            }
        }

        JOptionPane.showMessageDialog(null, hasil.toString(), "Message", JOptionPane.INFORMATION_MESSAGE);
    }
}