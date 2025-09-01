package vue;

import controleur.Principale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.input.MouseEvent;
import modele.Donnees;
import modele.Evenement;
import modele.Salle;
import modele.Sponsors;
import modele.Tache;

public class CtrlModifEvent {

    @FXML
    private Button bnAjouterModifEvent;

    @FXML
    private Button bnAjouterTacheModifEvent;

    @FXML
    private Button bnAnnuler;

    @FXML
    private Button bnModifierTacheModifEvent;

    @FXML
    private Button bnOKModifEvent;

    @FXML
    private Button bnSupprimerModifEvent;

    @FXML
    private Button bnSupprimerTacheModifEvent;

    @FXML
    private ComboBox<Salle> cbLieuChoisi;

    @FXML
    private DatePicker dateEvent;

    @FXML
    private ListView<Sponsors> lvSponsorsMdEvent;

    @FXML
    private ListView<Tache> lvTachesMdEvent;

    @FXML
    private ComboBox<Sponsors> toutLesSponsorsmodifEvent;

    @FXML
    private TextField txtNom;

    @FXML
    private TextField txtPrix;
    
    private Evenement evenementCourant;

    @FXML
    void SupprimerSponsorModifEvent(MouseEvent event) {
        Sponsors s = lvSponsorsMdEvent.getSelectionModel().getSelectedItem();
        if (s != null) {
            evenementCourant.supprimerSponsor(s);
            lvSponsorsMdEvent.getItems().remove(s);
        }
    }

    @FXML
    void clicAjouterSponsorModifEvent(MouseEvent event) {
        Sponsors s = toutLesSponsorsmodifEvent.getValue();
        if (s != null && !evenementCourant.getSponsorsSelectionne().contains(s)) {
            evenementCourant.ajouterSponsor(s);
            lvSponsorsMdEvent.getItems().add(s);
        }
    }

    @FXML
    void clicAjouterTacheModifEvent(MouseEvent event) {
    	Principale.lancerCreateTache(1);
    }

    @FXML
    void clicAnnulerModifEvent(MouseEvent event) {
    	Principale.fermerModifEvent();
    }

    @FXML
    void clicModifierTacheModifEvent(MouseEvent event) {
    	Principale.lancerModifTache(lvTachesMdEvent.getSelectionModel().getSelectedItem());
    }

    @FXML
    void clicOKModifEvent(MouseEvent event) {
        evenementCourant.setPrix(txtPrix.getText());
        evenementCourant.setDate(dateEvent.getValue());
        evenementCourant.choisirSalle(cbLieuChoisi.getValue());
        Principale.modifierEvenement(evenementCourant);    		
    }

    @FXML
    void clicSupprimerTacheModifEvent(MouseEvent event) {
        Tache t = lvTachesMdEvent.getSelectionModel().getSelectedItem();
        if (t != null) {
            evenementCourant.supprimerTache(t);
            lvTachesMdEvent.getItems().remove(t);
        }
    }
    
    @FXML
    public void initialize() {
    	txtNom.setDisable(true);
    	
    	ObservableList<Sponsors> listeSponsorsCombobox = FXCollections.observableArrayList();
    	listeSponsorsCombobox.setAll(Donnees.getListeSponsors());
    	toutLesSponsorsmodifEvent.setItems(listeSponsorsCombobox);
    	
    	ObservableList<Salle> listeSallesCombobox = FXCollections.observableArrayList();
    	listeSallesCombobox.setAll(Donnees.getListeSalles());
    	cbLieuChoisi.setItems(listeSallesCombobox);
    	
    	txtPrix.setTooltip(new Tooltip("Chiffres seulement"));
    }

    public void setEvenement(Evenement e) {
        this.evenementCourant = e;

        txtNom.setText(evenementCourant.getNom());
        txtPrix.setText(evenementCourant.getPrix());
        dateEvent.setValue(evenementCourant.getDateEvent());

        if (evenementCourant.getLieux() != null && cbLieuChoisi.getItems().contains(evenementCourant.getLieux())) {
            cbLieuChoisi.getSelectionModel().select(evenementCourant.getLieux());
        }

        lvSponsorsMdEvent.getItems().setAll(evenementCourant.getSponsorsSelectionne());
        lvTachesMdEvent.getItems().setAll(evenementCourant.getTachesEvent());
    }

	public void ajouterTacheModifEvent(Tache e) {
    	if (!(evenementCourant.getTachesEvent().contains(e))) {
    		evenementCourant.ajouterTache(e);
    		lvTachesMdEvent.getItems().add(e);
    	} else {
            Alert doublon = new Alert(Alert.AlertType.CONFIRMATION);
            doublon.setTitle("La Tache existe déjà");
            doublon.setHeaderText("Créez une tache différente");
            doublon.showAndWait();
    	}
	}

	public void refreshTaches() {
		lvTachesMdEvent.refresh();
	}
	
}
