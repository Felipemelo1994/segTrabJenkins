pipeline {
    agent any

    parameters {
        booleanParam(name: 'COBERTURA', defaultValue: false, description: 'Gerar relatório de cobertura de código (JaCoCo)')
    }

    stages {
        stage('Build') {
            steps {
                sh 'mvn -B clean compile'
            }
        }

        stage('Testes') {
            steps {
                // Falhas de teste não interrompem o pipeline: o plugin JUnit marca o build como UNSTABLE.
                sh 'mvn -B test -Dmaven.test.failure.ignore=true'
            }
            post {
                always {
                    junit 'target/surefire-reports/*.xml'
                }
            }
        }

        stage('Cobertura') {
            when {
                expression { params.COBERTURA }
            }
            steps {
                sh 'mvn -B jacoco:report'
                recordCoverage(tools: [[parser: 'JACOCO', pattern: 'target/site/jacoco/jacoco.xml']])
            }
        }
    }
}
