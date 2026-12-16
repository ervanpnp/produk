pipeline {
    agent any

    environment {
        APP_NAME = 'produk'
        IMAGE_NAME = 'produk-service'
        HOST_PORT = '8081'
        CONTAINER_PORT = '8081'
    }

    stages {
        stage('Checkout Code') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test (Maven)') {
            steps {
                // Di Windows, gunakan mvnw.bat, bukan ./mvnw
                bat 'mvnw.bat clean package -DskipTests=false'
            }
        }

        stage('Build Docker Image') {
            steps {
                script {
                    bat "docker build -t ${IMAGE_NAME}:${BUILD_NUMBER} -t ${IMAGE_NAME}:latest ."
                }
            }
        }

        stage('Deploy ke Docker Desktop') {
            steps {
                script {
                    bat "docker stop ${APP_NAME} || exit 0"
                    bat "docker rm ${APP_NAME} || exit 0"
                    bat "docker run -d --name ${APP_NAME} -p ${HOST_PORT}:${CONTAINER_PORT} ${IMAGE_NAME}:latest"
                }
            }
        }
    }

    post {
        success {
            echo "Sukses! Service produk berjalan di http://localhost:${HOST_PORT}"
        }
        failure {
            echo "Build gagal. Periksa log pada stage yang berwarna merah."
        }
    }
}