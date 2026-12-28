# 使用 JDK 24 运行环境
FROM eclipse-temurin:24-jre

# 设置容器工作目录
WORKDIR /app

# 复制打包后的 Spring Boot JAR
COPY target/*.jar app.jar

# 声明应用端口
EXPOSE 8080

# 启动 Spring Boot 应用
ENTRYPOINT ["java", "-jar", "app.jar"]