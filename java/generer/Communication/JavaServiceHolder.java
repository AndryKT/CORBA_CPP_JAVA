package Communication;

/**
 * Generated from IDL interface "JavaService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:22:35
 */

public final class JavaServiceHolder	implements org.omg.CORBA.portable.Streamable{
	 public JavaService value;
	public JavaServiceHolder()
	{
	}
	public JavaServiceHolder (final JavaService initial)
	{
		value = initial;
	}
	public org.omg.CORBA.TypeCode _type()
	{
		return JavaServiceHelper.type();
	}
	public void _read (final org.omg.CORBA.portable.InputStream in)
	{
		value = JavaServiceHelper.read (in);
	}
	public void _write (final org.omg.CORBA.portable.OutputStream _out)
	{
		JavaServiceHelper.write (_out,value);
	}
}
