package Communication;


/**
 * Generated from IDL interface "CppService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 26 sept. 2026, 13:59:12
 */

public interface CppServiceOperations
{
	/* constants */
	/* operations  */
	java.lang.String messageFromJava(java.lang.String message);
	void insererListeVoiture(Communication.Voiture[] listeVoiture);
	void afficherInformations(Communication.Note[] notes, java.lang.String ordre);
}
