module.exports = {
    proxy: 'http://127.0.0.1:8080/SistemaComercialEPS', // Cambia el puerto si tu servidor Tomcat está en un puerto diferente
    files: ['WEB-INF/**/*.jsp', 'WEB-INF/**/*.html', 'WEB-INF/**/*.css', 'WEB-INF/**/*.js', 'WEB-INF/**/*.htm', 'WEB-INF/**/*.xml'], // Rutas de los archivos a observar
};