import javax.swing.JOptionPane;

public class Latihan3 {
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

        StringBuilder output = new StringBuilder();
        for (int i = 0; i < x.length; i++) {
            output.append("x[").append(i).append("]=").append(x[i]);
            if (i < x.length - 1) {
                output.append("\n");
            }
        }

        JOptionPane.showMessageDialog(
                null,
                output.toString(),
                "Output Array",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}