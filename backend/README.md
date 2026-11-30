# DevOps-AppGestionDesProjets — Pipeline CI/CD Jenkins

## Architecture du pipeline
Git → Jenkins → Build & Test Maven → Docker Build → Docker Push → Déploiement MySQL → Déploiement backend-app → Vérification avec logs

## Structure du dépôt
- `backend/src/` : code source Spring Boot
- `backend/pom.xml` : dépendances et build Maven
- `backend/Dockerfile` : définition de l'image Docker `backend-app:latest`
- `Jenkinsfile` : pipeline déclaratif CI/CD complet
- `README.md` : documentation du projet et du déploiement

## Prérequis Jenkins
- Plugins Jenkins : Pipeline, Git, Credentials Binding
- Maven et Docker accessibles depuis l'agent Jenkins
- Credential Jenkins `docker-registry-creds` (Username with password) pour l'accès au registre Docker privé

## Vérification du déploiement
```bash
docker ps
docker logs backend-app
