import java.util.HashMap;
import java.util.Map;

public class Plateau {

 private Map<Location, Piece> grille;

	public Plateau() {
		this.grille = new HashMap<>();
	}

	public void ajouterPiece(Location loc, Piece piece) {
		this.grille.put(loc, piece);
	}
	public Piece getPieceAt(Location loc) {
		return this.grille.get(loc);
	}

}
