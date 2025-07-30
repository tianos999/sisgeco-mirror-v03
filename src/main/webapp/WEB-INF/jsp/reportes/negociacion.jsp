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
        <title>NEGOCIACI&Oacute;N N&deg;</title>        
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
                                NEGOCIACI&Oacute;N N&deg;                    
                            </td>                            
                        </tr>   

                    </tbody>
                </table>               
            </div>
            <div class=" cuerpoDatos">
                <table class="w100 left etiqueta">
                    <tr>
                        <td class="" colspan="2">
                            <table class="w100 bordeTabla">
                                <tr>
                                    <td class="w30 bold">N&deg; de Reclamo:</td>
                                    <td class="w40">''</td>
                                    <td class="w15 bold">Suministro:</td>
                                    <td class="w15">''</td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 bordeTabla">
                                <tr><td class="w100 bold" colspan="2">Nombre del reclamante o representante</td></tr>
                                <tr>
                                    <td class="w100" colspan="2">sdsd ds d</td>                                    
                                </tr>
                                <tr class="left etiqueta">
                                    <td class="w50 bold">N&uacute;mero de documento de identidad (DNI,LE,CI):</td>
                                    <td class="w50">'sdds'</td>                                   
                                </tr>
                                <tr class="left etiqueta">
                                    <td class="w50 bold">Raz&oacute;n social:</td>
                                    <td class="w50">'sdds'</td>                                   
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 bordeTabla">
                                <tr><td class="w100 bold" colspan="2">Nombre del representante de la EPS</td></tr>
                                <tr>
                                    <td class="w100" colspan="2">sdsd ds d</td>                                    
                                </tr>
                                <tr class="etiqueta">
                                    <td class="w50 bold">N&uacute;mero de documento de identidad (DNI,LE,CI):</td>
                                    <td class="w50">'sdds'</td>                                   
                                </tr>                                
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 bordeTabla">
                                <tr>
                                    <td class="w30 bold">Hora de inicio:</td>
                                    <td class="w20">''</td>
                                    <td class="w30 bold">Hora de t&eacute;rmino:</td>
                                    <td class="w20">''</td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 bordeTabla">
                                <tr>
                                    <td class="w30 bold top">Tipo de reclamo:</td>
                                    <td class="w70 top">'2332'</td>                                   
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 bordeTabla">
                                <tr>
                                    <td class="w30 bold top">Tipo de reclamo:</td>
                                    <td class="w70 top">'2332'</td>                                   
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 tablaNormal left">
                                <tr>
                                    <td class="bold " colspan="3">Meses del reclamo:</td>                                                                   
                                </tr>
                                <tr class="center">
                                    <td class="w40 ">sd</td>                                                                   
                                    <td class="w30 ">re</td>
                                    <td class="w30 ">ds</td>
                                </tr>
                                <tr>
                                    <td class="w100 bold " colspan="3">Total:</td>                                                                                                                                                                       
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr><td class="h50" colspan="2"></td></tr>
                    <tr><td class="bold" colspan="2">Propuesta de la EPS</td></tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 bordeTabla">
                                <tr>
                                    <td class="w30 top justify">Tipo de reclamo:/td>                                    
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr><td class="bold" colspan="2">Propuesta del reclamante</td></tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 bordeTabla">
                                <tr>
                                    <td class="w30 top justify">Tipo de reclamo:</td>                                    
                                </tr>
                            </table>
                        </td>
                    </tr> 
                    <tr>
                        <td class="w50">
                            <table class="etiqueta w100">
                                <tr><td class="bold">Puntos de acuerdo</td></tr>
                                <tr>
                                    <td>
                                        <table class="w100 bordeTabla">
                                            <tr>
                                                <td class="w30 top justify">Tipo de reclamo:</td>
                                            </tr>
                                        </table>
                                    </td>
                                </tr>
                            </table>
                        </td>
                        <td class="w50">
                            <table class="etiqueta w100">
                                <tr><td class="bold">Puntos de desacuerdo</td></tr>
                                <tr>
                                    <td>
                                        <table class="w100 bordeTabla">
                                            <tr>
                                                <td class="w30 top justify">Tipo de Reclamo:</td>                                    
                                            </tr>
                                        </table>
                                    </td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td class="w50 bold etiquetaP">
                            &iquest;Subsiste el Reclamo?</br>
                            Si el reclamante marca la casilla "NO" implica el desestimiento del reclamo, bajo las condiciones expresadas en el presente documento.
                        </td>
                        <td class="w40">
                            <label for="SusbsisteReclamo">SI</label>  <div id="SusbsisteReclamo" class=" w5 h10 bordeTablaminima center bold">x</div>
                            <label for="SusbsisteReclamo">NO</label>  <div id="SusbsisteReclamo" class=" w5 h10 bordeTablaminima center bold">x</div>
                        </td>
                    </tr>
                    <tr><td class="bold" colspan="2">Observaciones del reclamante o de la EPS</td></tr>
                    <tr>
                        <td colspan="2">
                            <table class="w100 bordeTabla">
                                <tr>
                                    <td class="w30 top justify">Tipo de reclamo:sassasa sasasasa</td>                                    
                                </tr>
                            </table>
                        </td>
                    </tr> 
                    <tr><td class="h50" colspan="2"></td></tr>
                </table>

                <table class="w100 top">
                    <tr class="bold ">
                        <td class="campoFirma w40 bottom" >
                            _________________________________________
                            <br/>FIRMA DEL RECLAMANTE O SU REPRESENTANTE
                        </td>
                        <td class=" campoFirma w10 bottom" >
                            <div class="bordeTablaminima h50"> </div>
                            HUELLA DIGITAL
                        </td>    
                        <td class="campoFirma w40 bottom" >
                            _________________________________________
                            <br/>FIRMA DEL REPRESENTANTE DE LA EPS
                        </td>
                        <td class="campoFirma w15 bottom"><div class="bordeTablaminima h50 bottom">
                                <fmt:formatDate value="${now}" type="date" pattern="dd/MM/yyyy" ></fmt:formatDate>
                            </div>                           
                            Fecha
                        </td>
                    </tr> 
                </table>
            </div>
        </div>
    </body>
</html>
