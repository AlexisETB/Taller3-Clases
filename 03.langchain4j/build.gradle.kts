plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val langchain4jVersion =  "1.23.0"

dependencies {
// Source: https://mvnrepository.com/artifact/dev.langchain4j/langchain4j
    implementation("dev.langchain4j:langchain4j:${langchain4jVersion}")

    implementation("dev.langchain4j:langchain4j-embeddings:${langchain4jVersion}-beta33")

    //openAi
    implementation("dev.langchain4j:langchain4j-open-ai:${langchain4jVersion}")

    // Source: https://mvnrepository.com/artifact/ch.qos.logback/logback-classic
    implementation("ch.qos.logback:logback-classic:1.6.6")
}
