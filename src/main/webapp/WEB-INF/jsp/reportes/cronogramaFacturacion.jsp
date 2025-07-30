<%@ page session="false"%>
<%-- 
    Document   : cronogramaFacturacion
    Created on : 27/12/2012, 03:10:56 PM
    Author     : pablojesus
--%>

<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fun" uri="/tlds/funciones" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<jsp:useBean  id="cf" class="pojo.CronogramaFacturacion" scope="request"/>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="screen" />  
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="print" />  
        <title>CRONOGRAMA DE FACTURACI&Oacute;N</title>        
    </head>    
    <body>
        <div class="pagina">            
            <div id="titulo" class="w100">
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
                                Jr. Zelaya La Arena S/N Urb. Santa Ana - Piura<br/>
                                RUC: 20102762925
                            </td>
                            <td class="titulo"> 
                                CRONOGRAMA DE FACTURACI&Oacute;N                                
                                <br/><br/>                                
                            </td>
                            <td class="fechaTitulo">                                
                                <fmt:formatDate value="${now}" pattern="dd/MM/yyyy"></fmt:formatDate>
                            </td>
                        </tr>                        
                    </tbody>
                </table>               
            </div>
            <div class="w100">
                <div class="cuerpoDatos">
                    <table  class="w100">
                        <thead>
                            <tr>
                                <th class="w20"></th>
                                <th class="w40"></th>
                                <th class="w20"></th>
                                <th class="w20"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td class="etiqueta">N&uacute;mero de solicitud</td>
                                <td class="campo bold">${factibilidad.num_solicitud}</td>
                                <td class="etiqueta">Servicio solicitado</td>
                                <td class="campo bold">${factibilidad.desc_servicio}</td>
                            </tr>
                            <tr>
                                <td class="etiqueta">Cliente</td>
                                <td colspan="3" class="campo bold">
                                    <c:set value="${fun:nombreCompleto(factibilidad.apellido_paterno,factibilidad.apellido_materno,factibilidad.nombre)}" var="nombre"></c:set>
                                    ${nombre}
                                </td>
                            </tr>
                            <c:if test="${factibilidad.establecimiento ne null and not empty factibilidad.establecimiento }" >
                                    <tr>
                                        <td class="etiqueta">Establecimiento:</label></td>
                                        <td colspan="4" class="campo bold">
                                            ${factibilidad.establecimiento}
                                        </td>                                       
                                    </tr>
                                </c:if>
                            <tr>
                                <td class="etiqueta">Direcci&oacute;n del predio</td>
                                <td colspan="3" class="campo bold">${factibilidad.direccion}&nbsp;${factibilidad.desc_distrito_dir}&nbsp;${factibilidad.desc_provincia_dir}</td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <br/>
                <div>
                    <div class="tituloDatos">
                        &nbsp;&nbsp;I. Factibilidad de agua
                    </div>
                    <div class="cuerpoDatos">
                        <table  class="w100">
                            <thead>
                                <tr>
                                    <th class="w20"></th>
                                    <th class="w10"></th>
                                    <th class="w30"></th>
                                    <th class="w20"></th>
                                    <th class="w20"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="etiqueta">Factibilidad</td>
                                    <td colspan="4" class="campo bold">
                                        ${factibilidad.coagua_resultado_factibilidad ?"SI":"NO"}
                                    </td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Estado de conexi&oacute;n</td>
                                    <td  class="campo bold">${factibilidad.id_coa_est}</td>
                                    <td  class="campo bold">${factibilidad.desc_coa_est}</td>
                                    <td class="etiqueta">Long a la red</td>
                                    <td  class="campo bold">${factibilidad.coagua_longitud.equals(null)? " ":factibilidad.coagua_longitud.toString().concat(" m")}</td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Di&aacute;metro de conexi&oacute;n</td>
                                    <td  class="campo bold">${factibilidad.id_coa_dia}</td>
                                    <td  class="campo bold">${factibilidad.desc_coa_dia}</td>
                                    <td class="etiqueta">Long. conex. encontrada</td>
                                    <td  class="campo bold">${factibilidad.coagua_longitud_solicitante.equals(null)? "":factibilidad.coagua_longitud_solicitante.toString().concat(" m.")}</td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Tipo de terreno</td>
                                    <td  class="campo bold">${factibilidad.id_coa_ter}</td>
                                    <td  class="campo bold">${factibilidad.desc_coa_ter}</td>
                                    <td class="etiqueta">Profundidad</td>
                                    <td  class="campo bold">${factibilidad.coagua_profundidad.equals(null)? "":factibilidad.coagua_profundidad.toString().concat(" m.")}</td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Origen de Conexi&oacute;n</td>
                                    <td  class="campo bold">${factibilidad.id_coa_oc}</td>
                                    <td  class="campo bold">${factibilidad.desc_coa_oc}</td>
                                </tr>
                                
                            </tbody>
                        </table>
                    </div>
                </div>                
            </div>
        </div>
    </body>
</html>

