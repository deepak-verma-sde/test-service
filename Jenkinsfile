
pipeline {
    agent any

    options {
        timestamps()
        timeout(time: 20, unit: 'MINUTES')
        skipDefaultCheckout(true)
    }

    environment {
        DOCKER_IMAGE = 'deepak2222002/test-service:1.0'
        CONTAINER_NAME = 'test-service'
        DOCKER_NETWORK = 'db-network'

        APP_PORT = '8098'
        HOST_PORT = '8098'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm

                sh '''
                    echo "Latest GitHub commit:"
                    git log -1 --oneline
                '''
            }
        }

        stage('Build JAR') {
            steps {
                sh '''
                    mvn clean package -DskipTests

                    echo "Generated JAR:"
                    ls -lh target/*.jar
                '''
            }
        }

        stage('Docker Build') {
            steps {
                sh '''
                    docker build -t "$DOCKER_IMAGE" .

                    echo "Locally built Docker image:"
                    docker images "$DOCKER_IMAGE"
                '''
            }
        }

        stage('Deploy Test Service') {
            steps {
                sh '''
                    echo "Checking Docker network..."

                    docker network inspect "$DOCKER_NETWORK" \
                        >/dev/null 2>&1 || \
                    docker network create "$DOCKER_NETWORK"

                    echo "Removing old container..."

                    docker rm -f "$CONTAINER_NAME" || true

                    echo "Starting new container using local image..."

                    docker run -d \
                        --name "$CONTAINER_NAME" \
                        --restart unless-stopped \
                        --network "$DOCKER_NETWORK" \
                        -p "$HOST_PORT:$APP_PORT" \
                        "$DOCKER_IMAGE"
                '''
            }
        }

        stage('Verify Deployment') {
            steps {
                sh '''
                    echo "Waiting for application startup..."
                    sleep 10

                    STATUS=$(docker inspect \
                        -f '{{.State.Status}}' "$CONTAINER_NAME")

                    echo "Container status: $STATUS"

                    if [ "$STATUS" != "running" ]; then
                        echo "Application failed to start!"
                        docker logs "$CONTAINER_NAME"
                        exit 1
                    fi

                    echo "Running container:"
                    docker ps --filter "name=$CONTAINER_NAME"

                    echo "Application logs:"
                    docker logs --tail 50 "$CONTAINER_NAME"
                '''
            }
        }
    }

    post {
        success {
            echo 'Test Service deployed successfully!'
            echo 'Test Service Port: 8098'
        }

        failure {
            echo 'Test Service deployment failed!'
        }

        always {
            echo 'Test Service pipeline completed.'
        }
    }
}
