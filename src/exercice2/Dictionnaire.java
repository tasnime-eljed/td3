package exercice2;

public class Dictionnaire {
	private int nbMots;
	private MotDico  dico[] ;
	private String nom;
	
	public Dictionnaire(String nom) {
		this.dico=new MotDico[5];
		this.nom=nom;
		this.nbMots=0;
	}
	public int getnbmot() {
		return this.nbMots;
	}
	public  void ajouterMot(MotDico m) {
		dico[nbMots]=m;
		nbMots++;
	}
	public void supprimerMot(String ch) {
		for(int i=0;i<nbMots;i++) 
			if(dico[i].getdefinition().equals(ch)) {
				for(int j=i;j<nbMots-1;j++) {
					dico[j]=dico[j+1];
				}
					dico[nbMots-1]=null;
					nbMots--;
					break;	
			}
	}
	
	public int chercherMot (String ch) {
		for(int i=0;i<nbMots;i++) {
			if(dico[i].getmot().equals(ch)) {
				return i;
			}
		}
		return -1;
	}
	
	public void listerDico() {
		if(nbMots==0) {
			System.out.println("le dictionnaire est vide");
		}
		else
			for(int i=0;i<nbMots;i++) {
				System.out.println("le mot numero "+i+" est : "+dico[i].getmot()+" et leurs definition = "+dico[i].getdefinition()+" .");
			}
	}
	
	public int nbSynonymes (MotDico m) {
		int nb=0;
		for(int i=0 ; i<nbMots;i++) {
			if(dico[i].getdefinition().equals(m.getdefinition()))
				nb++;
		}
		return  nb;
	}
	
	public MotDico get(int i) {
		return dico[i];
	}
}
