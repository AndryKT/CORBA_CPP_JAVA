package Communication;

import org.omg.PortableServer.POA;

/**
 * Generated from IDL interface "CppService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 29 sept. 2026, 18:10:15
 */

public class CppServicePOATie
	extends CppServicePOA
{
	private CppServiceOperations _delegate;

	private POA _poa;
	public CppServicePOATie(CppServiceOperations delegate)
	{
		_delegate = delegate;
	}
	public CppServicePOATie(CppServiceOperations delegate, POA poa)
	{
		_delegate = delegate;
		_poa = poa;
	}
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
	public CppServiceOperations _delegate()
	{
		return _delegate;
	}
	public void _delegate(CppServiceOperations delegate)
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
	public Communication.InformationEtudiantMatieres[] recupererInformations(Communication.Inscription[] inscriptions)
	{
		return _delegate.recupererInformations(inscriptions);
	}

	public java.lang.String messageFromJava(java.lang.String message)
	{
		return _delegate.messageFromJava(message);
	}

	public void insererListeVoiture(Communication.Voiture[] listeVoiture)
	{
_delegate.insererListeVoiture(listeVoiture);
	}

	public void afficherInformations(Communication.Note[] notes, java.lang.String ordre)
	{
_delegate.afficherInformations(notes,ordre);
	}

	public Communication.InformationEtudiant[] InformationsEtudiantNote(Communication.Note[] liste, java.lang.String ordre)
	{
		return _delegate.InformationsEtudiantNote(liste,ordre);
	}

}
