package Communication;


/**
 * Generated from IDL struct "Inscription".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 29 sept. 2026, 18:10:15
 */

public abstract class InscriptionHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(InscriptionHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(Communication.InscriptionHelper.id(),"Inscription",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("cours", org.omg.CORBA.ORB.init().create_string_tc(0), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.Inscription s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static Communication.Inscription extract (final org.omg.CORBA.Any any)
	{
		org.omg.CORBA.portable.InputStream in = any.create_input_stream();
		try
		{
			return read (in);
		}
		finally
		{
			try
			{
				in.close();
			}
			catch (java.io.IOException e)
			{
			throw new RuntimeException("Unexpected exception " + e.toString() );
			}
		}
	}

	public static String id()
	{
		return "IDL:Communication/Inscription:1.0";
	}
	public static Communication.Inscription read (final org.omg.CORBA.portable.InputStream in)
	{
		Communication.Inscription result = new Communication.Inscription();
		result.identifiant=in.read_string();
		result.cours=in.read_string();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final Communication.Inscription s)
	{
		java.lang.String tmpResult11 = s.identifiant;
out.write_string( tmpResult11 );
		java.lang.String tmpResult12 = s.cours;
out.write_string( tmpResult12 );
	}
}
