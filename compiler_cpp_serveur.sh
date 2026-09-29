#!/bin/bash

echo "========================================"
echo "     COMPILATION SERVEUR C++ CORBA"
echo "========================================"

# Se placer dans le dossier du projet
cd "$(dirname "$0")"

echo ""
echo "[1/4] Suppression des anciens fichiers générés..."

rm -rf cpp/generer/*
rm -f build/ServeurCpp

echo "Anciens fichiers supprimés."

echo ""
echo "[2/4] Création des dossiers..."

mkdir -p cpp/generer
mkdir -p build

echo "Dossiers créés."

echo ""
echo "[3/4] Génération et compilation du serveur C++..."

omniidl -bcxx -Ccpp/generer Communication.idl

if [ $? -ne 0 ]; then
    echo "Erreur lors de la génération C++ CORBA."
    exit 1
fi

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

if [ $? -ne 0 ]; then
    echo "Erreur lors de la compilation du serveur C++."
    exit 1
fi

echo "Compilation terminée."

echo ""
echo "[4/4] Lancement du serveur C++..."
echo ""

./build/ServeurCpp \
    -ORBInitRef NameService=corbaloc::localhost:2809/NameService