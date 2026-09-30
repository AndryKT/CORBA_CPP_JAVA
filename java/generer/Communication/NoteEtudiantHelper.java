package Communication;


/**
 * Generated from IDL struct "NoteEtudiant".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:22:35
 */

public abstract class NoteEtudiantHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(NoteEtudiantHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(Communication.NoteEtudiantHelper.id(),"NoteEtudiant",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("infoEtudiants", org.omg.CORBA.ORB.init().create_struct_tc(Communication.EtudiantHelper.id(),"Etudiant",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("id", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("nom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("prenom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null)}), null),new org.omg.CORBA.StructMember("noty", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(7)), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.NoteEtudiant s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static Communication.NoteEtudiant extract (final org.omg.CORBA.Any any)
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
		return "IDL:Communication/NoteEtudiant:1.0";
	}
	public static Communication.NoteEtudiant read (final org.omg.CORBA.portable.InputStream in)
	{
		Communication.NoteEtudiant result = new Communication.NoteEtudiant();
		result.infoEtudiants=Communication.EtudiantHelper.read(in);
		result.noty=in.read_double();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final Communication.NoteEtudiant s)
	{
		Communication.EtudiantHelper.write(out,s.infoEtudiants);
		out.write_double(s.noty);
	}
}
