# 🎓 MYEXAM - Système de Gestion des Évaluations Universitaires

MYEXAM est une application web d'entreprise conçue pour centraliser, automatiser et sécuriser le processus de gestion des évaluations, des notes et des délibérations académiques au sein d'un établissement d'enseignement supérieur.

 *Projet d'architecture multicouche réalisé dans le cadre de ma Licence en Systèmes Informatiques et Logiciels (SIL) à l'UATM/GASA-FORMATION (Bénin).*

🏗️ Architecture & Stack Technique

L'application repose sur les standards **Java EE / Jakarta EE** avec une séparation stricte des responsabilités :

* **Langage :** Java (JDK)
* **Couche Présentation (Vue) :** JavaServer Faces (**JSF**)
* **Logique Métier & Contrôleurs :** Enterprise JavaBeans (**EJB**) & Contrôleurs Java (Managed Beans)
* **Persistance des données :** JPA (Entity Java Beans) & Base de données relationnelle (**[MySQL / PostgreSQL]**)
* **Sécurité & Contrôle d'accès :** Java Authentication and Authorization Service (**JAAS**)
* **Serveur d'applications :** **WildFly**
* **Environnement de développement :** Apache NetBeans

✨ Fonctionnalités Principales

**🔐 Authentification & Gestion des Rôles (JAAS) :** Sécurisation stricte des accès selon le profil utilisateur (Administrateur, Enseignant, Étudiant).
**📝 Saisie et Suivi des Notes :** Interface dédiée permettant aux enseignants d'enregistrer et de mettre à jour les notes d'évaluations (devoirs, examens) par matière et par promotion.
**📊 Calcul Automatique & Délibérations :** Traitement métier via EJB pour le calcul des moyennes semestrielles, la validation des unités d'enseignement (UE) et la génération des classements.
**👨‍🎓 Espace Étudiant :** Consultation sécurisée des résultats académiques et des relevés de notes.

🖼️ Aperçu des Interfaces

*(Remplace ces lignes en glissant-déposant tes captures d'écran directement ici sur GitHub)*

### 1. Page de connexion sécurisée (JAAS)
![Page de connexion](lien-vers-ton-image-login.png)

### 2. Tableau de bord & Gestion des évaluations
![Tableau de bord](lien-vers-ton-image-dashboard.png)

🚀 Installation et Déploiement Local

1. **Cloner le dépôt :**
   ```bash
   git clone https://github.com
   ```
2. **Configurer la base de données :**
   * Créer la base de données sur votre SGBD local et configurer la *Datasource* correspondante dans le fichier de configuration de **WildFly** (`standalone.xml`).
3. **Déployer sur WildFly :**
   * Ouvrir le projet dans **NetBeans**.
   * Compiler le projet (`Clean and Build`) pour générer l'archive `.war` / `.ear`.
   * Démarrer le serveur **WildFly** et déployer l'application.
4. **Accéder à l'application :**
   * Ouvrir un navigateur à l'adresse `http://localhost:8080/MYEXAM`.

👤 Auteur

**Guy-Marie CAPO-CHICHI**  
*Étudiant en Licence 3 - Systèmes Informatiques et Logiciels (UATM/GASA-FORMATION)*  
* GitHub : [@Guy-Marie06](https://github.com)


--Apperçu des interfaces--

<img width="1346" height="632" alt="Capture d&#39;écran 2026-12-08 112939" src="https://github.com/user-attachments/assets/c019979d-16ef-4ad2-a023-2b761b7f139a" />
_Interface de connexion_

<img width="1349" height="638" alt="Capture d&#39;écran 2026-12-08 113719" src="https://github.com/user-attachments/assets/6651ace9-8175-44cf-92de-f42590c34902" />
_Tableau de bord administrateur - Accueil_
