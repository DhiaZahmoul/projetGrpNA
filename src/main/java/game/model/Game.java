public class Game{

    private Player player;
    private Plateau map;

    public Game(Player player, Plateau map){
        this.player = player;
        this.map = map;
    }
    
    public void start(){
        System.out.println("Le jeu a commencé !");
    }
    
    public void end(){
    	System.out.println("Le jeu a terminé !");
    }
    
    public void loadNewWorld(Plateau p){
    	if(p == null){
    		throws new NullPointerException("Le Plateau n'existe pas zebi");
    	}
    	
    	this.map = p;
    }
    
    public void solve(){
    	if(map.isCompleted()){ 
    		System.out.println("Le plateau est résolu");
    		return;
    	}else{
    		System.out.println("Le plateau n'est pas résolu");
    	}
    }
    
    public String hint(){
    	if(map.isCompleted()){
    		return "Le plateau est déjà complet";
    	}
    		return "Il y a aucun indice dispo";
    }
    
    public Plateau loadWorldFromFile(String filename){
    	if(filename == null){
    		throws new NullPointerException("il n'existe pas");
    	}
    	
    	System.out.println("Importation du plateau depuis le fichier : " + filename);
    	
    	return null;
    }
