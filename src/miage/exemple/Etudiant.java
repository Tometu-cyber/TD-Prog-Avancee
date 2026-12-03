package miage.exemple;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Date;

public class Etudiant extends Personne {
	
	private Date datePremiereInscription;
	private transient String numTel; // non sauvegardé (confidentialité)
	Personne[] parents;

	public Etudiant() {
		System.out.println("Constructeur par d�faut d_�tudiant");
	}

	public Etudiant(String n, String p, int a, Date d, String t) {
		super(n, p, a);
		datePremiereInscription = d;
		numTel = t;
	}

	public Personne[] getParents() {
		return parents;
	}

	public void setParents(Personne[] parents) {
		this.parents = parents;
	}

	public Date getDatePremiereInscription() {
		return datePremiereInscription;
	}

	public void setDatePremiereInscription(Date datePremiereInscription) {
		this.datePremiereInscription = datePremiereInscription;
	}

	public String getNumTel() {
		return numTel;
	}

	public void setNumTel(String numTel) {
		this.numTel = numTel;
	}

	// TD3 exo2b : l'adresse est sauvegardée pour les étudiants mais toujours transient dans Personne
	private void writeObject(ObjectOutputStream out) throws IOException {
		out.defaultWriteObject(); // Récupère automatiquement les champs de la classe Personne
		out.writeObject(getAdresse());
	}

	private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
		in.defaultReadObject();
		setAdresse((Adresse) in.readObject());
	}

}
