<%-- 
    Document   : fac_recibos_refacturados_reclamo
    Created on : 17/05/2013, 08:23:25 AM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreReFacRe_fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">RECIBOS REFACTURADOS </p>
            <div>
                PROVINCIA
                <input type="text" id="txtIdProvinciaReFacRe_fac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                <input type="text" id="txtDescProvinciaReFacRe_fac" size="12" maxlength="8" readonly class="textUpper" />

                DISTRITO
                <input type="text" id="txtIdDistritoReFacRe_fac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                <input type="text" id="txtDescDistritoReFacRe_fac" size="12" maxlength="8" readonly class="textUpper " />
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                N&Uacute;MERO DE RECLAMO&nbsp;&nbsp;
                <input type="text" id="txtNumReclamoReFacRe_fac" class="tdCent" size="16" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                &nbsp;<button id="btnBuscarReclamoReFacRe_fac">CONSULTAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeReFacRe_fac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE RECLAMO</span>
            </div>
            <hr/>
            <br/>
            <table class="w95" cellspacing="3" id="tablaDatosReFacRe_fac">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w20"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>N&uacute;mero reclamo</td>
                        <td><label id="lblNumReclamoReFacRe_fac" class="txtLabel lblReFacRe_fac"></label></td>
                        <td>N&uacute;mero suministro</td>
                        <td><label id="lblNumInscripcionReFacRe_fac" class="txtLabel lblReFacRe_fac"></label></td>
                        <td>Negociaci&oacute;n</td>
                        <td><label id="lblNumNegociacionReFacRe_fac" class="txtLabel lblReFacRe_fac"></label></td>
                    </tr>
                    <tr>
                        <td>Estado reclamo</td>
                        <td><label id="lblEstadoReclamoReFacRe_fac" class="txtLabel lblReFacRe_fac"></label></td>
                        <td>Fecha reclamo</td>
                        <td>
                            <label id="lblFechaReclamoReFacRe_fac" class="txtLabel lblReFacRe_fac"></label>&nbsp;
                            <label id="lblHoraReclamo_Mac" class="txtLabel lblReFacRe_fac"></label>
                        </td>
                        <td>Fecha negociaci&oacute;n</td>
                        <td>
                            <label id="lblFechaNegociacionReFacRe_fac" class="txtLabel lblReFacRe_fac"></label>&nbsp;
                            <label id="lblHoraNegociacionInicialReFacRe_fac" class="txtLabel lblReFacRe_fac"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Reclamante</td>
                        <td colspan="5">
                            <label id="lblReclamanteReFacRe_fac" class="txtLabel  textUpper lblReFacRe_fac"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Tipo problema</td>
                        <td colspan="5">
                            <label id="lblTipoProblemaReFacRe_fac" class="txtLabel  textUpper lblReFacRe_fac"></label>
                        </td>
                    </tr>
                    <tr>
                        <td>Fundamento reclamo</td>
                        <td colspan="5">
                            <label id="lblFundamentoReclamoReFacRe_fac" class="txtLabel textUpper lblReFacRe_fac"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <div id="tabsReFacRe_fac" class="h380px w95" >
                <ul>
                    <li><a id="tPruReFacRe_fac" href="#tabsPruReFacRe_fac">Recibos</a></li>
                </ul>
                <div id="tabsPruReFacRe_fac">
                    <c:import url="fac_recibos_refacturados_reclamo_recibo.jsp"/>
                </div>
            </div>
            <br>
            <!--<button id="btnRecargarReFacRe_fac">NUEVO</button> -->
            <input type="hidden" id="idFlujoReFacRe_fac" value="${flowExecutionUrl}">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var listas = {
            listaProvinciasGenCarg:${listaProvinciasGenCarg},
            usuarioProvincia:  ${usuarioProvincia},
            usuarioDistrito:${usuarioDistrito}
        };
        inicializar_fac_recibos_refacturados_reclamo(listas);
    });
</script>