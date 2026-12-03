package miage.exemple;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;


public class Adresse2 implements Externalizable {
	
	private String ville;
	private String rue;
	private int numero;
	private boolean adressePersonnelle;
	
	public  Adresse2() {
		System.out.println("Constructeur par défaut de l'adresse");
	}
	
	public  Adresse2(String v, String r, int n, boolean a) {
		ville = v;
		rue = r;
		numero = n;
		adressePersonnelle = a;
	}
	
	public String getVille() {
		return ville;
	}
	public void setVille(String ville) {
		this.ville = ville;
	}
	public String getRue() {
		return rue;
	}
	public void setRue(String rue) {
		this.rue = rue;
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}
	public boolean isAdressePersonnelle() {
		return adressePersonnelle;
	}
	public void setAdressePersonnelle(boolean adressePersonnelle) {
		this.adressePersonnelle = adressePersonnelle;
	}

	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
		out.writeObject(ville);
		out.writeObject(rue);
		out.writeInt(numero);
		out.writeBoolean(adressePersonnelle);
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
		ville = (String) in.readObject();
		rue = (String) in.readObject();
		numero = in.readInt();
		adressePersonnelle = in.readBoolean();
	}

}
