package com.peknight.http4s.demo.client.download

import cats.effect.IO
import cats.effect.testing.scalatest.AsyncIOSpec
import fs2.io.file.{Files, Path}
import org.http4s.Method.GET
import org.http4s.Request
import org.http4s.client.dsl.io.*
import org.http4s.ember.client.EmberClientBuilder
import org.http4s.syntax.literals.uri
import org.scalatest.flatspec.AsyncFlatSpec

class ClientDownloadFlatSpec extends AsyncFlatSpec with AsyncIOSpec:
  "Client" should "pass for download" in {
    val request: Request[IO] = GET(uri"https://github.com/fatedier/frp/releases/download/v0.66.0/frp_0.66.0_linux_amd64.tar.gz")
    EmberClientBuilder.default[IO].withMaxResponseHeaderSize(16384).build
      .flatMap(client => client.run(request))
      .use(response =>
        println(response.headers)
        response.entity.body
          .through(Files[IO].writeAll(Path(request.uri.path.segments.lastOption.fold("frp_linux_amd64.tar.gz")(_.toString))))
          .compile.drain
      )
  }
end ClientDownloadFlatSpec
