package Communication;

/**
 * Generated from IDL struct "Voiture".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 27 sept. 2026, 18:22:09
 */

public final class Voiture
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public Voiture(){}
	public int id;
	public java.lang.String marque = "";
	public java.lang.String modele = "";
	public int annee;
	public java.lang.String couleur = "";
	public double prix;
	public Voiture(int id, java.lang.String marque, java.lang.String modele, int annee, java.lang.String couleur, double prix)
	{
		this.id = id;
		this.marque = marque;
		this.modele = modele;
		this.annee = annee;
		this.couleur = couleur;
		this.prix = prix;
	}
}
