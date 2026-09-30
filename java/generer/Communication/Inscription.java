package Communication;

/**
 * Generated from IDL struct "Inscription".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:22:35
 */

public final class Inscription
	implements org.omg.CORBA.portable.IDLEntity
{
	/** Serial version UID. */
	private static final long serialVersionUID = 1L;
	public Inscription(){}
	public java.lang.String identifiant = "";
	public java.lang.String cours = "";
	public Inscription(java.lang.String identifiant, java.lang.String cours)
	{
		this.identifiant = identifiant;
		this.cours = cours;
	}
}
