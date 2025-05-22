
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreSPF_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SIMULAR PRESUPUESTO FACTIBILIDAD</p>
            <div class="tdCent h30px">
                <button type="button" id="btnVerMapaSPF_Mac" name="btnVerMapaSPF_Mac" >VER MAPA</button>
            </div>
            <hr/>
            <div id="mensajeSPF_Mac" class="mensaje">
                <span class="lbinfo">HAGA CLIC EN BOTÓN "VER MAPA" PARA VISUALIZAR EL MAPA</span>
            </div>
            <hr/>
            <br>
            <table>
                <tr>
                    <td colspan="2"><strong>AGUA</strong></td>
                    <td colspan="2"><strong>DESAGÜE</strong></td>
                </tr>
                <tr>
                    <td>Logitud a la Red</td><td><input type="text" id="txtLongitudaRedAgua" /></td>
                    <td>Logitud a la Red</td><td><input type="text" id="txtLongitudaRedDesague" /></td>
                </tr>
                <tr>
                    <td>Diametro de la Conexión</td><td><input type="text" id="txtDiametroConexionAgua" /></td>
                    <td>Diametro de la Conexión</td><td><input type="text" id="txtDiametroConexionDesague" /></td>
                </tr>
                <tr>
                    <td>Diametro de Red</td><td><input type="text" id="txtDiametroConexionRedAgua" /></td>
                    <td>Diametro de Red</td><td><input type="text" id="txtDiametroConexionRedDesague" /></td>
                </tr>
                <tr>
                    <td>Tipo de Terreno</td><td><input type="text" id="txtTipoTerrenoAgua" /></td>
                    <td>Tipo de Terreno</td><td><input type="text" id="txtTipoTerrenoDesague" /></td>
                </tr>
            </table>
            <br><br>
            <div class="tdCent h30px">
                <button type="button" id="btnNuevoSPF_Mac" name="btnNuevoSPF_Mac" >NUEVO</button>
                <button type="button" id="btnGuardarPresupuestoSPF_Mac" name="btnGuardarPresupuestoSPF_Mac" >GUARDAR</button>
                <button type="button" id="btnCerrarSPF_Mac" name="btnCerrarSPF_Mac" >CERRAR</button>
            </div>
        </div>
    </div>   
    <input type="hidden" id="txtHFlujoSPF_Mac" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarSPF_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarSPF_Mac"></div>

</div>
<script type="text/javascript">
//    document.domain = "epsgrau.pe";
    $("#btnNuevoSPF_Mac").click(function () {
        cargaDinamicoComercial($("#txtHFlujoSPF_Mac").val(), 'recargar', '#divPadreSPF_Mac');
    });
    $(document).ready(function () {
        inicializar_mac_simularPresupuestoFactibilidadSPF_Mac();
    });
</script>