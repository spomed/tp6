package ex1;

public abstract class Personne {
	protected String nom;
	protected int age;
	public Personne(String nom,int age)
	throws AgeInvalideException
	
	
	{
		this.nom=nom;
		if(age<=0 || age>=120)
			throw new AgeInvalideException("age invalide");
			
		//this.age=age;
		setAge(age);
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public abstract void afficherInfos();
	
		
	

}
