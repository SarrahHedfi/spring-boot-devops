pipeline {
    agent any

    environment {
        REGISTRY = 'localhost:5000'
        IMAGE    = 'backend-app'
        DB_URL   = 'jdbc:mysql://mysql:3306/test_db?createDatabaseIfNotExist=true'
    }

    stages {
        stage('GIT') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps { dir('backend') { sh './mvnw clean compile' } }
        }
        stage('Tests') {
            steps { dir('backend') { sh './mvnw test' } }
        }
        stage('SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh './mvnw verify org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=DevOps-AppGestionDesProjets -Dsonar.projectName=DevOps-AppGestionDesProjets'
                    }
                }
            }
        }
        stage('Quality Gate') {
            steps {
                withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                    sh '''
                        sleep 15
                        for i in $(seq 1 30); do
                          STATUS=$(curl -s -u "$SONAR_TOKEN:" "http://localhost:9000/api/qualitygates/project_status?projectKey=DevOps-AppGestionDesProjets" | grep -o '"status":"[A-Z]*"' | head -1 | cut -d'"' -f4)
                          echo "Quality Gate: $STATUS"
                          if [ "$STATUS" = "OK" ]; then exit 0; fi
                          if [ "$STATUS" = "ERROR" ]; then exit 1; fi
                          sleep 10
                        done
                        exit 1
                    '''
                }
            }
        }
        stage('Package') {
            steps { dir('backend') { sh './mvnw package -DskipTests' } }
        }
        stage('Docker Build') {
            steps { sh 'docker build -t $REGISTRY/$IMAGE:latest -t $IMAGE:latest .' }
        }
        stage('Docker Push') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'registry-creds', usernameVariable: 'REG_USER', passwordVariable: 'REG_PASS')]) {
                    sh '''
                        echo "$REG_PASS" | docker login $REGISTRY -u "$REG_USER" --password-stdin
                        docker push $REGISTRY/$IMAGE:latest
                    '''
                }
            }
        }
        stage('Deploy MySQL') {
            steps {
                sh '''
                    docker network create app-net || true
                    docker start mysql 2>/dev/null || docker run -d --name mysql -p 3306:3306 -e MYSQL_ROOT_PASSWORD=root mysql:8.0
                    docker network connect app-net mysql || true
                    sleep 20
                '''
            }
        }
        stage('Deploy backend-app') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'registry-creds', usernameVariable: 'REG_USER', passwordVariable: 'REG_PASS')]) {
                    sh '''
                        echo "$REG_PASS" | docker login $REGISTRY -u "$REG_USER" --password-stdin
                        docker stop backend-app || true
                        docker rm backend-app || true
                        docker pull $REGISTRY/$IMAGE:latest
                        docker run -d --name backend-app --network app-net -p 8081:8080 \
                          -e SPRING_DATASOURCE_URL="$DB_URL" \
                          -e SPRING_DATASOURCE_USERNAME=root \
                          -e SPRING_DATASOURCE_PASSWORD=root \
                          $REGISTRY/$IMAGE:latest
                    '''
                }
            }
        }
        stage('Verification') {
            steps {
                sh '''
                    sleep 30
                    docker ps
                    docker logs backend-app
                '''
            }
        }
    }

    post {
        success { echo 'Pipeline CD terminé avec succès.' }
        failure { echo 'Échec du pipeline : consulter les logs du stage en erreur.' }
    }
}
