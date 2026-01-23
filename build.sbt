import com.peknight.build.gav
import com.peknight.build.gav.*
import com.peknight.build.sbt.*

commonSettings

lazy val http4s = (project in file("."))
  .settings(name := "http4s")
  .aggregate(
    http4sCore.jvm,
    http4sCore.js,
    http4sDemo.jvm,
    http4sDemo.js,
  )

lazy val http4sCore = (crossProject(JVMPlatform, JSPlatform) in file("http4s-core"))
  .settings(name := "http4s-core")
  .settings(crossDependencies(
    gav.http4s,
    peknight.catsEffect
  ))

lazy val http4sDemo = (crossProject(JVMPlatform, JSPlatform) in file("http4s-demo"))
  .settings(name := "http4s-demo")
  .settings(crossDependencies(
    gav.http4s,
  ))
  .settings(crossTestDependencies(
    gav.http4s.ember.client,
    scalaTest.flatSpec,
    typelevel.catsEffect.testingScalaTest,
  ))
  .settings(libraryDependencies ++= Seq(
    jvmTestDependency(logback.classic),
  ))

