import javax.swing.JOptionPane;

public class Latihan5 {
    public static void main(String[] args) {
        String[] field = {"Nama Lengkap", "Alamat", "No Telp"};
        String[] data = new String[field.length];

        for (int i = 0; i < field.length; i++) {
            data[i] = JOptionPane.showInputDialog(
                    null,
                    "Masukan " + field[i] + ":",
                    "Data array ke-" + i,
                    JOptionPane.QUESTION_MESSAGE
            );
        }

        StringBuilder hasil = new StringBuilder();
        for (int i = 0; i < field.length; i++) {
            hasil.append(field[i]).append(": ").append(data[i]);
            if (i < field.length - 1) {
                hasil.append("\n");
            }
        }

        JOptionPane.showMessageDialog(
                null,
                hasil.toString(),
                "Message",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}