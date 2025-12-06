package ex1;

public class Employe extends Personne implements Deplacable {
	private double salaire;
	private String poste;
	int x;
	int y;

	public Employe(String nom, int age,double salaire,String poste,int x,int y) throws AgeInvalideException {
		super(nom, age);
		this.salaire=salaire;
		this.poste=poste;
		this.x=x;
		this.y=y;
		
		
		// TODO Auto-generated constructor stub
	}

	@Override
	public void deplacer(int dx, int dy) {
		System.out.println("etat init"+x+"etat init y"+y);
		x=x+dx;
		y=y+dy;
		System.out.println("etat final"+x+"etat final y"+y);
		
		
	}

	@Override
	public void afficherInfos() {
		System.out.println("nom:"+nom+"age"+age+"poste"+poste+"salaire"+salaire);
		
	}

	public double getSalaire() {
		return salaire;
	}

	public void setSalaire(double salaire) {
		this.salaire = salaire;
	}

	public String getPoste() {
		return poste;
	}

	public void setPoste(String poste) {
		this.poste = poste;
	}
	
	
	
		
	
	
	

}
