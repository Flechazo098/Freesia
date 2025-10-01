dependencies {
    compileOnly("io.papermc.paper:paper-api:1.18.2-R0.1-SNAPSHOT")
    compileOnly("io.netty:netty-all:4.1.118.Final")
    compileOnly(files("libs/ProtocolLib.jar"))
}

repositories {
    mavenCentral()
}
tasks.build {
    dependsOn(tasks.named("shadowJar"))
}
