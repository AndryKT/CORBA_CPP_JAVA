package Communication;

/**
 * Generated from IDL struct "InformationEtudiantMatieres".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:52:13
 */

public final class InformationEtudiantMatieresHolder
	implements org.omg.CORBA.portable.Streamable
{
	public Communication.InformationEtudiantMatieres value;

	public InformationEtudiantMatieresHolder ()
	{
	}
	public InformationEtudiantMatieresHolder(final Communication.InformationEtudiantMatieres initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type ()
	{
		return Communication.InformationEtudiantMatieresHelper.type ();
	}
	public void _read(final org.omg.CORBA.portable.InputStream _in)
	{
		value = Communication.InformationEtudiantMatieresHelper.read(_in);
	}
	public void _write(final org.omg.CORBA.portable.OutputStream _out)
	{
		Communication.InformationEtudiantMatieresHelper.write(_out, value);
	}
}
