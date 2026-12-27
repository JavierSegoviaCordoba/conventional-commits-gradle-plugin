plugins { //
    alias(libs.plugins.javiersc.hubdle)
}

hubdle {
    config {
        analysis()
        documentation { api() }
        publishing()
    }
    kotlin {
        jvm {
            features { //
                jvmVersion(JavaVersion.VERSION_17)
                kotest()
            }
        }
    }

    gradle {
        plugin {
            gradlePlugin {
                plugins {
                    create("ConventionalCommitsPlugins") {
                        id = "com.javiersc.semver.gradle.plugin"
                        displayName = "Conventional Commits"
                        description = "Check if commits are conventional"
                        implementationClass =
                            "com.javiersc.conventional.commits.gradle.plugin.ConventionalCommitsPlugin"
                        tags.set(listOf("conventional", "commit", "commits", "conventional commits"))
                    }
                }
            }        }
    }
}
