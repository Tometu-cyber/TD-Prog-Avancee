package miage.exemple;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

// TD3 exo4b : Etudiant3 sauvegarde lui-même les champs hérités de Personne3
public class Etudiant3 extends Personne3 implements Externalizable {
	
	private Date datePremiereInscription;
	private String numTel;
	Personne3[] parents;

	public Etudiant3() {
		System.out.println("Constructeur par défaut d_étudiant");
	}

	public Etudiant3(String n, String p, int a, Date d, String t) {
		super(n, p, a);
		datePremiereInscription = d;
		numTel = t;
	}

	public Personne3[] getParents() {
		return parents;
	}

	public void setParents(Personne3[] parents) {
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

	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		ecrirePersonne(out, this);
		out.writeObject(datePremiereInscription);
		out.writeObject(numTel);

		// Les parents ne sont pas sérialisables : on les écrit champ par champ
		out.writeInt(parents == null ? -1 : parents.length);
		if (parents != null) {
			for (Personne3 parent : parents) {
				ecrirePersonne(out, parent);
			}
		}
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		lirePersonne(in, this);
		datePremiereInscription = (Date) in.readObject();
		numTel = (String) in.readObject();

		int nombre = in.readInt();
		if (nombre >= 0) {
			parents = new Personne3[nombre];
			for (int i = 0; i < nombre; i++) {
				parents[i] = new Personne3();
				lirePersonne(in, parents[i]);
			}
		}
	}

	private static void ecrirePersonne(ObjectOutput out, Personne3 p) throws IOException {
		out.writeObject(p.getNom());
		out.writeObject(p.getPrenom());
		out.writeObject(p.getPrenom2());
		out.writeInt(p.getAge());
		out.writeObject(p.getAdresse());
	}

	private static void lirePersonne(ObjectInput in, Personne3 p) throws IOException, ClassNotFoundException {
		p.setNom((String) in.readObject());
		p.setPrenom((String) in.readObject());
		p.setPrenom2((String) in.readObject());
		p.setAge(in.readInt());
		p.setAdresse((Adresse2) in.readObject());
	}

}
