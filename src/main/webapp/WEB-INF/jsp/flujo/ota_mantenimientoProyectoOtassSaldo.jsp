<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="divMPOS_OTA">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE SALDOS</p>
            <hr />
            <div id="mensajeMPOS_OTA" class="mensaje "><span class='lbinfo2'> SE OBTUVIERON <c:out default="0" value="${saldos.size()}"></c:out> RESULTADO(S)</span>
            </div>
            <hr />
            <br>
            <table id="tbSaldoMPOS_OTA">
                <thead>
                    <tr>
                        <th>idSaldo</th>
                        <th>idSaldoAux</th>
                        <th>desTipoSaldoT</th>
                        <th>desTipoPersonalT</th>
                        <th>desTipoBienServicioT</th>
                        <th>nombreProyectoOtass</th>
                        <th>descripcion</th>
                        <th>totalMetaFisica</th>
                        <th>desUnidadMedidaMetaFisicaT</th>
                        <th>totalMetaFinanciera</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${saldos}" var="objeto">
                        <tr>
                            <td>${objeto.idSaldo}</td>
                            <td>
                                <input type='button' class='btnTr' id='btnMPOS_OTA_${objeto.idSaldo}' onclick='cargaDetalleMPOS_OTA(${objeto.idSaldo})' value='${objeto.idSaldo}'>
                            </td>
                            <td>${objeto.desTipoSaldoT}</td>
                            <td>${objeto.desTipoPersonalT}</td>
                            <td>${objeto.desTipoBienServicioT}</td>
                            <td>${objeto.nombreProyectoOtass}</td>
                            <td>${objeto.descripcion}</td>
                            <td>${objeto.totalMetaFisica}</td>
                            <td>${objeto.desUnidadMedidaMetaFisicaT}</td>
                            <td>${objeto.totalMetaFinanciera}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <div id="pTbSaldoMPOS_OTA"></div>
            <br>
            <div> <button type="button" id="btnNuevoMPOS_OTA" name="btnNuevoMPOS_OTA">NUEVO SALDO</button> </div>

            <!--=============== DETALLE =====================-->

            <div id="divMPOSD_OTA" hidden class="clsDivDet">
                <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DE SALDO</p>
                <hr/><div class="mensaje" id="mensajeDetalleMPOS_OTA"><span class="lbinfo"></span></div><hr />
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
                            <td>(*)Id Saldo</td>
                            <td colspan="2">
                                <label id="txtIdSaldoMPOS_OTA" class="txtLabel clsTxtMPOS_OTA"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Tipo Saldo</td>
                            <td><input type="text" id="txtIdTipoSaldoTMPOS_OTA" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent clsTxtMPOS_OTA textUpper"></td>
                            <td><input type="text" id="txtDesTipoSaldoTMPOS_OTA" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent clsTxtMPOS_OTA textUpper" readonly></td>                            
                        </tr>
                        <tr id="tdTipoPersonal" hidden="">
                            <td>(*)Tipo Personal</td>
                            <td><input type="text" id="txtIdTipoPersonalTMPOS_OTA" class="w100 tdCent clsTxtMPOS_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtDesTipoPersonalTMPOS_OTA" class="w100 clsTxtMPOS_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr id="tdTipoBienServicio" hidden="">
                            <td>(*)Tipo Bien Servicio</td>
                            <td><input type="text" id="txtIdTipoBienServicioTMPOS_OTA" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent clsTxtMPOS_OTA textUpper"></td>
                            <td><input type="text" id="txtDesTipoBienServicioTMPOS_OTA" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent clsTxtMPOS_OTA textUpper" readonly></td>
                        </tr>
                        <tr>
                            <td>(*)Proyecto Zonal</td>
                            <td><input type="text" id="txtIdProyectoOtassZonalMPOS_OTA" class="w100 tdCent clsTxtMPOS_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtDesProyectoOtassZonalMPOS_OTA" class="w100 clsTxtMPOS_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td>(*)Descripcion</td>
                            <td colspan="2">
                                <input type="text" id="txtDescripcionMPOS_OTA" size="30" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="tdCent clsTxtMPOS_OTA textUpper">
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Total Meta Fisica</td>
                            <td colspan="2">
                                <input type="text" id="txtTotalMetaFisicaMPOS_OTA" size="30" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clsTxtMPOS_OTA textUpper">
                            </td>
                        </tr>
                        <tr id="tdUnidadMedidaMetaFisica" hidden="">
                            <td>(*)Und. Medida Met. Fis.</td>
                            <td><input type="text" id="txtIdUnidadMedidaMetaFisicaTMPOS_OTA" class="w100 tdCent clsTxtMPOP_OTA" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtDesUnidadMedidaMetaFisicaTMPOS_OTA" class="w100 clsTxtMPOP_OTA" readonly onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                        </tr>
                        <tr>
                            <td>(*)Total Meta Financiera</td>
                            <td colspan="2">
                                <input type="text" id="txtTotalMetaFinancieraMPOS_OTA" size="30" onkeydown="return permiteOnkeyDown(event, 'num_punto_coma')" class="tdCent clsTxtMPOS_OTA textUpper">
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnRegistrarMPOS_OTA" class="clsBtnMPOS_OTA clsTxtMPOS_OTA">REGISTRAR</button>
                    <button type="button" id="btnEliminarMPOS_OTA" class="clsBtnMPOS_OTA clsTxtMPOS_OTA">ELIMINAR</button>
                    <button type="button" id="btnLimpiarMPOS_OTA" class="clsBtnMPOS_OTA clsTxtMPOS_OTA">LIMPIAR</button>
                    <button type="button" id="btnCerrarMPOS_OTA" class="clsBtnMPOS_OTA clsTxtMPOS_OTA">CERRAR</button>
                </div>
                <br/>
            </div>
        </div>
    </div>
</div>
<div id="dialog-registrarMPOS_OTA"></div>
<div id="dialog-eliminarMPOS_OTA"></div>
<script type="text/javascript">
    var listasMPOS_OTA = {
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}',
        listaProvincias: ${listaProvincias},
        listaTipoSaldo: ${listaTipoSaldo},
        listaProyectoOtassZonal: ${listaProyectoOtassZonal},
        listaTipoPersonal: ${listaTipoPersonal},
        listaTipoBienServicio: ${listaTipoBienServicio},
        listaTipoUnidadMedidaMetaFisica: ${listaTipoUnidadMedidaMetaFisica}
    };
    inicializar_ota_mantenimientoProyectoOtassSaldo();
</script>