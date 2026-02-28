FROM eclipse-temurin:21-jdk

# Kotlin compiler を取得（公式GitHubリリースのZIPを利用）
ARG KOTLIN_VERSION=2.0.21
WORKDIR /opt
RUN apt-get update && apt-get install -y curl unzip && rm -rf /var/lib/apt/lists/* \
  && curl -L -o kotlin.zip https://github.com/JetBrains/kotlin/releases/download/v${KOTLIN_VERSION}/kotlin-compiler-${KOTLIN_VERSION}.zip \
  && unzip kotlin.zip -d /opt \
  && rm kotlin.zip
ENV PATH="/opt/kotlinc/bin:${PATH}"

WORKDIR /app
