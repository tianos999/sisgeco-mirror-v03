<div id="adminTasasMunicipalesMac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE TASAS MUNICIPALES</p>
            <table width="60%" align="center">
                <tr>
                    <th>(*)Provincia</th><th>(*)Distrito</th><th></th>
                </tr>
                <tr><td>
                        <input type="text"  id="txtIdProvinciaAdminTasMun_Mac" name="txtIdProvinciaAdminTasMun_Mac"  maxlength="3" size="5" class="tdCent" />
                        <input type="text"  id="txtDescProvinciaAdminTasMun_Mac" name="txtDescProvinciaAdminTasMun_Mac"  readonly   class="w60"/>
                    </td>
                    <td>
                        <input type="text"  id="txtIdDistritoAdminTasMun_Mac" name="txtIdDistritoAdminTasMun_Mac"  maxlength="3" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescDistritoAdminTasMun_Mac" name="txtDescDistritoAdminTasMun_Mac"  readonly   class="w60"/>
                    </td>

                    <td><button type="button" id="btnMostrarAdminTasMun_Mac" name="btnMostrarAdminTasMun_Mac" >BUSCAR</button>
                        <input type="hidden" name="id_flujo_AdminTasMun_Mac" id="id_flujo_AdminTasMun_Mac" value="${flowExecutionUrl}" /> 
                    </td>
                </tr>
            </table>
            <hr /><div id="mensaAdminTasMun_Mac" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr />
            <br/>
            <form id="formAdminTasMun_Mac" method="post" action="#">
                <div  id="tabla_AdminTasMun_Mac" align="center">
                    <table id='listTasasMunicipalesProviDistrito'></table><div id='plistTasasMunicipalesProviDistrito'></div>
                </div>
                <br/>
                <div align="center">
                    <button type="button" id="btnNuevoAdminTasMun_Mac" name="btnNuevoAdminTasMun_Mac" >NUEVA TASA MUNICIPAL</button>
                </div>
                <br/>
            </form>
            <input type="hidden" id="txtIdProvinciaAdminTasMun_Mac" name="txtIdProvinciaAdminTasMun_Mac" class="dsAdminTasMun_Mac"/>
            <input type="hidden" id="txtDescProvinciaAdminTasMun_Mac" name="txtDescProvinciaAdminTasMun_Mac" class="dsAdminTasMun_Mac"/>
            <input type="hidden" id="txtIdDistritoAdminTasMun_Mac" name="txtIdDistritoAdminTasMun_Mac" class="dsAdminTasMun_Mac"/>
            <input type="hidden" id="txtDescDistritoAdminTasMun_Mac" name="txtDescDistritoAdminTasMun_Mac" class="dsAdminTasMun_Mac"/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_mantenimientoTasasMunicipales(${listaProvinciasForZonas},${usuarioProvincia},${usuarioDistrito}, "${usuarioZonal}");
    $(document).ready(function () {
        after_ready_cat_mantenimientoTasasMunicipales('${idPreProvincia}', '${descPreProvincia}', '${idPreDistrito}', '${descPreDistrito}');
    });
</script>
