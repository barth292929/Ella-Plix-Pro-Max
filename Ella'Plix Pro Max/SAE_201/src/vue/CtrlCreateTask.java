package vue;

import controleur.Principale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import modele.Benevole;
import modele.Tache;

public class CtrlCreateTask {

    @FXML
    private Button bnAJouterBenevoles;

    @FXML
    private Button bnAnnuler;

    @FXML
    private Button bnOK;

    @FXML
    private Button bnSupprimerBenevole;

    @FXML
    private TableView<Benevole> tvBenevoles;

    @FXML
    private TextArea txtDescription;

    @FXML
    private TextField txtMatricule;
    
    private int source;
    
    private ObservableList<Benevole> listeBenevolesAjoutes = FXCollections.observableArrayList();

    @FXML
    void clickAjouterBenevole(MouseEvent event) {
    	Principale.lancerBenevoles(0);
    }

    @FXML
    void clickAnnulerTask(MouseEvent event) {
    	Principale.fermerTache();
    }

    @FXML
    void clickSupprimerBenevole(MouseEvent event) {
    	listeBenevolesAjoutes.remove(tvBenevoles.getSelectionModel().getSelectedItem());
    }

    @FXML
    void clickValiderTask(MouseEvent event) {
    	Tache e = new Tache(txtMatricule.getText(), txtDescription.getText());
    	for (Benevole x : listeBenevolesAjoutes) {
    		e.ajoutBppal(x);
    	}
    	if (source == 0) {
    		Principale.ajouterTacheCreaEvent(e);
        	Principale.fermerTache();
    	} else if (source == 1) {
    		Principale.ajouterTacheModifEvent(e);
        	Principale.fermerTache();
    	}
    }
    
    @FXML
    void initialize() {
    	TableColumn<Benevole, String> col1 = new TableColumn<Benevole, String>("Nom");
    	col1.setCellValueFactory(new PropertyValueFactory<Benevole, String>("nom"));
    	tvBenevoles.getColumns().set(0, col1);
    	
    	
    	TableColumn<Benevole, String> col2 = new TableColumn<Benevole, String>("Prenom");
    	col2.setCellValueFactory(new PropertyValueFactory<Benevole, String>("prenom"));
    	tvBenevoles.getColumns().set(1, col2);
    	
    	
    	TableColumn<Benevole, String> col3 = new TableColumn<Benevole, String>("Contact");
    	col3.setCellValueFactory(new PropertyValueFactory<Benevole, String>("contact"));
    	tvBenevoles.getColumns().set(2, col3);
    	
    	tvBenevoles.setItems(listeBenevolesAjoutes);
    }

	public void ajouterBenevoleCreaTask(Benevole e) {
		if (!listeBenevolesAjoutes.contains(e) && !(listeBenevolesAjoutes.size() >= 3)) {
			listeBenevolesAjoutes.add(e);			
		} else {
            Alert doublon = new Alert(Alert.AlertType.CONFIRMATION);
            doublon.setTitle("Le bénévole est déjà dans la liste");
            doublon.setHeaderText("Séléctionnez un nouveau bénévole");
            doublon.showAndWait();
		}
	}

	public void getSource(int i) {
		source = i;
	}

	public void effacer() {
		txtMatricule.clear();
		txtDescription.clear();
		listeBenevolesAjoutes.clear();
	}

}