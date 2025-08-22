<%@ page session="false"%>
<%-- 
Document   : factibilidadServicios
Created on : 26/04/2012, 04:11:54 PM
Author     : test
--%>


<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fun" uri="/tlds/funciones" %>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@page import="java.text.SimpleDateFormat"%>
<jsp:useBean  id="factibilidad" class="reportes.beans.FactibilidadServicios" scope="request"/>
<jsp:useBean  id="material" class="reportes.beans.MaterialesFactibilidad" scope="request"/>
<jsp:useBean  id="unidadUso" class="reportes.beans.UnidadesUsoFactibilidad" scope="request"/>
<jsp:useBean id="now" class="java.util.Date"/>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="screen" />  
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="print" />  
        <title>RECLAMO</title>        
    </head>    
    <body>
        <div class="pagina">            
            <table  width="100%" class="bordeTabla">
                <thead>
                <th></th>
                <th></th>
                <th></th>
                <th></th>
                </thead>
                <tbody>
                    <tr>
                        <th colspan="4" >M&Oacute;DULO DE ATENCION AL CLIENTE</th>
                    </tr>
                    <tr >
                        <td>N&deg; SUMINISTRO:</td>
                        <td></td>
                        <td>COD. DE RECLAMO:</td>
                        <td></td>
                    </tr>
                    
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos">NOMBRE DEL SOLICITANTE O REPRESENTANTE</td>
                                <td class="tituloDatos">DNI</td>
                                <td class="tituloDatos">TELEFONO</td>
                                
                            </tr>
                            <tr>
                                <td >LUIS CORREA TRONCOS</td>
                                <td>45019177</td>    
                                <td>356915</td>
                                
                            </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos w25">RAZ&Oacute;N SOCIAL</td>
                                <td class="w75"></td>
                            </tr>
                            <tr>
                                <td class="w100">LUIS CORREA TRONCOS</td>
                            </tr>
                            
                           
                            </table>
                        </td>
                    </tr>
                    
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos W45">UBICACI&Oacute;N DEL PREDIO</td>
                                <td class="tituloDatos W20">URBANIZACI&Oacute;N</td>
                                <td class="tituloDatos W15">CALLE</td>
                                <td class="tituloDatos W5">N°</td>
                                <td class="tituloDatos W10">PROVINCIA</td>
                                <td class="tituloDatos W10">DISTRITO</td>
                                
                                
                            </tr>
                            <tr>
                                <td>NUEVA ESPERANZA SECTOR 2 MZ D2 LT 13</td>
                                <td>NUEVA ESPERANZA</td>    
                                <td>JR EL ALTO</td>
                                <td>1</td>
                                <td>CUZCO</td>
                                <td>CUZCO</td>
                                
                            </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos W45">DOMICILIO PROCESAL</td>
                                <td class="tituloDatos W20">URBANIZACI&Oacute;N</td>
                                <td class="tituloDatos W15">CALLE</td>
                                <td class="tituloDatos W5">N°</td>
                                <td class="tituloDatos W10">PROVINCIA</td>
                                <td class="tituloDatos W10">DISTRITO</td>
                                
                                
                            </tr>
                            <tr>
                                <td>NUEVA ESPERANZA SECTOR 2 MZ D2 LT 13</td>
                                <td>NUEVA ESPERANZA</td>    
                                <td>JR EL ALTO</td>
                                <td>1</td>
                                <td>CUZCO</td>
                                <td>CUZCO</td>
                                
                            </tr>
                            <tr>
                                <td class="W100" colspan="6"><strong>TEL&Eacute;FONO  </strong>356915</td>
                            </tr>
                            
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos">TIPO DE RECLAMO</td>
                                
                            </tr>
                            <tr>
                                <td >01. CONSUMO MEDIDO</td>
                                
                            </tr>
                            <tr>
                                <td >&nbsp;</td>
                                
                            </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td colspan="2" class="tituloDatos" >BREVE DESCRIPCI&Oacute;N DEL RECLAMO</td>
                                
                            </tr>
                            <tr>
                                <td class="w30">MARZO 2012</td>
                                <td class="w70" >98.4</td>
                            </tr>
                            <tr>
                                <td class="w30 tituloDatos" >TOTAL :</td>
                                <td class="w70" >98.4</td>
                            </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td>&nbsp;</td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos">ATENDIDO POR:</td>
                                <td class="tituloDatos">SUCURSAL/ZONAL:</td>
                                <td class="tituloDatos">FIRMA:</td>
                                
                            </tr>
                            <tr>
                                <td >LUIS CORREA TRONCOS</td>
                                <td>CUZCO/CATACAOS</td>    
                                <td>=)</td>
                                
                            </tr>
                            </table>
                        </td>
                    </tr>
                    
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos w100">FUNDAMENTO DEL RECLAMO(en caso de ser necesario, se podran adjuntar p&aacute;ginas adicionales)</td>
                                                            </tr>
                            <tr>
                                <td class="w100">Usuario no esta de acuerdo con facturaci&oacute;n del mes de marzo 2012, predio habitado por 1 persona</td>
                            </tr>
                            <tr>
                                <td class="w100">&nbsp;</td>
                            </tr>
                            <tr>
                                <td class="w100">&nbsp;</td>
                            </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td colspan="2" class="tituloDatos W100">RELACI&Oacute;N DE PRUEBAS QUE SE PRESENTAN ADJUNTAS</td>
                                
                                
                            </tr>
                            <tr>
                                <td>1.</td>
                                <td>2.</td>    
                            </tr>
                            <tr>
                                <td>3.</td>
                                <td>4.</td>    
                            </tr>
                            
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos">LA EMPRESA ENTREGA CARTILLA INFORMATIVA</td>
                                <td >SI</td>
                                <td>NO</td>  
                                
                            </tr>
                            </table>
                        </td>
                    </tr>
                    
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos w60">DECLARACI&Oacute;N DE RECLAMANTE(aplicable a reclamos por consumo medido). Solicito la realizaci&oacute;n de prueba de contrastaci&oacute;n</td>
                                <td class="w20">SI</td>
                                <td class="w20">NO</td>  
                                
                            </tr>
                            </table>
                        </td>
                    </tr>
                    
                    
                    <tr>
                        <td colspan="4" class="bordeTabla">
                            <table width="100%">
                            <tr>
                                <td class="tituloDatos w60">INFORMACI&Oacute;N A SER COMPLETADA POR LA EPS.</td>
                                <td class="tituloDatos w20">FECHA:</td>
                                <td class="tituloDatos w20">HORA:</td>
                                
                            </tr>
                            <tr>
                                <td >Inspecci&oacute;n Interna y Externa</td>
                                <td>Fecha  / / </td>    
                                <td>Hora: </td>
                                
                            </tr>
                            <tr>
                                <td >Citaci&oacute;n y Reuni&oacute;n</td>
                                <td>Fecha  / / </td>    
                                <td>Hora: </td>
                            </tr>
                            <tr>
                                <td >Fecha M&aacute;xima de Notificaci&oacute;n de la Resoluci&oacute;n</td>
                                <td>Fecha  / / </td>    
                                <td>Hora: </td>
                            </tr>
                            </table>
                        </td>
                    </tr>
                    <tr>
                        <td class=" w40">
                            &nbsp; <br/>   <br/>
                        </td>
                        <td ><br/><br/>
                            ----------------------------------------<br/>
                            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Firma del reclamante
                        </td>
                        <td class="bordeTabla w10">
                            &nbsp;    
                        </td>
                        <td class="bordeTabla w10">
                            12/05/2012  
                        </td>
                    </tr>
                    <tr>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>
                </tbody>
            </table>
        </div>
    </body>
</html>
