package Communication;


/**
 * Generated from IDL interface "CppService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 30 sept. 2026, 21:22:35
 */

public abstract class CppServicePOA
	extends org.omg.PortableServer.Servant
	implements org.omg.CORBA.portable.InvokeHandler, Communication.CppServiceOperations
{
	static private final java.util.HashMap<String,Integer> m_opsHash = new java.util.HashMap<String,Integer>();
	static
	{
		m_opsHash.put ( "recupererInformations", Integer.valueOf(0));
		m_opsHash.put ( "messageFromJava", Integer.valueOf(1));
		m_opsHash.put ( "insererListeVoiture", Integer.valueOf(2));
		m_opsHash.put ( "afficherInformations", Integer.valueOf(3));
		m_opsHash.put ( "InformationsEtudiantNote", Integer.valueOf(4));
	}
	private String[] ids = {"IDL:Communication/CppService:1.0"};
	public Communication.CppService _this()
	{
		org.omg.CORBA.Object __o = _this_object() ;
		Communication.CppService __r = Communication.CppServiceHelper.narrow(__o);
		return __r;
	}
	public Communication.CppService _this(org.omg.CORBA.ORB orb)
	{
		org.omg.CORBA.Object __o = _this_object(orb) ;
		Communication.CppService __r = Communication.CppServiceHelper.narrow(__o);
		return __r;
	}
	public org.omg.CORBA.portable.OutputStream _invoke(String method, org.omg.CORBA.portable.InputStream _input, org.omg.CORBA.portable.ResponseHandler handler)
		throws org.omg.CORBA.SystemException
	{
		org.omg.CORBA.portable.OutputStream _out = null;
		// do something
		// quick lookup of operation
		java.lang.Integer opsIndex = (java.lang.Integer)m_opsHash.get ( method );
		if ( null == opsIndex )
			throw new org.omg.CORBA.BAD_OPERATION(method + " not found");
		switch ( opsIndex.intValue() )
		{
			case 0: // recupererInformations
			{
				Communication.Inscription[] _arg0=Communication.ListeInscriptionsHelper.read(_input);
				_out = handler.createReply();
				Communication.ListeInformationsMatieresHelper.write(_out,recupererInformations(_arg0));
				break;
			}
			case 1: // messageFromJava
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				java.lang.String tmpResult16 = messageFromJava(_arg0);
_out.write_string( tmpResult16 );
				break;
			}
			case 2: // insererListeVoiture
			{
				Communication.Voiture[] _arg0=Communication.ListeVoituresHelper.read(_input);
				_out = handler.createReply();
				insererListeVoiture(_arg0);
				break;
			}
			case 3: // afficherInformations
			{
				Communication.Note[] _arg0=Communication.ListeNotesHelper.read(_input);
				java.lang.String _arg1=_input.read_string();
				_out = handler.createReply();
				afficherInformations(_arg0,_arg1);
				break;
			}
			case 4: // InformationsEtudiantNote
			{
				Communication.Note[] _arg0=Communication.ListeNotesHelper.read(_input);
				java.lang.String _arg1=_input.read_string();
				_out = handler.createReply();
				Communication.ListeInformationsHelper.write(_out,InformationsEtudiantNote(_arg0,_arg1));
				break;
			}
		}
		return _out;
	}

	public String[] _all_interfaces(org.omg.PortableServer.POA poa, byte[] obj_id)
	{
		return ids;
	}
}
