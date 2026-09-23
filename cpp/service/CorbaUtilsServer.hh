// #ifndef CORBA_UTILS_SERVER_HH
#ifndef CORBA_UTILS_SERVER_HH
#define CORBA_UTILS_SERVER_HH

#include <omniORB4/CORBA.h>
#include <omniORB4/Naming.hh>

#include "Communication.hh"

namespace CorbaUtilsServer {

    /**
     * Initialise et active le RootPOA.
     */
    PortableServer::POA_var initPOA(CORBA::ORB_ptr orb);

    /**
     * Récupère le contexte du Naming Service.
     */
    CosNaming::NamingContext_var getNamingContext(CORBA::ORB_ptr orb);

    /**
     * Active le serviteur et l'enregistre dans le Naming Service.
     */
    Communication::CppService_var registerService(
        PortableServer::POA_ptr rootPOA,
        CosNaming::NamingContext_ptr namingContext,
        PortableServer::Servant servant,
        const char* serviceName
    );
    

} // namespace CorbaUtilsServer

#endif // CORBA_UTILS_SERVER_HH