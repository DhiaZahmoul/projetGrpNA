import java.io.BufferedWriter;
import java.io.FileWriter;

/**
 * Cette classe servira à écrire un niveau du jeu dans un fichier
 * Elle fait l'inverse de la classe LireNiveau, donc elle prend une grille et la sauvegarde dans un fichier texte
 */


public class EcritNiveau {

    
    public void ecrire(String nom, int taille, char[][] grille, String cheminfich) {

        try {
            BufferedWriter ecrire = new BufferedWriter(new FileWriter(cheminfich));

            ecrire.write(nom + " " + taille); // cette ligne permettra d'ecrire la premiere ligne : le nom et la taille 
            ecrire.newLine(); // retourner à la ligne

            // ici on va ecrire la grille ligne par ligne
            for (int i = 0; i < taille; i++) {
                for (int j = 0; j < taille; j++) {
                    ecrire.write(grille[i][j]);
                }
                ecrire.newLine(); // retourner à la ligne 
            }

            ecrire.close();
            System.out.println("Niveau '" + nom + "' sauvegardé avec succès !");

        } catch (Exception e) {
            System.out.println("Une erreur est survenue lors de l'écriture du fichier : " + e.getMessage());
        }
    }
}