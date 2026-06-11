pipeline {

    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean test'
            }
        }

        stage('Publish Reports') {
            steps {
                junit '**/target/surefire-reports/*.xml'
            }
        }
    }

    // ADD IT HERE
    post {

        success {
            emailext(
                subject: "PASS: BlazeDemo Automation",
                body: "Build Successful",
                to: "saiteja.tadepalli4@gmail.com"
            )
        }

        failure {
            emailext(
                subject: "FAIL: BlazeDemo Automation",
                body: "Build Failed. Check Jenkins.",
                to: "saiteja.tadepalli4@gmail.com"
            )
        }

        always {
            archiveArtifacts artifacts: 'reports/**'
        }
    }
}
