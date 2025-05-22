<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="div_HistMedMCS_CMED">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR MEDIDOR - CLIENTE (SICI)</p>
            <hr/>
            <div class=" mensaje" id="mensajeMCS_CMED">
                <span class="lbinfo2"> ${msjGenArcSici}</span>
            </div>
            <hr/>
            <div id="divParametrosMCS_CMED">
                <table align="center" width="90%" cellspacing="3" >
                    <thead>
                        <tr>
                            <th width="20%"></th><th width="15%"></th><th width="15%"></th><th width="10%"></th><th width="15%"></th><th width="20%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td colspan="2">
                                <input type="text" id="txtIdProvinciaMCS_CMED" name="txtIdProvinciaMCS_CMED" class="tdCent w20" maxlength="3">
                                <input type="text" id="txtDescProvinciaMCS_CMED" name="txtDescProvinciaMCS_CMED"  class="w70" readonly>
                            </td>
                            <td></td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td colspan="2">
                                <input type="text" id="txtIdDistritoMCS_CMED" name="txtIdDistritoMCS_CMED" class="tdCent w20"  maxlength="3">
                                <input type="text" id="txtDescDistritoMCS_CMED" name="txtDescDistritoMCS_CMED"  class="w70" readonly>
                            </td>

                            <td></td>
                        </tr>
                        <tr>
                            <td>(*)BUSCAR POR FECHA</td>
                            <td colspan="2">
                                <input type="text" id="txtIdFechaMCS_CMED" name="txtIdFechaMCS_CMED" class="tdCent w20"  maxlength="3">
                                <input type="text" id="txtDescFechaMCS_CMED" name="txtDescFechaMCS_CMED"  class="w70" readonly>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)FECHA DE INICIO</td>
                            <td><input type="text" maxlength="10" title="FECHA DE INICIO" readonly size="12" name="fechaInicioMCS_CMED" id="fechaInicioMCS_CMED"/></td>
                            <td class="tdDer">(*) FECHA FIN&nbsp;&nbsp;&nbsp;&nbsp;</td>
                            <td><input type="text" maxlength="10" title="FECHA FIN" readonly size="12" name="fechaFinMCS_CMED" id="fechaFinMCS_CMED"></td>
                            <td><button  type="button" name="btnMostrarMCS_CMED" id="btnMostrarMCS_CMED" title="MOSTRAR HIST&Oacute;RICO DE MEDIDORES" class="w100">MOSTRAR</button></td>
                            <td><button  type="button" name="btnGenerarMCS_CMED" id="btnGenerarMCS_CMED" title="GENERAR ARCHIVO HIST&Oacute;RICO DE MEDIDORES">GENERAR ARCHIVO</button></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">HIST&Oacute;RICO DE MEDIDORES</p>
            <div id="listadoHistoricoMCS_CMED">
                <table id="listMCS_CMED"></table>
                <div id="plistMCS_CMED"></div>
            </div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGenerarArchivoMCS_Cmed">
</div>
<script type="text/javascript" >
    inicia_cmed_medidorClienteSici(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, ${fechaActual.getFecha()});
</script>
