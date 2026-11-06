import java.util.ArrayList;
import java.util.Collections;
import javax.swing.JOptionPane;

public class Latihan9 {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        String inputJumlah = JOptionPane.showInputDialog(
                null,
                "Masukan jumlah data:",
                "Input",
                JOptionPane.QUESTION_MESSAGE
        );
        int jumlah = Integer.parseInt(inputJumlah);

        for (int i = 0; i < jumlah; i++) {
            String inputNilai = JOptionPane.showInputDialog(
                    null,
                    "Masukan angka:",
                    "Data array ke-" + i,
                    JOptionPane.QUESTION_MESSAGE
            );
            list.add(Integer.parseInt(inputNilai));
        }

        int max = Collections.max(list);
        int min = Collections.min(list);

        StringBuilder output = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            output.append("x[").append(i).append("]=").append(list.get(i)).append("\n");
        }
        output.append("Nilai terbesar adalah ").append(max).append("\n");
        output.append("Nilai terkecil adalah ").append(min);

        JOptionPane.showMessageDialog(null, output.toString(), "Output ArrayList", JOptionPane.INFORMATION_MESSAGE);
    }
}