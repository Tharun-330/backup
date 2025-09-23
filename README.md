# Demo Spring Boot App (WAR + Docker)

This project demonstrates:
- Java 17 + Maven
- WAR packaging (for Tomcat)
- JUnit + JaCoCo + SonarQube support
- Docker containerization
- Compatible with Jenkins pipelines

## Build WAR
```bash
mvn clean package -DskipTests
```

Artifact:
```
target/demo-app-0.0.1-SNAPSHOT.war
```

## Run on Tomcat
Copy WAR to Tomcat webapps folder:
```bash
cp target/demo-app-0.0.1-SNAPSHOT.war /var/lib/tomcat9/webapps/demo-app.war
sudo systemctl restart tomcat9
```

## Run on Docker
```bash
docker build -t demo-app:latest .
docker run -d -p 8080:8080 demo-app:latest
```

## API Test
```bash
curl "http://localhost:8080/api/v1/greet?name=Tharun"
```
