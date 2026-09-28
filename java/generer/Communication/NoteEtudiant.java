package Communication;

/**
 * Generated from IDL struct "NoteEtudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class NoteEtudiant
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public NoteEtudiant(){}
	public Communication.Etudiant infoEtudiants;
	public double noty;
	public NoteEtudiant(Communication.Etudiant infoEtudiants, double noty)
	{
		this.infoEtudiants = infoEtudiants;
		this.noty = noty;
	}
}
