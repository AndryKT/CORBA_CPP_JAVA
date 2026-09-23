L'idée en simple

CORBA permet à un programme d'appeler une fonction qui se trouve dans un autre programme, même écrit dans un autre langage, comme si elle était chez lui. Ici, ton programme Java appellera une fonction de ton programme C++, et inversement.

Pour que ça marche, il faut 4 pièces :

Le contrat (fichier IDL). C'est un petit fichier qui liste les fonctions que chaque serveur propose. Il n'est ni en Java ni en C++, les deux côtés le lisent.
Le code généré. Des outils transforment le contrat en code Java et en code C++, qui gère toute la communication réseau. Tu ne l'écris pas à la main.
Ton code. Pour chaque serveur, tu écris ce que fait chaque fonction, et un main qui démarre le serveur.
L'annuaire (omniNames). C'est un programme qui garde la liste « le serveur A est ici, le serveur B est là », pour que chacun retrouve l'autre.


ETAPES:
JAVA:
    mvn dependency:build-classpath -Dmdep.outputFile=classpath.txt

    java -cp "$(cat classpath.txt)" \
        org.jacorb.idl.parser \
        -d java/generer \
        Communication.idl

    javac -cp "$(cat classpath.txt)" -d build/java $(find java -name "*.java")

    Serveur:
    java -cp "$(cat classpath.txt):build/java" server.ServerJava -ORBInitRef NameService=corbaloc::localhost:2809/NameService

    Clients:
    java -cp "$(cat classpath.txt):build/java" client.Client -ORBInitRef NameService=corbaloc::localhost:2809/NameService


C++:
    omniidl -bcxx -Ccpp/generer Communication.idl

Clients:
    g++ \
-Icpp/generer \
-Icpp/service \
cpp/generer/CommunicationSK.cc \
cpp/service/CorbaUtilsClients.cpp \
cpp/client/ClientCpp.cpp \
cpp/db/Connection.cpp \
-o build/ClientCpp \
-lomniORB4 \
-lomnithread
-lmysqlcppconn

./build/ClientCpp -ORBInitRef NameService=corbaloc::localhost:2809/NameService


Serveur:
   g++ \
  -Icpp/generer \
  -Icpp/service \
  cpp/generer/CommunicationSK.cc \
  cpp/service/*.cpp \
  cpp/db/Connection.cpp \
  cpp/server/service/CppServiceImpl.cpp \
  cpp/server/ServeurCpp.cpp \
  -o build/ServeurCpp \
  -lomniORB4 \
  -lomnithread \
  -lmysqlcppconn


      ./build/ServeurCpp -ORBInitRef NameService=corbaloc::localhost:2809/NameService

