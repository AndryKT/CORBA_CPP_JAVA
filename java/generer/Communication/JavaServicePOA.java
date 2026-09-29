package Communication;


/**
 * Generated from IDL interface "JavaService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 29 sept. 2026, 18:10:15
 */

public abstract class JavaServicePOA
	extends org.omg.PortableServer.Servant
	implements org.omg.CORBA.portable.InvokeHandler, Communication.JavaServiceOperations
{
	static private final java.util.HashMap<String,Integer> m_opsHash = new java.util.HashMap<String,Integer>();
	static
	{
		m_opsHash.put ( "messageFromCpp", Integer.valueOf(0));
		m_opsHash.put ( "setCppService", Integer.valueOf(1));
		m_opsHash.put ( "ecrireVoitureDansFichier", Integer.valueOf(2));
		m_opsHash.put ( "lireVoituresDepuisFichier", Integer.valueOf(3));
	}
	private String[] ids = {"IDL:Communication/JavaService:1.0"};
	public Communication.JavaService _this()
	{
		org.omg.CORBA.Object __o = _this_object() ;
		Communication.JavaService __r = Communication.JavaServiceHelper.narrow(__o);
		return __r;
	}
	public Communication.JavaService _this(org.omg.CORBA.ORB orb)
	{
		org.omg.CORBA.Object __o = _this_object(orb) ;
		Communication.JavaService __r = Communication.JavaServiceHelper.narrow(__o);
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
			case 0: // messageFromCpp
			{
				java.lang.String _arg0=_input.read_string();
				_out = handler.createReply();
				java.lang.String tmpResult18 = messageFromCpp(_arg0);
_out.write_string( tmpResult18 );
				break;
			}
			case 1: // setCppService
			{
				Communication.CppService _arg0=Communication.CppServiceHelper.read(_input);
				_out = handler.createReply();
				setCppService(_arg0);
				break;
			}
			case 2: // ecrireVoitureDansFichier
			{
				Communication.Voiture[] _arg0=Communication.ListeVoituresHelper.read(_input);
				_out = handler.createReply();
				ecrireVoitureDansFichier(_arg0);
				break;
			}
			case 3: // lireVoituresDepuisFichier
			{
				_out = handler.createReply();
				Communication.ListeVoituresHelper.write(_out,lireVoituresDepuisFichier());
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
