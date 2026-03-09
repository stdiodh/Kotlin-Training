plugins {
	kotlin("jvm") version "2.2.21"
	application
}

group = "com.stdiodh"
version = "0.0.1-SNAPSHOT"
description = "Kotlin basic training"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(21)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	testImplementation(kotlin("test"))
}

kotlin {
	compilerOptions {
		freeCompilerArgs.add("-Xjsr305=strict")
	}
}

application {
	mainClass.set("MainKt")
}

tasks.withType<Test> {
	useJUnitPlatform()
}
