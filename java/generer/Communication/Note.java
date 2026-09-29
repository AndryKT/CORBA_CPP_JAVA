package Communication;

/**
 * Generated from IDL struct "Note".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class Note
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public Note(){}
	public java.lang.String identifiant = "";
	public double valeurNote;
	public Note(java.lang.String identifiant, double valeurNote)
	{
		this.identifiant = identifiant;
		this.valeurNote = valeurNote;
	}
}
