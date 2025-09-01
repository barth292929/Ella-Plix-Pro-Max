package modele;

public class LigneTacheBenevole {
    private final Tache tache;
    private final Benevole benevole;

    public LigneTacheBenevole(Tache t, Benevole b) {
        this.tache = t;
        this.benevole = b;
    }

    public String getNomTache() {
        return tache.getNom();
    }

    public String getNomBenevole() {
        return benevole.getNom();
    }

    public String getPrenomBenevole() {
        return benevole.getPrenom();
    }

    public String getMailBenevole() {
        return benevole.getContact();
    }
}
