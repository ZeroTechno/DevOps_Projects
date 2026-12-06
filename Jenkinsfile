pipeline {
    agent {
        label 'remote-worker'
    }

    stages {
        stage('Verify Remote Node & Isolation') {
            steps {
                echo 'Running on isolated remote Jenkins agent...'
                sh 'hostname'
                sh 'uname -a'
                sh 'pwd'
            }
        }

        stage('Simulated Remote Build') {
            steps {
                sh 'mkdir -p build-output && echo "Build artifact generated on $(hostname)" > build-output/artifact.txt'
                sh 'cat build-output/artifact.txt'
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully on remote-worker node.'
        }
    }
}
