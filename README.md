# Tizih Begginers Spring Boot Content Calendar Application

<img src="https://upload.wikimedia.org/wikipedia/commons/4/44/Spring_Framework_Logo_2018.svg" alt="Spring Logo" width="300">

This repository contains my Content Calendar application built with Spring Boot during my Spring Boot begginers course. I developed this project as part of my self learning journey during my internship season, following a comprehensive Spring Boot course on YouTube that spanned over one month. The course provided a structured approach to learning modern Java development with the Spring ecosystem, starting from fundamental concepts and progressing to production ready applications.

## Project Overview

The Content Calendar application is a RESTful API service that allows users to manage content items efficiently. Each content entry includes properties such as an identifier, title, description, status, content type, creation timestamp, last update timestamp, and an optional URL. The application demonstrates a complete implementation of CRUD operations with proper data validation and error handling. It follows a layered architecture with clear separation between the web layer, business logic, and data access layer, making it maintainable and scalable.

## Course Learning Journey

### Introduction to Spring Ecosystem

The course began with an introduction to the broader Spring ecosystem, providing context for how Spring Boot fits into the larger framework landscape. I learned about the Spring Framework as the foundation that provides core features like dependency injection and application context management. Spring Cloud was introduced as a set of tools for building distributed systems and microservices. Spring Shells were explored for building command line applications with Spring. The focus then shifted to Spring Boot specifically, understanding how it simplifies application development through convention over configuration. Spring Boot Starters were explained as curated dependency sets that streamline project setup, and auto configuration was demystified as the mechanism that automatically configures beans based on classpath dependencies.

### Building the Content Calendar Application

The practical portion of the course centered around building the Content Calendar application from scratch. I learned to create a new project using the Spring Initializr web interface, selecting appropriate dependencies for web development, data access, and database connectivity. The pom.xml file structure was explained in detail, covering its role in dependency management and build configuration. A simple hello world endpoint was created to verify the application setup and understand the request response lifecycle.

### Core Spring Concepts

Understanding the fundamental Spring concepts was crucial for building a solid foundation. Inversion of Control was explained as the principle where the framework manages object creation and lifecycle instead of the application code. The Application Context serves as the central container that holds and manages all beans within the application. Dependency Injection was explored as the mechanism through which components receive their dependencies rather than creating them directly. These concepts formed the backbone of the entire application architecture.

### Spring MVC and REST API Development

Spring MVC was used to build the web layer with RESTful endpoints. Various annotations were utilized throughout the development process. RestController marks the class as a REST controller that handles HTTP requests and returns JSON responses. RequestMapping defines the URL patterns for different endpoints. GetMapping specifically handles HTTP GET requests. Repository annotation indicates that a class is a data access component. PostConstruct defines initialization methods to be executed after dependency injection. RequestBody maps HTTP request bodies to Java objects. CrossOrigin enables cross origin resource sharing for frontend applications. NotEmpty and NotBlank provide validation constraints on fields.

The implementation covered full CRUD functionality including creation, retrieval, updating, and deletion of content items. Cross origin resource sharing was configured to allow consumption of the API from frontend applications. Data validation was implemented using Bean Validation annotations, ensuring that incoming data meets business requirements before processing.

### Database Connectivity and Data Access

Database integration formed a substantial portion of the learning journey. The course covered configuring data sources for connecting to different database systems. The JdbcTemplate was explored as a low level approach for executing SQL queries and processing results. Spring Data repositories provide a higher level abstraction that simplifies database access through interfaces.

The database technology stack was explained in depth, showing how Spring Data JPA uses Hibernate as the object relational mapping provider. Hibernate interacts with the JDBC layer, which communicates with the underlying database. For the Content Calendar application, the H2 in memory database was used, which provides a lightweight solution requiring no separate installation. This approach was ideal for development and testing purposes.

### Production Ready Features

The course addressed features necessary for production deployments. Configuration properties were explored for externalizing application settings outside the codebase. The concept of profiles was introduced, enabling environment specific configuration for development, testing, and production scenarios. Spring Boot Actuator was implemented to provide production monitoring capabilities, exposing endpoints for health checks, metrics, and application information.

### Deployment Strategies

The final section covered various deployment approaches. Uber JAR packaging was demonstrated as a method for creating a single executable archive containing all application dependencies. Docker containerization was introduced, showing how to create consistent deployment environments using containers. Native image generation using GraalVM was explored for improving startup performance and reducing memory footprint in production.

## Project Structure

The application follows the standard Spring Boot project structure with a well organized package hierarchy. The main package contains the application entry point and all core components. Configuration classes handle application specific settings. Controllers define the REST endpoints. Model classes represent domain objects and entities. Repository interfaces provide data access abstraction. Resource files include configuration properties and static assets.

## Technologies Used

The application was built using the Spring Framework with Spring Boot for simplified configuration and development. Spring MVC handles the web layer with RESTful endpoints. Spring Data JPA with Hibernate manages object relational mapping. The H2 database serves as the embedded data store. Maven handles build automation and dependency management.

## Running the Application

### Prerequisites

Java Development Kit version 17 or higher is required. Maven is used for build automation. Docker is optional for containerized deployment.

### Local Development

Run the main method in the ContentCalenderApplication class to start the application. It will run on port 8081 and connect to the H2 in memory database. The H2 console is accessible for database inspection.

### Docker Deployment

Build the container image using the Spring Boot Maven plugin. The resulting image can be run as a container for consistent deployment across environments.

## Screenshots

### Hello World
![Hello World](./screenshots/helloWorld.png)

### First Spring Boot Get Request 
![First Spring Boot Get Request](./screenshots/firstGetRequest.png)

### H2 Database Console
![H2 Database Console](./screenshots/h2Console.png)

### H2 Database Console Tables Rows
![H2 Database Console Tables Rows](./screenshots/tablesRows.png)

## Acknowledgments

This project was completed as a self learning initiative during my internship season. The comprehensive YouTube course of Dan Vegan provided structured learning from fundamentals to advanced topics. The hands on approach of building a complete application helped solidify theoretical concepts through practical implementation.

## Future Enhancements

Potential improvements include adding user authentication and authorization, implementing pagination for large datasets, integrating PostgreSQL for production, adding comprehensive test coverage, and implementing a frontend application to consume the API.

---

This project represents a significant milestone in my Spring Boot learning journey. The skills acquired during this one month course have provided a strong foundation for building enterprise Java applications.

Completed: 29 June 2026