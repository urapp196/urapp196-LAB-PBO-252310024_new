import javax.swing.JOptionPane;

public class Latihan6 {
    public static void main(String[] args) {
        int[][] matrixA = new int[2][2];
        int[][] matrixB = new int[2][2];

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                String input = JOptionPane.showInputDialog(
                        null,
                        "Masukkan nilai Matrix A [" + i + "][" + j + "]:",
                        "Input Matrix A",
                        JOptionPane.QUESTION_MESSAGE
                );
                matrixA[i][j] = Integer.parseInt(input);
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                String input = JOptionPane.showInputDialog(
                        null,
                        "Masukkan nilai Matrix B [" + i + "][" + j + "]:",
                        "Input Matrix B",
                        JOptionPane.QUESTION_MESSAGE
                );
                matrixB[i][j] = Integer.parseInt(input);
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Matrix A:\n");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sb.append(matrixA[i][j]).append("\t");
            }
            sb.append("\n");
        }

        sb.append("\nMatrix B:\n");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sb.append(matrixB[i][j]).append("\t");
            }
            sb.append("\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Output Matrix", JOptionPane.INFORMATION_MESSAGE);
    }
}