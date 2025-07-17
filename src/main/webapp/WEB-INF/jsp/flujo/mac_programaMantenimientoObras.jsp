<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<div id="divProgramaMantenimientoObrasMAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PROGRAMA DE MANTENIMIENTO Y OBRAS</p>
            <hr /><div id="divMensajeMPMYO_MAC" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr />
            <br/>
            <table width="60%" align="center">
                <tr>
                    <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th></th>
                </tr>
                <tr>
                    <td>
                        <input type="text"  id="txtIdProvinciaMPMYO_MAC" name="txtIdProvinciaMPMYO_MAC"  maxlength="3" size="5" class="tdCent" />
                        <input type="text"  id="txtDescProvinciaMPMYO_MAC" name="txtDescProvinciaMPMYO_MAC"  readonly   class="w60"/>
                    </td>
                    <td>
                        <input type="text"  id="txtIdDistritoMPMYO_MAC" name="txtIdDistritoMPMYO_MAC"  maxlength="3" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescDistritoMPMYO_MAC" name="txtDescDistritoMPMYO_MAC"  readonly class="w60"/>
                    </td>
                    <td>     
                        <button type="button" id="btnMostrarMPMYO_MAC" name="btnMostrarMPMYO_MAC" >BUSCAR</button>
                        <input type="hidden" name="id_flujo_MPMYO_MAC" id="id_flujo_MPMYO_MAC" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <!--div para filtros-->
            <div style="float: left;width: 40%;border: 1px #BBB solid;border-radius: 8px;padding: 3px;text-align: center;margin:0 60px 0 30px;" class="tdIzq">
                <input type="radio" name="miRadioTipoDeProgramaMant_Mac" id="rbtRadioMantenimientoMPMYO_Mac"/>
                <label for="rbtRadioMantenimientoMPMYO_Mac"> MANTENIMIENTO</label>
                <input type="radio" name="miRadioTipoDeProgramaMant_Mac" id="rbtRadioObrasMPMYO_Mac"/> 
                <label for="rbtRadioObrasMPMYO_Mac"> OBRAS</label>
                <input type="radio" name="miRadioTipoDeProgramaMant_Mac" checked  id="rbtRadioAmbosMantenimientoObrasMPMYO_Mac"/> 
                <label for="rbtRadioAmbosMantenimientoObrasMPMYO_Mac"> TODOS</label>
            </div>
            <div style="float: left;width: 40%;border: 1px #BBB solid;border-radius: 8px;padding: 3px;text-align: center;" class="tdIzq">
                <input type="radio" name="miRadioEstadoDeProgramaMant_Mac" id="rbtRadioEnProcesoMPMYO_Mac"/>
                <label for="rbtRadioEnProcesoMPMYO_Mac"> EN PROCESO</label>
                <input type="radio" name="miRadioEstadoDeProgramaMant_Mac" id="rbtRadioConcluidoMPMYO_Mac"/> 
                <label for="rbtRadioConcluidoMPMYO_Mac"> CONCLUIDO</label>
                <input type="radio" name="miRadioEstadoDeProgramaMant_Mac" checked  id="rbtRadioAmbosEnProcesoConcluidoMPMYO_Mac"/> 
                <label for="rbtRadioAmbosEnProcesoConcluidoMPMYO_Mac"> TODOS</label>
            </div>
            <br>
            <br>
            <br>
            <!--fin para filtros-->
            <form id="formMPMYO_MAC" method="post" action="#">
                <div  id="divTablaMPMYO_MAC" align="center">
                    <table id='tablaMPMYO_MAC'></table><div id='pTablaMPMYO_MAC'></div>
                </div>
                <br/>
                <div align="center">
                    <security:authorize access="hasAuthority('PERFIL_OPER_PRO_MAN_OBR_EDITAR')">
                        <button type="button" id="btnNuevoMPMYO_MAC" name="btnNuevoMPMYO_MAC" >NUEVO PROGRAMA</button>
                    </security:authorize>                    
                </div>
                <br/>
            </form>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoMPMYO_MAC" id="idFlujoMPMYO_MAC" value="${flowExecutionUrl}" />
<input type="hidden" name="txtHIdMPMYO_MAC" id="txtHIdMPMYO_MAC" value="-1"/>
<script type="text/javascript">
    var datosMPMYO_MAC = {
        listaProvincias: ${listaProvincias},
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}'
    };
    inicializar_MAC_programaMantenimientoObras();
    $(document).ready(function () {
        after_ready_MAC_programaMantenimientoObras();
    });
</script>
