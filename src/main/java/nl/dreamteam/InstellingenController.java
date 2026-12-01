package nl.dreamteam;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/** Controller voor instellingen.fxml: gegevens van de gebruiker aanpassen. */
public class InstellingenController {

    @FXML private TextField emailVeld;
    @FXML private PasswordField wachtwoordVeld;
    @FXML private TextField naamVeld;
    @FXML private TextField gebruikersnaamVeld;
    @FXML private Label meldingLabel;   // bijv. 'opgeslagen!'
    @FXML private Button annuleerKnop;
    @FXML private Button opslaanKnop;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
        Gebruiker g = Sessie.getGebruiker();
        if (g == null) return;

        emailVeld.setText(g.getEmail());
        naamVeld.setText(g.getNaam());
        gebruikersnaamVeld.setText(g.getGebruikersnaam());
    }

    @FXML
    private void handleAnnuleren() throws IOException {
        App.naarDashboard();
    }

    @FXML
    private void handleOpslaan() {
        Gebruiker g = Sessie.getGebruiker();
        if (g == null) return;

        g.setEmail(emailVeld.getText().trim());
        g.setNaam(naamVeld.getText().trim());
        g.setGebruikersnaam(gebruikersnaamVeld.getText().trim());
        if (!wachtwoordVeld.getText().isEmpty()) {   // leeg laten = wachtwoord houden
            g.setWachtwoord(wachtwoordVeld.getText());
        }

        // TODO: wijzigingen ook opslaan in de database.
        meldingLabel.setText("Opgeslagen!");
    }
}
