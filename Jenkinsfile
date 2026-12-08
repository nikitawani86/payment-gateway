pipeline{
	agent any 
	
	tools{
	 maven3 'Maven-3.9'
	}
	
	stages {
		stage('checkout'){
		steps{
			checkout scm
		}
		}
	
	
	stage('Build Auth Service'){
	 steps{
		dir('auth-service'){
		sh 'mvn clean package'
		}
	 }
	
	}
	
	stage('Build Discovery Server'){
		steps{
		dir('discovery-server'){
		sh 'mvn clean package'
		}
		}
	}
	
		stage('Build merchant-service'){
		steps{
		dir('customer-service'){
		sh 'mvn clean package'
		}
		}
	}
	
		stage('Build notification-service'){
		steps{
		dir('notification-service'){
		sh 'mvn clean package'
		}
		}
	}
	
		stage('Build payment-service'){
		steps{
		dir('payment-service'){
		sh 'mvn clean package'
		}
		}
	}
	}
	
	post{
	success {
	echo "All builds completed successfully"
	}
	failure{
	
	echo "Build failed"
	}
	
	}
	

}