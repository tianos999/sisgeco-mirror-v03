<%@ page session="false"%>
<%-- 
    Document   : solicitudAccesoServicios2
    Created on : 18/05/2012, 02:44:59 PM
    Author     : test
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@page import="comercial.helper.Parametro"%>
<jsp:useBean id="solicitud" scope="request" class="reportes.beans.Reporte_SolicitudServicios"></jsp:useBean>
<jsp:useBean id="now" scope="request" class="java.util.Date"></jsp:useBean>
<%@taglib uri="/tlds/funciones" prefix="fun"%>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"  %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<!-- ESTE REPORTE REEMPLAZA AL REPORTE Rep_Mac_Solicitud_Servicion(GenerarRepMacSolicAccesoServ.htm)-->
<c:set var="ruc" value="<%=Parametro.IdTipoDocumentoT_RUC.getVal()%>"/>
<c:set value="${fun:getTipoDoc(solicitud.tipo_docu)}" var="doc"></c:set>       
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="screen"/>
        <link href="<%= request.getContextPath()%>/css/reportes/reporte.css" rel="stylesheet" type="text/css" media="print"/>
        <title>SOLICITUD DE ACCESO A LOS SERVICIOS N&deg; ${solicitud.num_soli}</title>
    </head>
    <body>
        <div class="pagina">
            <div id="titulo" class="w100">
                <table class="100">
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
                                RUC: 20102762925d
                            </td>
                            <td class="titulo">
                                <c:if test="${solicitud.id_estado_atencion_t == '3'}">${solicitud.estado_atencion}<br/></c:if>                                
                                SOLICITUD DE SERVICIOS  N&deg; ${solicitud.num_soli}
                                <br/><br/>
                                <c:if test="${duplicado}">DUPLICADO</c:if>
                            </td>
                            <td class="fechaTitulo">
                                Fecha: ${solicitud.fec_soli}<br/>
                                <%--Fecha: <fmt:formatDate value="${now}" pattern="dd/MM/yyyy"></fmt:formatDate>--%>
                                <c:if test="${fn:length(solicitud.num_recibo_colateral)>0}">
                                    <span class="numReciboColateral">Rec. Colateral: ${solicitud.num_recibo_colateral}</span>
                                </c:if>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <div id="cuerpo" class="w100 cuerpoDatos">             
                <div>
                    <div class="tituloDatos ">
                        &nbsp;&nbsp;I. SERVICIO(S) SOLICITADO(S)
                    </div>
                    <div class="cuerpoDatos">
                        <table id="idTablaServiciosSolicitados" class="w100">
                            <tr>
                                <td class="w25"><span class="etiquetaP2 left">C&oacute;digo:</span></td>
                                <td class="w55"><span class="etiquetaP2 left">Descripci&oacute;n:</span></td>
                                <td class="w10"><span class="etiquetaP2 left">Precio U:</span></td>
                                <td class="w10"><span class="etiquetaP2 left">Cantidad:</span></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td></td>
                            </tr>
                        </table>
                    </div>
                </div>
                <br/>                        
                <div>
                    <div class="tituloDatos ">
                        &nbsp;&nbsp;II. SOLICITANTE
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
                                        <label class="etiquetaP2">Direcci&oacute;n:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.direcc}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP2">Tel&eacute;fono:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.fono}</label> 
                                    </td>

                                </tr>
                                <tr style="height: 10px;">
                                    <td>
                                        <!--<label class="etiquetaP2">Urb:</label>-->
                                        <label class="etiquetaP2">Zona:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.nom_zona}</label> 
                                    </td>
                                    <td colspan="3">
                                        <!--<label class="etiquetaP2">Nro:</label>-->
                                        <label class="etiquetaP2">V&iacute;a(calle, Jir&oacute;n, avenida):</label>
                                        <br/>
                                        <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.nom_via}</label> 
                                    </td>                                    
                                </tr>
                                <tr style="height: 10px;">
                                    <td>
                                        <label class="etiquetaP2">Cod. catastral:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.cod_catast}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP2">Suministro:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.num_inscri}</label> 
                                    </td>
                                    <c:if test="${solicitud.id_medi ne null and not empty solicitud.id_medi }" >
                                        <td colspan="2">
                                            <label class="etiquetaP2">N° Medidor:</label>
                                            <br/>
                                            <label class="w100 campoSombra">&nbsp;&nbsp;${solicitud.id_medi}</label> 
                                        </td>
                                    </c:if>
                                </tr>
                                <tr style="height: 10px;">
                                    <td>
                                        <label class="etiquetaP2">Nombre:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.dato_pers_clien}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP2">${doc.descripcion}:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.cod_cliente}</label> 
                                    </td>
                                </tr>
                                <c:if test="essolicitud.tipo_docu.equals(ruc)}">
                                    <tr style="height: 10px;">
                                        <td colspan="4">
                                            <label class="etiquetaP2">Establecimiento:</label>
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
                    <div class="tituloDatos ">
                        &nbsp;&nbsp;III. OBSERVACIONES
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
                                        <label class="etiquetaP2">Observaciones:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.obser}</label> 
                                    </td>
                                    <td>
                                        <label class="etiquetaP2">Tiempo de atenci&oacute;n(d&iacute;as)</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.time_atencion}</label> 
                                    </td>
                                </tr>
                                <tr>
                                    <td>
                                        <label class="etiquetaP2">Operador:</label>
                                        <br/>
                                        <label class="w90 campoSombra">&nbsp;&nbsp;${solicitud.operador}</label>   
                                    <td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
            <c:if test="${flagSolicitudApartirOficioRpta eq true}">
                <div class="tdBot" id="divMensajeSAS2_Mac" style="position: static; vertical-align: bottom">
                    <br/><br/>
                    <p class="justify bold">
                        <c:if test="${flagTieneServicioRoturaPavimento eq true}">
                            El plazo máximo para la instalación de la conexión es de 15 días a partir de la recepción de la autorización de la Municipalidad para la rotura de pavimento.  
                        </c:if>
                        <c:if test="${flagTieneServicioRoturaPavimento ne true}">
                            El plazo máximo para la instalación de la conexión es de 15 días a partir de la cancelación de esta solicitud.
                        </c:if>
                    </p>
                </div>
            </c:if>
        </div>
    </body>    
