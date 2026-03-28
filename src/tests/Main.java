import java.util.Stack;

public class Main {

    static void printState(Plateau map, String label) {
        Location loc = map.getPlayerPosition();
        System.out.println("[" + label + "] Player at " + loc);
    }

    public static void main(String[] args) {

        // ============================================================
        // BUILD OUTER WORLD (6 pieces in a row)
        // (0,0) player | (1,0) empty | (2,0) box | (3,0) empty | (4,0) MiniMonde | (5,0) empty
        // ============================================================
        Plateau outerWorld = new Plateau();

        Piece p0 = new Piece(); // player
        Piece p1 = new Piece(); // empty
        Piece p2 = new Piece(); // box
        Piece p3 = new Piece(); // empty
        Piece p4 = new Piece(); // MiniMonde
        Piece p5 = new Piece(); // empty

        Location l0 = new Location(0, 0);
        Location l1 = new Location(1, 0);
        Location l2 = new Location(2, 0);
        Location l3 = new Location(3, 0);
        Location l4 = new Location(4, 0);
        Location l5 = new Location(5, 0);

        outerWorld.ajouterPiece(l0, p0);
        outerWorld.ajouterPiece(l1, p1);
        outerWorld.ajouterPiece(l2, p2);
        outerWorld.ajouterPiece(l3, p3);
        outerWorld.ajouterPiece(l4, p4);
        outerWorld.ajouterPiece(l5, p5);

        // Link neighbors
        p0.setVoisin(Direction.DROITE, p1);
        p1.setVoisin(Direction.GAUCHE, p0); p1.setVoisin(Direction.DROITE, p2);
        p2.setVoisin(Direction.GAUCHE, p1); p2.setVoisin(Direction.DROITE, p3);
        p3.setVoisin(Direction.GAUCHE, p2); p3.setVoisin(Direction.DROITE, p4);
        p4.setVoisin(Direction.GAUCHE, p3); p4.setVoisin(Direction.DROITE, p5);
        p5.setVoisin(Direction.GAUCHE, p4);

        // ============================================================
        // BUILD INNER WORLD (2 pieces in a row)
        // (0,0) entry | (1,0) empty
        // ============================================================
        Plateau innerWorld = new Plateau();

        Piece inner0 = new Piece(); // entry
        Piece inner1 = new Piece(); // empty

        Location il0 = new Location(0, 0);
        Location il1 = new Location(1, 0);

        innerWorld.ajouterPiece(il0, inner0);
        innerWorld.ajouterPiece(il1, inner1);

        inner0.setVoisin(Direction.DROITE, inner1);
        inner1.setVoisin(Direction.GAUCHE, inner0);

        // ============================================================
        // CREATE MiniMonde — requires (innerWorld, outerWorld)
        // Entry from DROITE → lands at inner0
        // ============================================================
        MiniMonde mini = new MiniMonde(innerWorld, outerWorld);
        mini.setEntryPoint(Direction.DROITE, inner0);

        // ============================================================
        // PLACE ELEMENTS
        // ============================================================
        Joueur joueur = new Joueur();
        p0.setOccupant(joueur);

        Boite box = new Boite();
        p2.setOccupant(box);

        p4.setOccupant(mini);

        // ============================================================
        // SET PLAYER POSITION AND CREATE GAME
        // ============================================================
        outerWorld.setPlayerPosition(l0);
        Game game = new Game(joueur, outerWorld);

        System.out.println("=== INITIAL STATE ===");
        printState(outerWorld, "Start"); // (0,0)

        // ============================================================
        // TEST 1: SIMPLE — (0,0) → (1,0)
        // ============================================================
        System.out.println("\n=== TEST 1: SIMPLE ===");
        Move simple = new Move(Direction.DROITE, TypeMouvement.SIMPLE);
        System.out.println("Applied: " + game.apply(simple));
        printState(game.getMap(), "After SIMPLE"); // (1,0)

        // ============================================================
        // TEST 2: BOXMOVED — player at (1,0) pushes box from (2,0) to (3,0)
        // ============================================================
        System.out.println("\n=== TEST 2: BOXMOVED ===");
        Move boxMove = new Move(Direction.DROITE, TypeMouvement.BOXMOVED);
        System.out.println("Applied: " + game.apply(boxMove));
        printState(game.getMap(), "After BOXMOVED"); // (2,0), box at (3,0)
        System.out.println("Box at p3: " + (p3.getOccupant() == box));

        // ============================================================
        // TEST 3: move player to (3,0) — but box is there, move to adj first
        // Player is at (2,0), MiniMonde is at (4,0)
        // (5,0) is free so MiniMonde would be pushed — block it first
        // ============================================================
        System.out.println("\n=== TEST 3: WORLDENTRY ===");

        // Block p5 so MiniMonde can't be pushed
        Boite blocker = new Boite();
        p5.setOccupant(blocker);

        // Player at (2,0), needs to reach (3,0) to be adjacent to MiniMonde at (4,0)
        // But box is at (3,0) — push it would need (4,0) free, but MiniMonde is there
        // So move player GAUCHE back to (1,0), then we need another path
        // Simpler: manually place player at (3,0) for this test
        p2.setOccupant(null);
        p3.setOccupant(null); // clear box from p3 temporarily
        p3.setOccupant(joueur);
        game.getMap().setPlayerPosition(l3);

        Move worldEntry = new Move(Direction.DROITE, TypeMouvement.WORLDENTRY);
        System.out.println("Applied: " + game.apply(worldEntry));
        printState(game.getMap(), "After WORLDENTRY"); // inner (0,0)
        System.out.println("Now in inner world: " + (game.getMap() == innerWorld));

        // ============================================================
        // TEST 4: SIMPLE inside MiniMonde — inner(0,0) → inner(1,0)
        // ============================================================
        System.out.println("\n=== TEST 4: SIMPLE inside MiniMonde ===");
        Move innerSimple = new Move(Direction.DROITE, TypeMouvement.SIMPLE);
        System.out.println("Applied: " + game.apply(innerSimple));
        printState(game.getMap(), "After inner SIMPLE"); // inner (1,0)

        // ============================================================
        // TEST 5: WORLDLEAVE — exit GAUCHE
        // worldStack has ctx: outerWorld, containerPiece = p4
        // p4.getVoisin(GAUCHE) = p3, which we cleared — should be free
        // Player must be at inner(0,0) to exit, move back first
        // ============================================================
        System.out.println("\n=== TEST 5: WORLDLEAVE ===");
        Move backInner = new Move(Direction.GAUCHE, TypeMouvement.SIMPLE);
        game.apply(backInner); // inner(1,0) → inner(0,0)

        Move worldLeave = new Move(Direction.GAUCHE, TypeMouvement.WORLDLEAVE);
        System.out.println("Applied: " + game.apply(worldLeave));
        printState(game.getMap(), "After WORLDLEAVE"); // outer (3,0)
        System.out.println("Back in outer world: " + (game.getMap() == outerWorld));

        // ============================================================
        // TEST 6: ROLLBACK WORLDLEAVE — back inside MiniMonde
        // ============================================================
        System.out.println("\n=== TEST 6: ROLLBACK WORLDLEAVE ===");
        game.rollback();
        printState(game.getMap(), "After rollback"); // inner (0,0)
        System.out.println("Back in inner world: " + (game.getMap() == innerWorld));

        // ============================================================
        // TEST 7: ROLLBACK inner SIMPLE
        // ============================================================
        System.out.println("\n=== TEST 7: ROLLBACK inner SIMPLE ===");
        game.rollback(); // undo backInner
        game.rollback(); // undo innerSimple
        printState(game.getMap(), "After rollback inner SIMPLE"); // inner (0,0)

        // ============================================================
        // TEST 8: ROLLBACK WORLDENTRY
        // ============================================================
        System.out.println("\n=== TEST 8: ROLLBACK WORLDENTRY ===");
        game.rollback();
        printState(game.getMap(), "After rollback WORLDENTRY"); // outer (3,0)
        System.out.println("Back in outer world: " + (game.getMap() == outerWorld));
    }
}