import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Latihan2 {
    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> matrixA = new ArrayList<>();
        ArrayList<ArrayList<Integer>> matrixB = new ArrayList<>();
        ArrayList<ArrayList<Integer>> matrixC = new ArrayList<>();

        for (int i = 0; i < 2; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < 2; j++) {
                String val = JOptionPane.showInputDialog(
                        null,
                        "Masukkan nilai Matrix A [" + i + "][" + j + "]:",
                        "Input Matrix A",
                        JOptionPane.QUESTION_MESSAGE
                );
                row.add(Integer.parseInt(val));
            }
            matrixA.add(row);
        }

        for (int i = 0; i < 2; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < 2; j++) {
                String val = JOptionPane.showInputDialog(
                        null,
                        "Masukkan nilai Matrix B [" + i + "][" + j + "]:",
                        "Input Matrix B",
                        JOptionPane.QUESTION_MESSAGE
                );
                row.add(Integer.parseInt(val));
            }
            matrixB.add(row);
        }

        for (int i = 0; i < 2; i++) {
            ArrayList<Integer> row = new ArrayList<>();
            for (int j = 0; j < 2; j++) {
                int sum = 0;
                for (int k = 0; k < 2; k++) {
                    sum += matrixA.get(i).get(k) * matrixB.get(k).get(j);
                }
                row.add(sum);
            }
            matrixC.add(row);
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Matrix A:\n");
        appendMatrix(sb, matrixA);

        sb.append("\nMatrix B:\n");
        appendMatrix(sb, matrixB);

        sb.append("\nHasil Matrix C (A * B):\n");
        appendMatrix(sb, matrixC);

        JOptionPane.showMessageDialog(null, sb.toString(), "Output Matrix", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void appendMatrix(StringBuilder sb, ArrayList<ArrayList<Integer>> matrix) {
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sb.append(matrix.get(i).get(j)).append("\t");
            }
            sb.append("\n");
        }
    }
}