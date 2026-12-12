# spring-boot-devops

Application de gestion de projets (backend Spring Boot + frontend) avec une chaîne
CI/CD : Jenkins, Maven, SonarQube, Docker, registre privé, déploiement.

Projet réalisé dans le cadre du module DevOps (ESPRIT, UP ASI, 2026-2027).

## Structure

- backend/ : Spring Boot 4.1 (Java 21, Maven wrapper)
- frontend/ : interface utilisateur
- Dockerfile : image du backend (eclipse-temurin:21-jre-alpine)
- Jenkinsfile : pipeline CI/CD

## Prérequis (VM Ubuntu)

- Jenkins (port 8080) avec les plugins SonarQube Scanner et Docker Pipeline
- SonarQube (port 9000), MySQL 8.0 (port 3306), registre Docker privé (port 5000)
- Credentials Jenkins : sonar-token et registry-creds
- L'utilisateur jenkins appartient au groupe docker

## Pipeline

1. GIT : récupération du code
2. Build : compilation Maven
3. Tests : tests unitaires (MySQL requis)
4. SonarQube : analyse de la qualité du code
5. Quality Gate : vérification via l'API SonarQube (les webhooks vers une adresse locale sont refusés)
6. Package : génération du JAR
7. Docker Build : image localhost:5000/backend-app:latest
8. Docker Push : publication dans le registre privé
9. Deploy MySQL : réseau app-net et conteneur mysql
10. Deploy backend-app : conteneur backend-app sur le port 8081
11. Verification : docker ps et docker logs backend-app

## Lancer le pipeline

Dans Jenkins, créer le job Pipeline-SonarQube (Pipeline script from SCM, Git, branche */main,
Script Path Jenkinsfile), puis cliquer sur Build Now.

## Auteure

Sarrah Hedfi, ESPRIT, UP ASI.

---

## Déploiement Kubernetes (minikube)

Les manifestes sont dans le dossier `k8s/` (namespace `devops`) :

| Dossier | Contenu |
| --- | --- |
| `k8s/namespace.yaml` | Namespace devops |
| `k8s/mysql/` | Secret, PV/PVC, Deployment et Service ClusterIP de MySQL |
| `k8s/backend/` | ConfigMap, Deployment et Service NodePort 30081 de Spring Boot |
| `k8s/frontend/` | Deployment et Service NodePort 30080 d'Angular (nginx) |

Déploiement :

    kubectl apply -f k8s/namespace.yaml
    kubectl apply -f k8s/mysql/
    kubectl apply -f k8s/backend/backend-configmap.yaml -f k8s/backend/backend-deployment.yaml -f k8s/backend/backend-service.yaml
    kubectl apply -f k8s/frontend/frontend-deployment.yaml -f k8s/frontend/frontend-service.yaml

Application : http://192.168.49.2:30080 (frontend) et http://192.168.49.2:30081/projet/all (API).
