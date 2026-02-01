pipeline {
  agent any

  stages {

    stage('Build') {
      steps {
        sh 'mvn clean package'
      }
    }

    stage('Docker Build') {
      steps {
        sh 'docker build -t app-java:${BUILD_NUMBER} .'
      }
    }

    stage('Run Container') {
      steps {
        sh '''
          docker stop app-java || true
          docker rm app-java || true
          docker run -d --name app-java app-java:${BUILD_NUMBER}
        '''
      }
    }

  }
}
