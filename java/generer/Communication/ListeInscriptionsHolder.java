package Communication;

/**
 * Generated from IDL alias "ListeInscriptions".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class ListeInscriptionsHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.Inscription[] value;

	public ListeInscriptionsHolder ()
	{
	}
	public ListeInscriptionsHolder (final Communication.Inscription[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return ListeInscriptionsHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = ListeInscriptionsHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		ListeInscriptionsHelper.write (out,value);
	}
}
