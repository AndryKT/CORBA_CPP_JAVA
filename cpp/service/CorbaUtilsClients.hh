#ifndef CORBA_UTILS_CLIENTS_HH
#define CORBA_UTILS_CLIENTS_HH

#include <omniORB4/CORBA.h>
#include <omniORB4/Naming.hh>

#include "Communication.hh"

namespace CorbaUtilsClients {

    // Initialisation de l'ORB
    CORBA::ORB_var initialiserORB(int argc, char* argv[]);

    // Récupération du Naming Service
    CosNaming::NamingContext_var recupererNamingService(CORBA::ORB_ptr orb);

    // Recherche générique du JavaService dans le Naming Service
    Communication::JavaService_var chercherJavaService(CosNaming::NamingContext_ptr namingContext);

}

#endif // CORBA_UTILS_HH