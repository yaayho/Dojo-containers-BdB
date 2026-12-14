# Imagen de servidor web nginx para ejecutar la app
FROM nginx:1.31-alpine

# Reemplaza el index por defecto y copia los estáticos
RUN rm -rf /usr/share/nginx/html/*
COPY nginx/static/ /usr/share/nginx/html/

# Configuración mínima: gzip + cache de estáticos + fallback a index.html
COPY nginx/nginx.conf /etc/nginx/conf.d/default.conf

# Exponemos  puerto http
EXPOSE 8000