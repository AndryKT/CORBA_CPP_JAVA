package Communication;


/**
 * Generated from IDL interface "JavaService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 1 oct. 2026, 08:57:53
 */

public interface JavaServiceOperations
{
	/* constants */
	/* operations  */
	java.lang.String messageFromCpp(java.lang.String message);
	void setCppService(Communication.CppService service);
	void ecrireVoitureDansFichier(Communication.Voiture[] listeVoiture);
	Communication.Voiture[] lireVoituresDepuisFichier();
}
