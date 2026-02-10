import java.util.ArrayList;
import java.util.List;

public class Plateau {
    private int id;
    private List<Piece> pieces = new ArrayList<>();

    public Plateau(int id) {
        this.id = id;
    }

    public void ajouterPiece(Piece p) {
        this.pieces.add(p);
    }

    public List<Piece> getPieces() {
        return pieces;
    }

    public int getId() { return id; }

    @Override
    public String toString() {
        return "Plateau #" + id + " (" + pieces.size() + " pieces)";
    }
}
