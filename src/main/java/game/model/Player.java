/*****
 * Very crucial file! Please avoid commiting changes here. Merge requests will not be approved.
 * Suggest changes to Coordinator or Resp. Modéle if needed.
 */
import java.util.Deque;
import java.util.ArrayDeque;
import java.util.Collection;

public class Player{


    private String name;
    private Case position;
    private Deque<Move> lastMoves;


    //Main constructor
    public Player(Case c){
        if(c==null){
            throw new NullPointerException("Case provided is null");
        }
        name= "Player1";
        position= c;
        lastMoves = new ArrayDeque<Move>();
    }

    //constructor mainly to be used for loading existing games
    public Player(String entryName, Case startingPosition,Collection<Move> c){
        if((entryName==null)||(startingPosition==null)||(c==null)){
            throw new NullPointerException("one or more of the arguments passed for constructor are null");
        }
        name = entryName;
        position = startingPosition;
        lastMoves= new ArrayDeque<Move>(c);
    }


    //Updates the position of the player based on the direction he moved in.
    //Only triggered if game engine approves the move
    public void updatePosition(Direction d){
        if(d==null){
            throw new NullPointerException("direction provided is null");
        }
        position.updateFromDirection(d);
    }

    //adds a move to the stack
    public void addLastMove(Move m){
        if(m==null){
            throw new NullPointerException("move provided is null");
        }
        lastMoves.push(m);
    }

    //only triggered when the move is approved by the game engine
    //updates the player's position and queues the move
    public void moveApproved(Move m){
        if(m==null){
            throw new NullPointerException("move provided is null");
        }

        updatePosition(m.getDirection());
        addAlastMove(m);
    }

    //pop the last move from the stack and return it
    public Move getLastMove() {
    if (lastMoves.isEmpty()) {
        return null; // or throw exception
    }
    return lastMoves.pop();
}
}