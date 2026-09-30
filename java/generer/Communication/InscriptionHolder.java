package Communication;

/**
 * Generated from IDL struct "Inscription".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:22:35
 */

public final class InscriptionHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.Inscription value;

	public InscriptionHolder ()
	{
	}
	public InscriptionHolder(final Communication.Inscription initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return Communication.InscriptionHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = Communication.InscriptionHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		Communication.InscriptionHelper.write(_out, value);
	}
}
