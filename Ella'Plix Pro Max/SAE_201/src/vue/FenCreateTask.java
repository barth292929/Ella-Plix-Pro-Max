package vue;

import java.io.File;
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import modele.Benevole;

public class FenCreateTask extends Stage {
	
    private CtrlCreateTask ctrl;

    public FenCreateTask() {
        this.setTitle("Création d'une Tache");
        this.setResizable(false);
        Scene laScene = new Scene(creerSceneGraph());
        this.setScene(laScene);
        Platform.runLater(() -> this.sizeToScene());
    }

    private Pane creerSceneGraph() {
        File fichier = new File("./bin/createTask.fxml");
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

	public void ajouterBenevoleCreaTask(Benevole e) {
		ctrl.ajouterBenevoleCreaTask(e);
	}

	public void getSource(int i) {
		ctrl.getSource(i);
	}

	public void effacer() {
		ctrl.effacer();
	}

}
