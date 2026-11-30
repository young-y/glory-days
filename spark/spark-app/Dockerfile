# syntax=docker/dockerfile:1.7.0
# ==============================
# Stage 1: 构建与分层提取
# ==============================
FROM eclipse-temurin:25-jdk AS builder
WORKDIR /builder

# 先复制依赖描述，利用层缓存
#COPY pom.xml .
#COPY .mvn .mvn
#COPY mvnw  .
#COPY lib /root/.m2/repository
#
#COPY spark-domain/pom.xml  spark-domain/pom.xml
#COPY spark-core/pom.xml  spark-core/pom.xml
#COPY spark-resource/pom.xml  spark-resource/pom.xml
#COPY spark-content/pom.xml  spark-content/pom.xml
#COPY spark-app/pom.xml  spark-app/pom.xml

# 预下载依赖（复用 BuildKit 缓存，不污染镜像）
#RUN chmod +x mvnw
#RUN  --mount=type=cache,target=/root/.m2/repository \
#    chmod +x mvnw && ./mvnw dependency:go-offline -B

# 复制源码并打包
#COPY spark-domain/src spark-domain/src
#COPY spark-core/src spark-core/src
#COPY spark-resource/src spark-resource/src
#COPY spark-content/src spark-content/src
#COPY spark-app/src spark-app/src
#
#RUN --mount=type=cache,target=/root/.m2/repository \
#    ./mvnw clean package -DskipTests -B

# 复制 fat jar 并分层提取（Spring Boot 4 官方推荐 tools 模式）
COPY spark-app/target/spark-app-*.jar application.jar
RUN java -Djarmode=tools -jar application.jar extract --layers --destination extracted

# ==============================
# Stage 2: 运行
# ==============================
FROM eclipse-temurin:25-jre AS runner
WORKDIR /application

# 时区与健康检查工具
RUN apt-get update && \
    apt-get install -y --no-install-recommends tzdata curl && \
    rm -rf /var/lib/apt/lists/*
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 非 root 用户
RUN groupadd -r spring && useradd -r -g spring -s /sbin/nologin spring

# 按“变化频率从低到高”复制四层，最大化缓存命中
COPY --from=builder --chown=spring:spring /builder/extracted/dependencies/ ./
COPY --from=builder --chown=spring:spring /builder/extracted/spring-boot-loader/ ./
COPY --from=builder --chown=spring:spring /builder/extracted/snapshot-dependencies/ ./
COPY --from=builder --chown=spring:spring /builder/extracted/application/ ./
COPY --from=builder --chown=spring:spring /builder/application.jar app.jar
USER spring:spring
EXPOSE 8080

ENV JAVA_OPTS="-XX:MaxRAMPercentage=75.0 -XX:+UseG1GC -Djava.security.egd=file:/dev/./urandom"

HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
    CMD curl -sf http://localhost:8080/actuator/health || exit 1

# exec 使 java 成为 PID 1，正确接收 SIGTERM 实现优雅停机
#ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS org.springframework.boot.loader.launch.JarLauncher"]
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]