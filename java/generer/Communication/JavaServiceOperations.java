package Communication;


/**
 * Generated from IDL interface "JavaService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 22 sept. 2026, 20:49:48
 */

public interface JavaServiceOperations
{
	/* constants */
	/* operations  */
	java.lang.String messageFromCpp(java.lang.String message);
	void setCppService(Communication.CppService service);
	void ecrireObjet(org.omg.CORBA.Object objet);
}
