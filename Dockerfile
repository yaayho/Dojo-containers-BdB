# Etapa de construcción JRE
FROM eclipse-temurin:27-jdk-alpine AS jlink-builder

WORKDIR /

# Copiar únicamente las dependencias
COPY modules.txt modules.txt

RUN jlink --module-path $JAVA_HOME/jmods \
              --add-modules $(cat modules.txt) \
              --strip-debug \
              --compress=zip-6 \
              --no-header-files \
              --no-man-pages \
              --output /custom-jre

# Imagen mínima para ejecutar la app
FROM alpine:latest

# Directorio de trabajo dentro del contenedor
WORKDIR /app

ENV JAVA_HOME=/opt/jre
ENV PATH=$JAVA_HOME/bin:$PATH

# Copiamos el JAR generado por Maven al contenedor
COPY target/*.jar app.jar

# Crear usuario y grupo sin privilegios
RUN addgroup -S spring && adduser -S spring -G spring

# Logs con permisos para el usuario no root
RUN mkdir -p /app/logs && chown -R spring:spring /app

# Copiar JRE porsonalizado
COPY --from=jlink-builder /custom-jre $JAVA_HOME

USER spring

# Exponemos el puerto en el que corre la app (8010 según application.yml)
EXPOSE 8010

# Opciones JVM pensadas para contenedor
ENTRYPOINT ["java", \
            "-XX:+UseContainerSupport", \
            "-XX:MaxRAMPercentage=75.0", \
            "-Djava.security.egd=file:/dev/./urandom", \
            "-jar", "/app/app.jar"]