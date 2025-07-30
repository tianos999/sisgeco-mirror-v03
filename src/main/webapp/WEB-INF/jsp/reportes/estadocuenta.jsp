<%@ page session="false"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fun" uri="/tlds/funciones" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean id="now" class="java.util.Date"/>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="screen" />  
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="print" />  
        <title>RESUMEN HIST&Oacute;RICO DE LA FACTURACI&Oacute;N DEL RECLAMANTE</title>        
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
                            <td class="titulo middle center"> 
                                ESTADO DE CUENTA                    
                            </td>  
                            <td class="fechaTitulo">Fecha: 
                                <fmt:formatDate value="${now}" type="date" pattern="dd/MM/yyyy" ></fmt:formatDate>
                            </td>
                        </tr>  
                    </tbody>
                </table>               
            </div>
            <div class=" cuerpoDatos">
                <table class="w100 left etiqueta">
                    <tr>
                        <td class="w20 bold">Suministro: </td>
                        <td class="w30">'sasasasasa'</td>
                        <td class="w20 bold">C&oacute;digo catastral: </td>
                        <td class="w30">''</td>
                    </tr>
                    <tr>
                        <td class="w20 bold">Cliente: </td>
                        <td class="w30">''</td>
                        <td class="w20 bold">Nro: </td>
                        <td class="w30">''</td>
                    </tr>
                    <tr>
                        <td class="w20 bold">Direcci&oacute;n: </td>
                        <td class="w30">''</td>
                        <td class="w20 bold">Urbanizaci&oacute;n: </td>
                        <td class="w30">''</td>
                    </tr>
                    <tr>
                        <td class="w20 bold">DNI: </td>
                        <td class="w30">''</td>
                        <td class="w20 bold">N&oacute;: </td>
                        <td class="w30">''</td>
                    </tr>
                    <tr>
                        <td class="w20 bold">RUC: </td>
                        <td class="w30">''</td>
                        <td class="w20 bold">Estado: </td>
                        <td class="w30">''</td>
                    </tr>
                    <tr>
                        <td class="w20 bold">Tel&eacute;fono: </td>
                        <td class="w30">''</td>
                        <td class="w20 bold">Situaci&oacute;n: </td>
                        <td class="w30">''</td>
                    </tr>
                    <tr><td colspan="4" style="height: 20px"></td></tr>
                </table>
            </div>
            <div class=" cuerpoDatos">
                <table class="w100 tablaNormal ">
                    <thead class="etiqueta">
                    <th class="w10">Fecha</th>
                    <th class="w15">Serie Nro.</th>
                    <th class="w15">Mes. Fact.</th>
                    <th class="w30">Operaci&oacute;n</th>
                    <th class="w10">Cargo</th>
                    <th class="w10">Abono</th>
                    <th class="w10">Saldo</th>
                    </thead>
                    <tbody class="etiquetaP">
                        <tr>
                            <td>Fecha</td>
                            <td>Serie Nro.</td>
                            <td>Mes. Fact.</td>
                            <td>Operaci&oacute;n</td>
                            <td>Cargo</td>
                            <td>Abono</td>
                            <td>Saldo</td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </body>
</html>
