<div id="adminZonasCatastro">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE ZONAS</p>
            <table width="60%" align="center">
                <tr>
                    <th>(*)Provincia</th><th>(*)Distrito</th><th></th>
                </tr>
                <tr><td>
                        <input type="text"  id="txtIdProvinciaAdminZonasCatastro" name="txtIdProvinciaAdminZonasCatastro"  maxlength="3" size="5" class="tdCent" />
                        <input type="text"  id="txtDescProvinciaAdminZonasCatastro" name="txtDescProvinciaAdminZonasCatastro"  readonly   class="w60"/>
                    </td>
                    <td>
                        <input type="text"  id="txtIdDistritoAdminZonasCatastro" name="txtIdDistritoAdminZonasCatastro"  maxlength="3" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescDistritoAdminZonasCatastro" name="txtDescDistritoAdminZonasCatastro"  readonly   class="w60"/>
                    </td>

                    <td><button type="button" id="btnMostrarAdminZonasCatastro" name="btnMostrarAdminZonasCatastro" >BUSCAR</button>
                        <input type="hidden" name="id_flujo_AdminZonasCatastro" id="id_flujo_AdminZonasCatastro" value="${flowExecutionUrl}" /> 
                    </td>
                    <td><button type="button" id="btnImportarAdminZonasCatastro" name="btnImportarAdminZonasCatastro" >IMPORTAR</button> 
                    </td>
                </tr>
            </table>
            <hr /><div id="mensaAdminZonasCatastro" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr />
            <br/>
            <form id="formAdminZonasCatastro" method="post" action="#">
                <div id="mensaTablaZonasCatastro">
                </div>
                <div  id="tabla_AdminZonasCatastro_Cat" align="center">
                </div>
                <br/>
                <div align="center">
                    <button type="button" id="btnNuevoAdminZonasCatastro" name="btnNuevoAdminZonasCatastro" >NUEVA ZONA</button>
                </div>
                <br/>
            </form>
            <input type="hidden" id="txtIdProvinciaAdminZonasCatastro_Cat" name="txtIdProvinciaAdminZonasCatastro_Cat" class="dsAdminZona_Cat"/>
            <input type="hidden" id="txtDescProvinciaAdminZonasCatastro_Cat" name="txtDescProvinciaAdminZonasCatastro_Cat" class="dsAdminZona_Cat"/>
            <input type="hidden" id="txtIdDistritoAdminZonasCatastro_Cat" name="txtIdDistritoAdminZonasCatastro_Cat" class="dsAdminZona_Cat"/>
            <input type="hidden" id="txtDescDistritoAdminZonasCatastro_Cat" name="txtDescDistritoAdminZonasCatastro_Cat" class="dsAdminZona_Cat"/>
            <input type="hidden" id="txtIdAdminZonaInsertar" name="txtIdAdminZonaInsertar" class="dsAdminZona_Cat"/>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_mantenimientoZonas(${listaProvinciasForZonas},${usuarioProvincia},${usuarioDistrito},"${usuarioZonal}");
    $(document).ready(function(){
        after_ready_cat_mantenimientoZonas('${idPreProvincia}','${descPreProvincia}','${idPreDistrito}','${descPreDistrito}');
    });
</script>
