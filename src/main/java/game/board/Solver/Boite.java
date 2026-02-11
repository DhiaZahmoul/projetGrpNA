public class Boite extends Element {
    private Plateau mondeInterne; // Peut être null pour une boîte classique

    public Boite(Piece p, Plateau monde) {
        super(p);
        this.mondeInterne = monde;
        if (monde != null) {
            monde.setPieceConteneur(p);
        }
    }

    public Plateau getMondeInterne() { return mondeInterne; }

    @Override
    public boolean estPoussable() {
        return true;
    }
}
