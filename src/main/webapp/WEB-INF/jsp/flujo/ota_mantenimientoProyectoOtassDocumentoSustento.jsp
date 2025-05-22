<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divMPODS_OTA">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE DOCUMENTO SUSTENTO</p>
            <hr />
            <div id="mensajeMPODS_OTA" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON <c:out default="0" value="${documentosSustento.size()}"></c:out> RESULTADO(S)</span>
            </div>
            <hr />
            <br>
            <table id="tbDocumentoSustentoMPODS_OTA">
                <thead>
                    <tr>
                        <th>idDocumentoSustento</th>
                        <th>idDocumentoSustentoAux</th>                        
                        <th>desTipoDocumentoSustentoT</th>                        
                        <th>codigoDocumentoSustento</th>                        
                        <th>desTipoDocumentoOrigenT</th>                        
                        <th>codigoDocumentoOrigen</th>                        
                        <th>numDocumentoIdentidad</th>
                        <th>nombreRazonSocial</th>
                        <th>desTipoPersonalT</th>
                        <th>nombreProyectoOtass</th>
                        <th>monto</th>
                        <th>descripcion</th>
                        <th>url</th>
                        <th>fechaRegistro</th>
                        <th>idMetaDetalle</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${documentosSustento}" var="objeto">
                        <tr>
                            <td>${objeto.idDocumentoSustento}</td>
                            <td>
                                <input type='button' class='btnTr' id='btnMPODS_OTA_${objeto.idDocumentoSustento}' onclick='cargaDetalleMPODS_OTA(${objeto.idDocumentoSustento})' value='${objeto.idDocumentoSustento}'>
                            </td>
                            <td>${objeto.desTipoDocumentoSustentoT}</td>
                            <td>${objeto.codigoDocumentoSustento}</td>
                            <td>${objeto.desTipoDocumentoOrigenT}</td>
                            <td>${objeto.codigoDocumentoOrigen}</td>
                            <td>${objeto.tbProyectoOtassPersonalMetaDetalle.tbProyectoOtassPersonalMeta.tbProyectoOtassPersonal.idPersona}</td>
                            <td>${objeto.tbProyectoOtassPersonalMetaDetalle.tbProyectoOtassPersonalMeta.tbProyectoOtassPersonal.nombreCompleto}</td>
                            <td>${objeto.tbProyectoOtassPersonalMetaDetalle.tbProyectoOtassPersonalMeta.tbProyectoOtassPersonal.desTipoPersonalT}</td>
                            <td>${objeto.tbProyectoOtass.nombreProyectoOtass}</td>
                            <td>${objeto.monto}</td>
                            <td>${objeto.descripcion}</td>
                            <td>
                                <c:if test="${not empty objeto.url}">                
                                    <a id='btnVerEnlaceMPODS_OTA_${objeto.idDocumentoSustento}' class="btnTr" style="color:blue" href='${objeto.url}' target="_blank" >VER</a>
                                </c:if>                                
                            </td>                            
                            <td><fmt:formatDate value="${objeto.fechaRegistro}" pattern="dd/MM/yyyy" /></td>
                            <td>${objeto.idMetaDetalle}</td>                                 
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="pTbDocumentoSustentoMPODS_OTA"></div>
            <br>
            <div> <button type="button" id="btnNuevoMPODS_OTA" name="btnNuevoMPODS_OTA">NUEVO DOCUMENTO SUSTENTO</button> </div>

            <!--=============== DETALLE =====================-->

            <div id="divMPODSD_OTA" hidden class="clsDivDet">
                <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DE DOCUMENTO SUSTENTO</p>
                <hr/><div class="mensaje" id="mensajeDetalleMPODS_OTA"><span class="lbinfo"></span></div><hr />
                <br>
                <table class="w70" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w40"></th>
                            <th class="w15"></th>
                            <th class="w70"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)Id Documento Sustento</td>
                            <td colspan="2">
                                <label id="txtIdDocumentoSustentoMPODS_OTA" class="txtLabel clsTxtMPODS_OTA"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Id Tipo Doc. Sustento</td>
                            <td colspan="2">
                                <input type="text" id="txtIdTipoDocumentoSustentoTMPODS_OTA" class="tdCent clsTxtMPODS_OTA" size="5">
                                <input type="text" id="txtDesTipoDocumentoSustentoTMPODS_OTA" class="clsTxtMPODS_OTA" size="25" readonly>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Número Doc. Sustento</td>
                            <td colspan="2">
                                <input type="text" id="txtCodigoDocumentoSustentoMPODS_OTA" size="20" onkeydown="return permiteOnkeyDown(event, 'num_car_guion_coma')" class="tdCent clsTxtMPODS_OTA textUpper">
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Fec. Doc. Sustento (Fec. Pago)</td>
                            <td colspan="2"><input type="text" id="txtFechaDocumentoSustentoMPODS_OTA"  class="tdCent clsTxtMPODS_OTA" placeholder="dd/mm/yyyy"/></td>
                        </tr>
                        <tr>
                            <td>(*)Id Tipo Doc. Origen</td>
                            <td colspan="2">
                                <input type="text" id="txtIdTipoDocumentoOrigenTMPODS_OTA" class="tdCent clsTxtMPODS_OTA" size="5">
                                <input type="text" id="txtDesTipoDocumentoOrigenTMPODS_OTA" class="clsTxtMPODS_OTA" size="25" readonly>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Número Doc. Origen</td>
                            <td colspan="2">
                                <input type="text" id="txtCodigoDocumentoOrigenMPODS_OTA" size="20" onkeydown="return permiteOnkeyDown(event, 'num_car_guion_coma')" class="tdCent clsTxtMPODS_OTA textUpper">
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Fec. Doc. Origen</td>
                            <td colspan="2"><input type="text" id="txtFechaDocumentoOrigenMPODS_OTA"  class="tdCent clsTxtMPODS_OTA" placeholder="dd/mm/yyyy"/></td>
                        </tr>
                        <tr>
                            <td>(*)Monto de Pago</td>
                            <td colspan="2">
                                <input type="text" id="txtMontoMPODS_OTA" size="20" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clsTxtMPODS_OTA textUpper">
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Descripcion</td>
                            <td colspan="2">
                                <input type="text" id="txtDescripcionMPODS_OTA" size="50" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="tdCent clsTxtMPODS_OTA textUpper">
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Url (Archivo)</td>
                            <td colspan="2">
                                <input type="file" id="archivoMPODS_OTA" accept=".pdf" class="clsTxtMPODS_OTA"/>
                                <!--<input type="text" id="txtUrlMPODS_OTA" size="30" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="tdCent clsTxtMPODS_OTA textUpper">-->                                
                            </td>
                        </tr>
                        <tr hidden="">
                            <td>Id Meta Persona Detalle</td>
                            <td colspan="2">
                                <input type="text" id="txtIdMetaDetalleMPODS_OTA" size="15" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clsTxtMPODS_OTA textUpper">
                            </td>
                        </tr>
                        <tr hidden="">
                            <td>Id Bien Servicio Detalle</td>
                            <td colspan="2">
                                <input type="text" id="txtIdBienServicioDetalleMPODS_OTA" size="15" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clsTxtMPODS_OTA textUpper">
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnRegistrarMPODS_OTA" class="clsBtnMPODS_OTA clsTxtMPODS_OTA">REGISTRAR</button>
                    <button type="button" id="btnEliminarMPODS_OTA" class="clsBtnMPODS_OTA clsTxtMPODS_OTA">ELIMINAR</button>
                    <button type="button" id="btnLimpiarMPODS_OTA" class="clsBtnMPODS_OTA clsTxtMPODS_OTA">LIMPIAR</button>
                    <button type="button" id="btnCerrarMPODS_OTA" class="clsBtnMPODS_OTA clsTxtMPODS_OTA">CERRAR</button>
                </div>
                <br/>
            </div>
        </div>
    </div>
</div>
<div id="dialog-registrarMPODS_OTA"></div>
<div id="dialog-eliminarMPODS_OTA"></div>
<script type="text/javascript">
    var listasMPODS_OTA = {
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}',
        listaProvincias: ${listaProvincias},
        listaTipoDocumentoSustento: ${listaTipoDocumentoSustento},
        listaTipoDocumentoOrigen: ${listaTipoDocumentoOrigen},
        fechaActual: '${fechaActual.getFecha()}'
    };
    inicializar_ota_mantenimientoProyectoOtassDocumentoSustento();
</script>