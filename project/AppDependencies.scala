import play.core.PlayVersion
import sbt.*

object AppDependencies {

  val mongoDbVersion   = "2.15.0"
  val bootstrapVersion = "10.10.0"
  val playVersion      = 30

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"       %% s"bootstrap-backend-play-$playVersion"    % bootstrapVersion,
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-play-$playVersion"           % mongoDbVersion,
    "uk.gov.hmrc"       %% s"internal-auth-client-play-$playVersion" % "4.4.0",
  )

  val overrides: Seq[ModuleID] = Seq(
    "at.yawk.lz4"       % "lz4-java"        % "1.16.0",
    "ch.qos.logback"    % "logback-core"    % "1.6.8",
    "org.apache.commons"% "commons-lang3"   % "3.22.0"
  )

  val test: Seq[ModuleID] = Seq(
    "org.playframework"      %% "play-test"                          % PlayVersion.current,
    "org.scalatestplus.play" %% "scalatestplus-play"                 % "7.0.2",
    "uk.gov.hmrc.mongo"      %% s"hmrc-mongo-test-play-$playVersion" % mongoDbVersion,
    "org.scalatestplus"      %% "mockito-4-11"                       % "3.2.18.0",
    "uk.gov.hmrc"            %% s"bootstrap-test-play-$playVersion"  % bootstrapVersion
  ).map(_ % Test)

}
