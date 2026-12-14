# Etapa de construcción JRE
FROM eclipse-temurin:27-jdk-alpine AS jlink-builder

WORKDIR /

ARG MODULES_JAVA=java.base,java.sql,java.logging

RUN jlink --module-path $JAVA_HOME/jmods \
              --add-modules $MODULES_JAVA \
              --strip-debug \
              --compress=zip-6 \
              --no-header-files \
              --no-man-pages \
              --output /custom-jre

# Imagen mínima para ejecutar la app
FROM alpine:latest

# Directorio de trabajo dentro del contenedor
WORKDIR /opt/h2

ENV JAVA_HOME=/opt/jre
ENV PATH=$JAVA_HOME/bin:$PATH

# Copiar JRE porsonalizado
COPY --from=jlink-builder /custom-jre $JAVA_HOME

# Copiamos el JAR del repositorio Maven
COPY h2/h2-*.jar /opt/h2/h2.jar

# Crear usuario y grupo sin privilegios
RUN addgroup -S h2group && adduser -S -G h2group h2user

# Directorio de datos
RUN mkdir -p /opt/h2/data && chown -R h2user:h2group /opt/h2

USER h2user

# Exponemos los puerto en el que corre la app (H2_WEB_PORT H2_TCP_PORT)
EXPOSE 8082 9092

#VOLUME ["/opt/h2/data"]

ENTRYPOINT ["java", "-cp", "/opt/h2/h2.jar", "org.h2.tools.Server", \
            "-tcp", "-tcpAllowOthers", "-tcpPort", "9092", \
            "-web", "-webAllowOthers", "-webPort", "8082", \
            "-baseDir", "/opt/h2/data"]