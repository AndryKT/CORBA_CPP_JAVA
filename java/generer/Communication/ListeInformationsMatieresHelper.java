package Communication;

/**
 * Generated from IDL alias "ListeInformationsMatieres".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:52:13
 */

public abstract class ListeInformationsMatieresHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;

	public static void insert (org.omg.CORBA.Any any, Communication.InformationEtudiantMatieres[] s)
	{
		any.type (type ());
		write (any.create_output_stream (), s);
	}

	public static Communication.InformationEtudiantMatieres[] extract (final org.omg.CORBA.Any any)
	{
		if ( any.type().kind() == org.omg.CORBA.TCKind.tk_null)
		{
			throw new org.omg.CORBA.BAD_OPERATION ("Can't extract from Any with null type.");
		}
		return read (any.create_input_stream ());
	}

	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(ListeInformationsMatieresHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_alias_tc(Communication.ListeInformationsMatieresHelper.id(), "ListeInformationsMatieres",org.omg.CORBA.ORB.init().create_sequence_tc(0, org.omg.CORBA.ORB.init().create_struct_tc(Communication.InformationEtudiantMatieresHelper.id(),"InformationEtudiantMatieres",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("infoEtudiant", org.omg.CORBA.ORB.init().create_struct_tc(Communication.EtudiantHelper.id(),"Etudiant",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("id", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("nom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("prenom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null)}), null),new org.omg.CORBA.StructMember("cours", org.omg.CORBA.ORB.init().create_sequence_tc(0, org.omg.CORBA.ORB.init().create_string_tc(0)), null)})));
				}
			}
		}
		return _type;
	}

	public static String id()
	{
		return "IDL:Communication/ListeInformationsMatieres:1.0";
	}
	public static Communication.InformationEtudiantMatieres[] read (final org.omg.CORBA.portable.InputStream _in)
	{
		Communication.InformationEtudiantMatieres[] _result;
		int _l_result6 = _in.read_long();
		try
		{
			 int x = _in.available();
			 if ( x > 0 && _l_result6 > x )
				{
					throw new org.omg.CORBA.MARSHAL("Sequence length too large. Only " + x + " available and trying to assign " + _l_result6);
				}
		}
		catch (java.io.IOException e)
		{
		}
		_result = new Communication.InformationEtudiantMatieres[_l_result6];
		for (int i=0;i<_result.length;i++)
		{
			_result[i]=Communication.InformationEtudiantMatieresHelper.read(_in);
		}

		return _result;
	}

	public static void write (final org.omg.CORBA.portable.OutputStream _out, Communication.InformationEtudiantMatieres[] _s)
	{
		
		_out.write_long(_s.length);
		for (int i=0; i<_s.length;i++)
		{
			Communication.InformationEtudiantMatieresHelper.write(_out,_s[i]);
		}

	}
}
