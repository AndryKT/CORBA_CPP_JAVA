package Communication;

/**
 * Generated from IDL struct "Etudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 27 sept. 2026, 18:22:09
 */

public final class EtudiantHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.Etudiant value;

	public EtudiantHolder ()
	{
	}
	public EtudiantHolder(final Communication.Etudiant initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return Communication.EtudiantHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = Communication.EtudiantHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		Communication.EtudiantHelper.write(_out, value);
	}
}
