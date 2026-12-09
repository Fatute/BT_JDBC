# Stage 1: Build WAR with Maven & JDK 21
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline -B

COPY src ./src
RUN mvn clean package -DskipTests -B

# Stage 2: Run on Tomcat 11 with JDK 21
FROM tomcat:11.0-jdk21-temurin

# Remove default Tomcat webapps
RUN rm -rf /usr/local/tomcat/webapps/*

# Deploy WAR as ROOT so it serves at "/"
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/ROOT.war

ENV JAVA_OPTS="--enable-preview"
ENV PORT=8080
EXPOSE 8080

# Support dynamic PORT (e.g. Render, Railway, Cloud Run) or default 8080
CMD ["sh", "-c", "sed -i \"s/port=\\\"8080\\\"/port=\\\"${PORT:-8080}\\\"/\" /usr/local/tomcat/conf/server.xml && catalina.sh run"]
