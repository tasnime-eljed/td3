package exercice1;
import java.util.Scanner;

public class Tab {
	static final int NMAX=40;
	
	public static void remplir(float t[]) {
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<t.length;i++) {
			System.out.println("donner la valeur de t[ "+ (i+1) +"] : ");
			 t[i]= sc.nextInt();
		
		}
		
	}
	public static float somme_element(float t[]) {
		float s=0;
		for(int i=0;i<t.length;i++) {
			s+=t[i];
		}
		return s;
		}
	
	
	public static float[] additionner(float t1[], float t2[]) {
		float t3[] = new float[t1.length];
		if(t1.length==t2.length) {
			for(int i=0;i<t1.length;i++) {
				t3[i]=t1[i]+t2[i];		
		    }
	       return t3;
	}else
		System.out.println("les deux tableau n'a pas le meme length");
		return null;
	}
	
	
	
	
	public static float[] produit(float x, float t[]) {
		float t3[] = new float[t.length];
			for(int i=0;i<t.length;i++) {
				t3[i]=t[i]*x;		
		    }
	       return t3;	
}
	public static void affiche(float t[]) {
		for(int i=0;i<t.length;i++) {
			System.out.println("t["+i+"] = "+t[i]);
		}
	}

	public static float[] additionner(double x, float t[]) {
		float t3[] = new float[t.length];
			for(int i=0;i<t.length;i++) {
				t3[i]=(float)(t[i]+x);		
		    }
	       return t3;	
}
	
}