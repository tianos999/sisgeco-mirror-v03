#Chicos este dickerfile es una propuesta

# JDK 21
FROM eclipse-temurin:21-jdk

# variable de entorno para Tomcat
ENV CATALINA_HOME /opt/tomcat
ENV PATH $CATALINA_HOME/bin:$PATH

# Equipo esto descarga y descomprime el tomcat 10.1.24 pero si deseamos cambiar la version no hay problema se hace
RUN curl -O https://downloads.apache.org/tomcat/tomcat-10/v10.1.24/bin/apache-tomcat-10.1.24.tar.gz && \
    mkdir -p $CATALINA_HOME && \
    tar -xzf apache-tomcat-10.1.24.tar.gz -C $CATALINA_HOME --strip-components=1 && \
    rm apache-tomcat-10.1.24.tar.gz

# Elimina aplicaciones por defecto (opcional pero recomendable)
RUN rm -rf $CATALINA_HOME/webapps/*

# Copia el WAR generado por Maven al directorio webapps de Tomcat
COPY SISGECOPRODUCCION/SistemaComercialEPS.war $CATALINA_HOME/webapps/ROOT.war

# Puerto pero se puede cambiar
EXPOSE 8080

# Comando de inicio
CMD ["catalina.sh", "run"]