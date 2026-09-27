package Communication;


/**
 * Generated from IDL interface "CppService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 27 sept. 2026, 18:22:09
 */

public abstract class CppServiceHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(CppServiceHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_interface_tc("IDL:Communication/CppService:1.0", "CppService");
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.CppService s)
	{
			any.insert_Object(s);
	}
	public static Communication.CppService extract(final org.omg.CORBA.Any any)
	{
		return narrow(any.extract_Object()) ;
	}
	public static String id()
	{
		return "IDL:Communication/CppService:1.0";
	}
	public static CppService read(final org.omg.CORBA.portable.InputStream in)
	{
		return narrow(in.read_Object(Communication._CppServiceStub.class));
	}
	public static void write(final org.omg.CORBA.portable.OutputStream _out, final Communication.CppService s)
	{
		_out.write_Object(s);
	}
	public static Communication.CppService narrow(final org.omg.CORBA.Object obj)
	{
		if (obj == null)
		{
			return null;
		}
		else if (obj instanceof Communication.CppService)
		{
			return (Communication.CppService)obj;
		}
		else if (obj._is_a("IDL:Communication/CppService:1.0"))
		{
			Communication._CppServiceStub stub;
			stub = new Communication._CppServiceStub();
			stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
			return stub;
		}
		else
		{
			throw new org.omg.CORBA.BAD_PARAM("Narrow failed");
		}
	}
	public static Communication.CppService unchecked_narrow(final org.omg.CORBA.Object obj)
	{
		if (obj == null)
		{
			return null;
		}
		else if (obj instanceof Communication.CppService)
		{
			return (Communication.CppService)obj;
		}
		else
		{
			Communication._CppServiceStub stub;
			stub = new Communication._CppServiceStub();
			stub._set_delegate(((org.omg.CORBA.portable.ObjectImpl)obj)._get_delegate());
			return stub;
		}
	}
}
