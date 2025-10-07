pipeline {
  agent any

  options {
    buildDiscarder(logRotator(numToKeepStr: '10'))
    timestamps()
    ansiColor('xterm')
    timeout(time: 30, unit: 'MINUTES')
  }

  environment {
    APP_NAME = 'employee-service'
    MVN_CMD = 'mvn -B -DskipTests=false'
  }

  stages {
    stage('Checkout') {
      steps {
        echo "Checking out code..."
        checkout scm
      }
    }

    stage('Build & Test') {
      steps {
        echo "Running: ${env.MVN_CMD} clean test package"
        sh "${env.MVN_CMD} clean test package"
      }
      post {
        always {
          // publish junit reports (if tests generated xmls)
          junit 'target/surefire-reports/*.xml'
        }
      }
    }

    stage('Archive') {
      steps {
        archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
        echo "Artifact archived (if build produced a jar)."
      }
    }

    // optional: quick smoke test (commented by default)
    // stage('Smoke (optional)') {
    //   steps {
    //     sh "nohup java -jar target/*jar > app.log 2>&1 & sleep 4 || true"
    //     sh "curl -fsS http://localhost:8081/employees || true"
    //   }
    // }
  }

  post {
    success {
      echo "Build #${env.BUILD_NUMBER} succeeded."
    }
    failure {
      echo "Build #${env.BUILD_NUMBER} failed."
    }
    always {
      cleanWs()
    }
  }
}
