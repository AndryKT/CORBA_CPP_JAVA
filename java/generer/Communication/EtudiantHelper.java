package Communication;


/**
 * Generated from IDL struct "Etudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:52:13
 */

public abstract class EtudiantHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(EtudiantHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(Communication.EtudiantHelper.id(),"Etudiant",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("id", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("nom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("prenom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.Etudiant s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static Communication.Etudiant extract (final org.omg.CORBA.Any any)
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
		return "IDL:Communication/Etudiant:1.0";
	}
	public static Communication.Etudiant read (final org.omg.CORBA.portable.InputStream in)
	{
		Communication.Etudiant result = new Communication.Etudiant();
		result.id=in.read_long();
		result.nom=in.read_string();
		result.prenom=in.read_string();
		result.identifiant=in.read_string();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final Communication.Etudiant s)
	{
		out.write_long(s.id);
		java.lang.String tmpResult3 = s.nom;
out.write_string( tmpResult3 );
		java.lang.String tmpResult4 = s.prenom;
out.write_string( tmpResult4 );
		java.lang.String tmpResult5 = s.identifiant;
out.write_string( tmpResult5 );
	}
}
