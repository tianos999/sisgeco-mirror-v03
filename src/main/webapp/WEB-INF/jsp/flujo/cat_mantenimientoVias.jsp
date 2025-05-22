<div id="adminViasCatastro">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE V&Iacute;AS</p>
            <table width="60%" align="center">
                <tr>
                    <th>(*)Provincia</th><th>(*)Distrito</th><th></th>
                </tr>
                <tr><td>
                        <input type="text"  id="txtIdProvinciaAdminViasCatastro" name="txtIdProvinciaAdminViasCatastro"  maxlength="3" size="5" class="tdCent" />
                        <input type="text"  id="txtDescProvinciaAdminViasCatastro" name="txtDescProvinciaAdminViasCatastro"  readonly   class="w60"/>
                    </td>
                    <td>
                        <input type="text"  id="txtIdDistritoAdminViasCatastro" name="txtIdDistritoAdminViasCatastro"  maxlength="3" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescDistritoAdminViasCatastro" name="txtDescDistritoAdminViasCatastro"  readonly class="w60"/>
                    </td>

                    <td>     <button type="button" id="btnMostrarAdminViasCatastro" name="btnMostrarAdminViasCatastro" >BUSCAR</button>
                        <input type="hidden" name="id_flujo_AdminViasCatastro" id="id_flujo_AdminViasCatastro" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <hr /><div id="mensaAdminViasCatastro" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr />
            <br/>
            <form id="formAdminViasCatastro" method="post" action="#">
                <div id="mensaTablaViasCatastro">
                </div>
                <div  id="tabla_AdminViasCatastro_Cat" align="center">
                </div>
                <br/>
                <div align="center">
                    <button type="button" id="btnNuevoAdminViasCatastro" name="btnNuevoAdminViasCatastro" >NUEVA V&Iacute;A</button>
                </div>
                <br/>
            </form>
            <input type="hidden" id="txtIdProvinciaAdminViasCatastro_Cat" name="txtIdProvinciaAdminViasCatastro_Cat" class="dsAdminVia_Cat"/>
            <input type="hidden" id="txtDescProvinciaAdminViasCatastro_Cat" name="txtDescProvinciaAdminViasCatastro_Cat" class="dsAdminVia_Cat"/>
            <input type="hidden" id="txtIdDistritoAdminViasCatastro_Cat" name="txtIdDistritoAdminViasCatastro_Cat" class="dsAdminVia_Cat"/>
            <input type="hidden" id="txtDescDistritoAdminViasCatastro_Cat" name="txtDescDistritoAdminViasCatastro_Cat" class="dsAdminVia_Cat"/>
            <input type="hidden" id="txtIdAdminViaInsertar" name="txtIdAdminViaInsertar" class="dsAdminZona_Cat"/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_mantenimientoVias(${usuarioProvincia}, ${usuarioDistrito},'${usuarioZonal}',${listaProvinciasForVias});
    $(document).ready(function(){
            after_ready_cat_mantenimientoVias('${idPreProvincia}','${descPreProvincia}','${idPreDistrito}','${descPreDistrito}');
    });
</script>
