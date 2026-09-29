package Communication;

/**
 * Generated from IDL alias "ListeNotes".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class ListeNotesHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.Note[] value;

	public ListeNotesHolder ()
	{
	}
	public ListeNotesHolder (final Communication.Note[] initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return ListeNotesHelper.type ();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = ListeNotesHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream out)
	{
		ListeNotesHelper.write (out,value);
	}
}
