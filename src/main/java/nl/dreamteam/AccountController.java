package nl.dreamteam;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** Controller voor account.fxml: een nieuw account aanmaken. */
public class AccountController {

    @FXML private TextField emailVeld;
    @FXML private PasswordField wachtwoordVeld;
    @FXML private Label foutLabel;   // voor meldingen
    @FXML private Button accountMakenKnop;
    @FXML private Hyperlink naarInlogLink;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
    }

    @FXML
    private void handleAccountMaken() throws IOException {
        String email = emailVeld.getText().trim();
        String wachtwoord = wachtwoordVeld.getText();

        if (email.isEmpty() || wachtwoord.isEmpty()) {
            foutLabel.setText("Vul e-mail en wachtwoord in.");
            return;
        }

        if (Opslag.emailBestaat(email)) {
            foutLabel.setText("Er bestaat al een account met dit e-mailadres.");
            return;
        }

        // TODO: opslaan in de database in plaats van in Opslag.
        Sessie.inloggen(Opslag.nieuweGebruiker(email, wachtwoord));
        App.naarDashboard();
    }

    @FXML
    private void handleNaarInloggen() throws IOException {
        App.setRoot("inlog");
    }
}
