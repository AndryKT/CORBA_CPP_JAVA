package Communication;

/**
 * Generated from IDL alias "ListeInformationsMatieres".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class ListeInformationsMatieresHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.InformationEtudiantMatieres[] value;

	public ListeInformationsMatieresHolder ()
	{
	}
	public ListeInformationsMatieresHolder (final Communication.InformationEtudiantMatieres[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return ListeInformationsMatieresHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = ListeInformationsMatieresHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		ListeInformationsMatieresHelper.write (out,value);
	}
}
