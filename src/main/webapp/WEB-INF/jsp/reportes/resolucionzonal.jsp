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
        <title>RESOLUCI&Oacute;N DE ZONAL ''</title>        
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
                                <p>RESOLUCI&Oacute;N DE ZONAL ''</p>
                                <p><c:if test="${duplicado}">DUPLICADO</c:if></p>
                                <p>N&deg; ''- EPS SEDACUSCO S.A.-ZP-CC.</p>
                                <p><hr></p>
                                <p class="fechaTitulo">PIURA, 
                                    <fmt:formatDate value="${now}" type="date" dateStyle="long" timeStyle="long" ></fmt:formatDate>
                                </p>
                            </td>                            
                        </tr>   

                    </tbody>
                </table>               
            </div>
            <div class="w100">
                <div class="cuerpoDatos">
                    <table  class="w100 descripcion" >          
                        <tr>
                            <td class="descripcion_titulo"> VISTO: </td>
                        </tr>
                        <tr><td></td></tr>
                        <tr>
                            <td >
                                El Reclamo N&deg; '' de fecha '', presentado por el se&ntilde;or(a) '', conductor del predio '', con c&oacute;digo de suministro '', con motivo de '', y,''  
                            </td>
                        </tr>
                        <tr><td></td></tr><tr><td></td></tr>
                        <tr>
                            <td class="descripcion_titulo"> CONSIDERANDO: </td>
                        </tr>
                        <tr><td></td></tr>
                        <tr>
                            <td>
                                Que, conforme consta a fojas '' el recurrente solicit&oacute; con fecha '' un reclamo por ''.<br/>
                                Que, con fecha '' se realiz&oacute; el acta de inspecci&oacute;n externa N&deg; '' e interna N&deg; '' se constat&oacute; que : ''. <br />
                                Que, con notificaci&oacute;n N&deg; '' de fecha '' en garant&iacute;a del derecho del reclamante , se invit&oacute; al recurrente para el d&iacute;a '' 
                                a la reuni&oacute;n de negociaci&oacute;n, a la misma que asisti&oacute;, procedi&eacute;ndose a levantar el Acta de Negociaci&oacute;n N&deg; '', '',
                                cumpliendo estrictamente lo estipulado en el art&iacute;culo 19 de la RCD N&deg; 066-2006-SUNASS-CD.<br/>
                                Que, en concordancia a lo estipulado en el inciso (A), Numeral (1), Art&iacute;culo 87 (f) y Art. (88,1) de la RCD N&deg; 011-2007-SUNASS-CD. <br/>
                                Y conforme con el Art&iacute;culo (2.1) de la RCD N&deg; 066-2006-SUNASS-CD., el mismo que se contempla en el anexo N&deg; 1 modificado por la RCD N&deg; 088-2007-SUNASS-CD.,
                                el Coordinador Comercial, procede a emitir la presente resoluci&oacute;n del plazo de ley.<br/><br/>
                                Con la visaci&oacute;n del jefe del proceso de atenci&oacute;n al Cliente.                               
                            </td>
                        </tr>
                        <tr><td></td></tr><tr><td></td></tr>
                        <tr>
                            <td class="descripcion_titulo"> SE RESUELVE: </td>
                        </tr>
                        <tr><td></td></tr>
                        <tr>
                            <td class="descripcion_titulo"> ARTICULO PRIMERO.- </td>
                        </tr>
                        <tr>
                            <td>
                                Declarar infundado el reclamo presentado por el se&ntilde;or(a) '', conducto del predio sito en '',con c&oacute;digo de suministro '', por lo siguiente:<br/>
                                La facturaci&oacute;n emitida es de acuerdo al Art. 89. 1&deg; del reglamento de prestaci&oacute;n de servicios aprobado con resoluci&oacute;n N&deg; 011-2007-SUNASS.
                                Se deriva copia al &aacute;rea de medici&oacute;n para programaci&oacute;n de aferici&oacute;n de medidor.<br/><br/>                              
                            </td>
                        </tr>
                        <tr>
                            <td class="descripcion_titulo"> ARTICULO SEGUNDO.- </td>
                        </tr>
                        <tr>
                            <td>
                                El recurrente podr&aacute; interponer recurso impugnativo de resonsideraci&oacute;n, o apelaci&oacute;n en el t&eacute;rmino m&aacute;ximo de quince d&iacute;as h&aacute;biles, despu&eacute;s
                                de notificada la presente de acuerdo a ley.
                            </td>
                        </tr>
                        <tr>
                            <td class="titulo"><br/><br/>   
                                REG&Iacute;STRESE, COMUN&Iacute;QUESE Y ARCH&Iacute;VESE.
                            </td>
                        </tr>
                    </table>
                </div>

            </div>
        </div>
    </body>
</html>
