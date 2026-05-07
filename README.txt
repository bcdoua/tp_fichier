============================================================
  TP - Les Fichiers en Java
  Classe Dsi2 - ISET Nabeul
============================================================

STRUCTURE DU DOSSIER
---------------------
src/tp/
  Main1.java  -> Exercice 1, Methode 1 : listFiles()
  Main2.java  -> Exercice 1, Methode 2 : list()
  Main3.java  -> Exercice 2, Methode 1 : FilenameFilter
  Main4.java  -> Exercice 2, Methode 2 : FileFilter

============================================================
EXERCICE 1 - Affichage du repertoire courant
============================================================

>> Methode 1 : listFiles()  (Main1.java)
   - rep.listFiles() retourne un tableau File[]
   - On peut appeler directement .isDirectory(), .isFile(),
     .length(), .lastModified() sur chaque element
   - La methode la plus pratique et courante

>> Methode 2 : list()  (Main2.java)
   - rep.list() retourne un tableau String[] (noms seulement)
   - Il faut recreer les objets File manuellement :
     new File(rep, nom)
   - Utile quand on a besoin des noms seulement

Difference cle :
   listFiles() = objets File directement prets a utiliser
   list()      = noms String, il faut recreer les File

============================================================
EXERCICE 2 - Filtrage par lettre initiale
============================================================

>> Methode 1 : FilenameFilter  (Main3.java)
   - Implemente l'interface FilenameFilter
   - Methode : boolean accept(File dir, String nom)
   - Reçoit le repertoire parent ET le nom comme String
   - Utilise avec : rep.listFiles(new Filtre('b'))

>> Methode 2 : FileFilter  (Main4.java)
   - Implemente l'interface FileFilter
   - Methode : boolean accept(File fichier)
   - Reçoit directement l'objet File complet
   - Plus puissant : on peut tester isDirectory(), length()...
     directement dans le filtre
   - Utilise avec : rep.listFiles(new FiltreFile('b'))

Difference cle :
   FilenameFilter -> accept(File dir, String nom)
   FileFilter     -> accept(File fichier)

============================================================
COMMENT EXECUTER DANS ECLIPSE
============================================================
1. Creer un projet Java "tpfichier"
2. Creer le package "tp"
3. Copier les fichiers .java dans src/tp/
4. Executer chaque Main separement (Run As > Java Application)

============================================================
