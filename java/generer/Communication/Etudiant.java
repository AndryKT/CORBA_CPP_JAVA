package Communication;

/**
 * Generated from IDL struct "Etudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:52:13
 */

public final class Etudiant
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public Etudiant(){}
	public int id;
	public java.lang.String nom = "";
	public java.lang.String prenom = "";
	public java.lang.String identifiant = "";
	public Etudiant(int id, java.lang.String nom, java.lang.String prenom, java.lang.String identifiant)
	{
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.identifiant = identifiant;
	}
}
