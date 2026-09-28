package Communication;

/**
 * Generated from IDL struct "InformationEtudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class InformationEtudiantHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.InformationEtudiant value;

	public InformationEtudiantHolder ()
	{
	}
	public InformationEtudiantHolder(final Communication.InformationEtudiant initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return Communication.InformationEtudiantHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = Communication.InformationEtudiantHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		Communication.InformationEtudiantHelper.write(_out, value);
	}
}
