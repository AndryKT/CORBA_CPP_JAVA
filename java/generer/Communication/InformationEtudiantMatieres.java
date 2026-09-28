package Communication;

/**
 * Generated from IDL struct "InformationEtudiantMatieres".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class InformationEtudiantMatieres
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public InformationEtudiantMatieres(){}
	public Communication.Etudiant infoEtudiant;
	public java.lang.String[] cours;
	public InformationEtudiantMatieres(Communication.Etudiant infoEtudiant, java.lang.String[] cours)
	{
		this.infoEtudiant = infoEtudiant;
		this.cours = cours;
	}
}
