package Communication;


/**
 * Generated from IDL interface "CppService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 29 sept. 2026, 18:10:15
 */

public interface CppServiceOperations
{
	/* constants */
	/* operations  */
	java.lang.String messageFromJava(java.lang.String message);
	void insererListeVoiture(Communication.Voiture[] listeVoiture);
	void afficherInformations(Communication.Note[] notes, java.lang.String ordre);
	Communication.InformationEtudiant[] InformationsEtudiantNote(Communication.Note[] liste, java.lang.String ordre);
	Communication.InformationEtudiantMatieres[] recupererInformations(Communication.Inscription[] inscriptions);
}
