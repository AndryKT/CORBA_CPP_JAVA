package Communication;


/**
 * Generated from IDL struct "Note".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 27 sept. 2026, 18:22:09
 */

public abstract class NoteHelper
{
	private volatile static org.omg.CORBA.TypeCode _type;
	public static org.omg.CORBA.TypeCode type ()
	{
		if (_type == null)
		{
			synchronized(NoteHelper.class)
			{
				if (_type == null)
				{
					_type = org.omg.CORBA.ORB.init().create_struct_tc(Communication.NoteHelper.id(),"Note",new org.omg.CORBA.StructMember[]{new org.omg.CORBA.StructMember("identifiant", org.omg.CORBA.ORB.init().create_string_tc(0), null),new org.omg.CORBA.StructMember("valeurNote", org.omg.CORBA.ORB.init().get_primitive_tc(org.omg.CORBA.TCKind.from_int(7)), null)});
				}
			}
		}
		return _type;
	}

	public static void insert (final org.omg.CORBA.Any any, final Communication.Note s)
	{
		any.type(type());
		write( any.create_output_stream(),s);
	}

	public static Communication.Note extract (final org.omg.CORBA.Any any)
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
		return "IDL:Communication/Note:1.0";
	}
	public static Communication.Note read (final org.omg.CORBA.portable.InputStream in)
	{
		Communication.Note result = new Communication.Note();
		result.identifiant=in.read_string();
		result.valeurNote=in.read_double();
		return result;
	}
	public static void write (final org.omg.CORBA.portable.OutputStream out, final Communication.Note s)
	{
		java.lang.String tmpResult6 = s.identifiant;
out.write_string( tmpResult6 );
		out.write_double(s.valeurNote);
	}
}
