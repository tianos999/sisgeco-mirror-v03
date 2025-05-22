<%-- 
    Document   : mac_ventaAguaRecuperoMasivo
    Created on : 25/11/2013, 11:10:06 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_RecuperoMasivoVARM_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EJECUCI&Oacute;N DE RECUPEROS PENDIENTES MASIVO</p>
            <div align="center">
                <table class="tdCent" width="98%">
                    <tr>
                        <th class="tdCent">(*)PROVINCIA :</th>
                        <th class="tdCent">(*)DISTRITO :</th>                                    
                        <th class="tdCent">(*)CICLO :</th>
                        <th class="tdCent"></th>
                    </tr>
                    <tr>
                        <td ><input type="text" id="txtIdProvinciaVARM_Mac" name="txtIdProvinciaVARM_Mac" size="2" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                            <input type="text" id="txtDescProvinciaVARM_Mac" name="txtDescProvinciaVARM_Mac" size="10"  readonly class="textUpper" />
                        </td>
                        <td >
                            <input type="text" id="txtIdDistritoVARM_Mac" name="txtIdDistritoVARM_Mac" size="2" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                            <input type="text" id="txtDescDistritoVARM_Mac" name="txtDescDistritoVARM_Mac" size="12"  readonly  class="textUpper"/>
                        </td>
                        <td  align="center">
                            <input type="text" id="txtIdCicloVARM_Mac" name="txtIdCicloVARM_Mac" size="2" class="tdCent" value="" tabindex="3"/>
                            <input type="text" id="txtDescCicloVARM_Mac" name="txtDescCicloVARM_Mac" value="" size="12"  readonly />
                        </td>
                        <td>
                            <button type="button" id="btnBuscarRecuperosVARM_Mac" name="btnBuscarRecuperosVARM_Mac" value="Previo" >BUSCAR</button>                         
                        </td>                                                
                    </tr>
                </table>
                <hr><div class="mensaje"><div align="center" id="mensa1VARM_Mac" class="lbinfo"></div> <div align="center" id="mensaVARM_Mac" class="lbinfo2"></div></div><hr>
                <br>
                <div id="divTablaRecuperosMasivoVARM_Mac">
                    <table id="tablaRecuperosMasivoVARM_Mac"></table>
                    <div id="ptablaRecuperosMasivoVARM_Mac"></div>                
                </div>
                <p></p>
                <div>
                    <button type="button" id="btnNuevoVARM_Mac" name="btnNuevoVARM_Mac" value="Nuevo " >NUEVO</button>
                    <button type="button" id="btnEjecutarRecuperoMasivoVARM_Mac" name="btnEjecutarRecuperoMasivoVARM_Mac" value="Ejecutar Recupero Masivo" >EJECUTAR RECUPERO MASIVO </button>
                    <button type="button" id="btnCerrarVARM_Mac" name="btnCerrarVARM_Mac" value="Cerrar">Cerrar</button>
                </div>
            </div>
            <br />
        </div>
        <input type="hidden" name="id_flujoRecuperoMasivoVARM_Mac" id="id_flujoRecuperoMasivoVARM_Mac" value="${flowExecutionUrl}" />
    </div>
</div>
<div  id="dialog-verRecuperoSuministroVARM_Mac">
    <div class="mensaje lbinfo" id="lblverRecuperoSuministroVARM_Mac"></div>
    <div id="divTablaRecuperosVARM_Mac">
        <table id="tablaRecuperosXSuministroVARM_Mac"></table>
        <div id="ptablaRecuperosXSuministroVARM_Mac"></div>                
    </div>
</div>
<div id="dialog-ConfirmaRecuperoVARM_Mac"></div>
<div id="dialog-ConfirmaNuevoVARM_Mac"></div>
<div id="dialog-ConfirmaSalirVARM_Mac"></div>
<script type="text/javascript">
    $(document).ready(function() {
        inicializar_mac_ventaAguaRecuperoMasivo(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito});
    });
</script>
