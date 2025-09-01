package modele;

import java.util.*;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.collections.ObservableList;

public class Tache {
    private StringProperty nom_t = new SimpleStringProperty();
    private String descritption ;
    private Collection<Benevole> listeBenevolesChoisis;

    public Tache(String n, String desc) {
        this.descritption=desc;
        this.nom_t.set(n);
        listeBenevolesChoisis = new ArrayList<Benevole>(3);
    }
	
	public Collection<Benevole> getListeBenevolesChoisis() {
		return this.listeBenevolesChoisis;
	}
	
	public String getNom() {
		return nom_t.get();
	}
	
	public StringProperty getNomProperty() {
		return this.nom_t;
	}
	
    public String getDescription() {
        return this.descritption;
    }
    
    public void setNom(String n) {
    	this.nom_t.set(n);
    }
    
    public void setDescription(String d) {
    	this.descritption = d;
    }


    //afficher un bénévole affecté une tache

    public void afficheB() {
        this.afficheBenvolesChoisis();
    }

    private void afficheBenvolesChoisis() {
        Iterator<Benevole> it = listeBenevolesChoisis.iterator();
        while (it.hasNext()) {
            Benevole bb = it.next();
            System.out.println(bb);
        }
    }

    //ajouter un bénévole affecté à une tache

    public void ajoutBppal(Benevole b) {
        if(listeBenevolesChoisis.size() <= 3) {
        	this.ajouterBenevolesChoisis(b);
        } else {
            System.out.println("liste de taille maximale de 3");
        }
    }

    private void ajouterBenevolesChoisis(Benevole b) {
    	listeBenevolesChoisis.add(b);
    }

    //supprimer un bénévole à une tache

    public void supprimerB(Benevole b) {
    	if (listeBenevolesChoisis.contains(b)) {
    		this.supprimerBenevolesChoisis(b);
    	}
    }

    private void supprimerBenevolesChoisis(Benevole b) {
        listeBenevolesChoisis.remove(b);
    }
    
    public String toString() {
    	return this.nom_t.get();
    }

	public void setListeBenevoles(ObservableList<Benevole> listeBenevoles) {
		this.listeBenevolesChoisis.clear();
		this.listeBenevolesChoisis.addAll(listeBenevoles);
	}
}