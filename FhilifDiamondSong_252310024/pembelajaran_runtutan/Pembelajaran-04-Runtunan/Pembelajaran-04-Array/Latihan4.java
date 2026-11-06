import javax.swing.JOptionPane;

public class Latihan4 {
    public static void main(String[] args) {
        String inputJumlah = JOptionPane.showInputDialog(
                null,
                "Masukan jumlah array:",
                "Input",
                JOptionPane.QUESTION_MESSAGE
        );

        int jumlah = Integer.parseInt(inputJumlah);
        int[] x = new int[jumlah];

        for (int i = 0; i < x.length; i++) {
            String inputNilai = JOptionPane.showInputDialog(
                    null,
                    "Masukan angka:",
                    "Data array ke-" + i,
                    JOptionPane.QUESTION_MESSAGE
            );
            x[i] = Integer.parseInt(inputNilai);
        }

        int max = x[0];
        int min = x[0];

        for (int i = 1; i < x.length; i++) {
            if (x[i] > max) {
                max = x[i];
            }
            if (x[i] < min) {
                min = x[i];
            }
        }

        StringBuilder output = new StringBuilder();
        for (int i = 0; i < x.length; i++) {
            output.append("x[").append(i).append("]=").append(x[i]).append("\n");
        }
        output.append("Nilai terbesar adalah ").append(max).append("\n");
        output.append("Nilai terkecil adalah ").append(min);

        JOptionPane.showMessageDialog(
                null,
                output.toString(),
                "Output Array",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}