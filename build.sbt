import com.peknight.build.gav
import com.peknight.build.gav.*
import com.peknight.build.sbt.*

commonSettings

lazy val http4s = (project in file("."))
  .settings(name := "http4s")
  .aggregate(
    http4sCore.jvm,
    http4sCore.js,
  )

lazy val http4sCore = (crossProject(JVMPlatform, JSPlatform) in file("http4s-core"))
  .settings(name := "http4s-core")
  .settings(crossDependencies(
    gav.http4s,
    peknight.catsEffect
  ))

