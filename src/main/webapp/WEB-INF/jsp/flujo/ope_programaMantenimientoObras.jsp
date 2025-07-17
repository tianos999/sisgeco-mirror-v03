<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<div id="divProgramaMantenimientoObrasOPE">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PROGRAMA DE MANTENIMIENTO Y OBRAS</p>
            <hr /><div id="divMensajePMYO_OPE" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr />
            <br/>
            <table width="60%" align="center">
                <tr>
                    <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th></th>
                </tr>
                <tr>
                    <td>
                        <input type="text"  id="txtIdProvinciaPMYO_OPE" name="txtIdProvinciaPMYO_OPE"  maxlength="3" size="5" class="tdCent" />
                        <input type="text"  id="txtDescProvinciaPMYO_OPE" name="txtDescProvinciaPMYO_OPE"  readonly   class="w60"/>
                    </td>
                    <td>
                        <input type="text"  id="txtIdDistritoPMYO_OPE" name="txtIdDistritoPMYO_OPE"  maxlength="3" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescDistritoPMYO_OPE" name="txtDescDistritoPMYO_OPE"  readonly class="w60"/>
                    </td>
                    <td>     
                        <button type="button" id="btnMostrarPMYO_OPE" name="btnMostrarPMYO_OPE" >BUSCAR</button>
                        <input type="hidden" name="id_flujo_PMYO_OPE" id="id_flujo_PMYO_OPE" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <!--div para filtros-->
            <div style="float: left;width: 40%;border: 1px #BBB solid;border-radius: 8px;padding: 3px;text-align: center;margin:0 60px 0 30px;" class="tdIzq">
                <input type="radio" name="miRadioTipoDeProgramaMant_OPE" id="rbtRadioMantenimientoPMYO_OPE"/>
                <label for="rbtRadioMantenimientoPMYO_OPE"> MANTENIMIENTO</label>
                <input type="radio" name="miRadioTipoDeProgramaMant_OPE" id="rbtRadioObrasPMYO_OPE"/> 
                <label for="rbtRadioObrasPMYO_OPE"> OBRAS</label>
                <input type="radio" name="miRadioTipoDeProgramaMant_OPE" checked  id="rbtRadioAmbosMantenimientoObrasPMYO_OPE"/> 
                <label for="rbtRadioAmbosMantenimientoObrasPMYO_OPE"> TODOS</label>
            </div>
            <div style="float: left;width: 40%;border: 1px #BBB solid;border-radius: 8px;padding: 3px;text-align: center;" class="tdIzq">
                <input type="radio" name="miRadioEstadoDeProgramaMant_OPE" id="rbtRadioEnProcesoPMYO_OPE"/>
                <label for="rbtRadioEnProcesoPMYO_OPE"> EN PROCESO</label>
                <input type="radio" name="miRadioEstadoDeProgramaMant_OPE" id="rbtRadioConcluidoPMYO_OPE"/> 
                <label for="rbtRadioConcluidoPMYO_OPE"> CONCLUIDO</label>
                <input type="radio" name="miRadioEstadoDeProgramaMant_OPE" checked  id="rbtRadioAmbosEnProcesoConcluidoPMYO_OPE"/> 
                <label for="rbtRadioAmbosEnProcesoConcluidoPMYO_OPE"> TODOS</label>
            </div>
            <br>
            <br>
            <br>
            <!--fin para filtros-->
            <form id="formPMYO_OPE" method="post" action="#">
                <div  id="divTablaPMYO_OPE" align="center">
                    <table id='tablaPMYO_OPE'></table><div id='pTablaPMYO_OPE'></div>
                </div>
                <br/>
                <div align="center">
                    <security:authorize access="hasAuthority('PERFIL_OPER_PRO_MAN_OBR_EDITAR')">
                        <button type="button" id="btnNuevoPMYO_OPE" name="btnNuevoPMYO_OPE" >NUEVO PROGRAMA</button>
                    </security:authorize>                    
                </div>
                <br/>
            </form>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoPMYO_OPE" id="idFlujoPMYO_OPE" value="${flowExecutionUrl}" />
<input type="hidden" name="txtHIdPMYO_OPE" id="txtHIdPMYO_OPE" value="-1"/>
<script type="text/javascript">
    var datosPMYO_OPE = {
        listaProvincias: ${listaProvincias},
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}'
    };
    inicializar_OPE_programaMantenimientoObras();
    $(document).ready(function () {
        after_ready_OPE_programaMantenimientoObras();
    });
</script>
