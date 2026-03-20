import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Solver {

    public void resoudreNiveauxMocks(Plateau plateau, List<Location> departs, List<Location> cibles) {

        for (int i = 0; i < departs.size(); i++) {
            Location depart = departs.get(i);
            Location cible = cibles.get(i);

	    List<Direction> chemin = Chemins.trouverChemin(depart, cible, plateau);

            if (chemin == null || chemin.isEmpty()) {
                System.out.println("Aucun chemin trouvé pour l'entité " + i);
                continue;
            }

            Queue<Direction> fileDirections = new LinkedList<>(chemin);

            System.out.println("Début du trajet pour l'entité " + i);

            while (!fileDirections.isEmpty()) {
                Direction dirSuivante = fileDirections.poll();
                executerMouvement(dirSuivante);

                if (jeuEstGagne()) {
                    System.out.println("VICTOIRE ! Toutes les entités sont sur leurs cibles.");
                    return;
                }
            }
        }
        System.out.println("le jeu n'est pas gagné.");
    }


    private void executerMouvementMock(Direction dir) {
        System.out.println(" Déplacement vers le : " + dir);
    }

    private boolean jeuEstGagne() {
        return true;
    }
}
