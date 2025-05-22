<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divMPOBS_OTA">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE BIENES SERVICIOS</p>
            <hr />
            <div id="mensajeMPOBS_OTA" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON <c:out default="0" value="${bienessServicios.size()}"></c:out> RESULTADO(S)</span>
            </div>
            <hr />
            <br>
            <table id="tbBienesServiciosMPOBS_OTA">
                <thead>
                    <tr>
                        <th>idBienServicio</th>
                        <th>idBienServicioAux</th>
                        <th>desTipoBienServicioT</th>
                        <th>descripcion</th>
                        <th>nombreProyectoOtass</th>
                        <th>totalMetaFisica</th>
                        <th>totalMetaFinanciera</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${bienesServicios}" var="objeto">
                        <tr>
                            <td>${objeto.idBienServicio}</td>
                            <td>
                                <input type='button' class='btnTr' id='btnMPOBS_OTA_${objeto.idBienServicio}' onclick='cargaDetalleMPOBS_OTA(${objeto.idBienServicio})' value='${objeto.idBienServicio}'>
                            </td>
                            <td>${objeto.desTipoBienServicioT}</td>
                            <td>${objeto.descripcion}</td>
                            <td>${objeto.nombreProyectoOtass}</td>
                            <td>${objeto.totalMetaFisica}</td>
                            <td>${objeto.totalMetaFinanciera}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="pTbBienesServiciosMPOBS_OTA"></div>
            <br>
            <div> <button type="button" id="btnNuevoMPOBS_OTA" name="btnNuevoMPOBS_OTA">NUEVO BIENES SERVICIOS</button> </div>

            <!--=============== DETALLE =====================-->

            <div id="divMPOBSD_OTA" hidden="" class="clsDivDet">
                <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DE BIENES SERVICIOS</p>
                <hr/><div class="mensaje" id="mensajeDetalleMPOBS_OTA"><span class="lbinfo"></span></div><hr />
                <br>
                <table class="w60" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w30"></th>
                            <th class="w15"></th>
                            <th class="w75"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)Id Bien Servicio</td>
                            <td colspan="2">
                                <label id="txtIdBienServicioMPOBS_OTA" class="txtLabel clsTxtMPOBS_OTA"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Tipo Bien Servicio</td>
                            <td><input type="text" id="txtIdTipoBienServicioTMPOBS_OTA" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent clsTxtMPOBS_OTA textUpper"></td>
                            <td><input type="text" id="txtDesTipoBienServicioTMPOBS_OTA" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent clsTxtMPOBS_OTA textUpper" readonly></td>
                        </tr>
                        <tr>
                            <td>(*)Proyecto Zonal</td>
                            <td><input type="text" id="txtIdProyectoOtassZonalMPOBS_OTA" class="w100 tdCent clsTxtMPOP_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtDesProyectoOtassZonalMPOBS_OTA" class="w100 clsTxtMPOP_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td>(*)Descripcion</td>
                            <td colspan="2">
                                <input type="text" id="txtDescripcionMPOBS_OTA" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent clsTxtMPOBS_OTA textUpper">
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Total Meta Fisica</td>
                            <td colspan="2">
                                <input type="text" id="txtTotalMetaFisicaMPOBS_OTA" size="30" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clsTxtMPOBS_OTA textUpper">
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Und. Medida Met. Fis.</td>
                            <td><input type="text" id="txtIdUnidadMedidaMetaFisicaTMPOBS_OTA" class="w100 tdCent clsTxtMPOP_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtDesUnidadMedidaMetaFisicaTMPOBS_OTA" class="w100 clsTxtMPOP_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td>(*)Total Meta Financiera</td>
                            <td colspan="2">
                                <input type="text" id="txtTotalMetaFinancieraMPOBS_OTA" size="30" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clsTxtMPOBS_OTA textUpper">
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnRegistrarMPOBS_OTA" class="clsBtnMPOBS_OTA clsTxtMPOBS_OTA">REGISTRAR</button>
                    <button type="button" id="btnEliminarMPOBS_OTA" class="clsBtnMPOBS_OTA clsTxtMPOBS_OTA">ELIMINAR</button>
                    <button type="button" id="btnLimpiarMPOBS_OTA" class="clsBtnMPOBS_OTA clsTxtMPOBS_OTA">LIMPIAR</button>
                    <button type="button" id="btnCerrarMPOBS_OTA" class="clsBtnMPOBS_OTA clsTxtMPOBS_OTA">CERRAR</button>
                </div>
                <br/>
            </div>
        </div>
    </div>
</div>
<div id="dialog-registrarMPOBS_OTA"></div>
<div id="dialog-eliminarMPOBS_OTA"></div>
<script type="text/javascript">
    var listasMPOBS_OTA = {
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}',
        listaProvincias: ${listaProvincias},
        listaTipoBienServicio: ${listaTipoBienServicio},
        listaTipoUnidadMedidaMetaFisica: ${listaTipoUnidadMedidaMetaFisica},
        listaProyectoOtassZonal: ${listaProyectoOtassZonal}
    };
    inicializar_ota_mantenimientoProyectoOtassBienesServicios();
</script>