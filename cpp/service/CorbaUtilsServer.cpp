#include "CorbaUtilsServer.hh"
#include <stdexcept>
// #include "Connection.hh"
#include <iostream>
#include <memory>
#include <cppconn/prepared_statement.h>
#include <cppconn/exception.h>

#include "Communication.hh" 

namespace CorbaUtilsServer {

PortableServer::POA_var initPOA(CORBA::ORB_ptr orb)
{
    CORBA::Object_var obj = orb->resolve_initial_references("RootPOA");
    PortableServer::POA_var rootPOA = PortableServer::POA::_narrow(obj);

    if (CORBA::is_nil(rootPOA)) {
        throw std::runtime_error("Impossible d'obtenir le RootPOA.");
    }

    PortableServer::POAManager_var poaManager = rootPOA->the_POAManager();
    poaManager->activate();

    return rootPOA;
}

CosNaming::NamingContext_var getNamingContext(CORBA::ORB_ptr orb)
{
    CORBA::Object_var namingObj = orb->resolve_initial_references("NameService");
    CosNaming::NamingContext_var namingContext = CosNaming::NamingContext::_narrow(namingObj);

    if (CORBA::is_nil(namingContext)) {
        throw std::runtime_error("Impossible d'obtenir le NamingContext.");
    }

    return namingContext;
}

Communication::CppService_var registerService(
    PortableServer::POA_ptr rootPOA,
    CosNaming::NamingContext_ptr namingContext,
    PortableServer::Servant servant,
    const char* serviceName)
{
    // Activation du servant dans le POA
    PortableServer::ObjectId_var oid = rootPOA->activate_object(servant);
    CORBA::Object_var serviceObj = rootPOA->id_to_reference(oid);

    Communication::CppService_var cppService = Communication::CppService::_narrow(serviceObj);
    if (CORBA::is_nil(cppService)) {
        throw std::runtime_error("Échec du narrow vers Communication::CppService.");
    }

    // Construction du nom CORBA
    CosNaming::Name name;
    name.length(1);
    name[0].id = CORBA::string_dup(serviceName);
    name[0].kind = CORBA::string_dup("");

    // Enregistrement / Rebind dans le Naming Service
    namingContext->rebind(name, cppService);

    return cppService;
}


} // namespace CorbaUtilsServer