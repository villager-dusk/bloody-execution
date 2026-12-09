# Bloody-Execution

源码来源：bloody_execution_1.19.2forge.rar

用 JDK 17，从当前版本目录运行 Gradle Wrapper。构建配置以 build.gradle 为准。

Forge：net.minecraftforge:forge:1.19.2-43.4.1

从授权渠道获取依赖，并将以下版本放到本目录的 libs 文件夹。
Epicfight19.5.26.jar, bloodybits-1.2.1-1.19.2.jar, impactful-19.5.8.jar

构建脚本中的本地依赖声明

    implementation fg.deobf("libs:Epicfight19.5.26:1.0.0")
    implementation fg.deobf("libs:bloodybits-1.2.1-1.19.2:1.0.0")
    implementation fg.deobf("libs:impactful-19.5.8:1.0.0")
