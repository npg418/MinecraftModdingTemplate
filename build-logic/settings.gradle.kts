plugins {
    id("dev.panuszewski.typesafe-conventions") version "0.12.2"
}

typesafeConventions {
    conventionCatalog {
        ignorePackageNames = true
    }
}

rootProject.name = "build-logic"