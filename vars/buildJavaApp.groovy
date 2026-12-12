def call() {
    stage('Compile') {
        sh 'mvn compile'
    }

    stage('Test') {
        sh 'mvn test'
    }

    stage('Package') {
        sh 'mvn package'
    }
}
