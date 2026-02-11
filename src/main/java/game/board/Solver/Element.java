public abstract class Element {
    protected Piece position;

    public Element(Piece position) {
        if (position == null) {
            throw new NullPointerException("La position fournie est nulle");
        }
        this.position = position;
        this.position.setOccupant(this);
    }

    public void setPosition(Piece nouvellePosition) {
        if (nouvellePosition == null) {
            throw new NullPointerException("La nouvelle position fournie est nulle");
        }
        if (this.position != null) {
            this.position.setOccupant(null);
        }
        this.position = nouvellePosition;
        this.position.setOccupant(this);
    }
    public Piece getPosition() {
        return this.position;
    }
    public abstract boolean estPoussable();
}
