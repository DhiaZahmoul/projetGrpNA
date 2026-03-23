public class Cible implements Element {
 	
	@Override 
 	public boolean isSolide() { 
		return false; 
	}
 	@Override 
	public boolean isPoussable() { 
		return false; 
	}
 	@Override 
	public boolean isOpen() { 
		return false; 
	}
 	@Override 
	public String getNom() { 
		return "Cible"; 
	}
 	@Override 
	public Piece getPieceEntree(Direction dirEntree) { 
		return null; 
	}
}
