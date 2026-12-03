package miage.exemple;



// TD3 exo4b : ni Serializable ni Externalizable
public class Personne3 {
	
	private String nom;
	private String prenom1;
	private String prenom2;
	private int age;
	private Adresse2 adresse;
	
	public Personne3() {
		prenom2 = "Test";
		System.out.println("Constructeur par défaut de personne");
	}
	
	public Personne3 (String n, String p, int a) {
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

	public String getPrenom2() {
		return prenom2;
	}
	public void setPrenom2(String prenom2) {
		this.prenom2 = prenom2;
	}

}
