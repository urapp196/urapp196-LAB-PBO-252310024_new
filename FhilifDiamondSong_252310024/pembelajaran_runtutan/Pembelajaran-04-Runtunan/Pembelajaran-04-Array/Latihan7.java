import javax.swing.JOptionPane;

public class Latihan7 {
    public static void main(String[] args) {
        int[][] matrixA = new int[2][2];
        int[][] matrixB = new int[2][2];
        int[][] matrixC = new int[2][2];


        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                String input = JOptionPane.showInputDialog(null, "Matrix A [" + i + "][" + j + "]:", "Input Matrix A", JOptionPane.QUESTION_MESSAGE);
                matrixA[i][j] = Integer.parseInt(input);
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                String input = JOptionPane.showInputDialog(null, "Matrix B [" + i + "][" + j + "]:", "Input Matrix B", JOptionPane.QUESTION_MESSAGE);
                matrixB[i][j] = Integer.parseInt(input);
            }
        }

        String inputNpm = JOptionPane.showInputDialog(null, "Masukkan NPM Anda:", "Input NPM", JOptionPane.QUESTION_MESSAGE);
        long npm = Long.parseLong(inputNpm);
        boolean isGanjil = (npm % 2 != 0);

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (isGanjil) {
                    matrixC[i][j] = matrixA[i][j] + matrixB[i][j];
                } else {
                    matrixC[i][j] = matrixA[i][j] - matrixB[i][j];
                }
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Hasil Perhitungan Matrix C (").append(isGanjil ? "Penjumlahan / NPM Ganjil" : "Pengurangan / NPM Genap").append("):\n\n");
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                sb.append(matrixC[i][j]).append("\t");
            }
            sb.append("\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Output Matrix C", JOptionPane.INFORMATION_MESSAGE);
    }
}