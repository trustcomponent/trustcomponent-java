plugins {
    `java-library`
    `maven-publish`
    signing
}

group = "com.trustcomponent"
version = providers.environmentVariable("TC_VERSION").orElse("0.0.0-dev").get().removePrefix("v")

java {
    toolchain { languageVersion = JavaLanguageVersion.of(25) }
    withSourcesJar()
    withJavadocJar()
}

tasks.compileJava { options.release = 11 }
tasks.withType<Javadoc>().configureEach { (options as StandardJavadocDocletOptions).addStringOption("Xdoclint:none", "-quiet") }

sourceSets { main { java.srcDir("api/src/main/java") } }

repositories { mavenCentral() }

dependencies {
    // The models carry Jackson annotations: without them on the compile classpath javac warns once per annotated class in customer builds.
    api("com.fasterxml.jackson.core:jackson-annotations:2.21")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.21.1")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.21.1")
    testImplementation("org.junit.jupiter:junit-jupiter:5.11.4")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test { useJUnitPlatform() }

publishing {
    publications {
        create<MavenPublication>("sdk") {
            artifactId = "trustcomponent-java"
            from(components["java"])
            pom {
                name = "TrustComponent SDK for Java"
                description = "Official TrustComponent SDK for Java: TrustCaptcha, TrustAnalytics, TrustMonitoring, Trust VAT Checker and the platform API."
                url = "https://docs.trustcomponent.com"
                licenses { license { name = "MIT"; url = "https://opensource.org/license/mit" } }
                developers { developer { name = "Trustcaptcha GmbH"; email = "mail@trustcomponent.com"; organization = "Trustcaptcha GmbH" } }
                scm { url = "https://github.com/trustcomponent/trustcomponent-java"; connection = "scm:git:https://github.com/trustcomponent/trustcomponent-java.git" }
            }
        }
    }
    repositories {
        maven { name = "staging"; url = uri(layout.buildDirectory.dir("staging-deploy")) }
        // The package registry of the GitLab project, written by the master pipeline with the job token.
        providers.environmentVariable("CI_JOB_TOKEN").orNull?.let { jobToken ->
            maven {
                name = "gitlab"
                url = uri("${providers.environmentVariable("CI_API_V4_URL").get()}/projects/${providers.environmentVariable("CI_PROJECT_ID").get()}/packages/maven")
                credentials(HttpHeaderCredentials::class) { name = "Job-Token"; value = jobToken }
                authentication { create<HttpHeaderAuthentication>("header") }
            }
        }
    }
}

signing {
    val key = providers.environmentVariable("SIGNING_PRIVATE_KEY")
    if (key.isPresent) {
        useInMemoryPgpKeys(providers.environmentVariable("SIGNING_KEY_ID").orNull, key.get(), providers.environmentVariable("SIGNING_PASSWORD").orNull)
        sign(publishing.publications["sdk"])
    }
}

// Smoke test against a running stack (../smoke/java), not part of `test`: ./gradlew smoke with TC_API_KEY, TC_SMOKE_WEBSITE_ID, TC_HOST.
val smoke = sourceSets.create("smoke") {
    java.srcDir("../smoke/java")
    compileClasspath += sourceSets.main.get().output + configurations.runtimeClasspath.get()
    runtimeClasspath += output + compileClasspath
}
tasks.register<JavaExec>("smoke") {
    classpath = smoke.runtimeClasspath
    mainClass = "Smoke"
}
