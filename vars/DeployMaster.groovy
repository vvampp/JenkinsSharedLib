def call(Map params = [:]) {
    def anyParam = params.get('anyparam', 'default')
    echo "DeployMaster called with param: ${anyParam}"
    echo "Deploying to environment: ${anyParam}"
}
