package exercice1;

public class CalculMoyenne {

	public static void main(String[] args) {
		float[] noteCtrl=new float[10];
		float[] noteExamen = new float[10];
		System.out.println("remplire le tableau de note examen");
		Tab.remplir(noteExamen);
		System.out.println("remplire le tableau de note Ctrl");
		Tab.remplir(noteCtrl);
		System.out.println(" le tableau de note examen");
		Tab.affiche(noteExamen);
		System.out.println(" le tableau de note Ctrl");
		Tab.affiche(noteCtrl);
		float[] R=Tab.additionner(noteCtrl,Tab.produit(2, noteExamen));
		System.out.println(" le tableau de moyenne");
		Tab.affiche( R);
		float s=Tab.somme_element(R);
		System.out.println("la moyenne de classe est :  "+s/10);
		float[] t3=Tab.additionner(1.5, R);
		System.out.println(" le tableau de mayenne apres les bonus");
		Tab.affiche(t3);
	}

}
