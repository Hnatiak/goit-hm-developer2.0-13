plugins {
    id("java")
    id("application")
}

application {
    mainClass.set("org.example.Main")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.hibernate.orm:hibernate-core:6.4.4.Final")
    implementation("com.h2database:h2:2.2.224")
    implementation("org.flywaydb:flyway-core:9.22.3")

    implementation("jakarta.persistence:jakarta.persistence-api:3.1.0")

    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    
}

tasks.withType<JavaExec> {
    systemProperty("file.encoding", "UTF-8")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}