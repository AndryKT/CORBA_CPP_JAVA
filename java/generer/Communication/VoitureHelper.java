package Communication;


/**
 * Generated from IDL struct "Voiture".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 23 sept. 2026, 08:27:51
 */

public abstract class VoitureHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(VoitureHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(Communication.VoitureHelper.id(),"Voiture",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("nom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("date", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("prix", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(7)), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.Voiture s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static Communication.Voiture extract (final org.omg.CORBA.Any any)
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
		return "IDL:Communication/Voiture:1.0";
	}
	public static Communication.Voiture read (final org.omg.CORBA.portable.InputStream in)
	{
		Communication.Voiture result = new Communication.Voiture();
		result.nom=in.read_string();
		result.date=in.read_long();
		result.prix=in.read_double();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final Communication.Voiture s)
	{
		java.lang.String tmpResult0 = s.nom;
out.write_string( tmpResult0 );
		out.write_long(s.date);
		out.write_double(s.prix);
	}
}
