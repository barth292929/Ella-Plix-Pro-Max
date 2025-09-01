package vue;

import java.io.File;
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import modele.Benevole;
import modele.Tache;

public class FenModifTask extends Stage {
	
    private CtrlModifTask ctrl;

    public FenModifTask() {
        this.setTitle("Modification d'une Tache");
        this.setResizable(false);
        Scene laScene = new Scene(creerSceneGraph());
        this.setScene(laScene);
        Platform.runLater(() -> this.sizeToScene());
    }

    private Pane creerSceneGraph() {
        File fichier = new File("./bin/modifTask.fxml");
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
    
	public void setEvenement(Tache t) {
		ctrl.setEvenement(t);
	}

	public void ajouterBenevoleModifTask(Benevole e) {
		ctrl.ajouterBenevoleModifTask(e);
		
	}

}
