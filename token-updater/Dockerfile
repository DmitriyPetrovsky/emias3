FROM eclipse-temurin:21-jre-jammy

# Устанавливаем зависимости
RUN apt-get update && apt-get install -y openssl ca-certificates

# Получаем сертификат без использования curl (только openssl)
RUN echo -n | openssl s_client -connect emias.info:443 -servername emias.info -showcerts 2>/dev/null | \
    openssl x509 -outform PEM > emias.crt && \
    keytool -importcert -cacerts -storepass changeit -noprompt -alias emias -file emias.crt

VOLUME /tmp
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar
ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar /app.jar"]