<%-- 
    Document   : mac_redactarCartaUsuario
    Created on : 25/06/2014, 08:17:50 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="miDiv_RCU_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CARTA A USUARIO</p>
            <br/>
            <div id="div_4_RCU_Mac" class="tdCent h30px">
                N&deg; DE SUMINISTRO &nbsp;
                <input id="txt_suministroRCU_Mac" name="txt_suministroRCU_Mac" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num_car');" maxlength="12" size="15" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                ASUNTO 
                <input type="text" id="txtIdModeloCartaUsuarioRCU_Mac" name="txtIdModeloCartaUsuarioRCU_Mac" size="3" maxlength="5" class="tdCent" />
                <input type="text" id="txtDescModeloCartaUsuarioRCU_Mac" name="txtDescModeloCartaUsuarioRCU_Mac" size="40" readonly />
                &nbsp;&nbsp;&nbsp;
                <button type="button" id="btn_buscarSuministroParaCarta_RCU_Mac" name="btn_buscarSuministroParaCarta_RCU_Mac">BUSCAR</button>
            </div>
            <hr/><div id="mensajeRCU_Mac" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE SUMINISTRO</span></div> <hr/>
            <div align="center">
                <input type="hidden" id="hdd_id_Provincia_RCU_Mac" name="hdd_id_Provincia_RCU_Mac" />
                <input type="hidden" id="hdd_id_Distrito_RCU_Mac" name="hdd_id_Distrito_RCU_Mac" />
                <input type="hidden"  id="idFlujo_RCU_Mac" name="idFlujo_RCU_Mac" value="${flowExecutionUrl}"  />
            </div>
           <table  class="w90 tdCent">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNro_RCU_Mac" name="txtNro_RCU_Mac" disabled/></td>
                    <td class="tdIzq">Cod catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCat_RCU_Mac" name="txtCodCat_RCU_Mac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtNombre_RCU_Mac" name="txtNombre_RCU_Mac" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n del predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDir_RCU_Mac" name="txtDir_RCU_Mac"  disabled /></td>
                </tr>
            </table>
            <p class="titulo1 ui-widget-header ui-corner-all">REDACTAR CARTA</p>
            <div id="tabs_RCU_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tCartaUsuarioRCU_Mac" href="#tabsCartaUsuarioRCU_Mac">CARTA A USUARIO</a></li>
                </ul>
                <div id="tabsCartaUsuarioRCU_Mac">
                    <c:import url="mac_plantillaCartaUsuario.jsp"/>
                </div>
            </div>
            <br/>
            <button id="btnRecargarRCU_Mac">NUEVO</button>
            <button id="btnRegistrarCartaRCU_Mac">GUARDAR CARTA</button>
            <button id="btnImprimirCartaRCU_Mac">IMPRIMIR</button>
            <button id="btnRegresarRCU_Mac">REGRESAR</button>            
            <input type="hidden" id="hddNumCorrCarta_RCU_Mac" name="hddNumCorrCarta_RCU_Mac" />
            <input type="hidden" id="hddNumInscripcion_RCU_Mac" name="hddNumInscripcion_RCU_Mac" />
            <input type="hidden" id="txtHIdProvinciaRCU_Mac" name="txtHIdProvinciaRCU_Mac" value="${idProvincia}"/>  
            <input type="hidden" id="txtHIdDistritoRCU_Mac" name="txtHIdDistritoRCU_Mac" value="${idDistrito}"/>
            <input type="hidden" id="txtHProvinciaRCU_Mac" name="txtHProvinciaRCU_Mac" value="${provincia}"/>  
            <input type="hidden" id="txtHDistritoRCU_Mac" name="txtHDistritoRCU_Mac" value="${distrito}"/>
            <input type="hidden" id="txtHidModeloCartaUsuario" name="txtHidModeloCartaUsuario"/>
        </div>
    </div>
</div>
<div id="dialog-registrarCartaRCU_Mac">
</div>
<div id="dialog-nuevoRCU_Mac">
</div>
<div id="dialog-regresarRCU_Mac">
</div>
<script type="text/javascript">
    inicializar_mac_redactarCartaUsuario(${listaModelosCartasUsuario});
    $(document).ready(function(){
        after_ready_mac_redactarCartaUsuario();
    });
</script>