package miage.exemple;

import java.io.Serializable;

public class Personne implements Serializable {
	
	private String nom;
	private String prenom1;
	private String prenom2;
	private int age;
	private transient Adresse adresse; // transient exclut l'adresse de la sérialisation
	
	public Personne() {
		prenom2 = "Test";
		System.out.println("Constructeur par d�faut de personne");
	}
	
	public Personne (String n, String p, int a) {
		nom = n;
		prenom1 = p;
		age = a;
	}
     
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getPrenom() {
		return prenom1;
	}
	public void setPrenom(String prenom) {
		this.prenom1 = prenom;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public Adresse getAdresse() {
		return adresse;
	}
	public void setAdresse(Adresse adresse) {
		this.adresse = adresse;
	}

}
