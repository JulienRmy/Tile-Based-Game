Bonjours 

Pour lancer le programe nous recomendons d'utiliser VScode permettant de lancer directement depuis 
la page ./view/EcranAccueil.java

Néanmois si jous n'avait pas VScode vous pouvez executer les commandesdepuis la racine

javac -d out -cp lib/*.jar PROJET-POO-GROUPE-88/view/*.java PROJET-POO-GROUPE-88/controller/*.java PROJET-POO-GROUPE-88/model/*.java

puis

java -cp out:lib/*.jar package1.Main
(pour windoxs remplacée : pas ;)

ou

javac -d out $(find . -name "*.java")

puis

java view/EcranAccueil.java