import de.thetaphi.forbiddenapis.gradle.CheckForbiddenApis
import info.solidsoft.gradle.pitest.PitestTask

plugins {
    id("java")
    id("checkstyle")
    id("de.thetaphi.forbiddenapis") version "3.10"
    id("info.solidsoft.pitest") version "1.15.0"
    id("jacoco")
}

group = "hu.sigee"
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
    testImplementation(platform("org.junit:junit-bom:5.14.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.mockito:mockito-core:5.23.0")
    testImplementation("org.mockito:mockito-junit-jupiter:5.23.0")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    implementation("org.apache.logging.log4j:log4j-core:2.25.3")
    implementation("org.apache.logging.log4j:log4j-api:2.25.3")

    testRuntimeOnly("info.solidsoft.gradle.pitest:gradle-pitest-plugin:1.15.0")

    compileOnly("org.projectlombok:lombok:1.18.42")
    annotationProcessor("org.projectlombok:lombok:1.18.42")
    testCompileOnly("org.projectlombok:lombok:1.18.42")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.42")
}

tasks.test {
    useJUnitPlatform()

    finalizedBy(tasks.jacocoTestReport)
}

jacoco {
    toolVersion = "0.8.14"
    reportsDirectory = layout.buildDirectory.dir("customJacocoReportDir")
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)

    reports {
        xml.required = true
        csv.required = false
        html.outputLocation = layout.buildDirectory.dir("jacocoHtml")
    }
}

val haltOnFailure:Boolean = project.findProperty("jacoco.haltOnFailure") == "true"
val classRatio:BigDecimal = project.findProperty("jacoco.classRatio").toString().toBigDecimal()
val instructionRatio:BigDecimal = project.findProperty("jacoco.instructionRatio").toString().toBigDecimal()
val methodRatio:BigDecimal = project.findProperty("jacoco.methodRatio").toString().toBigDecimal()
val branchRatio:BigDecimal = project.findProperty("jacoco.branchRatio").toString().toBigDecimal()
val lineRatio:BigDecimal = project.findProperty("jacoco.lineRatio").toString().toBigDecimal()
val complexityRatio:BigDecimal = project.findProperty("jacoco.complexityRatio").toString().toBigDecimal()

tasks.jacocoTestCoverageVerification {
    dependsOn(tasks.jacocoTestReport)

    violationRules {
        rule {
            enabled = haltOnFailure
            limit {
                counter = "CLASS"
                value = "COVEREDRATIO"
                minimum = classRatio
            }
        }
        rule {
            enabled = haltOnFailure
            limit {
                counter = "INSTRUCTION"
                value = "COVEREDRATIO"
                minimum = instructionRatio
            }
        }
        rule {
            enabled = haltOnFailure
            limit {
                counter = "METHOD"
                value = "COVEREDRATIO"
                minimum = methodRatio
            }
        }
        rule {
            enabled = haltOnFailure
            limit {
                counter = "BRANCH"
                value = "COVEREDRATIO"
                minimum = branchRatio
            }
        }
        rule {
            enabled = haltOnFailure
            limit {
                counter = "LINE"
                value = "COVEREDRATIO"
                minimum = lineRatio
            }
        }
        rule {
            enabled = haltOnFailure
            limit {
                counter = "COMPLEXITY"
                value = "COVEREDRATIO"
                minimum = complexityRatio
            }
        }
    }
}

tasks.named("check") {
    dependsOn(tasks.withType<JacocoCoverageVerification>())
    dependsOn(tasks.withType<PitestTask>())
}

checkstyle {
    toolVersion = "10.12.4"
    configFile = file("${rootDir}/config/checkstyle/checkstyle.xml")
}

tasks.withType<Checkstyle>().configureEach {
    reports {
        xml.required = false
        html.required = true
        html.outputLocation = layout.buildDirectory.file("reports/checkstyle/checkstyle.html")
    }
}

tasks.withType<CheckForbiddenApis> {
    targetCompatibility = JavaVersion.VERSION_21.toString()
    bundledSignatures.addAll(arrayOf("jdk-unsafe", "jdk-deprecated", "jdk-non-portable", "jdk-internal", "jdk-reflection"))
    signaturesFiles = files("config/forbidden-apis/signatures.txt")
    ignoreFailures = false
}

tasks.forbiddenApisMain {
//    bundledSignatures.add("jdk-system-out")
}

pitest {
    junit5PluginVersion.set("1.2.2")
    targetClasses.set(listOf("hu.sigee.*"))
    targetTests.set(listOf("hu.sigee.*"))
    timestampedReports.set(false)
    outputFormats.set(listOf("HTML", "XML"))
    mutators.set(listOf("ALL"))
}
