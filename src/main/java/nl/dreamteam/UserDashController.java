package nl.dreamteam;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/** Controller voor main.fxml: dashboard voor gebruikers. */
public class UserDashController {

    @FXML private Label welkomLabel;
    @FXML private Button verbindKnop;
    @FXML private Button uitlogKnop;
    @FXML private Label profielFoto;
    @FXML private Label puntenLabel;
    @FXML private Label levelLabel;
    @FXML private Button allesBekijkenKnop;
    @FXML private TableView<Object> interactieTabel;   // Object vervang je later door je eigen modelklasse
    @FXML private TableColumn<Object, String> eventIdKolom;
    @FXML private TableColumn<Object, String> soortKolom;
    @FXML private TableColumn<Object, String> puntenKolom;
    @FXML private Label puntenDoelLabel;
    @FXML private ProgressBar puntenDoelBalk;
    @FXML private Label leaderboardDoelLabel;
    @FXML private ProgressBar leaderboardDoelBalk;
    @FXML private ProgressBar derdeDoelBalk;
    @FXML private ListView<String> leaderboardLijst;

    @FXML
    private void initialize() {
        // Wordt automatisch aangeroepen nadat het scherm geladen is.
        Gebruiker g = Sessie.getGebruiker();
        if (g == null) return;

        String naam = g.getNaam().isEmpty() ? g.getGebruikersnaam() : g.getNaam();
        welkomLabel.setText("Welkom terug, " + naam + " — dit gebeurt er vandaag.");
        puntenLabel.setText(String.valueOf(g.getPunten()));
        levelLabel.setText(String.valueOf(g.getLevel()));
    }

    @FXML
    private void handleUitloggen() throws IOException {
        Sessie.uitloggen();
        App.setRoot("inlog");
    }

    @FXML
    private void handleVerbind() {
        // TODO: verbinden met een prullenbak via een code
    }

    @FXML
    private void handleProfiel() throws IOException {
        App.setRoot("instellingen");
    }

    @FXML
    private void handleAllesBekijken() throws IOException {
        App.setRoot("overzicht");
    }
}
