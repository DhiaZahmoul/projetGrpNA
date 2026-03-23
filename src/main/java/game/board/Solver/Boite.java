
public class Boite implements Element {

	@Override
	public boolean isSolide(){
		return true;
	}
	@Override
	public boolean isPoussable() {
		return true;
	}
	@Override
	public boolean isOpen() {
		return false;
	}
	@Override
	public String getNom() {
		return "Boîte";
	}
	@Override
	public Piece getPieceEntree(Direction dirEntree) {
		return null;
	}

}
