package Communication;

/**
 * Generated from IDL alias "Listetudiants".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class ListetudiantsHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.Etudiant[] value;

	public ListetudiantsHolder ()
	{
	}
	public ListetudiantsHolder (final Communication.Etudiant[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return ListetudiantsHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = ListetudiantsHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		ListetudiantsHelper.write (out,value);
	}
}
