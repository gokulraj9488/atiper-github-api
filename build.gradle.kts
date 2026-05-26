plugins {
    java
    id("org.springframework.boot") version "4.0.0"
    id("io.spring.dependency-management") version "1.1.0"
}

group = "com.atiper"
version = "1.0.0"
java.sourceCompatibility = JavaVersion.VERSION_25

repositories {
    mavenCentral()
}

dependencies {
    // Spring Boot Web
    implementation("org.springframework.boot:spring-boot-starter-web")
    
    // JSON Processing
    implementation("com.fasterxml.jackson.core:jackson-databind:2.17.0")
    
    // Testing - Spring Boot Test (includes JUnit 5, MockMvc, AssertJ, etc.)
    testImplementation("org.springframework.boot:spring-boot-starter-test:4.0.0")
    
    // WireMock for mocking HTTP
    testImplementation("org.wiremock:wiremock-standalone:3.3.1")
}

tasks.withType<Test> {
    useJUnitPlatform()
}