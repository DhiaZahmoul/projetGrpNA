import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Piece {
    private Map<Direction, Piece> voisins = new HashMap<>();

    private TypeContenu contenu;

    private List<Plateau> mondesInternes = new ArrayList<>();

    public Piece(TypeContenu contenu) {
        this.contenu = contenu;
    }

    public void ajouterMondeInterne(Plateau p) {
        this.mondesInternes.add(p);
    }

    public boolean estUnPortail() {
        return !mondesInternes.isEmpty();
    }

    public Plateau getMondeInterieur() {
        if (mondesInternes.isEmpty()) return null;
        return mondesInternes.get(0);
    }

    @Override
    public String toString() {
        String base = contenu.toString();
        if (contenu == TypeContenu.BOITE) {
            if (estUnPortail()) {
                
                return "BOITE_PORTAIL #" + getMondeInterieur().getId() + "]";
            } else {
                return "BOITE_SIMPLE";
            }
        }
        return base;
    }

    public void setVoisin(Direction d, Piece p) { voisins.put(d, p); }
    public Piece getVoisin(Direction d) { return voisins.get(d); }
    public TypeContenu getContenu() { return contenu; }
    public void setContenu(TypeContenu c) { this.contenu = c; }
}
