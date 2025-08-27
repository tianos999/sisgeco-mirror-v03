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
        <title>SOLICITUD DE ACCESO A LOS SERVICIOS N&deg; ${solicitud.numsolicitud}</title>        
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
                                SOLICITUD DE ACCESO A LOS SERVICIOS DE SANEAMIENTO N&deg; ${solicitud.numsolicitud}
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
                        &nbsp;&nbsp;I. DATOS DEL SOLICITANTE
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
                                        <label class="etiquetaP">Nombre:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.nombre_sol}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">${solicitud.tipo_doc_sol}:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.cod_sol}</label> 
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
                <div style="text-transform: uppercase">
                    <div class="tituloDatos ">
                        &nbsp;&nbsp;II. DATOS DEL REPRESENTANTE
                    </div>
                    <div class="cuerpoDatos">
                        <table class="w100">
                            <thead >
                                <tr>
                                    <th class="w55"></th>
                                    <th class="w25"></th>
                                    <th class="w10"></th>
                                    <th class="w10"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>
                                        <label class="etiquetaP">Nombre:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.nombre_rep}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">${solicitud.tipo_doc_rep}</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.cod_rep}</label> 
                                    </td>
                                    <td colspan="2">                                        
                                    </td>
                                </tr>                                   
                                <tr>
                                    <td>
                                        <label class="etiquetaP">V&iacute;a(calle, jir&oacute;n, avenida):</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.via_rep}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">N&deg; municipal:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.num_munic_rep}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Mz:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.mzn_rep}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Lote:</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.lote_rep}</label> 
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <label class="etiquetaP">Zona(Urb.Barrio):</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.zona_rep}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Provincia:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.prov_rep}</label> 
                                    </td>
                                    <td colspan="2">
                                        <label class="etiquetaP">Distrito:</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.dist_rep}</label> 
                                    </td>
                                </tr>                                    
                            </tbody>
                        </table>                            
                    </div>
                </div>
                <br/>
                <div style="text-transform: uppercase">
                    <div class="tituloDatos ">
                        &nbsp;&nbsp;III. DATOS DEL PREDIO
                    </div>
                    <div class="cuerpoDatos" >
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
                                <tr>
                                    <td>
                                        <label class="etiquetaP">V&iacute;a(calle, jir&oacute;n, avenida) :</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.via_pre}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">N&deg; municipal:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.num_munic_pre}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Mz:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.mzn_pre}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Lote:</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.lote_pre}</label> 
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <label class="etiquetaP">Zona(Urb.Barrio):</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.zona_pre}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP">Provincia:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.prov_pre}</label> 
                                    </td>
                                    <td colspan="2">
                                        <label class="etiquetaP">Distrito:</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.dist_pre}</label> 
                                    </td>
                                </tr> 
                                <tr>
                                    <c:if test="${solicitud.num_inscripcion eq null}">
                                        <td colspan="4">
                                            <label class="etiquetaP">Referencia:</label>
                                            <br/>
                                            <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.referencia_r}</label> 
                                        </td>                                                                        
                                    </c:if>
                                    <c:if test="${solicitud.num_inscripcion ne null}">
                                        <td colspan="2">
                                            <label class="etiquetaP">Referencia:</label>
                                            <br/>
                                            <label class="w95 campoSombra">&nbsp;&nbsp;${solicitud.referencia_r}</label> 
                                        </td> 
                                        <td colspan="2">
                                            <label class="etiquetaP">Suministro:</label>
                                            <br/>
                                            <label class="w100 campoSombra">&nbsp;&nbsp; ${solicitud.num_inscripcion}</label>                                        
                                        </td>
                                    </c:if>
                                </tr> 
                                <tr>
                                    <c:set var="colspan" value="3"/>
                                    <c:if test="${not empty solicitud.cod_catastral}">
                                        <td >
                                            <label class="etiquetaP">Cod. Catastral:</label>
                                            <br/>
                                            <label class="w90 campoSombra">&nbsp;&nbsp; ${solicitud.cod_catastral}</label>                                        
                                        </td>
                                        <c:set var="colspan" value="2"/>
                                    </c:if>
                                    <td>
                                        <label class="etiquetaP">Tipo de servicio:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp; ${solicitud.tipo_servicio}</label>                                        
                                    </td>
                                    <td colspan="${colspan}">
                                        <label class="etiquetaP">Tipo de uso:</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.categoria}</label>                                        
                                    </td>                                                                                                            
                                </tr> 
                            </tbody>
                        </table>                            
                    </div>
                </div>
                <br/>
                <div style="text-transform: uppercase">
                    <div class="tituloDatos ">
                        &nbsp;&nbsp;IV. OBSERVACIONES
                    </div>
                    <div class="cuerpoDatos" >
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w100"></th>
                                </tr>
                            </thead>
                            <tbody>                                  
                                <tr>
                                    <td>
                                        <label class="etiquetaP">Operador:</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.operador}</label>   
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>                
                <br/>
                <div>    
                    <label class="campoTabla">Documentos Adjuntos:</label> 
                    <table class="w100" border="1" style="border-collapse: collapse;" >
                        <thead style="display: none">
                            <tr>
                                <th class="w100"></th>
                            </tr>
                        </thead>
                        <tbody>     
                            <c:forEach var="da" items="${solicitud.listaDatosAdjuntosSolicitud}">
                                <tr>                                    
                                    <td class="campoTabla w95">
                                        ${da.descripcionDato}.
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
                <!--                -->
                <br/>
                <div>                    
                    <label class="campo">Atentamente:</label>                    
                    <div class="w55 centro" >                        
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w40"></th>
                                    <th class="w20"></th>
                                    <th class="w40"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="campoFirma" >
                                        ________________________________________ FIRMA DEL SOLICITANTE <br/>O SU REPRESENTANTE
                                    </td>
                                    <td>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
                                    <td class="campoFirma">
                                        ________________________________________ SELLO DE RECEPCI&Oacute;N DE EPS SEDACUSCO <br/>&nbsp;
                                    </td>
                                </tr>                                
                            </tbody>
                        </table>  
                    </div>                    
                </div>
                <br/>
                <div class="w100">
                    <table border="1" class="w100" style="border-collapse: collapse;">
                        <thead>
                            <tr>
                                <th class="w50 campoTablaP centroTxt">
                                    Obligaciones y prohibiciones al titular de la conexi&oacute;n y usuarios
                                </th>
                                <th class="w50 campoTablaP centroTxt">
                                    Derechos del titular de la conexi&oacute;n y usuarios
                                </th>
                            </tr>
                        </thead>
                        <tbody>                                
                            <tr>
                                <td class="campoTablaP">
                                    <br/>
                                    <b>&nbsp;OBLIGACIONES</b>
                                    <ol type="1" style="margin-left: -20px">
                                        <li>
                                            Pagar los servicios.
                                        </li>
                                        <li>
                                            Usar adecuada y racionalmente los servicios.
                                        </li>
                                        <li>
                                            Ser responsables por las intalaciones sanitarias internas.
                                        </li>
                                        <li>
                                            Instalar equipos de circulaci&oacute;n, en caso corresponda y comunicarlo a la EPS.
                                        </li>
                                        <li>
                                            Seguir la instrucciones de la EPS sobre el uso de agua en situaciones de emergencia.
                                        </li>
                                        <li>
                                            Permitir la instalaci&oacute;n, cambio y lectura del Medidor.
                                        </li>
                                        <li>
                                            Comunicar a la EPS cualquier cambio de uso del predio o variaci&oacute;n en el número o tipo de unidades de uso atendidas por la conexi&oacute;n.
                                        </li>
                                    </ol>
                                    <b>&nbsp;PROHIBICIONES</b>
                                    <ol type="1" style="margin-left: -20px">
                                        <li>
                                            Realizar descargas desautorizadas en el sistema de alcantarillado sanitario o usarlo indebidamente.
                                        </li>
                                        <li>
                                            Impedir el libre acceso a la caja del medidor al personal autorizado de la EPS para instalaci&oacute;n, lectura, cambio o reubicaci&oacute;n del medidor.
                                        </li>
                                        <li>
                                            Vender agua potable.
                                        </li>
                                        <li>
                                            Manipular o alterar alg&uacute;n componente de los sistemas de agua potable o alcantarillado sanitario o realizar actos que afecten los sistemas.
                                        </li>
                                        <li>
                                            <b>Realizar conexiones clandestinas, derivar tuber&iacute;as o reahabilitar servicios cerrados por la EPS.</b>
                                        </li> 
                                    </ol>
                                </td>
                                <td class="campoTablaP">
                                    <b>&nbsp;DERECHOS</b>
                                    <ol type="1" style="margin-left: -20px">
                                        <li>
                                            Cuando se le instale un medidor la EPS debe entregar el certificado de atenci&oacute;n inicial que señale que el medidor se encuentra operativo.
                                        </li>
                                        <li>
                                            Si se le viene Facturando por asignaci&oacute;n de consumos o se le retira el medidor por mas de 12 meses, al instalar el medidor se aplicará un regimen de gradualidad para la facturación.
                                        </li>
                                        <li>
                                            Recibir el comprobante de pago en su domicilio, por lo menos diez (10)d&iacute;as antes del vencimiento. 
                                        </li>
                                        <li>
                                            A la presentaci&oacute;n de los servicios de saneamiento en las condiciones de calidad establecidas en el contrato, el informe de factibilidad y en las disposiciones vigentes.
                                        </li>
                                        <li>
                                            Ser Atendidos por problemas operativos dentro de los plazos establecidos por SUNASS.
                                        </li>
                                        <li>
                                            Cuando vea afectados sus derechos en cuanto a la calidad de la prestaci&oacute;n del servicio o la facturaci&oacute;n, puede presentar reclamo de acuerdo al procedimiento establecido por la SUNASS.
                                        </li>
                                        <li>
                                            Cuando se trate de un problemas de alcance general, que afecta a un sector de la poblaci&oacute;n tiene derecho a solicitar a la SUNASS la investigac&oacute;n del incumplimiento de la EPS.
                                        </li>
                                        <li>
                                            Solicitar el cierre de los servicios, con la debida anticipaci&oacute;n.
                                        </li>
                                        <li>
                                            Solicitar orientaci&oacute;n a la EPS en el uso racional del agua o el mantenimiento adecuado de sus instalaciones internas.
                                        </li>
                                    </ol> 
                                </td>                                
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>                
        </div><br/>        
        <label style=" font:bold small monospace">EL PAGO DE FACTIBILIDAD NO DA DERECHO A INSTALAR EL SERVICIO DE AGUA</label> 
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
