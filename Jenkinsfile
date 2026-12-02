
 pipeline {
        agent any

        stages {

        stage("checkout") {

                steps {
                        echo "source code checkout complete"
                }

                }


                stage("verify environment") {

                steps {
                        sh "java -version"
                        sh "git --version"
                        sh "mvn -version"

                }
                }


                stage("build") {
                        steps {
                                sh "mvn clean compile"
                }
                }

                stage("test") {
                        steps {
                                sh "mvn test"
                }
                }

                stage("package") {
                        steps {
                                sh "mvn package -DskipTests"


                }
                }
                }

                post {
                        success {
                                echo "CI pipeline completed successfully"
                }


                        failure {

                                echo "CI pipeline failed. check logs"

                }
                always {

                        echo "pipeline execution finished"

                }
                }
                }
