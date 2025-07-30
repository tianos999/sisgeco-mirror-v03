<%@ page session="false"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fun" uri="/tlds/funciones" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@page import="java.text.SimpleDateFormat"%>
<%--<jsp:useBean  id="factibilidad" class="reportes.beans.FactibilidadServicios" scope="request"/>
<jsp:useBean  id="material" class="reportes.beans.MaterialesFactibilidad" scope="request"/>
<jsp:useBean  id="unidadUso" class="reportes.beans.UnidadesUsoFactibilidad" scope="request"/>--%>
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
                                RESUMEN HIST&Oacute;RICO DE LA FACTURACI&Oacute;N DEL RECLAMANTE                     
                            </td>                            
                        </tr>   

                    </tbody>
                </table>               
            </div>
            <div class=" cuerpoDatos">
                <table class="w100">
                    <tr class="w100">
                        <td colspan="2">
                            <table class=" w100 bordeTabla" >          
                                <tr class="left">
                                    <td class="w40 bold"> RECLAMO N&deg; </td>
                                    <td class="w60"> '' </td>
                                </tr>
                            </table> 
                        </td>
                    </tr>
                    <tr class="w100">
                        <td colspan="2">
                            <table  class=" w100 bordeTabla">          
                                <tr class="left">
                                    <td class="w40 bold"> Categor&iacute;a tarifaria </td>
                                    <td class="w60"> ''</td>
                                </tr>
                                <tr class="left">
                                    <td class="w40 bold"> N&uacute;mero de unidades de uso </td>
                                    <td class="w60"> ''</td>
                                </tr>
                            </table>
                        </td>
                    </tr>
                    <tr class="w100">
                        <td colspan="2">
                            <table class=" w100 bordeTabla">          
                                <tr class="left">
                                    <td class="w30 bold"> TIPO DE PRECIO N&deg; </td>
                                    <td class="w20 right"> A. Unifamiliar </td>
                                    <td class="w10 center">
                                        <table class="bordeTablaminima"><tr><td></td></tr></table>
                                    </td>
                                    <td class="w20 right"> Multifamiliar </td>
                                    <td class="w10">
                                        <table class="bordeTablaminima"><tr><td></td></tr></table>
                                    </td>
                                </tr>
                            </table> 
                        </td>
                    </tr>
                    <tr class="w100">
                        <td colspan="2">
                            <table class=" w100 bordeTabla"  >
                                <tr class="left">
                                    <td class="bold" colspan="7">DATOS DEL ABASTECIMIENTO</td>
                                </tr>
                                <tr class="left bold" >                                    
                                    <td class="w15 center" rowspan="2">
                                        <table class="w100 bordeTablaminima titulo"><tr><td></td></tr></table>
                                        <table class="w100 bordeTablaminima titulominimo"><tr><td>C&oacute;digo del Sector</td></tr></table>
                                    </td> 
                                    <td class="w15 center " rowspan="2">
                                        FRECUENCIA<br/> DEL SERVICO
                                    </td>   
                                    <td class="w15 left ">
                                        A. Diario
                                    </td> 
                                    <td class="w5 center">
                                        <table class="bordeTablaminima"><tr><td></td></tr></table>
                                    </td> 
                                    <td class="w20 center " rowspan="2">
                                        CONTINUIDAD
                                    </td> 
                                    <td class="w15 left ">
                                        A. 24 horas
                                    </td> 
                                    <td class="w5 center">
                                        <table class="bordeTablaminima"><tr><td></td></tr></table>
                                    </td> 
                                </tr>
                                <tr class="left bold">                                

                                    <td class="w15 left ">
                                        B. No Diario
                                    </td> 
                                    <td class="w5 center">
                                        <table class="bordeTablaminima"><tr><td></td></tr></table>
                                    </td>                                    
                                    <td class="w15 left bod">
                                        B. < 24 horas
                                    </td> 
                                    <td class="w5 center">
                                        <table class="bordeTablaminima"><tr><td></td></tr></table>
                                    </td> 

                                </tr>

                            </table> 
                        </td>
                    </tr>
                    <tr><td></td></tr><tr><td></td></tr>
                    <tr class="w100 titulo left">
                        <td colspan="2">DATOS DE LA FACTURACI&Oacute;N</td>
                    </tr>
                    <tr>
                        <td colspan="2">
                            <table class="tablaNormal">
                                <thead class="titulominimo">
                                <th>A&ntilde;o-Mes reclamado</th>
                                <th>Fecha de vencimiento</th>
                                <th>Forma de facturaci&oacute;n (Asig/Med/CM/Prom)</th>
                                <th>Importe facturado</th>
                                <th>Volumen facturado</th>
                                <th>Volumen le&iacute;do (de ser aplicado)</th>
                                <th>Tarifa aplicada</th>
                                </thead>
                                <tbody >
                                    <tr>
                                        <td>wq</td>
                                        <td>qw</td>
                                        <td>ew</td>
                                        <td>sa</td>
                                        <td>sd</td>
                                        <td>we</td>
                                        <td>qw</td>
                                    </tr>
                                    
                                </tbody>
                            </table>
                        </td>
                    </tr>
                    <tr><td></td></tr><tr><td></td></tr>
                    <tr class="w100 titulo left">
                        <td colspan="2">INFORMACI&Oacute;N DE LOS &Uacute;LTIMOS DOCE MESES</td>
                    </tr>

                    <tr>
                        <td colspan="2">
                            <table border="1" class="tablaNormal" cellpadding="0" cellspacing="0">
                                <thead class="titulominimo">
                                <th>N&deg;</th>
                                <th>A&ntilde;o-Mes</th>
                                <th>¿Pagado?(Tot/Parc/No)</th>
                                <th>Fecha de vencimiento</th>
                                <th>Forma de facturaci&oacute;n (Asig/Med/CM/Prom)</th>
                                <th>Importe facturado</th>
                                <th>Volumen facturado</th>
                                <th>Volumen le&iacute;do (de ser aplicado)</th>
                                <th>Fecha de pago</th>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td>wq</td>
                                        <td>qw</td>
                                        <td>ew</td>
                                        <td>sa</td>
                                        <td>sd</td>
                                        <td>we</td>
                                        <td>qw</td>
                                        <td>we</td>
                                        <td>qw</td>
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                    </tr>
                    <tr><td style="height: 50px"></td></tr>

                    <tr class="bold">
                        <td class="campoFirma" >
                            <br/>
                            _________________________________________
                            <br/> Nombre, firma y DNI del reclamante
                        </td>                  
                        <td class="campoFirma">
                            <fmt:formatDate value="${now}" type="date" pattern="dd/MM/yyyy" ></fmt:formatDate>
                            <br/>
                            __________________________________ 
                            <br/>D&iacute;a, Mes, A&ntilde;o
                        </td>
                    </tr> 
                </table>
            </div>
        </div>
    </body>
</html>
