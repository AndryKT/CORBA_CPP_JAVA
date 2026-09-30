package Communication;


/**
 * Generated from IDL struct "InformationEtudiantMatieres".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:22:35
 */

public abstract class InformationEtudiantMatieresHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(InformationEtudiantMatieresHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(Communication.InformationEtudiantMatieresHelper.id(),"InformationEtudiantMatieres",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("infoEtudiant", org.omg.CORBA.ORB.init().create_struct_tc(Communication.EtudiantHelper.id(),"Etudiant",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("id", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("nom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("prenom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null)}), null),new org.omg.CORBA.StructMember("cours", org.omg.CORBA.ORB.init().create_sequence_tc(0, org.omg.CORBA.ORB.init().create_string_tc(0)), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.InformationEtudiantMatieres s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static Communication.InformationEtudiantMatieres extract (final org.omg.CORBA.Any any)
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
		return "IDL:Communication/InformationEtudiantMatieres:1.0";
	}
	public static Communication.InformationEtudiantMatieres read (final org.omg.CORBA.portable.InputStream in)
	{
		Communication.InformationEtudiantMatieres result = new Communication.InformationEtudiantMatieres();
		result.infoEtudiant=Communication.EtudiantHelper.read(in);
		int _lresult_cours0 = in.read_long();
		try
		{
			 int x = in.available();
			 if ( x > 0 && _lresult_cours0 > x )
				{
					throw new org.omg.CORBA.MARSHAL("Sequence length too large. Only " + x + " available and trying to assign " + _lresult_cours0);
				}
		}
		catch (java.io.IOException e)
		{
		}
		result.cours = new java.lang.String[_lresult_cours0];
		for (int i=0;i<result.cours.length;i++)
		{
			result.cours[i]=in.read_string();
		}

		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final Communication.InformationEtudiantMatieres s)
	{
		Communication.EtudiantHelper.write(out,s.infoEtudiant);
		
		out.write_long(s.cours.length);
		for (int i=0; i<s.cours.length;i++)
		{
			java.lang.String tmpResult10 = s.cours[i];
out.write_string( tmpResult10 );
		}

	}
}
