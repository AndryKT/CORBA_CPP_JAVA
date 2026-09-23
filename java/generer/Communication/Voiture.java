package Communication;

/**
 * Generated from IDL struct "Voiture".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 23 sept. 2026, 08:27:51
 */

public final class Voiture
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public Voiture(){}
	public java.lang.String nom = "";
	public int date;
	public double prix;
	public Voiture(java.lang.String nom, int date, double prix)
	{
		this.nom = nom;
		this.date = date;
		this.prix = prix;
	}
}
