package nl.dreamteam;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** Controller voor inlog.fxml: inloggen met e-mail en wachtwoord. */
public class InlogController {

    @FXML private TextField emailVeld;
    @FXML private PasswordField wachtwoordVeld;
    @FXML private Label foutLabel;   // voor meldingen, bijv. 'verkeerd wachtwoord'
    @FXML private Button inlogKnop;
    @FXML private Hyperlink wachtwoordVergetenLink;
    @FXML private Hyperlink accountMakenLink;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
    }

    @FXML
    private void handleInloggen() throws IOException {
        String email = emailVeld.getText().trim();
        String wachtwoord = wachtwoordVeld.getText();

        // TIJDELIJK: controleert in Opslag (testgegevens). Vervang dit door de database.
        Beheerder b = Opslag.zoekBeheerder(email, wachtwoord);
        Gebruiker g = Opslag.zoekGebruiker(email, wachtwoord);
        if (b != null) {
            Sessie.inloggen(b);
        } else if (g != null) {
            Sessie.inloggen(g);
        } else {
            foutLabel.setText("E-mail of wachtwoord klopt niet.");
            return;
        }

        App.naarDashboard();
    }

    @FXML
    private void handleWachtwoordVergeten() {
        // TODO: wat moet er gebeuren als iemand zijn wachtwoord kwijt is?
        foutLabel.setText("Wachtwoord vergeten is nog niet beschikbaar.");
    }

    @FXML
    private void handleNaarAccountMaken() throws IOException {
        App.setRoot("account");
    }
}
