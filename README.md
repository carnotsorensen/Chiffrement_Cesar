[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/jQJuzoQa)
# TP Maven-JUnit
L'objet de cet exercice est de réaliser une classe `ChaineCryptee` qui permettra de chiffrer/déchiffrer une chaîne de caractères (**composée de lettres majuscules et d'espace**).
Le chiffrement utilise une méthode par décalage.
La valeur du décalage représente la clé de chiffrement.
Par exemple, une clé de valeur trois transformera un `'A'` en `'D'`.

La classe `ChaineCryptee` disposera
* des attributs pour la chaîne *en clair* et le décalage,
* un constructeur pour initialiser les instances à partir d'une chaîne en clair et du décalage,
* la méthode `String decrypte()` qui retourne la chaîne en clair,
* la méthode `String crypte()` qui retourne la chaîne chiffrée,
Vous pourrez utilisez pour cela la [méthode `decaleCaractere`](https://gist.github.com/hal91190/4f3a0941e652e82a5e1c572834d97827),
* la possibilité d'initialiser une instance à partir d'une chaîne cryptée et d'un décalage.
Pour éviter l'ambiguïté au niveau du constructeur, vous utiliserez le [modèle de conception Fabrication](http://fr.wikipedia.org/wiki/Fabrique_%28patron_de_conception%29#Autres_avantages_et_variantes).
Pour cela,
    * créez les méthodes de classe `ChaineCryptee deCryptee(String, int)` et `ChaineCryptee deEnClair(String, int)`,
    * rendez le constructeur privé.
La création des instances se fait maintenant à l'aide des deux méthodes de classe.

De plus, le projet sera géré avec [Maven](https://maven.apache.org/) et vous utiliserez une approche pilotée par les tests pour la réalisation, i.e. écrivez toujours un test avant le code et pensez au refactoring.
Le framework de tests devra être [JUnit 4](https://junit.org/junit4/) (ou [5](https://junit.org/junit5/) si vous préférez).
Vous rédigerez votre code source en respectant les [conventions de codage](https://google.github.io/styleguide/javaguide.html) du guide de stype _Google_.
Enfin, la prise en compte des contraintes se fera par de la gestion d’erreurs et des exceptions.

Il pourra éventuellement être nécessaire de [configurer le proxy](http://maven.apache.org/guides/mini/guide-proxies.html) (http://wwwcache.uvsq.fr:3128) pour accéder au dépôt Maven.

À chaque étape, validez vos modifications avec `git` et si nécessaire, exécutez le cycle maven adapté pour vérifier vos manipulations.

1.  Quelles conventions utilise Maven pour l’arborescence des répertoires ?
    > La convention par défaut qu'utilise Maven est "Convention over Configuration", ce qui signifie que si nous respectons cette structure, nous n'aurons pas besoin de spécifier les chemins dans le fichier pom.xml. Maven les détecte automatiquement et configure les différentes phases (compilation, tests, etc.) en fonction de cette arborescence.
1.  Examinez le projet Maven ainsi que le fichier de description et répondez aux questions suivantes :
    1.  Dans quel répertoire se trouvent les fichiers sources du projet ? Les sources des tests ?
        > les fichiers sources du projet se trouvent dans `src/main/java/fr/uvsq/cprog/mvnjunit/App.java`
        > les fichiers sources des tests du projet se trouvent dans `src/test/java/fr/uvsq/cprog/mvnjunit/AppTest.java`
    1. Quelles sont les coordonnées du projet ?
        >  groupId : fr.uvsq.cprog (Identifiant du groupe)
            artifactId : mvnjunit (Nom unique du projet )
            version : 1.0-SNAPSHOT (version du projet)
    1. À quoi sert la propriété `project.build.sourceEncoding` ?
        > La propriété `project.build.sourceEncoding` dans Maven est utilisée pour spécifier l'encodage des fichiers source du projet. Elle est particulièrement importante pour garantir que les fichiers sources, comme les fichiers Java et les fichiers de ressources (propriétés, XML, etc.), sont correctement interprétés lors des différentes phases du cycle de vie Maven, telles que la compilation et les tests.
    1. Quelles versions des sources et de la JVM sont utilisés ?
        > Version des sources (source) : Détermine la version du langage Java utilisée pour écrire le code. Dans notre projet c'est la version: 1.7.
        > Version de la JVM cible (target) : Détermine la compatibilité du bytecode avec une version particulière de la JVM.dans notre projet c'est la version : 1.7
    1. Quelle version de JUnit est configurée ? À quoi sert la balise `scope` ?
        > La version du JUnit configurée est la version 4.11
        > La balise `scope` dans Maven est utilisée pour définir la portée d'une dépendance, c'est-à-dire dans quelles phases du cycle de vie du projet Maven (compilation, test, exécution, etc.) une dépendance doit être disponible.
    1. À quoi sert la section `pluginManagement` ?
        > la section `pluginManagement`permet de définir les versions et les configurations par défaut des plugins, mais les plugins eux-mêmes ne sont pas automatiquement activés dans le projet. Ils doivent être explicitement déclarés dans la section plugins de build pour être utilisés.
1.  Modifiez la configuration du projet de la façon suivante :
    1.  fixez la version des sources et des .class pour utiliser la version 17 de Java
    1.  utilisez la dernière version stable de JUnit 4 (cf. [MVNRepository](https://mvnrepository.com/))
1.  Ajoutez un fichier `.gitignore` adapté aux projets Maven (cf. [A collection of .gitignore templates](https://github.com/github/gitignore)) et ajoutez-y les fichiers et répertoires de votre IDE.
1.  Quelle commande Maven permet de :
    1.  créer un `jar` du projet ?
        > Pour créer un fichier `jar` de notre projet Maven, nous utilisons la commande 
        > mvn package
    1. lancer les tests ?
        > mvn test
    1. supprimer tous les fichiers issus de la compilation ?
        > mvn clean
1.  Ajoutez une classe `ChaineCryptee` et une classe `ChaineCrypteeTest` dans les répertoires et packages appropriés.
    Supprimez les classes d'exemple `App` et `AppTest`.
1.  Énumérez une liste de cas de tests à réaliser en n'oubliant pas les cas d'erreur.
    > Test de base du chiffrement :<br>
        Entrée : A, décalage de 3. 
        Résultat attendu : D. 
      Test du déchiffrement avec décalage positif :<br>
        Entrée cryptée : D, décalage de 3.
        Résultat attendu après décryptage : A.
      Test avec plusieurs lettres : <br>
        Entrée : HELLO, décalage de 2.
        Résultat attendu : JGNNQ.
      Test avec des espaces : <br>
        Entrée : HELLO WORLD, décalage de 5.
        Résultat attendu : MJQQT BTWQI.
      Test du retour à l’alphabet (zéro-décalage) :<br>
        Entrée : Z, décalage de 1.
        Résultat attendu : A.
      Test d'une chaîne vide :<br>
        Entrée : "", décalage de 2.
        Résultat attendu : "".
      Test d'un décalage négatif :<br>
        Entrée : HELLO, décalage de -2.
        Résultat attendu : FCJJM.
      Test de gestion d'erreurs :<br>
        Tester avec une chaîne contenant des caractères non valides (par exemple, des chiffres ou des caractères spéciaux).
        Résultat attendu : lever une exception ou ignorer les caractères non valides.
1.  Pour chaque cas de test,
    1. écrivez le test JUnit correspondant dans la classe de test,
    1. vérifiez qu’il échoue,
    1. implémentez la fonctionnalité dans la classe,
    1. vérifiez que le test passe,
    1. appliquez un étape de refactoring sur les tests et la classe si nécessaire.
1.  Comment se comporte votre classe si la chaîne passée au constructeur est `null` ?
Vous pouvez utiliser le débogueur pour identifier le problème (s'il y a un problème) au niveau de `crypte`.
    >  Lorsque nous passons une chaîne `null` et que nous exécutons le code avec un débogueur, le débogueur nous montre une `NullPointerException` au moment où l'application appel la fonction `crypte`.
    1. ajoutez un test pour prendre en compte la chaîne `null`,
    1. si nécessaire, modifiez la classe pour faire passer le test
1. Changez la représentation interne de la classe : seule la chaîne cryptée est stockée (plus la chaîne en clair).
    * effectuez les modifications nécessaires sans changer l'interface de la classe (les tests ne seront donc pas impactés).
1.  Modifiez le POM pour intégrer la vérification des conventions de codage avec [`checkstyle`](http://maven.apache.org/plugins/maven-checkstyle-plugin/) en utilisant les conventions _Google_.
1.  Ajoutez une méthode `main` qui démontre quelques fonctionnalités de la classe, puis modifiez le POM pour que le jar généré soit exécutable (cf. [Apache Maven JAR Plugin](https://maven.apache.org/plugins/maven-jar-plugin/index.html))
1.  Modifiez la méthode `main` pour que les différents affichages se fassent à l'aide de la bibliothèque de logging [`SLF4J`](http://www.slf4j.org/)
1. En utilisant le plugin [assembly](https://maven.apache.org/plugins/maven-assembly-plugin/) (ou le plugin [shade](https://maven.apache.org/plugins/maven-shade-plugin/)), générez une archive du projet contenant ses dépendances (uber-jar)
