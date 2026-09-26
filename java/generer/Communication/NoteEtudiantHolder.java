package Communication;

/**
 * Generated from IDL struct "NoteEtudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 26 sept. 2026, 13:59:12
 */

public final class NoteEtudiantHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.NoteEtudiant value;

	public NoteEtudiantHolder ()
	{
	}
	public NoteEtudiantHolder(final Communication.NoteEtudiant initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return Communication.NoteEtudiantHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = Communication.NoteEtudiantHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		Communication.NoteEtudiantHelper.write(_out, value);
	}
}
