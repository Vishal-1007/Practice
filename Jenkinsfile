pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                git 'https://github.com/Vishal-1007/Practice.git'
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean package -DskipTests'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Docker Build') {
            steps {
                bat 'docker build -t order-service .'
            }
        }

        stage('Run Container') {
            steps {
                bat 'docker run -d -p 8081:8080 order-service'
            }
        }
    }
}