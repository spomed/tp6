package ex1;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			Employe p2 =new Employe("sami",130,1000,"dev",1,0);
			p2.afficherInfos();
			p2.deplacer(2, 1);
			
			Employe p1 =new Employe("Ali",30,1000,"dev",1,0);
			p1.afficherInfos();
			p1.deplacer(2, 1);
		} catch (AgeInvalideException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
			System.out.println(e.getMessage());
		}

	}

}
