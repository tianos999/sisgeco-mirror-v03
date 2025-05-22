<%-- 
    Document   : fac_enviarRecibosACorreosAfiliadosMasivo
    Created on : 01/07/2020, 12:13:52 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreERCorreoAfiliadosMasivo">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ENVIAR RECIBOS DE PENSIONES A CORREOS ELECTR&Oacute;NICOS DE CLIENTES</p>
            <div>
                <input type="radio" name="miRadioTipoEleccion_ERCorreoAfiliadosMasivo" value="0"  checked id="rbtAfiliados_ERCorreoAfiliadosMasivo" ><label for="rbtAfiliados_ERCorreoAfiliadosMasivo">AFILIADOS AL RECIBO DIGITAL</label>
                <input type="radio" name="miRadioTipoEleccion_ERCorreoAfiliadosMasivo" value="1"  id="rbtOtros_ERCorreoAfiliadosMasivo" ><label for="rbtOtros_ERCorreoAfiliadosMasivo">OTROS</label>
            </div>
            <br/>
            <hr/>
            <div id="mensajeERCorreoAfiliadosMasivo" class="mensaje">
                <span class="lbinfo">ENVIAR RECIBOS DE PENSIONES A CORREOS ELECTR&Oacute;NICOS DE CLIENTES</span>
            </div>
            <hr/>
            <br/>
            <br/>
            <table>
                <tr>
                    <td>
                        MES
                        <input type="text" id="txtMesERCorreoAfiliadosMasivo" name="txtMesERCorreoAfiliadosMasivo" maxlength="2" size="2" class="tdCent" disabled/>
                        A&Ntilde;O
                        <input type="text" id="txtAnioERCorreoAfiliadosMasivo" name="txtAnioERCorreoAfiliadosMasivo" maxlength="4" size="3" class="tdCent" disabled/>
                    </td>
                    <td>
                        FECHA <input type="text" id="txtFechaReciboERCorreoAfiliadosMasivo" name="txtFechaReciboERCorreoAfiliadosMasivo" class="tdCent" disabled/>
                    </td>
                    
                    <td id="columaCantidad_ERCorreoAfiliadosMasivo">
                        CANTIDAD <input type="text" id="cantRegistrosERCorreoAfiliadosMasivo" name="cantRegistrosERCorreoAfiliadosMasivo" class="tdCent" size="4" />
                    </td>
                </tr>
            </table>
            <br />
            <br/>
            <button id="btnEnviarRecibos_ERCorreoAfiliadosMasivo">ENVIAR RECIBOS</button>
            <button id="btnCerrarRespuestaERCorreoAfiliadosMasivo">CERRAR</button>
            <input type="hidden" id="idFlujoERCorreoAfiliadosMasivo" value="${flowExecutionUrl}">
            <input type="hidden" id="hdd_anioERCorreoAfiliadosMasivo" name="hdd_anioERCorreoAfiliadosMasivo" />
            <input type="hidden" id="hdd_mesERCorreoAfiliadosMasivo" name="hdd_mesERCorreoAfiliadosMasivo" />
            <input type="hidden" name="fechaActualERCorreoAfiliadosMasivo" id="fechaActualERCorreoAfiliadosMasivo" value="${fechaActual.getFecha()}" />
            <br />
            <br />
        </div>
    </div>
</div>
<div id="dialog-enviarRecibos_ERCorreoAfiliadosMasivo">
</div>
<script type="text/javascript">
    var fechaActualERCorreoAfiliadosMasivo;
    var parametrosERCorreoAfiliadosMasivo = {
        periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
        },
        listaMes: JSON.parse('${listaMes}'),
        listaAnio: JSON.parse('${listaAnio}')
    };
    $(document).ready(function () {
        fechaActualERCorreoAfiliadosMasivo = '${fechaActual.getFecha()}';
        inicializar_fac_enviarRecibosACorreosAfiliadosMasivo(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito});
    });
</script>