package Communication;


/**
 * Generated from IDL struct "InformationEtudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 1 oct. 2026, 08:57:53
 */

public abstract class InformationEtudiantHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(InformationEtudiantHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(Communication.InformationEtudiantHelper.id(),"InformationEtudiant",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("rang", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("nom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("prenom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("note", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(7)), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.InformationEtudiant s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static Communication.InformationEtudiant extract (final org.omg.CORBA.Any any)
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
		return "IDL:Communication/InformationEtudiant:1.0";
	}
	public static Communication.InformationEtudiant read (final org.omg.CORBA.portable.InputStream in)
	{
		Communication.InformationEtudiant result = new Communication.InformationEtudiant();
		result.rang=in.read_long();
		result.identifiant=in.read_string();
		result.nom=in.read_string();
		result.prenom=in.read_string();
		result.note=in.read_double();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final Communication.InformationEtudiant s)
	{
		out.write_long(s.rang);
		java.lang.String tmpResult7 = s.identifiant;
out.write_string( tmpResult7 );
		java.lang.String tmpResult8 = s.nom;
out.write_string( tmpResult8 );
		java.lang.String tmpResult9 = s.prenom;
out.write_string( tmpResult9 );
		out.write_double(s.note);
	}
}
