# 🔐 Chiffrement de César (ChaineCryptee) - Java & Maven

Une implémentation en Java d'un algorithme de chiffrement et déchiffrement par décalage (Code de César). L'application traite spécifiquement les chaînes de caractères composées de lettres majuscules et d'espaces. 

Ce projet a été conçu avec une approche rigoureuse axée sur la qualité logicielle, en utilisant le Développement Piloté par les Tests (TDD) et une gestion de projet automatisée.

## 🚀 Fonctionnalités et Architecture

L'architecture de la classe principale `ChaineCryptee` a été pensée pour être robuste et évolutive :

* **Chiffrement / Déchiffrement :** Transformation bidirectionnelle des chaînes basée sur une clé de décalage (ex: un décalage de 3 transforme 'A' en 'D').
* **Patron de Conception "Fabrique" (Factory Pattern) :** L'instanciation des objets est sécurisée. Le constructeur a été rendu privé pour éviter toute ambiguïté. La création d'instances s'effectue exclusivement via des méthodes de classe statiques (`deCryptee` et `deEnClair`).
* **Sécurité & Gestion d'erreurs :** Prise en charge stricte des valeurs invalides, incluant la gestion des chaînes `null` et le filtrage des caractères non autorisés via la levée d'exceptions.
* **Optimisation de la mémoire :** Représentation interne optimisée où seule la chaîne cryptée est stockée en mémoire, démontrant une capacité de refactoring sans impacter l'interface publique de la classe.
* **Journalisation (Logging) :** Intégration de la bibliothèque SLF4J pour le suivi et l'affichage des événements lors de l'exécution.

## 🛠️ Stack Technique & Outils de Qualité

Le cycle de vie du projet est entièrement géré via **Maven**, démontrant une maîtrise de l'écosystème Java standard :

* **Langage :** Java 17
* **Build Tool :** Maven (utilisation du Maven Wrapper)
* **Tests Unitaires (TDD) :** JUnit 4
* **Analyse Statique :** Intégration du plugin Checkstyle pour garantir le respect strict des conventions de codage Google.
* **Packaging Avancé :** Configuration des plugins Maven (Assembly/Shade) pour la génération d'une archive autonome et exécutable (Uber-JAR) incluant toutes les dépendances.

## 💻 Compilation et Exécution

*(Maven s'occupe de la gestion des dépendances et de la compilation, aucune installation locale n'est requise grâce au wrapper).*

**1. Lancer la suite de tests (JUnit) :**
```bash
mvn test