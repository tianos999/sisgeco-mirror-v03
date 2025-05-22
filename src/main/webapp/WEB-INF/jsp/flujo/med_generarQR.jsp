<%-- 
    Document   : med_generarQR.jsp
    Created on : 29/05/2019, 11:21:05 AM
    Author     : LuisGabriel
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreGENQR_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR C&Oacute;DIGOS QR</p>

            <br/>
            <hr/>
            <div id="mensajeGENQR_Fac" class="mensaje">
                <span class="lbinfo">GENERAR C&Oacute;DIGOS QR</span>
            </div>
            <hr/>
            <br/>
            <br/>
            <table>
                <tr>
                    <td>
                        MES
                        <input type="text" id="txtMesGENQR_Fac" name="txtMesGENQR_Fac" maxlength="2" size="2" class="tdCent"/>
                        A&Ntilde;O
                        <input type="text" id="txtAnioGENQR_Fac" name="txtAnioGENQR_Fac" maxlength="4" size="3" class="tdCent"/>
                    </td>
                    <td>
                        FECHA EMISI&Oacute;N <input type="text" id="txtFechaReciboGENQR_Fac" name="txtFechaReciboGENQR_Fac" class="tdCent" />
                    </td>
                    <td>
                        CANTIDAD <input type="text" id="cantRegistrosGENQR_Fac" name="cantRegistrosGENQR_Fac" class="tdCent" size="4" />
                    </td>
                    <!--                    <td>
                                            <input type="text" name="txtIdProvinciaGENQR_Fac" id="txtIdProvinciaGENQR_Fac" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                                            <input type="text" name="txtDescProvinciaGENQR_Fac" id="txtDescProvinciaGENQR_Fac" maxlength="15" size="10" class="textUpper" readonly />
                                        </td>
                                        <td>
                                            <input type="text" name="txtIdDistritoGENQR_Fac" id="txtIdDistritoGENQR_Fac" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                                            <input type="text" name="txtDescDistritoGENQR_Fac" id="txtDescDistritoGENQR_Fac" maxlength="15" size="10" class="textUpper" readonly/>
                                        </td>-->
                </tr>
                <tr> 
                    <td colspan="3">
                        ID PROCESO: <input type="text" id="txtIdProcesoGENQR_Fac" name="txtIdProcesoGENQR_Fac"class="tdCent" size="45" readonly /> <input type="checkbox" id="chkIngresarIdProcessGENQR_Fac" class="tdMid" /> <label for="chkIngresarIdProcessGENQR_Fac" class="tdMid" > Ingresar Id Proceso</label>
                    </td>
                </tr>
            </table>
            <br />
            <br/>
            <button id="btnEnviarSolicitudGENQR_Fac">ENVIAR SOLICITUD QR</button>
            <button id="btnProcesarRespuestaGENQR_Fac">PROCESAR RESPUESTA QR</button>
            <input type="hidden" id="idFlujoGENQR_Fac" value="${flowExecutionUrl}">
            <input type="hidden" id="hddIdAreaGENQR_Fac" name="hddIdAreaGENQR_Fac" value="${idArea}" />
            <input type="hidden" id="txtHIdCorrInformeGENQR_Fac" name="txtHIdCorrInformeGENQR_Fac" />
            <input type="hidden" id="hdd_anioGENQR_Fac" name="hdd_anioGENQR_Fac" />
            <input type="hidden" id="hdd_mesGENQR_Fac" name="hdd_mesGENQR_Fac" />
            <input type="hidden" name="fechaActualGENQR_Fac" id="fechaActualGENQR_Fac" value="${fechaActual.getFecha()}" />
            <br />
            <br />
        </div>
    </div>
</div>
<div id="dialog-registrarGENQR_Fac">
</div>
<div id="dialog-procesarRespuestaQRGENQR_Fac">
</div>
<div id="dialog-nuevoGENQR_Fac">
</div>
<script type="text/javascript">
    var fechaActualGENQR_Fac;
    var parametrosGENQR_Fac = {
        periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
        },
        listaMes: JSON.parse('${listaMes}'),
        listaAnio: JSON.parse('${listaAnio}')
    };
    $(document).ready(function () {
        fechaActualGENQR_Fac = '${fechaActual.getFecha()}';
        inicializar_med_generarQR(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito});
    });
</script>
