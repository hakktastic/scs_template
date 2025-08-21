# 🚀 Run
This guide walks you through running the service locally.

## Prerequisites

Make sure you have the following installed:

- Java 21 or higher
- Maven 3.9+
- Docker
- IDE (e.g., IntelliJ IDEA, VS Code – optional but helpful)

### Clone the Repository

```shell
   git clone https://github.com/hakktastic/scs_template.git
   cd scs_template
   git checkout master
```

### Build the Project

```shell
   mvn clean install
```

## Start Docker Compose

```shell
   # start docker compose
   docker compose -f compose.yaml up -d
```

## Enable local configuration

Local configuration is enabled following the [External Application Properties](https://docs.spring.io/spring-boot/reference/features/external-config.html#features.external-config.files) specification of Spring Boot:

```shell      
  mkdir config -f
  mv application-local.yaml config\application-local.yaml
  mv logback-spring.xml config\logback-spring.xml 
```

## Start Application

```shell      
  # start the application
  $env:SPRING_PROFILES_ACTIVE="local"; mvn spring-boot:run
```

## Stop Application & Compose

```shell  
  # stop the application
  mvn spring-boot:stop
  
  # stop compose
  docker compose -f compose.yaml down -v
  
  # cleanup docker resources
  docker network prune -f
  docker volume prune -f
  docker container prune -f 
  docker image prune -f 
```