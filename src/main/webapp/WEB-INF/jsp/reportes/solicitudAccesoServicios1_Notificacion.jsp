<%@ page session="false"%>
<%-- 
    Document   : solicitudAccesoServicios
    Created on : 24/04/2012, 09:57:03 AM
    Author     : pablojesus
--%>

<%@page import="java.util.Locale"%><%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"  %>
<%--<jsp:useBean id="solicitud" scope="request" class="reportes.beans.SolicitudAccesoServicios"></jsp:useBean>
<jsp:useBean id="lda" scope="request" class="reportes.beans.DatosAdjuntosSolicitud"></jsp:useBean>--%>
<!DOCTYPE html>
<!-- ESTE REPORTE REEMPLAZA AL REPORTE Rep_Mac_Solicitud_Acceso_Servicio(GenerarRep_Mac_Solic_Acceso_Serv.htm)-->
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="screen" />  
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="print" />          
        <title>NOTIFICACI&Oacute;N SOLICITUD DE ACCESO A LOS SERVICIOS</title>        
    </head>    
    <body>          
        <div class="pagina">            
            <div id="titulo" class="w100" style="text-transform: uppercase">
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w70"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>                            
                            <td class="logo">
                                <img src="<%= request.getContextPath()%>/resources/imagenes/logoeps.png" width="64" height="48"/><br/>
                                Jr. Zelaya La Arena S/N Urb. Santa Ana - Piura <br/>
                                RUC: 20102762925
                            </td>
                            <td class="titulo"> 
                                <c:if test="${solicitud.id_estado_atencion_t == '3'}">${solicitud.estado_atencion}<br/></c:if>
                                NOTIFICACI&Oacute;N DE DOCUMENTOS FALTANTES
                                <br/><br/>
                                <c:if test="${duplicado}">DUPLICADO</c:if>
                            </td>
                            <td class="fechaTitulo">
                                Fecha: <fmt:formatDate value="${solicitud.fecha}" pattern="dd/MM/yyyy"></fmt:formatDate><br/>
                                <c:if test="${fn:length(solicitud.num_recibo_colateral)>0}">
                                    <span class="numReciboColateral">Rec. Colateral: ${solicitud.num_recibo_colateral}</span>
                                </c:if>
                            </td>
                        </tr>                        
                    </tbody>
                </table>               
            </div>
            <div id="cuerpo" class="w100" >
                <div style="text-transform: uppercase">
                    <div class="tituloDatos ">
                        DATOS SOLICITUD
                    </div>
                    <div class="cuerpoDatos">
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w55"></th>
                                    <th class="w25"></th>
                                    <th class="w10"></th>
                                    <th class="w10"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr style="height: 10px;">
                                    <td>
                                        <label class="etiquetaP">Solicitante:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.nombre_sol}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">${solicitud.tipo_doc_sol}:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.cod_sol}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Solicitud:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.numsolicitud}</label> 
                                    </td>
                                </tr>                                   
                                <tr>
                                    <td>
                                        <label class="etiquetaP">V&iacute;a(calle, Jir&oacute;n, avenida):</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.via_sol}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">N&deg; municipal:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.num_mun_sol}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Mz:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.mzn_sol}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Lote:</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.lote_sol}</label> 
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <label class="etiquetaP">Zona(Urb.Barrio):</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.zona_sol}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Provincia:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.prov_sol}</label> 
                                    </td>
                                    <td colspan="2">
                                        <label class="etiquetaP">Distrito:</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.distr_sol}</label> 
                                    </td>
                                </tr>
                                <c:if test="${solicitud.establecimiento ne null and not empty solicitud.establecimiento }" >
                                    <tr>
                                        <td colspan="4">
                                            <label class="etiquetaP">Establecimiento:</label>
                                            <br/>
                                            <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.establecimiento}</label> 
                                        </td>                                       
                                    </tr>
                                </c:if>
                            </tbody>
                        </table>                            
                    </div>
                </div>
                <br/>
                <div>    
                    <label class="campoTabla">Documentos Adjuntos Pendientes:</label> 
                    <table class="w100" border="1" style="border-collapse: collapse;" >
                        <thead style="display: none">
                            <tr>
                                <th class="w100"></th>
                            </tr>
                        </thead>
                        <tbody>     
                            <c:forEach var="da" items="${solicitud.listaDatosAdjuntosSolicitud}">
                                <c:if test="${da.flagRecibido eq false}">
                                    <tr>                                    
                                        <td class="campoTabla w95">
                                            ${da.descripcionDato}.
                                        </td>
                                    </tr>    
                                </c:if>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                <br/>
                <div>    
                    <label class="campoTabla">Documentos Adjuntos Entregados:</label> 
                    <table class="w100" border="1" style="border-collapse: collapse;" >
                        <thead style="display: none">
                            <tr>
                                <th class="w100"></th>
                            </tr>
                        </thead>
                        <tbody>     
                            <c:forEach var="da" items="${solicitud.listaDatosAdjuntosSolicitud}">
                                <c:if test="${da.flagRecibido eq true}">
                                    <tr>                                    
                                        <td class="campoTabla w95">
                                            ${da.descripcionDato}.
                                        </td>
                                    </tr>    
                                </c:if>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                <br/>
                <br/>
                <strong style="text-align: justify; font-size: 12px;">
                    El Plazo M&aacute;ximo para la Presentaci&oacute;n de los Documentos es de ${plazoDocFalSol} d&iacute;as, caso contrario la Solicitud ser&aacute; anulada por el Sistema.
                </strong>
            </div>                
        </div>
        <script type="text/javascript">    
            //            if (navigator.appVersion.indexOf("Win")!=-1 || navigator.appVersion.indexOf("Mac")!=-1){
            //               // $("body").css("font-size", "100%");
            //            }
            //            if (navigator.appVersion.indexOf("X11")!=-1 || navigator.appVersion.indexOf("Linux")!=-1){
            //                $(".pagina *").css("font-size", "92%");                
            //            }
            //window.onload= function(){window.print();window.close();}
        </script>
    </body>
</html>
