FROM eclipse-temurin:21-jdk

ENV CATALINA_HOME=/opt/tomcat
ENV PATH=$CATALINA_HOME/bin:$PATH

RUN curl -fSL http://downloads.apache.org/tomcat/tomcat-11/v11.0.9/bin/apache-tomcat-11.0.9.tar.gz  -o tomcat.tar.gz && \
    mkdir -p $CATALINA_HOME && \
    tar -xzf tomcat.tar.gz -C $CATALINA_HOME --strip-components=1 && \
    rm tomcat.tar.gz

RUN rm -rf $CATALINA_HOME/webapps/*

COPY SISGECOPRODUCCION/SistemaComercialEPS.war $CATALINA_HOME/webapps/ROOT.war

# Agrega las credenciales al catalina.properties
RUN echo "sisgeco.entorno=desarrollo" >> $CATALINA_HOME/conf/catalina.properties && \
    echo "sisgeco.comercial.servidor=38.43.139.233" >> $CATALINA_HOME/conf/catalina.properties && \
    echo "sisgeco.comercial.puerto=5432" >> $CATALINA_HOME/conf/catalina.properties && \
    echo "sisgeco.comercial.usuario=sesuser" >> $CATALINA_HOME/conf/catalina.properties && \
    echo "sisgeco.comercial.candado=8*Fik0xB\$u5w_Bv+" >> $CATALINA_HOME/conf/catalina.properties && \
    echo "sisgeco.comercial.bd=sisgeco_comercial_dev" >> $CATALINA_HOME/conf/catalina.properties && \
    echo "sisgeco.seguridad.bd=sisgeco_seguridad_nuevo_dev" >> $CATALINA_HOME/conf/catalina.properties

EXPOSE 8080

CMD ["sh", "/opt/tomcat/bin/catalina.sh", "run"]
