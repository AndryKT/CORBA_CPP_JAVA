package Communication;


/**
 * Generated from IDL interface "JavaService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 23 sept. 2026, 20:12:38
 */

public abstract class JavaServiceHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(JavaServiceHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_interface_tc("IDL:Communication/JavaService:1.0", "JavaService");
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.JavaService s)
	{
			any.insert_Object(s);
	}
	public static Communication.JavaService extract(final org.omg.CORBA.Any any)
	{
		return narrow(any.extract_Object()) ;
	}
	public static String id()
	{
		return "IDL:Communication/JavaService:1.0";
	}
	public static JavaService read(final org.omg.CORBA.portable.InputStream in)
	{
		return narrow(in.read_Object(Communication._JavaServiceStub.class));
	}
	public static void write(final org.omg.CORBA.portable.OutputStream _out, final Communication.JavaService s)
	{
		_out.write_Object(s);
	}
	public static Communication.JavaService narrow(final org.omg.CORBA.Object obj)
	{
		if (obj == null)
		{
			return null;
		}
		else if (obj instanceof Communication.JavaService)
		{
			return (Communication.JavaService)obj;
		}
		else if (obj._is_a("IDL:Communication/JavaService:1.0"))
		{
			Communication._JavaServiceStub stub;
			stub = new Communication._JavaServiceStub();
			stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
			return stub;
		}
		else
		{
			throw new org.omg.CORBA.BAD_PARAM("Narrow failed");
		}
	}
	public static Communication.JavaService unchecked_narrow(final org.omg.CORBA.Object obj)
	{
		if (obj == null)
		{
			return null;
		}
		else if (obj instanceof Communication.JavaService)
		{
			return (Communication.JavaService)obj;
		}
		else
		{
			Communication._JavaServiceStub stub;
			stub = new Communication._JavaServiceStub();
			stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
			return stub;
		}
	}
}
