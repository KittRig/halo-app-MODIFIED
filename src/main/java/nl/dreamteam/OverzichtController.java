package nl.dreamteam;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

/**
 * Controller voor overzicht.fxml: alles wat er in de app staat.
 * Een beheerder ziet alles. Een gewone gebruiker ziet alleen de prullenbakken
 * en zijn eigen events (geen gegevens van andere gebruikers).
 */
public class OverzichtController {

    private static final DateTimeFormatter TIJD = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    @FXML private Label ondertitelLabel;
    @FXML private Button terugKnop;
    @FXML private TabPane tabPane;
    @FXML private Tab gebruikersTab;
    @FXML private Tab beheerdersTab;
    @FXML private Tab prullenbakkenTab;
    @FXML private Tab eventsTab;

    @FXML private TableView<Gebruiker> gebruikersTabel;
    @FXML private TableColumn<Gebruiker, String> gIdKolom;
    @FXML private TableColumn<Gebruiker, String> gNaamKolom;
    @FXML private TableColumn<Gebruiker, String> gGebruikersnaamKolom;
    @FXML private TableColumn<Gebruiker, String> gEmailKolom;
    @FXML private TableColumn<Gebruiker, String> gPuntenKolom;
    @FXML private TableColumn<Gebruiker, String> gLevelKolom;

    @FXML private TableView<Beheerder> beheerdersTabel;
    @FXML private TableColumn<Beheerder, String> bIdKolom;
    @FXML private TableColumn<Beheerder, String> bNaamKolom;
    @FXML private TableColumn<Beheerder, String> bEmailKolom;

    @FXML private TableView<Prullenbak> prullenbakkenTabel;
    @FXML private TableColumn<Prullenbak, String> pIdKolom;
    @FXML private TableColumn<Prullenbak, String> pCodeKolom;
    @FXML private TableColumn<Prullenbak, String> pLocatieKolom;

    @FXML private TableView<Event> eventsTabel;
    @FXML private TableColumn<Event, String> eIdKolom;
    @FXML private TableColumn<Event, String> eGebruikerKolom;
    @FXML private TableColumn<Event, String> ePrullenbakKolom;
    @FXML private TableColumn<Event, String> eSoortKolom;
    @FXML private TableColumn<Event, String> eGewichtKolom;
    @FXML private TableColumn<Event, String> ePuntenKolom;
    @FXML private TableColumn<Event, String> eTijdstipKolom;

    /** Koppelt een kolom aan een stukje tekst uit het model. */
    private static <T> void kolom(TableColumn<T, String> kolom, Function<T, String> tekst) {
        kolom.setCellValueFactory(cel -> new SimpleStringProperty(tekst.apply(cel.getValue())));
        kolom.setSortable(false);   // alles is tekst, sorteren zou "10" voor "2" zetten
    }

    private static String gebruikerNaam(int id) {
        Gebruiker g = Opslag.zoekGebruiker(id);
        if (g == null) return "onbekend";
        return g.getNaam().isEmpty() ? g.getGebruikersnaam() : g.getNaam();
    }

    private static String prullenbakCode(int id) {
        Prullenbak p = Opslag.zoekPrullenbak(id);
        return p == null ? "onbekend" : p.getCode();
    }

    @FXML
    private void initialize() {
        // Kolommen koppelen
        kolom(gIdKolom, g -> String.valueOf(g.getGebruikerId()));
        kolom(gNaamKolom, g -> g.getNaam());
        kolom(gGebruikersnaamKolom, g -> g.getGebruikersnaam());
        kolom(gEmailKolom, g -> g.getEmail());
        kolom(gPuntenKolom, g -> String.valueOf(g.getPunten()));
        kolom(gLevelKolom, g -> String.valueOf(g.getLevel()));

        kolom(bIdKolom, b -> String.valueOf(b.getBeheerderId()));
        kolom(bNaamKolom, b -> b.getNaam());
        kolom(bEmailKolom, b -> b.getEmail());

        kolom(pIdKolom, p -> String.valueOf(p.getPrullenbakId()));
        kolom(pCodeKolom, p -> p.getCode());
        kolom(pLocatieKolom, p -> p.getLocatie());

        kolom(eIdKolom, e -> String.valueOf(e.getEventId()));
        kolom(eGebruikerKolom, e -> gebruikerNaam(e.getGebruikerId()));
        kolom(ePrullenbakKolom, e -> prullenbakCode(e.getPrullenbakId()));
        kolom(eSoortKolom, e -> e.getSoort());
        kolom(eGewichtKolom, e -> String.valueOf(e.getGewicht()));
        kolom(ePuntenKolom, e -> String.valueOf(e.getPunten()));
        kolom(eTijdstipKolom, e -> e.getTijdstip().format(TIJD));

        // Gegevens vullen
        List<Event> events = Opslag.getEvents();
        if (!Sessie.isBeheerder()) {
            // Gewone gebruiker: alleen eigen events, en geen gebruikers/beheerders-tabs
            Gebruiker ik = Sessie.getGebruiker();
            events.removeIf(e -> ik == null || e.getGebruikerId() != ik.getGebruikerId());
            tabPane.getTabs().remove(gebruikersTab);
            tabPane.getTabs().remove(beheerdersTab);
            ondertitelLabel.setText("De prullenbakken en jouw eigen interacties.");
        }

        gebruikersTabel.setItems(FXCollections.observableArrayList(Opslag.getGebruikers()));
        beheerdersTabel.setItems(FXCollections.observableArrayList(Opslag.getBeheerders()));
        prullenbakkenTabel.setItems(FXCollections.observableArrayList(Opslag.getPrullenbakken()));
        eventsTabel.setItems(FXCollections.observableArrayList(events));
    }

    @FXML
    private void handleTerug() throws IOException {
        App.naarDashboard();
    }
}
