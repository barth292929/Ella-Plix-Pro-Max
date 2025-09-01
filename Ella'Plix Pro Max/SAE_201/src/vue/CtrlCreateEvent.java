package vue;

import java.time.LocalDate;
import java.util.ArrayList;
import controleur.Principale;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.Tooltip;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.input.MouseEvent;
import modele.*;

public class CtrlCreateEvent extends CtrlNewEvent {
	
	
	public SimpleStringProperty caca = new SimpleStringProperty() ;
	
	Alert erreur = new Alert(
			AlertType.ERROR,
			"Zone de prix vide",
			ButtonType.OK
			);
	
	Donnees donnees ;
	

    @FXML
    private Button bnAJouterSponsors;

    @FXML
    private Button bnAjouterTache;

    @FXML
    private Button bnAnnuler;

    @FXML
    private Button bnModifierTache;

    @FXML
    private Button bnOK;

    @FXML
    private Button bnSupprimerSponsors;

    @FXML
    private Button bnSupprimerTache;

    @FXML
    private ComboBox<Salle> cbSuperieur;

    @FXML
    private DatePicker dpDateEmbauche;
    
    @FXML
    private ListView<Sponsors> lvSponsors;

    @FXML
    private ListView<Tache> lvTaches;

    @FXML
    private ComboBox<Sponsors> toutLesSponsors;

    @FXML
    private TextField txtNom;

    @FXML
    private TextField txtSalaire;
    
    private ArrayList<Sponsors> sponsorsChoisis = new ArrayList<>();
    private ObservableList<Sponsors> listeSponsorsAjoutes = FXCollections.observableArrayList();
    
    private ArrayList<Tache> tachesEvent = new ArrayList<>();
    private ObservableList<Tache> listeTachesAjoutes = FXCollections.observableArrayList();
    
    private int typeEvent;
    
	@FXML
	void ajouter1Sponsor(MouseEvent event) {
    	Sponsors sponsorSelec = toutLesSponsors.getSelectionModel().getSelectedItem();
    	if (!(sponsorsChoisis.contains(sponsorSelec))) {
    	    sponsorsChoisis.add(sponsorSelec);
        	listeSponsorsAjoutes.add(sponsorSelec);
        	lvSponsors.setItems(listeSponsorsAjoutes);
    	} else {
            Alert doublon = new Alert(Alert.AlertType.CONFIRMATION);
            doublon.setTitle("Le sponsor existe déjà");
            doublon.setHeaderText("Séléctionnez un nouveau sponsor");
            doublon.showAndWait();
    	}

    	
	    // tout ce opasse dans la classse Evenement, on initialise la listeView avec celle
	    // de la classe Evenement, puis on utilise actualise la liste de evenement pour 
	    // mettre à jour celle de sponsors
	}

    
    public void mettreInfos(String n, int i) {
    	txtNom.setText(n);
    	typeEvent = i;
    }

    @FXML
    void clickAjouterTache(MouseEvent event) {
    	Principale.lancerCreateTache(0);
    }

    @FXML
    void clickAnnuler(MouseEvent event) {
    	Principale.fermerCreateEvent();
    }

    @FXML
    void clickModifierTache(MouseEvent event) {
    	Principale.lancerModifTache(lvTaches.getSelectionModel().getSelectedItem());
    }

    @FXML
    void clickOK(MouseEvent event) {
    	if(txtSalaire.getText().isEmpty()) {
    		erreur.showAndWait();
    	} else {
        	if (typeEvent == 0) {
        		Gala even = new Gala(
            			txtNom.getText(),
            			String.valueOf(dpDateEmbauche.getValue().getYear()),
            			dpDateEmbauche.getValue(),
            			txtSalaire.getText()
            			);
            	even.choisirSalle(cbSuperieur.getValue());
            	for (Sponsors x : sponsorsChoisis) {
            		even.ajouterSponsor(x);
            	}
            	for (Tache x : tachesEvent) {
            		even.ajouterTache(x);
            	}
            	Principale.ajouterGala(even) ;
            	Principale.fermerCreateEvent();
        	} else if (typeEvent == 1) {
        		SoireeDansante even = new SoireeDansante(
            			txtNom.getText(),
            			String.valueOf(dpDateEmbauche.getValue().getYear()),
            			dpDateEmbauche.getValue(),
            			txtSalaire.getText()
            			);
            	even.choisirSalle(cbSuperieur.getValue());
            	for (Sponsors x : sponsorsChoisis) {
            		even.ajouterSponsor(x);
            	}
            	for (Tache x : tachesEvent) {
            		even.ajouterTache(x);
            	}
            	Principale.ajouterSA(even) ;
            	Principale.fermerCreateEvent();
        	}
    	}
    }

    @FXML
    void clickSupprimerSponsor(MouseEvent event) {
    	Sponsors trucsuppr = lvSponsors.getSelectionModel().getSelectedItem();
        listeSponsorsAjoutes.remove(trucsuppr);
        sponsorsChoisis.remove(trucsuppr);
    }

    @FXML
    void clickSupprimerTache(MouseEvent event) {

    }
    
    @FXML
    public void initialize() {
    	txtNom.setDisable(true);
    	
    	ObservableList<Sponsors> listeSponsorsCombobox = FXCollections.observableArrayList();
    	listeSponsorsCombobox.setAll(Donnees.getListeSponsors());
    	toutLesSponsors.setItems(listeSponsorsCombobox);
    	
    	ObservableList<Salle> listeSallesCombobox = FXCollections.observableArrayList();
    	listeSallesCombobox.setAll(Donnees.getListeSalles());
    	cbSuperieur.setItems(listeSallesCombobox);
    	
    	txtSalaire.setTooltip(new Tooltip("Chiffres seulement"));
    }


	public void effacer() {
		txtNom.clear();
		txtSalaire.clear();
		dpDateEmbauche.setValue(LocalDate.now());
		cbSuperieur.setValue(null);
		sponsorsChoisis.clear();
		listeSponsorsAjoutes.clear();
		tachesEvent.clear();
		listeTachesAjoutes.clear();
	}


	public void ajouterTacheCreaEvent(Tache e) {
    	if (!(tachesEvent.contains(e))) {
    	    tachesEvent.add(e);
    	    listeTachesAjoutes.add(e);
        	lvTaches.setItems(listeTachesAjoutes);
    	} else {
            Alert doublon = new Alert(Alert.AlertType.CONFIRMATION);
            doublon.setTitle("La Tache existe déjà");
            doublon.setHeaderText("Créez une tache différente");
            doublon.showAndWait();
    	}
	}


	public void refreshTaches() {
		lvTaches.refresh();
	}
    

}
