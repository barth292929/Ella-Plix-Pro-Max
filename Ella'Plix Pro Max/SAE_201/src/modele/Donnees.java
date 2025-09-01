package modele;

import java.time.LocalDate;

import controleur.Principale;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Donnees {
	static private ObservableList<Benevole> lesBenevoles = FXCollections.observableArrayList();
	static private ObservableList<Tache> lesTaches = FXCollections.observableArrayList();
	static private ObservableList<Sponsors> lesSponsors = FXCollections.observableArrayList();
	static private ObservableList<Gala> lesGalas = FXCollections.observableArrayList();
	static private ObservableList<SoireeDansante> lesSoirees = FXCollections.observableArrayList();
	static private ObservableList<Salle> lesSalles = FXCollections.observableArrayList();

	static public void chargementDonnees(){
		lesSalles.add(new Salle("Bégonia","6 rue Jeanne d'Arc"));
		lesSalles.add(new Salle("Rose","17 rue du Général"));
		lesSalles.add(new Salle("Camélia","9 rue de la Résistance"));
		lesSalles.add(new Salle("Glycine","1 Avenue viande"));
		lesSalles.add(new Salle("Hortensia","30 rue Branly"));
		
		lesSponsors.add(new Sponsors("Samsung"));
		lesSponsors.add(new Sponsors("NavalGroup"));
		lesSponsors.add(new Sponsors("IUT Lannion"));
		lesSponsors.add(new Sponsors("Thalès"));
		lesSponsors.add(new Sponsors("krys"));
		lesSponsors.add(new Sponsors("LVMH"));
		
		lesBenevoles.add(new Benevole("BRIAC","Etienne","etienne.briac@gmail.com"));
		lesBenevoles.add(new Benevole("LEFLOCH","Odette","od.lefloch@gmail.com"));
		lesBenevoles.add(new Benevole("MART","Claude","clauclau.ma@gmail.com"));
		lesBenevoles.add(new Benevole("QUERE","Maxime","maxime.quere@gmail.com"));
		lesBenevoles.add(new Benevole("LEGOFF","Louanne","legoff.lou@gmail.com"));
		lesBenevoles.add(new Benevole("LOPEZ","Marie","marie.lopez1@gmail.com"));
		lesBenevoles.add(new Benevole("JEZEQUIEL","Salomé","slm.jeze@gmail.com"));
		lesBenevoles.add(new Benevole("GAUTHIER","Marin","at.marin@gmail.com"));
		lesBenevoles.add(new Benevole("COURIC","Dylan","dylan.couric@gmail.com"));
		lesBenevoles.add(new Benevole("LEROY","Amandine","amandine.leroy@gmail.com"));
		lesBenevoles.add(new Benevole("GOURIER","Ulysse","aquaduck@gmail.com"));
		lesBenevoles.add(new Benevole("LALLONDE","Héléna","lalo.lalo1@gmail.com"));
		lesBenevoles.add(new Benevole("COURTIS","Julien","jujulien2958@gmail.com"));
		lesBenevoles.add(new Benevole("BRIZOU","Emma","emmaaa.br@gmail.com"));
		
		lesTaches.add(new Tache("Accueil", "Gérer les entrées/sorties et accueillir les invités"));
		lesTaches.add(new Tache("Boissons", "Vendre et Servir des raffraichissements aux invités"));
		
		lesSoirees.add(new SoireeDansante("On the DanceFloor","2022",LocalDate.of(2022, 2, 9),"12"));
		lesSoirees.add(new SoireeDansante("Move Your Body","2023",LocalDate.of(2023, 6, 2),"25"));
		lesSoirees.add(new SoireeDansante("On the DanceFloor 2","2023",LocalDate.of(2023, 6, 17),"12"));
		
		lesSoirees.get(0).ajouterTache(lesTaches.get(0));
		lesSoirees.get(0).ajouterTache(lesTaches.get(1));
		
		lesSoirees.get(1).ajouterTache(lesTaches.get(0));
		lesSoirees.get(1).ajouterTache(lesTaches.get(1));
		
		lesSoirees.get(2).ajouterTache(lesTaches.get(0));
		lesSoirees.get(2).ajouterTache(lesTaches.get(1));
		
		lesGalas.add(new Gala("Gala de fin d'année 2022", "2022", LocalDate.of(2022, 8, 22), "30"));
		lesGalas.add(new Gala("Gala de fin d'année 2023", "2023", LocalDate.of(2023, 8, 22), "35"));
		lesGalas.add(new Gala("Gala de fin d'année 2024", "2024", LocalDate.of(2024, 8, 22), "32"));
		
		lesGalas.get(0).ajouterTache(lesTaches.get(0));
		lesGalas.get(0).ajouterTache(lesTaches.get(1));
		
		lesGalas.get(1).ajouterTache(lesTaches.get(0));
		lesGalas.get(1).ajouterTache(lesTaches.get(1));
		
		lesGalas.get(2).ajouterTache(lesTaches.get(0));
		lesGalas.get(2).ajouterTache(lesTaches.get(1));
		
		lesSoirees.get(0).choisirSalle(lesSalles.get(0));
		lesSoirees.get(1).choisirSalle(lesSalles.get(2));
		lesSoirees.get(2).choisirSalle(lesSalles.get(1));
		
		lesSoirees.get(0).ajouterSponsor(lesSponsors.get(4));
		lesSoirees.get(1).ajouterSponsor(lesSponsors.get(1));
		lesSoirees.get(2).ajouterSponsor(lesSponsors.get(0));
		lesSoirees.get(0).getTachesEvent();
	}
	
	public static ObservableList<Gala> getLesGalas() {
	    return lesGalas;
	}

	public static ObservableList<SoireeDansante> getLesSoirees() {
	    return lesSoirees;
	}
	
	//méthode pour accéder au Listes : 
		static public ObservableList<Sponsors> getListeSponsors() {
			return lesSponsors;
		}
		
		static public ObservableList<Salle> getListeSalles() {
			return lesSalles;
		}
		
		static public ObservableList<Benevole> getListeBenevoles() {
			return lesBenevoles;
		}
		
		
		//méthodes de mise à jour des listes
		static public void ajouterBenevole(Benevole e) {
			lesBenevoles.add(e);
		}
		
		static public void supprimerBenevole(Benevole e) {
			boolean trouve = false ;
			int i=0;
			
			while(!trouve && i<lesBenevoles.size()) {
				if(lesBenevoles.get(i).equals(e)) {
					lesBenevoles.remove(i);
					trouve=true;
				}
				i++;
			}
		}
		
		static public void modifBenevole(Benevole e) {
			boolean trouve = false ;
			int i=0;
			
			while(!trouve && i<lesBenevoles.size()) {
				if(lesBenevoles.get(i).equals(e)) {
					lesBenevoles.set(i, e);
					trouve=true;
				}
				i++;
			}
		}

		public static void modifierEvenement(Evenement e_temp) {
		    for (int i = 0; i < lesGalas.size(); i++) {
		        if (lesGalas.get(i).getId().equals(e_temp.getId())) {
		            lesGalas.set(i, (Gala) e_temp);
		            return;
		        }
		    }

		    for (int i = 0; i < lesSoirees.size(); i++) {
		        if (lesSoirees.get(i).getId().equals(e_temp.getId())) {
		            lesSoirees.set(i, (SoireeDansante) e_temp);
		            return;
		        }
		    }
		}
		
		static public void ajouterGala(Gala e) {
			lesGalas.add(e);
			Principale.rafraichirListe();
		}
		
		static public void ajouterSA(SoireeDansante e) {
			lesSoirees.add(e);
			Principale.rafraichirListe();
		}
}

