ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.8.4"

lazy val root = (project in file("."))
  .settings(
    name := "Auxiliar 4",
    libraryDependencies += "org.scalameta" %% "munit" % "1.3.5" % Test
  )
