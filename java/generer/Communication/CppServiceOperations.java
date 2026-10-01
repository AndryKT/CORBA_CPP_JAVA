package Communication;


/**
 * Generated from IDL interface "CppService".
 *
 * @author JacORB IDL compiler V 3.9
 * @version generated at 1 oct. 2026, 08:36:51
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
