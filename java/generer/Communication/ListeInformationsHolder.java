package Communication;

/**
 * Generated from IDL alias "ListeInformations".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:22:35
 */

public final class ListeInformationsHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.InformationEtudiant[] value;

	public ListeInformationsHolder ()
	{
	}
	public ListeInformationsHolder (final Communication.InformationEtudiant[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return ListeInformationsHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = ListeInformationsHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		ListeInformationsHelper.write (out,value);
	}
}
