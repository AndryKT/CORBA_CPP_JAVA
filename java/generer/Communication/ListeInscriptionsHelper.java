package Communication;

/**
 * Generated from IDL alias "ListeInscriptions".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 29 sept. 2026, 18:10:15
 */

public abstract class ListeInscriptionsHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;

	public static void insert (org.omg.CORBA.Any any, Communication.Inscription[] s)
	{
		any.type (type ());
		write (any.create_output_stream (), s);
	}

	public static Communication.Inscription[] extract (final org.omg.CORBA.Any any)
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
			synchronized(ListeInscriptionsHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_alias_tc(Communication.ListeInscriptionsHelper.id(), "ListeInscriptions",org.omg.CORBA.ORB.init().create_sequence_tc(0, org.omg.CORBA.ORB.init().create_struct_tc(Communication.InscriptionHelper.id(),"Inscription",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("cours", org.omg.CORBA.ORB.init().create_string_tc(0), null)})));
				}
			}
		}
		return _type;
	}

	public static String id()
	{
		return "IDL:Communication/ListeInscriptions:1.0";
	}
	public static Communication.Inscription[] read (final org.omg.CORBA.portable.InputStream _in)
	{
		Communication.Inscription[] _result;
		int _l_result1 = _in.read_long();
		try
		{
			 int x = _in.available();
			 if ( x > 0 && _l_result1 > x )
				{
					throw new org.omg.CORBA.MARSHAL("Sequence length too large. Only " + x + " available and trying to assign " + _l_result1);
				}
		}
		catch (java.io.IOException e)
		{
		}
		_result = new Communication.Inscription[_l_result1];
		for (int i=0;i<_result.length;i++)
		{
			_result[i]=Communication.InscriptionHelper.read(_in);
		}

		return _result;
	}

	public static void write (final org.omg.CORBA.portable.OutputStream _out, Communication.Inscription[] _s)
	{
		
		_out.write_long(_s.length);
		for (int i=0; i<_s.length;i++)
		{
			Communication.InscriptionHelper.write(_out,_s[i]);
		}

	}
}
