ThisBuild / organization := "io.github.hive-glaxy"
ThisBuild / version      := "0.2.0"
ThisBuild / scalaVersion := "2.13.18"

// 仅在提供了 GITHUB_TOKEN 时启用发布与 GitHub Packages 解析（CI 自带，本地可缺省）
val hasGithubToken = sys.env.contains("GITHUB_TOKEN")
val publishSettings = if (hasGithubToken) Seq(
  ThisBuild / githubOwner      := "hive-glaxy",
  ThisBuild / githubRepository := "utils"
) else Seq(credentials := Nil, githubSuppressPublicationWarning := true)

lazy val root = (project in file("."))
  .settings(publishSettings)
  .settings(
    name := "hive-utils",
    Compile / run / fork := true,
    libraryDependencies ++= Seq(
      "org.chipsalliance" %% "chisel" % "7.13.0",
      "com.lihaoyi" %% "sourcecode" % "0.4.2", // regif: SymbolName 隐式取名
      "org.scalatest" %% "scalatest" % "3.2.19" % Test
    ),
    addCompilerPlugin("org.chipsalliance" % "chisel-plugin" % "7.13.0" cross CrossVersion.full),
    Compile / unmanagedSources / excludeFilter := "MaskedLiteral.scala",
  )
