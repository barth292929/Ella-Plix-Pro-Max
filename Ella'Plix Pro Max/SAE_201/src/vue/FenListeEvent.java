package vue;

import java.io.File;
import java.io.IOException;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

public class FenListeEvent extends Stage {
    private CtrlListeEvent ctrl;
    
	public FenListeEvent() {
		this.setTitle("Liste des évènements");
		this.setResizable(false);
		Scene laScene = new Scene(creerSceneGraph());
		this.setScene(laScene);
		Platform.runLater(() -> this.sizeToScene());
	}

	private Pane creerSceneGraph()  {
        File fichier = new File("./bin/listeEvent.fxml");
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

	public void rafraichirListe() {
		ctrl.rafraichirListe();
	}
}
