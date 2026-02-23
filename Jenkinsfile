pipeline {
    agent any

    stages {

        stage('Build') {
            steps {
                echo 'Compiling project...'
                sh 'echo mvn compile'
            }
        }

        stage('Test') {
            steps {
                echo 'Running tests...'
                sh 'echo mvn test'
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging application...'
                sh 'echo mvn package'
            }
        }

        stage('Push Images') {
            steps {
                echo 'Building Docker image...'
                sh 'echo docker build'
                echo 'Pushing Docker image to registry...'
                sh 'echo docker push'
            }
        }

        stage('Trigger Kubernetes') {
            steps {
                echo 'Updating Kubernetes cluster using Helm...'
                sh 'echo helm upgrade'
            }
        }
    }
}
