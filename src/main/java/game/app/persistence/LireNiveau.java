


import java.io.BufferedReader;
import java.io.FileReader;


/**
 * Cette class servira a lire un fichier de niveau et renvoit un plateau 
 * 
 * Legende: 
 * @  = joueur
 * #  = mur
 * $  = boite
 * .  = cible
 * *  = boite sur une cible
 * +  = joueur sur une cible
 * " " = case vide 
 */

public class LireNiveau {
 
    public Plateau lire(String cheminfich) {
 
        try {
            BufferedReader li = new BufferedReader(new FileReader(cheminfich)); // lire le fichier
 
            // On va lire la première ligne qui contient le nom et la taille de la grille
            String ligne1 = li.readLine();
            String[] c = ligne1.split(" ");
            String nom = c[0];              
            int taille = Integer.parseInt(c[1]);  
 
            // Maintenant on va créer un plateau vide
            Plateau plateau = new Plateau(1); // (id = 1)
 
            // Variable pour stocker la pièce où se trouve le joueur
            Piece joueur_p = null;
 
            // Maintenant on va lire les lignes de la grille
            for (int i = 0; i < taille; i++) {
                String ligne = li.readLine();
 
                for (int j = 0; j < taille; j++) {
                    char car = ligne.charAt(j);
 
                    Location loc_po = new Location(j, i); // on crée une location pour cette position
 
                    // On détermine le type de la pièce
                    TypeFixe typee = determinerType(car);
 
                    // Et maintenant on crée la pièce avec son type et sa position
                    Piece piece = new Piece(loc_po, plateau, typee);
 
                    plateau.ajouterPiece(piece); // on ajoute la pièce dans le plateau
 
                    // Ici, on va vérifier si c'est le joueur
                    if (car == '@' || car == '+') {
                        joueur_p = piece; // donc on stocke la pièce du joueur
                    }
 
                    // On vérifie si c'est une boîte
                    else if (car == '$' || car == '*') {
                        Boite boite = new Boite(piece, null);  // on la crée
                    }
                }
            }
 
            Joueur joueur = null;
            if (joueur_p != null) {  // on vérifie si on a trouvé '@' ou '+'
                joueur = new Joueur(joueur_p); // donc on crée le joueur sur cette pièce
            }
 
            li.close();
            System.out.println("NIVEAU : " + nom + " est chargé avec succès !");
            
            return plateau;  // retourner le plateau
 
        } catch (Exception e) {
            System.out.println("Une erreur est survenue lors de la lecture du fichier : " + e.getMessage());
            return null;  // retourner null si erreur
        }
    }
 
   
   
    //methode accessible que dans cette classe , elle nous permettra de verifier si la piece est un mur ou vide ou cible
    private TypeFixe determinerType(char c) {  
       
        // verifier si c'est un mur
        if (c == '#') {
            return TypeFixe.MUR;  // retourne le type MUR
        } 
        
        
        // si c == '.' , retourne case cible vide
        // si c == '*' ,retourne boite sur cible
        // si c == '+' ,retourne joueur sur cible
 
        if (c == '.' || c == '*' || c == '+') {
             return TypeFixe.CIBLE;
        }

        
        return TypeFixe.VIDE; //sinon c'et vide 

        
    }  

}