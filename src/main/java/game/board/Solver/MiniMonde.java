public class MiniMonde implements Element {
 	private Plateau mondeInterieur;
 	
	public MiniMonde(Plateau mondeInterieur) {
 		this.mondeInterieur = mondeInterieur;
 	}
 	public Plateau getMondeInterieur() { 
		return mondeInterieur;
       	}
 	@Override 
	public boolean isSolide() { 
		return true; 
	}
 	@Override 
	public boolean isPoussable() {
	       	return true; 
	}
 	@Override 
	public boolean isOpen() { 
		return true; 
	}
 	@Override 
	public String getNom() { 
		return "Mini-Monde";
       	}
}
