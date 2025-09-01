package vue;

import java.io.File;
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class FenNewEvent extends Stage{
	
	private CtrlNewEvent caca =  new CtrlNewEvent() ;
	public FenNewEvent() throws IOException {
		this.setTitle("Nouvel évènement");
		Scene sc = new Scene(screerScene());
		this.setScene(sc);
		Platform.runLater(() -> this.sizeToScene());
	}
	
	public Pane screerScene() throws IOException {
		File fic = new File("./bin/newEvent.fxml");
		FXMLLoader loader ;
		try {
			loader = new FXMLLoader(fic.toURI().toURL());
			Pane racine= loader.load();
			this.caca = loader.getController();
			return racine;
		} catch (IOException e) {
			e.printStackTrace();
		}
		return null ;
	}

	public void effacer() {
		caca.effacer();
	}
}