public class Joueur extends Element {
    public Joueur(Piece p) {
        super(p);
    }

    @Override
    public boolean estPoussable() {
        return false; // Le joueur n'est jamais poussé par une boîte
    }
}
