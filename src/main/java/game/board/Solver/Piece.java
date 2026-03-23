import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Piece implements Iterable<Element> {

	private Map<Direction, Piece> voisins;
	private List<Element> contenus;

	public Piece(){
		this.voisins = new HashMap<>();
		this.contenus = new ArrayList<>();
	}

	public void setVoisin(Direction dir, Piece voisine){
		this.voisins.put(dir, voisine);
	}

	public Piece getVoisin(Direction dir) {
		return this.voisins.get(dir);
	}

	public void ajouter(Element obj) {
		this.contenus.add(obj);
	}

	public void retirer(Element obj) {
		this.contenus.remove(obj);
	}

	public boolean estVide() {
 		for (Element obj : contenus) {
			if (obj.isSolide()) return false;
 		}
		return true;
 	}

	@Override
	public Iterator<Element> iterator() {
		return this.contenus.iterator();
 	}

}

