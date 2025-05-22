<%@page contentType="text/html" pageEncoding="utf-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id="padreMonitorearAvanceSolicitudes2" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all">RECORRIDO DE LA SOLICITUD</p>    
            <div>
                <table class="w100" cellspacing="3">
                    <tr>
                            <td align="center">
                                INGRESE N&ordm; DE SOLICITUD &nbsp;
                                <input id="txtCodSolMAS_MAC" type="text" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="11" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"
                                       <c:if test="${numSol!=null && numSol!=''}" >value="${numSol}"</c:if>  />
                                <button type="button" id="btnBusSolMAS_MAC" >BUSCAR</button>
                                <button type="button" id="btnBuscarAvanzadaMAS_MAC" name="btnBuscarAvanzadaMAS_MAC" title="BUSQ. AVANZ.">BUSQ. AVANZ.</button>
                            </td>
                            
                    </tr>
                    <tr><td><hr></td></tr>
                    <tr><td align="center"><div id="mensaMonSolMAC"><span class="lbinfo">Ingrese el N° solicitud a consultar</span></div></td></tr>
                    <tr><td><hr></td></tr>

                </table>
            </div>
            <div id="divDatosMAS_Mac">
                <table class="w90" align="center">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">Fecha de solicitud </td>
                            <td ><input type="text"  id="txtFechaSolicitudMAS_Mac" class="txtLabel" align="left" disabled /></td>
                            <td align="left">Estado solicitud</td>
                            <td ><input type="text" id="txtEstadoSolicitudMAS_Mac" align="left" class="txtLabel" disabled /></td>
                            <td align="left">Fecha Vencimiento</td>
                            <td ><input type="text" id="txtFechaVencimientoSolicitudMAS_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>                        
                        <tr>
                            <td align="left">Cliente solicitante</td>
                            <td colspan="3"><input type="text" id="txtNombreClienteMAS_Mac" align="left" class="txtLabel" disabled /></td>
                            <td align="left" class="tdOculto">N&deg; D&iacute;as Atendido</td>
                            <td class="tdOculto"><input type="text" id="txtNumDiasAtendidoMAS_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>                        
                        <tr>
                            <td align="left">Direcci&oacute;n del cliente </td>
                            <td colspan="3"><input type="text" id="txtDireccionClienteMAS_Mac" align="left" class="txtLabel" disabled /></td>
                            <td align="left" class="tdOculto">Fecha de Atenci&oacute;n</td>
                            <td class="tdOculto"><input type="text" id="txtFechaAtencionMAS_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left" class="tdTop">Servicios solicitados </td>
                            <td colspan="3"><div type="text" id="txtServiciosSolicitudMAS_Mac" align="left" class="textUpper txtLabel" disabled /></td>
                            <td align="left" class="tdTop">Suministro</td>
                            <td class="tdTop"><input type="text" id="txtSuministroMAS_Mac" align="left" class="txtLabel" disabled /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br />
            <div id="div_tabla_recorr_sol_MAC"><br><br><br><br><br><br><br><br><br><br></div>
            <br><br><br>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_monitorear_avance_solicitudes();
    $(document).ready(function(){     
        after_ready_mac_monitorear_avance_solicitudes();
    });
</script>