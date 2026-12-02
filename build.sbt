ThisBuild / scalaVersion := "3.9.0"

lazy val root = (project in file("."))
  .settings(
    name := "aoc-2026",
    version := "0.1.0",
    libraryDependencies +=
      "org.scalameta" %% "munit" % "1.0.4" % Test
  )