package Communication;

import org.omg.PortableServer.POA;

/**
 * Generated from IDL interface "JavaService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 28 sept. 2026, 10:17:28
 */

public class JavaServicePOATie
	extends JavaServicePOA
{
	private JavaServiceOperations _delegate;

	private POA _poa;
	public JavaServicePOATie(JavaServiceOperations delegate)
	{
		_delegate = delegate;
	}
	public JavaServicePOATie(JavaServiceOperations delegate, POA poa)
	{
		_delegate = delegate;
		_poa = poa;
	}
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
	public JavaServiceOperations _delegate()
	{
		return _delegate;
	}
	public void _delegate(JavaServiceOperations delegate)
	{
		_delegate = delegate;
	}
	public POA _default_POA()
	{
		if (_poa != null)
		{
			return _poa;
		}
		return super._default_POA();
	}
	public java.lang.String messageFromCpp(java.lang.String message)
	{
		return _delegate.messageFromCpp(message);
	}

	public void setCppService(Communication.CppService service)
	{
_delegate.setCppService(service);
	}

	public void ecrireVoitureDansFichier(Communication.Voiture[] listeVoiture)
	{
_delegate.ecrireVoitureDansFichier(listeVoiture);
	}

	public Communication.Voiture[] lireVoituresDepuisFichier()
	{
		return _delegate.lireVoituresDepuisFichier();
	}

}
