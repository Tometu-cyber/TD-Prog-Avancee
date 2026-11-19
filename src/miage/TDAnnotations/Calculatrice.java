package miage.TDAnnotations;

@InfosGen(nom = "Courgenay", prenom = "Tom", seance = 2, groupe = InfosGen.Groupe.UN)
public class Calculatrice {

	@InfosGen(nom = "Courgenay", prenom = "Tom", seance = 3, groupe = InfosGen.Groupe.UN)
	@InfosDev(completude = InfosDev.Completude.FINALISEE, test = true)
	public Calculatrice(){
		dernierResultat = 0;
	}

	@InfosGen(nom = "Courgenay", seance = 3, groupe = InfosGen.Groupe.UN)
	private double dernierResultat;

	@InfosGen(nom = "Flamand", prenom = "Gertrude", seance = 3, groupe = InfosGen.Groupe.UN)
	@InfosDev(completude = InfosDev.Completude.COMPLETE)
	public void resetDernierResultat () {
		dernierResultat = 0;
	}

	@InfosGen(nom = "Keta", prenom = "BDE", seance = 3, groupe = InfosGen.Groupe.UN)
	@InfosDev(completude = InfosDev.Completude.COMPLETE, test = true, auto = true)
	public double getDernierResultat () {
		return dernierResultat ;
	}

	// Méthode pour additionner deux nombres
	@InfosGen(nom = "Courgenay", prenom = "Tom", seance = 3, groupe = InfosGen.Groupe.UN)
	@InfosDev(completude = InfosDev.Completude.FINALISEE, test = true)
	public void additionner(double a, double b) {
		dernierResultat = a + b;
		System.out.println ("Résultat = " + dernierResultat);
	}

	// Méthode pour soustraire deux nombres
	@InfosGen(nom = "Michel", seance = 3, groupe = InfosGen.Groupe.DEUX)
	@InfosDev(completude = InfosDev.Completude.FINALISEE)
	public void soustraire(double a, double b) {
		dernierResultat = a - b;
		System.out.println ("Résultat = " + dernierResultat);
	}

	// Méthode pour multiplier deux nombres
	@InfosGen(nom = "Keta", seance = 3, groupe = InfosGen.Groupe.UN)
	@InfosDev
	public void multiplier(double a, double b) {
		dernierResultat =  a * b;
		System.out.println ("Résultat = " + dernierResultat);
	}

	// Méthode pour diviser deux nombres
	@InfosGen(nom = "Michel", prenom = "MIAGE", seance = 2, groupe = InfosGen.Groupe.DEUX)
	@InfosDev(completude = InfosDev.Completude.COMPLETE, test = true)
	public void diviser(double a, double b) {
		if (b == 0) {
			throw new ArithmeticException("Division par zéro");
		}
		dernierResultat =  a / b;
		System.out.println ("Résultat = " + dernierResultat);
	}

	@InfosGen(nom = "Courgenay", groupe = InfosGen.Groupe.UN)
	@InfosDev(completude = InfosDev.Completude.PARTIELLE)
	public static void main(String[] args) {
		Calculatrice calc = new Calculatrice();
		calc.additionner(5, 3);
		calc.soustraire(5, 3);
		calc.multiplier(5, 3);
		calc.diviser(6, 3);
	}
}
