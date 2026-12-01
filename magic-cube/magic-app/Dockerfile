# ============================================================
# Stage 1: Builder (构建阶段)
# ============================================================
# 使用 JDK 21 (Spring Boot 4.x 推荐 LTS 版本)
FROM eclipse-temurin:21-jdk AS builder

WORKDIR /workspace

# 1. 复制 Maven 包装器和父 POM
# 这一步非常关键：先复制 POM 文件，利用 Docker 缓存层
#COPY settings.xml /root/.m2/settings.xml
#COPY pom.xml .
#COPY .mvn .mvn
#COPY mvnw .
#COPY lib /root/.m2/repository

# 2. 复制所有子模块的 POM 文件
# 必须复制所有模块的 pom.xml，否则 Maven 无法解析多模块依赖树
#COPY magic-domain/pom.xml magic-domain/pom.xml
#COPY magic-core/pom.xml magic-core/pom.xml
#COPY magic-resource/pom.xml magic-resource/pom.xml
#COPY magic-snapshot/pom.xml magic-snapshot/pom.xml
#COPY magic-app/pom.xml magic-app/pom.xml

# 3. 预下载依赖 (解决本地/私有库依赖问题)
# -B: 批量模式
# 此步骤会根据所有 pom.xml 下载依赖到容器内的 ~/.m2/repository
# 如果依赖了本地 install 的 SNAPSHOT 包，请确保该包已部署到远程私有仓库(Nexus/Artifactory)
# 或者，如果是纯本地开发测试，可在此步前通过 ARG 传入 settings.xml 指向本地仓库映射
#RUN chmod +x mvnw && ./mvnw dependency:go-offline -B
#RUN --mount=type=bind,source=/Users/yong/.m2/repository,target=/root/.m2/repository \
#    chmod +x mvnw && ./mvnw dependency:go-offline -B

# 4. 复制所有源代码
#COPY magic-domain/src magic-domain/src
#COPY magic-core/src magic-core/src
#COPY magic-resource/src magic-resource/src
#COPY magic-snapshot/src magic-snapshot/src
#COPY magic-app/src magic-app/src


# 5. 打包多模块项目
# -DskipTests: 跳过测试，测试应在 CI 流水线单独运行
# -pl module-web -am: 可选，只构建 web 模块及其依赖，加速构建
#RUN ./mvnw clean package -pl magic-app -am  -DskipTests -B
#RUN --mount=type=bind,source=/Users/yong/.m2/repository,target=/root/.m2/repository \
#    ./mvnw package -DskipTests -B

# 6. 提取分层 Jar (Spring Boot 4.x 特性)
#RUN java -Djarmode=tools -jar magic-app/target/magic-app-1.0-SNAPSHOT.jar   extract --layers /workspace/extracted
COPY magic-app/target/magic-app-*.jar application.jar
RUN java -Djarmode=tools -jar application.jar extract --layers --destination extracted

# ============================================================
# Stage 2: Runner (运行阶段)
# ============================================================
FROM eclipse-temurin:21-jre AS runner

LABEL maintainer="magic cube"
LABEL description="Magic cube App"

WORKDIR /application

# 7. 安装必要工具 (时区、健康检查)
RUN apt-get update && \
    apt-get install -y --no-install-recommends curl tzdata && \
    rm -rf /var/lib/apt/lists/*

# 8. 设置时区
ENV TZ=Asia/Shanghai
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 9. 安全加固：创建非 root 用户
RUN groupadd -r spring && useradd -r -g spring spring
USER spring:spring

# 10. 按顺序复制分层内容，优化 Docker 缓存
# dependencies (最少变动) -> application (最多变动)
COPY --from=builder --chown=spring:spring /workspace/extracted/dependencies/ ./
COPY --from=builder --chown=spring:spring /workspace/extracted/spring-boot-loader/ ./
COPY --from=builder --chown=spring:spring /workspace/extracted/snapshot-dependencies/ ./
COPY --from=builder --chown=spring:spring /workspace/extracted/application/ ./
COPY --from=builder --chown=spring:spring /workspace/application.jar app.jar

# 11. 暴露端口
EXPOSE 8080

# 12. JVM 调优
ENV JAVA_OPTS="-XX:MaxRAMPercentage=75.0 -XX:+UseG1GC -Djava.security.egd=file:/dev/./urandom"

# 13. 健康检查 (需引入 actuator)
HEALTHCHECK --interval=30s --timeout=3s --start-period=60s --retries=3 \
    CMD curl -f http://localhost:8080/actuator/health || exit 1

# 14. 启动命令
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
