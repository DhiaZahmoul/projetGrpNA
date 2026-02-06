/******
 * Core file! 
 * Please avoid commiting changes here.
 * subsequent merge requests will likely not be approved.
 *****/

public class Move{
    private Direction direction;
    private Case previousCase;
    private boolean boxMoved;


    public Move(Direction d){
        if(d==null){
            throw new NUllPointerException('direction Pointer provided is null');
        }
        direction = d;
    }
    public setPreviousCase(Case c){
        if(c== null){
            throw NUllPointerException('previous case provided is null')
        }
        previousCase= c;
    }

    public setBoxMoved(boolean b){
        if(b==null){
            throw new NUllPointerException("boolean provided for boxMoved is null");
        }
        boxMoved=b;
    }
    public Direction getDirection(){
        return direction;
    }
    public getPreviousCase(){

        return previousCase;
    }

    public boolean hasBoxMoved(){
        return boxMoved;
    }

}