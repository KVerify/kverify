import org.gradle.api.Project
import org.gradle.api.provider.Property
import org.gradle.api.publish.maven.MavenPom

infix fun <T : Any> Property<T>.set(value: T): Unit = this.set(value)

fun MavenPom.configureMavenCentralMetadata(project: Project) {
    name set "kverify-${project.name}"
    description set "KVerify - Kotlin Multiplatform validation library with a type-safe DSL"
    inceptionYear set "2024"
    url set LibrarySettings.GITHUB_URL

    organization {
        name set LibrarySettings.GITHUB_ORG
        url set "https://github.com/${LibrarySettings.GITHUB_ORG}"
    }

    developers {
        developer {
            name set "tessoir"
            email set "real.tessoir@gmail.com"
        }
    }

    issueManagement {
        system set "GitHub"
        url set "${LibrarySettings.GITHUB_URL}/issues"
    }

    licenses {
        license {
            name set "The Apache Software License, Version 2.0"
            url set "https://www.apache.org/licenses/LICENSE-2.0.txt"
        }
    }

    scm {
        connection set "scm:git:ssh://github.com/${LibrarySettings.GITHUB_ORG}/${LibrarySettings.GITHUB_REPO}.git"
        url set LibrarySettings.GITHUB_URL
    }
}
