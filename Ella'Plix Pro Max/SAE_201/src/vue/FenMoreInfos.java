package vue;

import java.io.File;
import java.io.IOException;

import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import modele.Evenement;

public class FenMoreInfos extends Stage {
    private CtrlMoreInfos ctrl;

    public FenMoreInfos() {
        this.setTitle("Détail des évènements");
        this.setResizable(false);
        Scene laScene = new Scene(creerSceneGraph());
        this.setScene(laScene);
        Platform.runLater(() -> this.sizeToScene());
    }

    private Pane creerSceneGraph() {
        File fichier = new File("./bin/moreInfos.fxml");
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
        if (ctrl != null) {
            ctrl.setEvenement(e);
        }
    }
}
