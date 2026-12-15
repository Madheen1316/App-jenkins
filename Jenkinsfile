pipeline {
    agent any

    stages {

        stage('Git Checkout') {
            steps {
                echo 'Source code is available from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Java application using Maven'
                sh 'mvn clean package'
            }
        }

        stage('Test') {
            steps {
                echo 'Running application tests'
                sh 'mvn test'
            }
        }

    }
}
