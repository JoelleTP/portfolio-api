# Portfolio Backend

Ce projet est le backend Java de mon portfolio. Il utilise **Tomcat 10.1**, **PostgreSQL 18** et expose des endpoints REST JSON.  

> **Attention :** les mots de passe admin, clé JWT sont présents dans ce dépôt. Ce n’est **pas sécurisé pour un usage public**. À usage local seulement. Pour un vrai déploiement en ligne : supprimer les secrets du dépôt, utiliser des variables d’environnement ou un fichier de configuration non versionné et changer le mot de passe admin et la clé JWT.

---

## Prérequis

1. **JDK 25** (ou compatible) installé sur votre machine.
2. **Maven** (pour compiler le projet).
3. **PostgreSQL 18** installé.
4. **Tomcat 10.1.48** installé et configuré.

---

## Étapes pour lancer le projet

### 1. Cloner le repository

### 2. Restaurer la base de données PostgreSQL

1. Démarrer PostgreSQL
2. Créer une base vide portfolio
3. Restaurer le dump de la base de données fourni : 

```bash
psql -U postgres -d portfolio -f portfoliodb_dump.sql
```
Assurez-vous d’être dans le dossier où se trouve le fichier portfoliodb_dump.sql.

### 3. Compiler le projet

```bash
mvn clean package
```
Cette commande génère le fichier portfolio-api.war dans target

### 4. Deployer sur Tomcat

1. Copier le fichier .war dans le dossier webapps de Tomcat.
2. Démarrer le serveur : exécuter le fichier startup.bat dans le fichier bin
3. Vérifier que le backend est accessible sur http://localhost:8080/portfolio-api/

### 5. Tester avec Postman

1. Tester les requêtes get disponible sans autorisation
2. Tester avec le login administrateur POST http://localhost:8080/portfolio-api/api/admin/login

**Body (JSON) :**
```json
{
  "username": "admin",
  "password": "password"
}
```

3. Utiliser le JWT reçu dans les requêtes post, put et delete avec le header : Authorization: Bearer <token>
 