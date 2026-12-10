# Imagen oficial de Java (JRE) para ejecutar la app
FROM eclipse-temurin:27-jre

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiamos el JAR generado por Maven al contenedor
COPY target/*.jar app.jar

# Exponemos el puerto en el que corre la app (8010 según application.yml)
EXPOSE 8010 8002

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]