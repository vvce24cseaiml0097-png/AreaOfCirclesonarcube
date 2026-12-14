
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out code from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Maven project'
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running JUnit tests'
                bat 'mvn test'
            }
        }
    }

    post {
        success {
            echo 'AreaOfCircle Build Successful!'
        }

        failure {
            echo 'Build Failed!'
        }
    }
}
