# Imagen oficial de Java (JRE) para ejecutar la app
FROM eclipse-temurin:27-jre

# Directorio de trabajo dentro del contenedor
WORKDIR /h2

# Copiamos el JAR del repositorio Maven
COPY h2-*.jar h2.jar

# Exponemos los puerto en el que corre la app (H2_WEB_PORT H2_TCP_PORT)
EXPOSE 8082 9092

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-cp", "h2.jar", "org.h2.tools.Server", "-tcp", "-tcpAllowOthers", "-web", "-webAllowOthers"]