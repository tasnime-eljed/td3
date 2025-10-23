package exercice2;

public class MotDico {

	private int num;
	private String mot;
	private String definition;
	public static int compteur=0;
	
	public MotDico(String mot,String  definition) {
		this.compteur++;
		this.num=compteur;
		this.definition=definition;
		this.mot=mot;
	}
	public String getmot() {
		return this.mot;
	}
	public String getdefinition() {
		return this.definition;
	}
	public void setdefinition(String s) {
		this.definition=s;
	}
	
	public void setmot(String s) {
		this.mot=s;
	}
	public boolean synonyme (MotDico m) {
		return( this.definition.equals(m.definition));
	}
	
}
