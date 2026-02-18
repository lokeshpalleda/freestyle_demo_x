pipeline {
    // Directs Jenkins to run the pipeline on any available agent
    agent any

    stages {
        stage('Build') {
            steps {
                // Simulating a build step
                echo 'Building the Hello World application...'
                sh 'echo "Hello, World!" > hello.txt'
            }
        }

        stage('Test') {
            steps {
                // Simulating a test step (checks if the file was created)
                echo 'Running tests...'
                sh 'grep "Hello, World!" hello.txt'
            }
        }

        stage('Output') {
            steps {
                // Displays the final output to the console
                echo 'Final Application Output:'
                sh 'cat hello.txt'
            }
        }
    }

    // Optional: Actions to take after stages complete
    post {
        success {
            echo 'Pipeline completed successfully!'
        }
        failure {
            echo 'Pipeline failed. Please check the logs.'
        }
    }
}
