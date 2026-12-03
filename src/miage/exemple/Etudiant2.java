package miage.exemple;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

public class Etudiant2 extends Personne2 {
	
	private Date datePremiereInscription;
	private String numTel;
	Personne2[] parents;

	public Etudiant2() {
		System.out.println("Constructeur par défaut d_étudiant");
	}

	public Etudiant2(String n, String p, int a, Date d, String t) {
		super(n, p, a);
		datePremiereInscription = d;
		numTel = t;
	}

	public Personne2[] getParents() {
		return parents;
	}

	public void setParents(Personne2[] parents) {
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
		super.writeExternal(out);
		out.writeObject(datePremiereInscription);
		out.writeObject(numTel);
		out.writeObject(parents);
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		super.readExternal(in);
		datePremiereInscription = (Date) in.readObject();
		numTel = (String) in.readObject();
		parents = (Personne2[]) in.readObject();
	}

}
