package vue;

import controleur.Principale;
import javafx.beans.binding.Bindings;
import javafx.beans.binding.BooleanBinding;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseEvent;

public class CtrlNewEvent {

    @FXML
    private Button bnAnnulerNewEvent;

    @FXML
    private Button bnOKNewEvent;

    @FXML
    private ToggleGroup evenement;

    @FXML
    private RadioButton bnRadioGala;

    @FXML
    private RadioButton bnRadioSoireeDansante;
    
    @FXML
    private TextField txtNomNewEvent;
    
    private int typeEvent = 0;

    @FXML
    void GalaSelectionne(MouseEvent event) {
    	typeEvent = 0;
    }

    @FXML
    void SaSelectionne(MouseEvent event) {
    	typeEvent = 1;
    }

    @FXML
    void clicAnnulerNewEvent(MouseEvent event) {
    	Principale.fermerNewEvent();
    }

    @FXML
    void clicOKNewEvent(MouseEvent event) {
    	Principale.lancerCreateEvent(txtNomNewEvent.getText(), typeEvent);
    }
    
    @FXML
    public void initialize() {
    	// faire en sorte que les paramètres soient pris en compte pour activer le bouton
    	BooleanBinding ok = txtNomNewEvent.textProperty().isEmpty();
    	BooleanBinding ok2 = bnRadioGala.selectedProperty().or(bnRadioSoireeDansante.selectedProperty()).not();

    	
    	bnOKNewEvent.disableProperty().bind(Bindings.when(ok2.or(ok)).then(true).otherwise(false));
    }
    
    public String getTitre() {
    	return txtNomNewEvent.getText();
    }

	public void effacer() {
		txtNomNewEvent.clear();
	}

}
