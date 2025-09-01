package vue;

import java.io.File;
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import modele.Evenement;
import modele.Tache;

public class FenModifEvent extends Stage {
    private CtrlModifEvent ctrl;

    public FenModifEvent() {
        this.setTitle("Détail des évènements");
        this.setResizable(false);
        Scene laScene = new Scene(creerSceneGraph());
        this.setScene(laScene);
        Platform.runLater(() -> this.sizeToScene());
    }

    private Pane creerSceneGraph() {
        File fichier = new File("./bin/modifEvent.fxml");
        FXMLLoader loader;
        try {
            loader = new FXMLLoader(fichier.toURI().toURL());
            Pane root = loader.load();
            this.ctrl = loader.getController();
            return root;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
	 
	 public void setEvenement(Evenement e) {
		 ctrl.setEvenement(e);
	 }

	 public void ajouterTacheModifEvent(Tache e) {
		 ctrl.ajouterTacheModifEvent(e);
	 }

	 public void refreshTaches() {
		 ctrl.refreshTaches();
	 }
}
