package Communication;

/**
 * Generated from IDL interface "CppService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 22 sept. 2026, 21:08:44
 */

public final class CppServiceHolder	implements org.omg.CORBA.portable.Streamable{
	 public CppService value;
	public CppServiceHolder()
	{
	}
	public CppServiceHolder (final CppService initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type()
	{
		return CppServiceHelper.type();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = CppServiceHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream _out)
	{
		CppServiceHelper.write (_out,value);
	}
}
