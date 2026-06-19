plugins {
    java
    // Підключаємо Spring Boot та менеджер залежностей
    id("org.springframework.boot") version "3.3.0"
    id("io.spring.dependency-management") version "1.1.5"
}

group = "ua.university"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    // Веб-стартер для створення REST API (контролери, HTTP-методи)
    implementation("org.springframework.boot:spring-boot-starter-web")

    // Стартер для роботи з базою даних через Hibernate / JPA
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    // Драйвер для підключення до реальної бази PostgreSQL
    runtimeOnly("org.postgresql:postgresql")

    // Валідація вхідних даних (перевірка довжини імені, email тощо)
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // Автоматична документація Swagger UI
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.5.0")

    // Тести (JUnit 5, Mockito, Spring Test)
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test> {
    useJUnitPlatform()
}