</html>
<script>
    $(document).ready(function() {        
        var rowsAgregar="<thead><tr><th class='w5'><span class='etiquetaP2'>C&oacute;digo:</span></th><th class='w60'><span class='etiquetaP2'>Descripci&oacute;n:</span></th><th class='w10'><span class='etiquetaP2'>Precio U:</span></th><th class='w5'><span class='etiquetaP2'>Cantidad:</span></th><th class='w10'><span class='etiquetaP2'>Precio:</span></th><th class='w10'><span class='etiquetaP2'>Precio IGV:</span></th></tr></thead><tbody>";
        var arrayIdServicios = '${solicitud.num_servic}'.split("&NewLine;");
        var arrayDescServicios = '${solicitud.descrip_serv}'.split("&NewLine;");
        var arrayPrecios = '${solicitud.precios}'.split("&NewLine;");
        var arrayCantidades = '${solicitud.cantidades}'.split("&NewLine;");
        var arrayTipoAct = '${solicitud.id_clase_act}'.split("&NewLine;");
        var igv = '${solicitud.igv}';
        var servExc = '<% out.print(Parametro.SERVICIO_VENTA_AGUA_TANCADA.getInt());%>';
        var quitarMensaje = false;
        
        var trColaterales =""
        var trActividades ="";
        var hayColaterales = false;
        var listaColaterales =[];
        var listaActividades =[];
        for(var i=0;i<arrayIdServicios.length;i++){
            var serv = {
                id : arrayIdServicios[i],
                desc:arrayDescServicios[i],
                precio:arrayPrecios[i], 
                cantidad:arrayCantidades[i]
            };
            if(arrayTipoAct[i]==TIPO_CLASE_ACTIVIDAD.COLATERAL){                
                trColaterales = "<tr><td colspan='6'><label class='black'>COLATERAL</label></td></tr>";
                trActividades = "<tr><td colspan='6'><label class='black'>ACTIVIDADES ASOCIADAS</label></td></tr>";                
                hayColaterales = true;                
                listaColaterales.push(serv);
                continue;
            }
            listaActividades.push(serv);
        }
        
        var contenido = {};
        if(hayColaterales==true){
            rowsAgregar = rowsAgregar + trColaterales;
            contenido = agregarServicios(listaColaterales, igv,servExc);
            rowsAgregar = rowsAgregar + contenido.cadena;
            rowsAgregar = rowsAgregar + trActividades;
        }
        contenido = agregarServicios(listaActividades, igv, servExc);
        rowsAgregar = rowsAgregar + contenido.cadena;
        
        if(contenido.quitarMensaje===true){
            $("#divMensajeSAS2_Mac").hide();
        }
        rowsAgregar = rowsAgregar +"</tbody>";
        $("#idTablaServiciosSolicitados").html(rowsAgregar);
    });
    
    function agregarServicios(listaServicios, igv, servExc){
        var cadena = "";
        var quitarMensaje = false;
        for(var i=0;i<listaServicios.length;i++){            
            cadena += "<tr style='height: 10px;'>";
            //ID
            cadena += "<td class='center'><label class='w90'>&nbsp;&nbsp;";            
            cadena += listaServicios[i].id+"</label></td>";
            //Descripcion
            cadena += "<td class='left'><span class='w100 left capital'>&nbsp;&nbsp;";
            var d = String(listaServicios[i].desc).toLowerCase();
            cadena += d.charAt(0).toUpperCase()+ d.slice(1)+"</span></td>";
            //Precio U
            cadena += "<td class='right'><label class='w100 campoSombra'>&nbsp;&nbsp;";
            if(listaServicios[i].precio==""){
                cadena += "</label></td>";    
            }else{
                cadena += Number(listaServicios[i].precio/listaServicios[i].cantidad).toFixed(2)+"</label></td>";
            }
            //Cantidad
            cadena += "<td class='right'><label class='w100 campoSombra'>&nbsp;&nbsp;";
            if(listaServicios[i].precio==""){
                cadena += "</label></td>";    
            }else{                
                cadena += Number(listaServicios[i].cantidad).toFixed(2);
                if(listaServicios[i].id==servExc){
                    cadena += " m<sup>3</sup>";
                    quitarMensaje = true;
                }                
                cadena += "</label></td>";
            }
            //Precio Sin IGV
            cadena += "<td class='right'><label class='w100 campoSombra'>&nbsp;&nbsp;";
            if(listaServicios[i].precio==""){
                cadena += "</label></td>";    
            }else{   
                cadena += Number(listaServicios[i].precio).toFixed(2)+"</label></td>";   
            }            
            //Precio Con IGV
            cadena += "<td class='right'><label class='w100 campoSombra'>&nbsp;&nbsp;";
            if(listaServicios[i].precio==""){
                cadena += "</label></td>";    
            }else{
                cadena += Number((parseInt(1)+parseFloat(igv))*listaServicios[i].precio).toFixed(2)+"</label></td>";
            }            
            //Fin
            cadena += "</tr>";
        }
        return {cadena:cadena, quitarMensaje:quitarMensaje};
    }
</script>