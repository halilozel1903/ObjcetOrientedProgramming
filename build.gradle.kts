plugins {
    java
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

sourceSets {
    main {
        java.srcDir("src")
    }
    test {
        java.setSrcDirs(listOf("test"))
    }
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:6.1.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.compilerArgs.add("-Xlint:all,-this-escape")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register<JavaExec>("example") {
    group = "examples"
    description = "Runs one example, for instance: ./gradlew example -Pname=Composition"
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass = providers.gradleProperty("name").orElse("Composition").map { "$it.Main" }
    jvmArgs("-Dstdout.encoding=UTF-8")
}
