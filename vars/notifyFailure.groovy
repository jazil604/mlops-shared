def call(String recipient) {
    emailext(
        to: recipient,
        subject: "Jenkins FAILED: ${env.JOB_NAME} #${env.BUILD_NUMBER}",
        body: "Build failed: ${env.BUILD_URL}"
    )
}
