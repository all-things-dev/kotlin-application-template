import gradle.kotlin.dsl.accessors._068a28e570142d93b0e4ce81cc396e9c.implementation
import gradle.kotlin.dsl.accessors._068a28e570142d93b0e4ce81cc396e9c.testImplementation
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

// Plugins common for submodules
plugins {

	// Spring Boot plugin configuration
	id("org.springframework.boot")

	// Spring Boot dependency management configuration
	id("io.spring.dependency-management")

	// Kotlin compiler plugin for JVM
	kotlin("jvm")

	// Kotlin plugin for Spring
	kotlin("plugin.spring")
}

group = "dev.all-things.reference"
version = "1.0.0-SNAPSHOT"

// Spring Boot dependency overrides
// extra["slf4j.version"] = "2.0.12"

// Enabled by 'Java' plugin
java {

	// Java target compatibility
	targetCompatibility = JavaVersion.VERSION_27
}

// Enabled by 'Kotlin' plugin
kotlin {

	// JDK specific toolchain configuration
	jvmToolchain(27)

	compilerOptions {
		freeCompilerArgs.add("-Xjsr305=strict")

		// Kotlin target compatibility
		jvmTarget = JvmTarget.JVM_27
	}
}

// JUnit platform configuration
tasks.withType<Test> {
	useJUnitPlatform()
}

// Dependencies common for submodules
dependencies {

	// Logging
	implementation("org.springframework.boot:spring-boot-starter-log4j2")
	implementation("com.lmax:disruptor:4.0.0") // Required by Log4j2 for asynchronous logging

	// Spring framework
	implementation("org.springframework.boot:spring-boot-starter-web")

	// Kotlin
	implementation("org.jetbrains.kotlin:kotlin-reflect")

	// Testing
	testImplementation("org.springframework.boot:spring-boot-starter-test")
}

configurations {
	all {
		// Disabling default 'logback' logging in favor of Log4j2
		exclude(group = "org.springframework.boot", module = "spring-boot-starter-logging")

		// Disabling (unused) SnakeYAML dependency
		exclude(group = "org.yaml", module = "snakeyaml")
	}
}