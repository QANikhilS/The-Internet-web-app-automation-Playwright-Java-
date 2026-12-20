
pipeline {
    agent any

    stages {

        // STAGE 1: BUILD AND RUN AUTOMATION TESTS
        stage('Build and Execute Tests') {
            steps {
                echo "Building Playwright Automation Project"

                bat 'mvn clean test -Dsurefire.suiteXmlFiles=testng.xml'
            }
        }

        // STAGE 2: DEPLOY TO QA
        stage('Deploy to QA') {
            steps {
                echo "Deploy to QA"
            }
        }

        // STAGE 3: REGRESSION AUTOMATION TEST
        stage('Regression Automation Test') {
            steps {
                echo "Regression Automation Test"
                echo "Test execution completed in Stage 1"
            }
        }

        // STAGE 4: PUBLISH EXTENT REPORT
        stage('Publish Extent Report') {
            steps {
                publishHTML(target: [
                    allowMissing: true,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'Reports',
                    reportFiles: 'ExtentReport.html',
                    reportName: 'HTML Extent Report',
                    reportTitles: 'Playwright Automation Execution Report'
                ])
            }
        }
    }

    post {
        always {
            // Publish TestNG / Surefire test results
            junit(
                testResults: '**/target/surefire-reports/TEST-*.xml',
                allowEmptyResults: true
            )

            // Archive Extent Report and screenshots
            archiveArtifacts(
                artifacts: 'Reports/**/*,target/surefire-reports/**/*',
                allowEmptyArchive: true
            )
        }

        success {
            echo 'Playwright Automation Build SUCCESS!'
        }

        failure {
            echo 'Playwright Automation Build FAILED!'
        }
    }
}
