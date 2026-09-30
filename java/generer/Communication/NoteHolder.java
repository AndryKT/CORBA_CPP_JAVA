package Communication;

/**
 * Generated from IDL struct "Note".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:52:13
 */

public final class NoteHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.Note value;

	public NoteHolder ()
	{
	}
	public NoteHolder(final Communication.Note initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return Communication.NoteHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = Communication.NoteHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		Communication.NoteHelper.write(_out, value);
	}
}
