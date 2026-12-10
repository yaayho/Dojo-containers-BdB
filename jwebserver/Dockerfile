# Imagen oficial de Java (JRE) para ejecutar la app
FROM eclipse-temurin:27-jre

# Directorio de trabajo dentro del contenedor
WORKDIR /web

# Copiamos archivos estáticos del frontend (index.html, app.js, styles.css)
COPY ../static/ .

# Exponemos  puerto http
EXPOSE 8000

# Comando para ejecutar la aplicación
# -b 0.0.0.0 permite acceso externo, -p especifica el puerto, -d especifica el directorio a servir
ENTRYPOINT ["jwebserver", "-b", "0.0.0.0", "-p", "8000", "-d", "/web"]