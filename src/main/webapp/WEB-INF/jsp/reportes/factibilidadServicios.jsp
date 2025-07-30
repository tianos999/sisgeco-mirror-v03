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
        <title>Factibilidad de Acceso a los Servicios N&deg; ${factibilidad.num_factibilidad}</title>        
    </head>    
    <body>
        <div class="pagina">            
            <div id="titulo" class="w100">
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w75"></th>
                            <th class="w10"></th>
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
                                Factibilidad de acceso a los Servicios de Saneamiento N&deg; ${factibilidad.num_factibilidad}                                
                                <br/><br/>
                                <c:if test="${duplicado}">DUPLICADO</c:if>
                                </td>
                                <td class="fechaTitulo">
                                <%--
                                <%
                                    Date fechaActual = new Date();
                                    SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                                    String cadenaFecha = formato.format(fechaActual);
                                %>                                
                                Fecha <%= cadenaFecha%>
                                --%>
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
                                <td class="etiqueta">Solicitante</td>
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
                                    <td class="campo bold">
                                        ${factibilidad.coagua_resultado_factibilidad ?"POSITIVA":factibilidad.id_servicio=="3"?"NO SOLICITADO":"NEGATIVA"}
                                    </td>
                                    <td colspan="3" class="campo bold">${factibilidad.razon_factibilidad_negativa_agua}</td>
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
                                    <td class="etiqueta">Di&aacute;metro de Red</td>
                                    <td  class="campo bold">${factibilidad.des_coa_dia_red}</td>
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
                <br/>
                <div>
                    <div class="tituloDatos">
                        &nbsp;&nbsp;II. Factibilidad de desag&Uuml;e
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
                                    <td class="campo bold">${factibilidad.codesa_resultado_factibilidad? "POSITIVA":factibilidad.id_servicio=="2"?"NO SOLICIT&Oacute;":"NEGATIVA"}</td>
                                    <td colspan="3" class="campo bold">${factibilidad.razon_factibilidad_negativa_desague}</td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Estado de conexi&oacute;n</td>
                                    <td  class="campo bold">${factibilidad.id_cod_est}</td>
                                    <td  class="campo bold">${factibilidad.desc_cod_est}</td>
                                    <td class="etiqueta">Long a la red</td>
                                    <td  class="campo bold">${factibilidad.codesa_longitud.equals(null)? "":factibilidad.codesa_longitud.toString().concat(" m.")}</td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Diametro de conexi&oacute;n</td>
                                    <td  class="campo bold">${factibilidad.id_cod_dia}</td>
                                    <td  class="campo bold">${factibilidad.desc_cod_dia}</td>
                                    <td class="etiqueta">Di&aacute;metro de Red</td>
                                    <td  class="campo bold">${factibilidad.des_cod_dia_red}</td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Tipo de terreno</td>
                                    <td  class="campo bold">${factibilidad.id_cod_ter}</td>
                                    <td  class="campo bold">${factibilidad.desc_cod_ter}</td>
                                    <td class="etiqueta">Profundidad</td>
                                    <td  class="campo bold">${factibilidad.codesa_profundidad.equals(null)? "":factibilidad.codesa_profundidad.toString().concat(" m.")}</td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Origen de conexi&oacute;n</td>
                                    <td  class="campo bold">${factibilidad.id_cod_oc}</td>
                                    <td  class="campo bold">${factibilidad.desc_cod_oc}</td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">Tipo de desag&uuml;e</td>
                                    <td  class="campo bold">${factibilidad.id_cod_td}</td>
                                    <td  class="campo bold">${factibilidad.desc_cod_td}</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <div>
                    <div class="tituloDatos">
                        &nbsp;&nbsp;III. Condiciones Técnicas operacionales
                    </div>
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
                                    <td class="etiqueta">Continuidad del servicio</td>
                                    <td class="campo bold">${factibilidad.continuidad_servicio.equals(null)? "":factibilidad.continuidad_servicio.toString().concat(" Hrs.")}</td>
                                    <td class="etiqueta">Presi&oacute;n de agua</td>
                                    <td class="campo bold">${factibilidad.coagua_presion_agua}&nbsp; m.c.a.</td>
                                </tr>
                                <!--
                                <tr>
                                    <td class="etiqueta">Raz&oacute;n fact. negativa</td>
                                    <td colspan="3" class="campo bold">${factibilidad.razon_factibilidad_negativa_agua}</td>
                                </tr>
                                -->
                                <tr>
                                    <td class="etiqueta">Observaciones</td>
                                    <td colspan="3" class="campo bold">${factibilidad.obs_factibilidad}</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <div>
                    <div class="tituloDatos">
                        &nbsp;&nbsp;IV. Materiales
                    </div>
                    <br/>
                    <div class="cuerpoDatos">
                        <table border="1" class="w90 centro"  style="border-collapse: collapse;">
                            <thead>
                                <tr>
                                    <th class="w10 cabTab">Cantidad</th>
                                    <th class="w10 cabTab">Unidad</th>
                                    <th class="w30 cabTab">Descripcion material</th>
                                    <th class="w25 cabTab">Tipo material</th>
                                    <th class="w10 cabTab">Diametro</th>
                                    <th class="w15 cabTab">Servicio</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${factibilidad.materialFactibilidad}" var="material">
                                    <tr>
                                        <td class="campoTabla" align="center"><c:out value="${material.ppto_cantidad}"/></td>
                                        <td class="campoTabla" align="center"><c:out value="${material.unimed_material_conexion}"/></td>
                                        <td class="campoTabla" align="center"><c:out value="${material.descripcion_material_conexion}"/></td>
                                        <td class="campoTabla" align="center"><c:out value="${material.desc_mat_mat}"/></td>
                                        <td class="campoTabla" align="center"><c:out value="${material.desc_mat_dia}"/></td>
                                        <td class="campoTabla" align="center">${material.tipo_conexion.toString().equalsIgnoreCase("A")?"AGUA":"DESAGÜE"}</td>

                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <div>
                    <div class="tituloDatos">
                        &nbsp;&nbsp;V. Unidades de uso
                    </div>
                    <br/>
                    <div class="cuerpoDatos">
                        <table border="1" class="w90 centro"  style="border-collapse: collapse;">
                            <thead>
                                <tr>
                                    <th class="w25 cabTab">Categor&iacute;a</th>
                                    <th class="w30 cabTab">Desc. Unidad Uso</th>
                                    <th class="w45 cabTab">Descripci&oacute;n C.I.I.U</th>
                                </tr>                                
                            </thead>
                            <tbody>
                                <%int c = 0;%>
                                <c:forEach items="${factibilidad.unidadesUsoFactibilidad}" var="unidadUso">
                                    <%c++;%>
                                    <tr>
                                        <td class="campoTabla" align="center"><c:out value="${unidadUso.desc_cat}"/></td>
                                        <td class="campoTabla" align="center"><c:out value="${unidadUso.descripcion_uu}"/></td>
                                        <td class="campoTabla" align="center"><c:out value="${unidadUso.desc_ciiu}"/></td>
                                    </tr>

                                </c:forEach>
                                <tr>
                                    <td colspan="3" class="campoTabla" align="right">Total de Unidades de uso: <% out.print("" + c);%>&nbsp;</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <div>
                    <div class="tituloDatos"> 
                        &nbsp;&nbsp;VI. Datos de campo
                    </div>
                    <br/>                                        
                    <div class="cuerpoDatos">
                        <strong>TIPO DE PREDIO</strong>
                        <br/>
                        <table border="1" class="w90 centro" style="border-collapse: collapse;">
                            <tbody>
                                <tr>
                                    <td class="campoTabla w15" rowspan="4">TIPO DE PREDIO</td>
                                    <td class="campoTabla w10" rowspan="2">HABITADO</td>
                                    <td class="campoTabla center w5" rowspan="2"><c:if test="${factibilidad.factibilidadPredio.flagHabilitado}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w10" rowspan="2">DESHABITADO</td>
                                        <td class="campoTabla center w5" rowspan="2"><c:if test="${factibilidad.factibilidadPredio.flagDeshabilitado}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w10" rowspan="2">TERRENO A CONSTRUIR</td>
                                        <td class="campoTabla center w5" rowspan="2" colspan="2"><c:if test="${factibilidad.factibilidadPredio.flagTerrenoConstruir}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w10" rowspan="2">CON CAJA MEDIDOR Y TAPA(AGUA)</td>
                                        <td class="campoTabla w5">SI</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadPredio.flagAguaCajaTapa}"><strong>X</strong></c:if></td>
                                    </tr>
                                    <tr>                                    
                                        <td class="campoTabla w5">NO</td>
                                        <td class="campoTabla center w5"><c:if test="${not factibilidad.factibilidadPredio.flagAguaCajaTapa}"><strong>X</strong></c:if></td>
                                    </tr>
                                    <tr>
                                        <td class="campoTabla w10" rowspan="2">A CONSTRUIR HASTA 2° NIVEL</td>
                                        <td class="campoTabla center w5" rowspan="2"><c:if test="${factibilidad.factibilidadPredio.flagConstruirSegundoNivel}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w10" rowspan="2">CONSTRUCCI&Oacute;N PARALIZADA</td>
                                        <td class="campoTabla center w5" rowspan="2"><c:if test="${factibilidad.factibilidadPredio.flagConstruccionParalizada}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w10" rowspan="2">CON PUNTO DE AGUA INTERNO</td>
                                        <td class="campoTabla w5 ">SI</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadPredio.flagPuntoAgua}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w10" rowspan="2">CON CAJA REGISTRO Y TAPA(DESAG&Uuml;E)</td>
                                        <td class="campoTabla w5">SI</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadPredio.flagDesagueCajaTapa}"><strong>X</strong></c:if></td>
                                    </tr>
                                    <tr>                                    
                                        <td class="campoTabla w5">NO</td>
                                        <td class="campoTabla center w5"><c:if test="${not factibilidad.factibilidadPredio.flagPuntoAgua}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w5">NO</td>
                                        <td class="campoTabla center w5"><c:if test="${not factibilidad.factibilidadPredio.flagDesagueCajaTapa}"><strong>X</strong></c:if></td>
                                    </tr>
                                </tbody>
                            </table>
                            <br/>
                            <strong>CASOS ESPECIALES</strong>
                            <br/>
                            <table border="1" class="w90 centro" style="border-collapse: collapse;">
                                <tbody>
                                    <tr>
                                        <td class="campoTabla w20">CONJUNTO HABITACIONAL</td><!--Antes flagDomestico-->
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagConjuntoHabitacional}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w20">MULTIFAMILIAR</td><!--Antes flagMultifamiliar-->
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagEdificioMultifamiliar}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w20">SUB DIVISION DE LA PROPIEDAD</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagSubdivisionPropiedad}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w20">CONEXIONES ADICIONALES A LA EXISTENTE</td><!--antes flagSolicitaMultipleConexiones-->
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagConexionesAdicionalesALasExistentes}"><strong>X</strong></c:if></td>
                                    </tr>
                                    <tr>
                                        <td class="campoTabla w20">REUBICACION DE CONEXION</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagReubicacionConexion}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w20">POTENCIAL USUARIO NO DOMESTICO</td><!--Antes flagNoDomestico-->
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagPotencialUsuarioNoDomestico}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w20">INDEPENDIZACION</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagIndependizacion}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w20">ACUMULACION DE PREDIOS</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagAcumulacionPredios}"><strong>X</strong></c:if></td>
                                    </tr>
                                    <tr>
                                        <td class="campoTabla w20">AMPLIACION DE DIAMETRO DE LAS CONEXIONES</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagAmpliacionDiametro}"><strong>X</strong></c:if> </td>
                                        <td class="campoTabla w20">HABILITACION URBANA</td><!--antes flagNuevasHabilitacionesUrbanas-->
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagHabilitacionUrbana}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w20">PILETAS PÚBLICAS</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagPiletasPublicas}"><strong>X</strong></c:if></td>
                                        <td class="campoTabla w20">SERVICIO TEMPORAL</td>
                                        <td class="campoTabla center w5"><c:if test="${factibilidad.factibilidadCasosEspeciales.flagServicioTemporal}"><strong>X</strong></c:if></td>
                                    </tr>
                                </tbody>
                            </table>
                            <br/>
                            <strong>USUARIO POTENCIAL NO DOMESTICO</strong>
                            </br>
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
                                        <td class="etiqueta">Potencial usuario no doméstico</td>
                                        <td colspan="4" class="campo bold"><!--antes flagDomestico-->
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagPotencialUsuarioNoDomestico}">
                                            SI
                                        </c:if>
                                        <c:if test="${not factibilidad.factibilidadAguasResiduales.flagPotencialUsuarioNoDomestico}">
                                            NO
                                        </c:if>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="etiqueta">CIIU</td>
                                    <td class="campo bold" colspan="4">${factibilidad.factibilidadAguasResiduales.idCiiuT} - ${factibilidad.factibilidadAguasResiduales.descCiiu}</td>
                                </tr>
                                <tr>
                                    <%--
                                    <td class="etiqueta">Tratamiento y punto de muestreo</td> 
                                    <td class="campo bold" colspan="2">
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagTratamientoPuntoMuestreo}">
                                            SI
                                        </c:if>
                                        <c:if test="${not factibilidad.factibilidadAguasResiduales.flagTratamientoPuntoMuestreo}">
                                            NO
                                        </c:if>
                                    </td>
                                    <td class="etiqueta">Interno/Externo</td>
                                    <td  class="campo bold">
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagTratamientoPuntoMuestreoInterno}">
                                            SI
                                        </c:if>
                                        <c:if test="${not factibilidad.factibilidadAguasResiduales.flagTratamientoPuntoMuestreoInterno}">
                                            NO
                                        </c:if>
                                    </td>
                                    --%>
                                    <td class="etiqueta" colspan="4">Las instalaciones sanitarias de alcantarillado de descargas de aguas residuales intenas NO DOMESTICAS están independientes de las descargas de aguas residuales producto del aseo personal y desechos fisiológicos.</td> 
                                    <td class="campo bold" >
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagAguasintresnodomesticasIndAguasresidualesaseoydesechos ne null}" >
                                            <c:if test="${factibilidad.factibilidadAguasResiduales.flagAguasintresnodomesticasIndAguasresidualesaseoydesechos}">
                                                SI
                                            </c:if>
                                            <c:if test="${not factibilidad.factibilidadAguasResiduales.flagAguasintresnodomesticasIndAguasresidualesaseoydesechos}">
                                                NO
                                            </c:if>
                                        </c:if>
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagAguasintresnodomesticasIndAguasresidualesaseoydesechos eq null}">
                                            --        
                                        </c:if>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="etiqueta" colspan="4">Cuenta con caja de registro para las descargas internas de las aguas residuales No Domesticas.</td> 
                                    <td class="campo bold" >
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagCuentacajadescargainternadeaguasresidualesNoDomesticas ne null}">
                                            <c:if test="${factibilidad.factibilidadAguasResiduales.flagCuentacajadescargainternadeaguasresidualesNoDomesticas}">
                                                SI
                                            </c:if>
                                            <c:if test="${not factibilidad.factibilidadAguasResiduales.flagCuentacajadescargainternadeaguasresidualesNoDomesticas}">
                                                NO
                                            </c:if>                                        
                                        </c:if>
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagCuentacajadescargainternadeaguasresidualesNoDomesticas eq null}">
                                            --
                                        </c:if>
                                    </td>
                                </tr>
                                <tr>
                                    <td class="etiqueta" colspan="4">Cuenta con caja de registro para las descargas internas de las aguas residuales producto del aseo personal y desechos fisiológicos.</td> 
                                    <td class="campo bold" >
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagCuentacajadescargainternadeaguasresidualesAseoDesechos ne null}">
                                            <c:if test="${factibilidad.factibilidadAguasResiduales.flagCuentacajadescargainternadeaguasresidualesAseoDesechos}">
                                                SI
                                            </c:if>
                                            <c:if test="${not factibilidad.factibilidadAguasResiduales.flagCuentacajadescargainternadeaguasresidualesAseoDesechos}">
                                                NO
                                            </c:if>
                                        </c:if>
                                        <c:if test="${factibilidad.factibilidadAguasResiduales.flagCuentacajadescargainternadeaguasresidualesAseoDesechos eq null}">
                                            --
                                        </c:if>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <div>
                    <div class="tituloDatos"> 
                        &nbsp;&nbsp;VII. Complementarios
                    </div>
                    <br/>
                    <div class="cuerpoDatos">
                        <table border="1" class="w90 centro"  style="border-collapse: collapse;">
                            <thead>
                                <tr>
                                    <th class="w25 cabTab">Ciclos</th>
                                    <th class="w30 cabTab">Periodicidad</th>
                                </tr>
                            <tbody>
                                <tr>
                                    <td class="campoTabla" align="center"><c:out value="${cantidadCiclos}"/>&nbsp;${provincia}-${distrito}</td>
                                    <td class="campoTabla" align="center"><c:out value="Mensual"/></td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
                <br/>
                <div>
                    <div class="tituloDatos"> 
                        &nbsp;&nbsp;VIII. Croquis
                    </div>
                    <br/>
                    <div class="cuerpoDatos" align="center">
                        <img src="${factibilidad.factibilidadCroquis.imagen_croquis}" > 
                    </div>
                </div>                
                <br>
                <br>
                <br>
                <br>
                <br>
                <br>
                <br>
                <br>
                <br>
                <br>
                <table border="0" align="center" cellspacing="2"class="w60">
                    <thead>
                        <tr>
                            <th class="w30"></th>
                            <th class="w30"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="center">&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;</td>
                            <td class="center">&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;&mdash;</td>
                        </tr>
                        <tr>
                            <td class="etiqueta center">FIRMA JEFE EDF</td>
                            <td class="etiqueta center">FIRMA CMR</td>
                        </tr>
                        <tr>
                            <td class="etiqueta center" valign="top">EDF: Equipo de facturación</td>
                            <td class="etiqueta center">CMR: Coordinador de Mantenimiento de Redes</td>
                        </tr>                        
                    </tbody>
                </table>
                <br/><br/>
                <div>
                    <c:if test="${factibilidad.usuario ne null}">
                        Op.: ${factibilidad.usuario}
                    </c:if>                    
                </div>
            </div>
        </div>
    </body>
</html>