package controler;

import java.util.Random;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.text.Text;

public class batuguntingkertas {

    @FXML private Text txtSkorPlayer;
    @FXML private Text txtSkorComputer;
    @FXML private Text txtPilihanPlayer;
    @FXML private Text txtPilihanComputer;

    private int skorPlayer = 0;
    private int skorComputer = 0;
    private final String[] opsi = {"batu", "gunting", "kertas"};
    private final Random random = new Random();

    @FXML
    private void handleBatu(ActionEvent event) {
        mainkan("batu");
    }

    @FXML
    private void handleGunting(ActionEvent event) {
        mainkan("gunting");
    }

    @FXML
    private void handleKertas(ActionEvent event) {
        mainkan("kertas");
    }

    private void mainkan(String pilihanPlayer) {
        String pilihanComputer = opsi[random.nextInt(opsi.length)];

        txtPilihanPlayer.setText(pilihanPlayer);
        txtPilihanComputer.setText(pilihanComputer);

        String hasil;
        if (pilihanPlayer.equals(pilihanComputer)) {
            hasil = "DRAW";
        } else if (
            (pilihanPlayer.equals("batu") && pilihanComputer.equals("gunting")) ||
            (pilihanPlayer.equals("gunting") && pilihanComputer.equals("kertas")) ||
            (pilihanPlayer.equals("kertas") && pilihanComputer.equals("batu"))
        ) {
            skorPlayer++;
            txtSkorPlayer.setText(String.valueOf(skorPlayer));
            hasil = "PLAYER WINS";
        } else {
            skorComputer++;
            txtSkorComputer.setText(String.valueOf(skorComputer));
            hasil = "COMPUTER WINS";
        }

        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Hasil");
        alert.setHeaderText(null);
        alert.setContentText(hasil);
        alert.showAndWait();
    }
}