package miage.exemple;

import java.util.ArrayList;
import java.util.GregorianCalendar;

public class Promotion2026 {

	ArrayList<Etudiant> etudiants;
	
	public Promotion2026() {
	}
	
	void init() {
		GregorianCalendar dg = new GregorianCalendar(2026, 11, 5);
		etudiants = new ArrayList<Etudiant>();
		Etudiant e;
		Personne[] p = new Personne[2];
		p[0] = new Personne("X", "Y", 30);
		p[0].setAdresse(new Adresse("Nice", "Valrose", 29, true));
		p[1] = new Personne("X", "Z", 30);
		p[1].setAdresse(new Adresse("Nice", "Valrose", 29, true));
		e = new Etudiant("Andre", "Pierre", 30, dg.getTime(), "9294562389");
		e.setAdresse(new Adresse("Nice", "Valrose", 28, false));
		e.setParents(p);
		etudiants.add(0,e);
		e = new Etudiant("Jean", "Marc", 20, dg.getTime(), "9494562390");
		e.setAdresse(new Adresse("Nice", "Joseph Vallot", 28, false));
		etudiants.add(1,e);
		e = new Etudiant("Andre", "Loic", 30, dg.getTime(), "9394545689");
		etudiants.add(2,e);
		e = new Etudiant("Andre", "Jeanne", 30, dg.getTime(), "9294565478");
		etudiants.add(3,e);
			}
	
}
