package vue;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import modele.Donnees;
import modele.Evenement;
import controleur.Principale;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class CtrlListeEvent {

    @FXML
    private Button bnAjouterListeEvent;

    @FXML
    private Button bnDetailsListeEvent;

    @FXML
    private Button bnFermerListeEvent;

    @FXML
    private Button bnModifierListeEvent;

    @FXML
    private Button bnSupprimerListeEvent;

    @FXML
    private ListView<Evenement> lvListeEvent;

    @FXML
    private ChoiceBox<String> menuTriListeEvent;
    
    private ObservableList<Evenement> listeEvenements;
    private ObservableList<Evenement> listeFiltree; 

    @FXML
    void initialize() {
    	listeEvenements = FXCollections.observableArrayList();
    	listeEvenements.setAll(Donnees.getLesGalas());
    	listeEvenements.addAll(Donnees.getLesSoirees());

        listeFiltree = FXCollections.observableArrayList(listeEvenements);
        lvListeEvent.setItems(listeFiltree);

        Set<String> saisons = new HashSet<>();
        for (Evenement e : listeEvenements) {
            saisons.add(e.getSaison());
        }

        ObservableList<String> options = FXCollections.observableArrayList();
        options.add("Toutes");
        options.addAll(saisons.stream().sorted().collect(Collectors.toList()));
        menuTriListeEvent.setItems(options);
        menuTriListeEvent.setValue("Toutes");

        menuTriListeEvent.setOnAction(e -> filtrerParSaison());
        
        bnDetailsListeEvent.disableProperty().bind(lvListeEvent.getSelectionModel().selectedItemProperty().isNull());
        bnModifierListeEvent.disableProperty().bind(lvListeEvent.getSelectionModel().selectedItemProperty().isNull());
        bnSupprimerListeEvent.disableProperty().bind(lvListeEvent.getSelectionModel().selectedItemProperty().isNull());
    }

    private void filtrerParSaison() {
        String saisonChoisie = menuTriListeEvent.getValue();

        if (saisonChoisie.equals("Toutes")) {
            listeFiltree.setAll(listeEvenements);
        } else {
            listeFiltree.setAll(
                listeEvenements.stream()
                    .filter(e -> e.getSaison().equals(saisonChoisie))
                    .collect(Collectors.toList())
            );
        }
    }
    
    @FXML
    void clicAjouterListeEvent(MouseEvent event) {
    	Principale.lancerAjoutEvent();
    }

    @FXML
    void clicDetailsListeEvent(MouseEvent event) {
        Evenement selection = lvListeEvent.getSelectionModel().getSelectedItem();
        if (selection != null) {
            Principale.lancerDetailEvent(selection);
        }
    }

    @FXML
    void clicFermerListeEvent(MouseEvent event) {
    	Principale.fermerAppli();
    }

    @FXML
    void clicModifierListeEvent(MouseEvent event) {
        Evenement selection = lvListeEvent.getSelectionModel().getSelectedItem();
        if (selection != null) {
            Principale.lancerModifEvent(selection);
        }
    }

    @FXML
    void clicSupprimerListeEvent(MouseEvent event) {
        Evenement selection = lvListeEvent.getSelectionModel().getSelectedItem();
        if (selection != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirmation de suppression");
            confirmation.setHeaderText("Voulez-vous vraiment supprimer l’événement suivant ?");
            confirmation.setContentText(selection.getNom());

            Optional<ButtonType> resultat = confirmation.showAndWait();

            if (resultat.isPresent() && resultat.get() == ButtonType.OK) {
                listeEvenements.remove(selection);
                Donnees.getLesGalas().remove(selection);
                Donnees.getLesSoirees().remove(selection);
                filtrerParSaison();
            }
        }
    }

    @FXML
    void clicTriListeEvent(MouseEvent event) {
    	filtrerParSaison();
    }
    
    public void rafraichirListe() {
        listeEvenements.setAll(Donnees.getLesGalas());
        listeEvenements.addAll(Donnees.getLesSoirees());
        filtrerParSaison(); // pour respecter le filtre actif
    }
    
}