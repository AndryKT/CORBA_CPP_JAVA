package Communication;

/**
 * Generated from IDL struct "Voiture".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public final class VoitureHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.Voiture value;

	public VoitureHolder ()
	{
	}
	public VoitureHolder(final Communication.Voiture initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return Communication.VoitureHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = Communication.VoitureHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		Communication.VoitureHelper.write(_out, value);
	}
}
