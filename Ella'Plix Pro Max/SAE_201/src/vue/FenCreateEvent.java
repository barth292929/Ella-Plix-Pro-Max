package vue;

import java.io.File;
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import modele.Tache;

public class FenCreateEvent extends Stage {
	
	private CtrlCreateEvent caca =  new CtrlCreateEvent() ;
	public FenCreateEvent() throws IOException {
		this.setTitle("Créer un évènement");
		Scene sc = new Scene(screerScene());
		this.setScene(sc);
		Platform.runLater(() -> this.sizeToScene());
	}
	
	public Pane screerScene() throws IOException {
		File fic = new File("./bin/createEvent.fxml");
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
	
	public void mettreInfos(String n, int i) {
		caca.mettreInfos(n, i);
	}

	public void effacer() {
		caca.effacer();	
	}

	public void ajouterTacheCreaEvent(Tache e) {
		caca.ajouterTacheCreaEvent(e);
	}

	public void refreshTaches() {
		caca.refreshTaches();
	}
	

}