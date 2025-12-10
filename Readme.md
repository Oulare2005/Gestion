Présentation

Gestion est une application Android développée en Java qui implémente un système de contrôle d’accès basé sur les rôles (RBAC).
Chaque utilisateur possède un rôle déterminé (Administrateur, Préposé résidentiel, Préposé d’affaires), et ce rôle définit exactement quelles pages et fonctionnalités il peut utiliser.
L’application met l’accent sur la sécurité, la centralisation des données et l’authentification sécurisée.


 Objectifs du projet

Gérer l’accès aux fonctionnalités selon le rôle utilisateur.

Assurer une inscription sécurisée avec vérification du courriel.

Authentifier les utilisateurs via Firebase Authentication.

Afficher uniquement les pages correspondant à chaque rôle.

Centraliser les données des clients et utilisateurs dans une base Firebase.




 Rôles définis
 Administrateur

Accès complet à toutes les pages

Gestion des utilisateurs

Configuration des options de sécurité

Accès aux clients résidentiels et d’affaires


 Préposé aux clients résidentiels

Accès uniquement à la liste des clients résidentiels

Aucun accès aux clients d’affaires

Aucun accès aux paramètres administratifs


 Préposé aux clients d’affaires

Accès à la liste des clients d’affaires uniquement

Aucun accès aux clients résidentiels

Aucun accès aux paramètres administratifs


 Sécurité et Authentification

L’application applique plusieurs mesures de sécurité :

Vérification du courriel via lien ou code de validation

Possibilité d’utiliser un mot de passe temporaire fourni par l’admin

Politiques de mot de passe strictes

Protection contre les attaques par force brute

Stockage sécurisé via Firebase Authentication




 Processus d’inscription

Saisie du courriel ou mot de passe temporaire

Réception d’un code ou d’un lien de vérification

Création du compte (nom d’utilisateur, mot de passe, rôle)

Redirection vers la page de connexion




 Fonctionnalités principales

Connexion sécurisée pour tous les utilisateurs

Page d’administration (admin seulement)

Page des clients résidentiels

Page des clients d’affaires

Affichage dynamique selon le rôle connecté




 Technologies utilisées

Java (Android Studio)

Firebase Authentication

Firebase Realtime Database

Layouts XML pour l’interface

Architecture simple et évolutive




 Avantages de l’application

Interface intuitive et facile à utiliser

Sécurité renforcée grâce à Firebase

Données centralisées dans une seule base

Architecture évolutive permettant d’ajouter facilement de nouvelles pages et rôles