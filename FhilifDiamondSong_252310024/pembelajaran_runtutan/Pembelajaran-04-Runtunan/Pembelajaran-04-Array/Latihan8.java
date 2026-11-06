import javax.swing.JOptionPane;

public class Latihan8 {
    public static void main(String[] args) {
        String[] header = {"Nama Lengkap", "Alamat", "No Telp"};

        String[][] data = {
            {"Septian Cahyadi", "Dramaga cantik residance II, Bogor", "+62 899-9506-210"},
            {"Isnan Mulia", "Jl. Manunggal, Bogor", "+62 819-3208-0875"},
            {"Edi Nurachmand", "Taman Cimanggu Permai, Bogor", "+62 856-9380-0384"}
        };

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < data.length; i++) {
            sb.append("Data ke-").append(i + 1).append(":\n");
            for (int j = 0; j < header.length; j++) {
                sb.append("  ").append(header[j]).append(": ").append(data[i][j]).append("\n");
            }
            sb.append("\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Data Mahasiswa", JOptionPane.INFORMATION_MESSAGE);
    }
}