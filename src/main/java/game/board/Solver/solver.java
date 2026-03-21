import java.util.HashSet;
import java.util.List;
import java.util.Set;
import Model.*;


public class Solver {

    private boolean jeuResolu = false;
    private Set<Long> plateauxVisites = new HashSet<>();
    private Plateau model;
    private Element joueur;
    private Piece cible;

    public Solver(Plateau model, Element joueur, Piece cible) {
        this.model = model;
        this.joueur = joueur;
	this.cible=cible;
    }

    public void resoudre() {
        if (jeuResolu) return;

        if (model.estGagne()) {
            System.out.println("Gagné ! Solution trouvée.");
            jeuResolu = true;
            return;
        }

        long ceMonde = model.getHashActuel();
        if (plateauxVisites.contains(ceMonde)) return;
        plateauxVisites.add(ceMonde);

        List<Direction> Mouvements = Chemins.trouverchemin(joueur, cible);

        for (Direction d : Mouvements) {
            Move coup = coup.setNext(joueur, d);
            if (coup != null) {
                coup.apply();
                resoudre();
                if (!jeuResolu) {
                    coup.rollback();
                }
            }
        }
    }
}
