import com.peknight.build.gav
import com.peknight.build.gav.*
import com.peknight.build.sbt.*

commonSettings

lazy val http4s = (project in file("."))
  .settings(name := "http4s")
  .aggregate(http4sCore.projectRefs *)

lazy val http4sCore = (projectMatrix in file("http4s-core"))
  .settings(name := "http4s-core")
  .settings(libraryDependencies ++= dependencies(
    gav.http4s,
    peknight.catsEffect
  ))
  .jvmPlatform(scalaVersions = Seq(scala.scala3.version))
  .jsPlatform(scalaVersions = Seq(scala.scala3.version))
