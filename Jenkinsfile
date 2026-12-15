pipeline {
    agent any

    environment {
        APP_NAME = 'produk-service'
        IMAGE_NAME = 'produk-service-local'
        // Port host di laptop Anda (8081) diarahkan ke port Spring Boot (8080)
        // Gunakan port lain selain 8080 agar tidak bentrok dengan Jenkins
        HOST_PORT = '8081'
        CONTAINER_PORT = '8080'
    }

    stages {
        stage('Checkout Code') {
            steps {
                checkout scm
            }
        }

        stage('Build & Test (Maven)') {
            steps {
                // Memberikan izin eksekusi pada Maven Wrapper lalu build .jar
                sh 'chmod +x mvnw'
                sh './mvnw clean package -DskipTests=false'
            }
        }

        stage('Build Docker Image') {
            steps {
                script {
                    // Membangun image lokal dengan tag nomor build dan latest
                    sh "docker build -t ${IMAGE_NAME}:${BUILD_NUMBER} -t ${IMAGE_NAME}:latest ."
                }
            }
        }

        stage('Deploy ke Docker Desktop') {
            steps {
                script {
                    // Hapus kontainer lama jika sedang berjalan agar tidak bentrok nama/port
                    sh "docker stop ${APP_NAME} || true"
                    sh "docker rm ${APP_NAME} || true"

                    // Jalankan kontainer baru di background
                    sh "docker run -d --name ${APP_NAME} -p ${HOST_PORT}:${CONTAINER_PORT} ${IMAGE_NAME}:latest"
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
