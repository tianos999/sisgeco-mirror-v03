<%@page contentType="text/html" pageEncoding="windows-1252" %>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<div id="divPadreLCM_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LEVANTAR CR&Iacute;TICA MASIVO </p>
            <hr/>
            <div class="mensaje" id="mensajeLCM_Med">                                        
                <c:if test="${isProcesoExitoso}">
                    <span class="lbinfo">SE HA PROCESADO EL ARCHIVO</span>
                </c:if>
                <c:if test="${!isProcesoExitoso}">
                    <span class="lbinfo">CARGAR ARCHIVO DE CR&Iacute;TICAS</span>
                </c:if>    
            </div>
            <hr/>
            <div align="center" class="w100">
                <form:form modelAttribute="subirFicheroCriticas" method="post" enctype="multipart/form-data">                    
                    <table border="0" class="w70" cellspacing="5"  align="center">
                        <thead>
                            <tr>
                                <th class="w50"></th>                                
                                <th class="w50"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td class="tdDer">CARGAR ARCHIVO&nbsp;&nbsp;
                                    <form:input id="archivoSubirFicheroCriticas" path="archivoSubirFicheroCriticas" type="file"/>
                                    &nbsp;&nbsp;&nbsp;&nbsp;
                                </td>
                                <td class="tdIzq">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                    <button id="btnUploadLCM_Med" type="button">PROCESAR</button>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                    <div class="mensaje" id="mensajeOpLCM_Med">
                        <c:if test="${isProcesoExitoso}">
                            <span class="lbinfo2">${mensajeGuardado}</span>
                        </c:if>                            
                        <c:if test="${!isProcesoExitoso}">
                            <span class="lbFracaso">${mensajeGuardado}</span>
                        </c:if>     
                    </div>
                </form:form>
            </div>

            <div class="w80">
                <table class="w95 tdTop">
                    <thead>
                        <tr>
                            <th class="w60"></th>
                            <th class="w35"></th>                        
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table id="tablaParseLCM_Med" class="tdTop">                                        
                                </table>
                                <div id="ptablaParseLCM_Med"></div>
                            </td>
                            <td class="tdTop">
                                <table id="tablaRepetidosLCM_Med" class="tdTop">                                        
                                </table>
                                <div id="ptablaRepetidosLCM_Med"></div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div> 

            <br>                                                  
            <div class="w100">   
                <table id="tablaRechazadosLCM_Med" class="tdTop">
                </table>
                <div id="ptablaRechazadosLCM_Med"></div>
            </div>

            <div><input type="hidden" id="flujoLevCriticasMasivo" value="${flowExecutionUrl}" /></div>
            <div><input type="hidden" id="SeGuardoArchivoCriticaLevCriticasMasivo" /></div>
        </div>
    </div>
</div>
<div id="dialog-guardarCriticas"></div>
<script type="text/javascript">
    var ficheroCriticas = {};
    ficheroCriticas = ${ficheroCriticas};
    var isSave = ${isSave};
    var isProcesoExitoso = ${isProcesoExitoso};
    function getLecturasMalFormatoLCM_Med(){
        var mapaMensajes = ficheroCriticas.mapaMensajesParse;
        console.log(mapaMensajes);
        var lecturasMalFormato = ficheroCriticas.lecturasMalFormato;
        for(var i in lecturasMalFormato){
            lecturasMalFormato[i].columna = mapaMensajes[lecturasMalFormato[i].columna];
        }
        return lecturasMalFormato;
    }
    function getListaRepetidosLCM_Med(){
        var lRepetidos = new Array();
        for(var i in ficheroCriticas.listaRepetidos){            
            var object = {};
            object.id = ficheroCriticas.listaRepetidos[i];
            object.hid = ficheroCriticas.listaRepetidos[i];
            lRepetidos.push(object);
        }
        return lRepetidos;
    }
    function getLecturasRechazadasLCM_Med(){
        var lRechazadas = ficheroCriticas.criticasLecturasMasivo.lecturasRechazadas;
        var lMensajes = getMensajesLecturasRechazadasLCM_Med();
        for(var i in lRechazadas){
            lRechazadas[i].ms = lMensajes[lRechazadas[i].ms];
        }
        return lRechazadas;
    }
    function getMensajesLecturasRechazadasLCM_Med(){        
        return ficheroCriticas.criticasLecturasMasivo.mapaMensajes;
    }
    $(document).ready(function(){
        var crearTablas = !isSave && (ficheroCriticas.lecturasMalFormato.length > 0 || ficheroCriticas.listaRepetidos.length > 0);
        var crearTablaRechazadas = isSave && !isProcesoExitoso; 
        inicializar_med_levantarCriticasMasivo(crearTablas, crearTablaRechazadas);
    });
</script>