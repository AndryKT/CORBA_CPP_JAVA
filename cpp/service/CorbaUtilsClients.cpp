#include "CorbaUtilsClients.hh"
#include <iostream>

namespace CorbaUtilsClients {

    CORBA::ORB_var initialiserORB(int argc, char* argv[])
    {
        return CORBA::ORB_init(argc, argv);
    }

    CosNaming::NamingContext_var recupererNamingService(CORBA::ORB_ptr orb)
    {
        CORBA::Object_var namingObj = orb->resolve_initial_references("NameService");
        if (CORBA::is_nil(namingObj)) {
            std::cerr << "Impossible de résoudre NameService" << std::endl;
            return CosNaming::NamingContext::_nil();
        }

        CosNaming::NamingContext_var namingContext = CosNaming::NamingContext::_narrow(namingObj);
        return namingContext;
    }

    Communication::JavaService_var chercherJavaService(CosNaming::NamingContext_ptr namingContext)
    {
        CosNaming::Name name;
        name.length(1);
        name[0].id = CORBA::string_dup("JavaService");
        name[0].kind = CORBA::string_dup("");

        CORBA::Object_var serviceObj = namingContext->resolve(name);
        if (CORBA::is_nil(serviceObj)) {
            std::cerr << "Service JavaService non trouvé dans le NameService" << std::endl;
            return Communication::JavaService::_nil();
        }

        Communication::JavaService_var javaService = Communication::JavaService::_narrow(serviceObj);
        return javaService;
    }

}