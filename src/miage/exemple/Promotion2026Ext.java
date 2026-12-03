package miage.exemple;

import miage.TDIntrospection.GenericToString;

import java.io.*;
import java.util.ArrayList;
import java.util.GregorianCalendar;

public class Promotion2026Ext {

	private static final String FICHIER = "exercice4Etudiants";

	ArrayList<Etudiant2> etudiants;
	Etudiant2 rootEtudiant;
	Adresse2 rootAdresse;
	
	public Promotion2026Ext() {
	}
	
	void init() {
		GregorianCalendar dg = new GregorianCalendar(2026, 11, 5);
		etudiants = new ArrayList<Etudiant2>();
		Etudiant2 e;
		Personne2[] p = new Personne2[2];
		p[0] = new Personne2("X", "Y", 30);
		p[0].setAdresse(new Adresse2("Nice", "Valrose", 29, true));
		p[1] = new Personne2("X", "Z", 30);
		p[1].setAdresse(new Adresse2("Nice", "Valrose", 29, true));
		e = new Etudiant2("Andre", "Pierre", 30, dg.getTime(), "9294562389");
		e.setAdresse(new Adresse2("Nice", "Valrose", 28, false));
		e.setParents(p);
		etudiants.add(0,e);
		e = new Etudiant2("Jean", "Marc", 20, dg.getTime(), "9494562390");
		e.setAdresse(new Adresse2("Nice", "Joseph Vallot", 28, false));
		etudiants.add(1,e);
		e = new Etudiant2("Andre", "Loic", 30, dg.getTime(), "9394545689");
		etudiants.add(2,e);
		e = new Etudiant2("Andre", "Jeanne", 30, dg.getTime(), "9294565478");
		etudiants.add(3,e);
		rootEtudiant = etudiants.get(0);
		rootAdresse = rootEtudiant.getAdresse();
			}

	void saveEtudiants(String nomFichier) throws IOException {
		try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(nomFichier))) {
			// Un seul flux : les références partagées ne sont écrites qu'une fois
			out.writeObject(etudiants);
			out.writeObject(rootEtudiant);
			out.writeObject(rootAdresse);
		}
	}

	@SuppressWarnings("unchecked")
	void retrieveEtudiants(String nomFichier) throws IOException, ClassNotFoundException {
		try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nomFichier))) {
			etudiants = (ArrayList<Etudiant2>) in.readObject();
			rootEtudiant = (Etudiant2) in.readObject();
			rootAdresse = (Adresse2) in.readObject();
		}
	}

	void affiche() {
		GenericToString g = new GenericToString();
		System.out.println("etudiants = " + g.toString(etudiants.toArray(), 5));
		System.out.println("rootEtudiant = " + g.toString(rootEtudiant, 4));
		System.out.println("rootAdresse = " + g.toString(rootAdresse, 2));
		System.out.println("rootEtudiant partagé : " + (rootEtudiant == etudiants.get(0)));
		System.out.println("rootAdresse partagée : " + (rootAdresse == etudiants.get(0).getAdresse()));
	}

	// Argument : "save" ou "retrieve"
	public static void main(String[] args) throws IOException, ClassNotFoundException {
		Promotion2026Ext promo = new Promotion2026Ext();
		if (args.length == 1 && args[0].equals("save")) {
			promo.init();
			promo.affiche();
			promo.saveEtudiants(FICHIER);
		} else if (args.length == 1 && args[0].equals("retrieve")) {
			promo.retrieveEtudiants(FICHIER);
			promo.affiche();
		} else {
			System.out.println("Usage : Promotion2026Ext save|retrieve");
		}
	}
}
