package exercice2;

public class main {

	public static void main(String[] args) {
		Dictionnaire d1= new Dictionnaire("Larousse");
		MotDico m1=new MotDico ("love","sentiment intense d'affection envers une personne");
		MotDico m2=new MotDico("hate","sentiment profond de rejet");
		MotDico m3=new MotDico("enjoyment","emotion vive et positive");
		MotDico m4=new MotDico("la haine","sentiment profond de rejet");
		d1.ajouterMot(m1);
		d1.ajouterMot(m2);
		d1.ajouterMot(m3);
		d1.listerDico();
		String ch="love";
		if(d1.chercherMot (ch)==-1) 
		 System.out.println("cette mot n'exixte pas");
		else {
			int i = d1.chercherMot (ch);
			System.out.println(ch+": "+ d1.get(i).getdefinition());}
		ch="tasnime";
		if(d1.chercherMot (ch)==-1) 
			 System.out.println("cette mot n'exixte pas");
		
	
	System.out.println( d1.nbSynonymes (m4));
	for(int j=0;j<d1.getnbmot();j++)
		if(m4.synonyme (d1.get(j)))
			d1.supprimerMot(m4.getdefinition());
	 d1.listerDico();
			 
	

}}

