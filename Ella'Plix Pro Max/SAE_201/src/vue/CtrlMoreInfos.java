package vue;

import controleur.Principale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import modele.Benevole;
import modele.Evenement;
import modele.LigneTacheBenevole;
import modele.Salle;
import modele.Tache;

public class CtrlMoreInfos {
    private Evenement evenement;

    @FXML
    private Button bnFermerInfoEvent;

    @FXML
    private Button bnModifInfoEvent;

    @FXML
    private TableColumn<LigneTacheBenevole, String> colMailBenevole;

    @FXML
    private TableColumn<LigneTacheBenevole, String> colNomBenevole;

    @FXML
    private TableColumn<LigneTacheBenevole, String> colNomTache;

    @FXML
    private TableColumn<LigneTacheBenevole, String> colPrenomBenevole;

    @FXML
    private DatePicker dateInfoEvent;

    @FXML
    private ComboBox<Salle> lieuInfoEvent;

    @FXML
    private ListView<String> lvSponsors;

    @FXML
    private TableView<LigneTacheBenevole> tvAttributionsTaches;

    @FXML
    private TextField txtNomInfoEvent;

    @FXML
    private TextField txtPrixInfoEvent;
    
    public void setEvenement(Evenement e) {
        this.evenement = e;

        txtNomInfoEvent.setText(evenement.getNom());
        txtPrixInfoEvent.setText(evenement.getPrix());
        dateInfoEvent.setValue(evenement.getDateEvent());
        lieuInfoEvent.setValue(evenement.getLieux());

        ObservableList<String> sponsors = FXCollections.observableArrayList();
        evenement.getSponsorsSelectionne().forEach(s -> sponsors.add(s.getNom()));
        lvSponsors.setItems(sponsors);
        lvSponsors.setMouseTransparent(true);
        lvSponsors.setFocusTraversable(false);

        ObservableList<LigneTacheBenevole> lignes = FXCollections.observableArrayList();
        for (Tache t : evenement.getTachesEvent()) {
            for (Benevole b : t.getListeBenevolesChoisis()) {
                lignes.add(new LigneTacheBenevole(t, b));
            }
        }
        tvAttributionsTaches.setItems(lignes);
    }
    
    @FXML
    void initialize() {
        // Initialiser les colonnes
        colNomTache.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNomTache()));
        colNomBenevole.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNomBenevole()));
        colPrenomBenevole.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getPrenomBenevole()));
        colMailBenevole.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getMailBenevole()));

        // Table non modifiable
        tvAttributionsTaches.setEditable(false);
    }

    @FXML
    void clicFermerInfoEvent(MouseEvent event)  {
        Principale.fermerMoreInfos();
    }

    @FXML
    void clicModifInfoEvent(MouseEvent event)  {
    	Principale.lancerModifEventInfos(evenement);
    }
    
}
