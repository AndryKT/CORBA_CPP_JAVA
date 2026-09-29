#!/bin/bash

echo "========================================"
echo "     COMPILATION CLIENT JAVA CORBA"
echo "========================================"

# Se placer dans le dossier du projet
cd "$(dirname "$0")"

echo ""
echo "[1/5] Suppression des anciens fichiers générés..."

rm -rf java/generer/*
rm -rf build/java

echo "Anciens fichiers supprimés."

echo ""
echo "[2/5] Création des dossiers..."

mkdir -p java/generer
mkdir -p build/java

echo "Dossiers créés."

echo ""
echo "[3/5] Génération des classes Java CORBA..."

mvn dependency:build-classpath -Dmdep.outputFile=classpath.txt

java -cp "$(cat classpath.txt)" \
    org.jacorb.idl.parser \
    -d java/generer \
    Communication.idl

if [ $? -ne 0 ]; then
    echo "Erreur lors de la génération CORBA."
    exit 1
fi

echo "Génération terminée."

echo ""
echo "[4/5] Compilation des fichiers Java..."

javac \
    -cp "$(cat classpath.txt)" \
    -d build/java \
    $(find java -name "*.java")

if [ $? -ne 0 ]; then
    echo "Erreur lors de la compilation Java."
    exit 1
fi

echo "Compilation terminée."

echo ""
echo "[5/5] Lancement du client Java..."
echo ""

java -cp "$(cat classpath.txt):build/java" \
    client.Client \
    -ORBInitRef NameService=corbaloc::localhost:2809/NameService