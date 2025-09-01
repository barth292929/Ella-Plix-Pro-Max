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

public class CtrlModifTask {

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
    
    private Tache tacheCourante;
    
    private ObservableList<Benevole> listeBenevoles = FXCollections.observableArrayList();
    
    @FXML
    void clickAjouterBenevole(MouseEvent event) {
    	Principale.lancerBenevoles(1);
    }

    @FXML
    void clickAnnulerTask(MouseEvent event) {
    	Principale.fermerModifTache();
    }

    @FXML
    void clickSupprimerBenevole(MouseEvent event) {
    	listeBenevoles.remove(tvBenevoles.getSelectionModel().getSelectedItem());
    }

    @FXML
    void clickValiderTask(MouseEvent event) {
        tacheCourante.setDescription(txtDescription.getText());
        tacheCourante.setNom(txtMatricule.getText()); // si nécessaire
        tacheCourante.setListeBenevoles(listeBenevoles);
        
        
        Principale.refreshTaches();
    	Principale.fermerModifTache();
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
    	
    	tvBenevoles.setItems(listeBenevoles);
    }

	public void setEvenement(Tache t) {
	    this.tacheCourante = t;
	    this.txtMatricule.setText(t.getNom());
	    this.txtDescription.setText(t.getDescription());
	    
	    this.listeBenevoles.setAll(t.getListeBenevolesChoisis());
	    this.tvBenevoles.setItems(listeBenevoles);
	}

	public void ajouterBenevoleModifTask(Benevole e) {
		if (!listeBenevoles.contains(e) && !(listeBenevoles.size() >= 3)) {
			listeBenevoles.add(e);
		    this.tvBenevoles.setItems(listeBenevoles);
		    tvBenevoles.refresh();
		} else {
            Alert doublon = new Alert(Alert.AlertType.CONFIRMATION);
            doublon.setTitle("Le bénévole est déjà dans la liste");
            doublon.setHeaderText("Séléctionnez un nouveau bénévole");
            doublon.showAndWait();
		}
	}

}

