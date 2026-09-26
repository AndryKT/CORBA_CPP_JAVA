package Communication;

/**
 * Generated from IDL alias "ListeVoitures".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 26 sept. 2026, 13:59:12
 */

public final class ListeVoituresHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.Voiture[] value;

	public ListeVoituresHolder ()
	{
	}
	public ListeVoituresHolder (final Communication.Voiture[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return ListeVoituresHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = ListeVoituresHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		ListeVoituresHelper.write (out,value);
	}
}
