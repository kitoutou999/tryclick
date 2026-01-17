// Charge le nom du projet depuis gradle.properties
val rootProjectName = settings.providers.gradleProperty("rootProjectName").getOrElse("HytalePluginTemplate")
rootProject.name = rootProjectName