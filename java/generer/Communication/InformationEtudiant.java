package Communication;

/**
 * Generated from IDL struct "InformationEtudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 29 sept. 2026, 18:10:15
 */

public final class InformationEtudiant
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public InformationEtudiant(){}
	public java.lang.String identifiant = "";
	public java.lang.String nom = "";
	public java.lang.String prenom = "";
	public double note;
	public InformationEtudiant(java.lang.String identifiant, java.lang.String nom, java.lang.String prenom, double note)
	{
		this.identifiant = identifiant;
		this.nom = nom;
		this.prenom = prenom;
		this.note = note;
	}
}
