package Communication;

/**
 * Generated from IDL struct "InformationEtudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 1 oct. 2026, 08:57:53
 */

public final class InformationEtudiant
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public InformationEtudiant(){}
	public int rang;
	public java.lang.String identifiant = "";
	public java.lang.String nom = "";
	public java.lang.String prenom = "";
	public double note;
	public InformationEtudiant(int rang, java.lang.String identifiant, java.lang.String nom, java.lang.String prenom, double note)
	{
		this.rang = rang;
		this.identifiant = identifiant;
		this.nom = nom;
		this.prenom = prenom;
		this.note = note;
	}
}
