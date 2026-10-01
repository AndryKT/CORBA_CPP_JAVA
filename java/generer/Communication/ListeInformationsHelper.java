package Communication;

/**
 * Generated from IDL alias "ListeInformations".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 1 oct. 2026, 08:57:53
 */

public abstract class ListeInformationsHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;

	public static void insert (org.omg.CORBA.Any any, Communication.InformationEtudiant[] s)
	{
		any.type (type ());
		write (any.create_output_stream (), s);
	}

	public static Communication.InformationEtudiant[] extract (final org.omg.CORBA.Any any)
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
			synchronized(ListeInformationsHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_alias_tc(Communication.ListeInformationsHelper.id(), "ListeInformations",org.omg.CORBA.ORB.init().create_sequence_tc(0, org.omg.CORBA.ORB.init().create_struct_tc(Communication.InformationEtudiantHelper.id(),"InformationEtudiant",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("rang", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(3)), null),new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("nom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("prenom", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("note", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(7)), null)})));
				}
			}
		}
		return _type;
	}

	public static String id()
	{
		return "IDL:Communication/ListeInformations:1.0";
	}
	public static Communication.InformationEtudiant[] read (final org.omg.CORBA.portable.InputStream _in)
	{
		Communication.InformationEtudiant[] _result;
		int _l_result5 = _in.read_long();
		try
		{
			 int x = _in.available();
			 if ( x > 0 && _l_result5 > x )
				{
					throw new org.omg.CORBA.MARSHAL("Sequence length too large. Only " + x + " available and trying to assign " + _l_result5);
				}
		}
		catch (java.io.IOException e)
		{
		}
		_result = new Communication.InformationEtudiant[_l_result5];
		for (int i=0;i<_result.length;i++)
		{
			_result[i]=Communication.InformationEtudiantHelper.read(_in);
		}

		return _result;
	}

	public static void write (final org.omg.CORBA.portable.OutputStream _out, Communication.InformationEtudiant[] _s)
	{
		
		_out.write_long(_s.length);
		for (int i=0; i<_s.length;i++)
		{
			Communication.InformationEtudiantHelper.write(_out,_s[i]);
		}

	}
}
