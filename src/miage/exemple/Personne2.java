package miage.exemple;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


public class Personne2 implements Externalizable {
	
	private String nom;
	private String prenom1;
	private String prenom2;
	private int age;
	private Adresse2 adresse;
	
	public Personne2() {
		prenom2 = "Test";
		System.out.println("Constructeur par défaut de personne");
	}
	
	public Personne2 (String n, String p, int a) {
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
	public Adresse2 getAdresse() {
		return adresse;
	}
	public void setAdresse(Adresse2 adresse) {
		this.adresse = adresse;
	}

	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		out.writeObject(nom);
		out.writeObject(prenom1);
		out.writeObject(prenom2);
		out.writeInt(age);
		out.writeObject(adresse);
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		nom = (String) in.readObject();
		prenom1 = (String) in.readObject();
		prenom2 = (String) in.readObject();
		age = in.readInt();
		adresse = (Adresse2) in.readObject();
	}

}
