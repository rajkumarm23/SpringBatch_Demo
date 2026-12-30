pipeline {
agent any
    tools {
        jdk 'JDK'
        maven 'Maven'
    }
    stages {
        stage('Checkout') {
            steps {
                echo 'Fetching source code from github repo...'
                checkout scm
            }
        }
        stage('Build') {
            steps {
                echo 'Building the application...'
                bat 'mvn clean compile'
            }
        }
        stage('Unit Test') {
            steps {
                echo 'Running unit tests...'
                bat 'mvn test'
            }
        }
        stage('Package') {
            steps {
                echo 'Packaging the application...'
                bat 'mvn clean package -DskipTests'
            }
        }
        stage('Artifact') {
            steps {
                echo 'Archiving the artifact...'
                archiveArtifacts artifacts: 'target/SpringBatch_Demo-0.0.1-SNAPSHOT.war', fingerprint: true
            }
        }
        stage('Deploy') {
            environment {
                TOMCAT_HOME = 'C:\\Program Files\\Apache Software Foundation\\Tomcat 11.0'
            }

            steps {
                echo 'Deploying application to Windows Tomcat...'

                bat '''
                    @echo off

                    echo Checking Tomcat installation...
                    echo TOMCAT_HOME=%TOMCAT_HOME%

                    if not exist "%TOMCAT_HOME%\\webapps" (
                        echo ERROR: Tomcat webapps directory not found.
                        exit /b 1
                    )

                    if not exist "target\\SpringBatch_Demo-0.0.1-SNAPSHOT.war" (
                        echo ERROR: WAR file not found.
                        exit /b 1
                    )

                    copy /Y "target\\SpringBatch_Demo-0.0.1-SNAPSHOT.war" "%TOMCAT_HOME%\\webapps\\SpringBatch_Demo.war"
                    if errorlevel 1 (
                        echo ERROR: Failed to deploy WAR to Tomcat.
                        exit /b 1
                    )
                '''
            }
        }
    }
}