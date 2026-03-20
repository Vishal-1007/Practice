pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    stages {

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