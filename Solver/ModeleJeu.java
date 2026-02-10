public class ModeleJeu {
    
    private Piece pieceDuJoueur;

    public void setPieceJoueur(Piece p) {
        this.pieceDuJoueur = p;
        p.setContenu(TypeContenu.JOUEUR);
    }

    private boolean verifierDeplacement(Piece actuelle, Direction dir) {
        Piece voisin = actuelle.getVoisin(dir);

        if (voisin == null) return false;

        if (voisin.getContenu() == TypeContenu.VIDE) return true;

        if (voisin.getContenu() == TypeContenu.MUR) return false;

        if (voisin.getContenu() == TypeContenu.BOITE) {
            return verifierDeplacement(voisin, dir);
        }

        return false;
    }

    private void effectuerDeplacement(Piece actuelle, Direction dir) {
        Piece voisin = actuelle.getVoisin(dir);

        if (voisin.getContenu() != TypeContenu.VIDE) {
            effectuerDeplacement(voisin, dir);
        }
        voisin.setContenu(actuelle.getContenu());
        actuelle.setContenu(TypeContenu.VIDE);

        if (voisin.getContenu() == TypeContenu.JOUEUR) {
            this.pieceDuJoueur = voisin;
            
        }
    }

    public boolean deplacer(Direction dir) {
        Piece voisine = pieceDuJoueur.getVoisin(dir);

        if (voisine == null) return false;

        if (voisine.getContenu() == TypeContenu.BOITE) {
            
            if (voisine.estUnPortail()) {
                entrerDansLeMonde(voisine); 
                return true; 
            }
            
            else {
                if (verifierDeplacement(pieceDuJoueur, dir)) {
                    effectuerDeplacement(pieceDuJoueur, dir);
                    return true;
                }
            }
        }

        else if (verifierDeplacement(pieceDuJoueur, dir)) {
            effectuerDeplacement(pieceDuJoueur, dir);
            return true;
        }

        return false; 
    }

    private void entrerDansLeMonde(Piece boitePortail) {
        Plateau mondeCible = boitePortail.getMondeInterieur();
        
        Piece pointEntree = trouverPointEntree(mondeCible);

        if (pointEntree != null) {
            System.out.println("Entrée dans le Plateau " + mondeCible.getId());
            
            this.pieceDuJoueur.setContenu(TypeContenu.VIDE);
            
            pointEntree.setContenu(TypeContenu.JOUEUR);
            this.pieceDuJoueur = pointEntree;
        }
    }

    private Piece trouverPointEntree(Plateau p) {
        for (Piece piece : p.getPieces()) {
            if (piece.getContenu() == TypeContenu.VIDE) {
                return piece;
            }
        }
        return null; 
    }
}
