import java.util.*;

public class Chemins {

    static class Noeud {
        Location loc;
        Noeud parent;
        int g;
        int f;

        public Noeud(Location loc, Noeud parent, int g, int f) {
            this.loc = loc;
            this.parent = parent;
            this.g = g;
            this.f = f;
        }
    }

    public static List<Direction> trouverChemin(Location depart, Location arrivee, Plateau plateau) {

        List<Noeud> ouverts = new ArrayList<>();
        Set<Location> fermes = new HashSet<>();

        ouverts.add(new Noeud(depart, null, 0, 0));

        while (!ouverts.isEmpty()) {

            Noeud courant = ouverts.remove(0);

            if (courant.loc.equals(arrivee)) {
                return reconstruire(courant);
            }

            fermes.add(courant.loc);

            Piece piece = plateau.getPieceAt(courant.loc);
            if (piece == null) continue;

            for (Direction d : Direction.values()) {
                Piece voisin = piece.getVoisin(d);
                if (voisin == null || !voisin.estLibre()) continue;

                Location locVoisin = voisin.getLocation();
                if (fermes.contains(locVoisin)) continue;

                Noeud n = new Noeud(locVoisin, courant, courant.g + 1, 0);
                ouverts.add(n);
            }
        }

        return null;
    }

    public static List<Direction> reconstruire(Noeud n) {
        List<Direction> dirs = new ArrayList<>();

        while (n.parent != null) {
            Location a = n.parent.loc;
            Location b = n.loc;

            // fixed: use French direction names matching the enum
            if (b.getX() == a.getX() + 1)      dirs.add(0, Direction.DROITE);
            else if (b.getX() == a.getX() - 1) dirs.add(0, Direction.GAUCHE);
            else if (b.getY() == a.getY() + 1) dirs.add(0, Direction.BAS);
            else if (b.getY() == a.getY() - 1) dirs.add(0, Direction.HAUT);

            n = n.parent;
        }

        return dirs;
    }
}
