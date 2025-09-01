package vue;

import controleur.Principale;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import modele.Benevole;

public class CtrlAddVolunteer {

    @FXML
    private Button bnAjouter;

    @FXML
    private Button bnFermer;

    @FXML
    private TableView<Benevole> tvBenevoles;
    
    private int source;

    @FXML
    void clicAjouter(MouseEvent event) {
    	Benevole e = tvBenevoles.getSelectionModel().getSelectedItem();
    	if (source == 0) {
    		Principale.ajouterBenevoleCreaTask(e);
    		Principale.fermerBenevoles();
    	} else if (source == 1) {
    		Principale.ajouterBenevoleModifTask(e);
    		Principale.fermerBenevoles();
    	}
    }

    @FXML
    void clicFermer(MouseEvent event) {
    	Principale.fermerBenevoles();
    }

    @FXML void initialize() {
    	TableColumn<Benevole, String> col1 = new TableColumn<Benevole, String>("Nom");
    	col1.setCellValueFactory(new PropertyValueFactory<Benevole, String>("nom"));
    	tvBenevoles.getColumns().set(0, col1);
    	
    	
    	TableColumn<Benevole, String> col2 = new TableColumn<Benevole, String>("Prenom");
    	col2.setCellValueFactory(new PropertyValueFactory<Benevole, String>("prenom"));
    	tvBenevoles.getColumns().set(1, col2);
    	
    	
    	TableColumn<Benevole, String> col3 = new TableColumn<Benevole, String>("Contact");
    	col3.setCellValueFactory(new PropertyValueFactory<Benevole, String>("contact"));
    	tvBenevoles.getColumns().set(2, col3);
    	    	
    	tvBenevoles.setItems(Principale.getListeBenevoles());
    	tvBenevoles.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
    	
    }

	public void getSource(int i) {
		source = i;
	}
}
