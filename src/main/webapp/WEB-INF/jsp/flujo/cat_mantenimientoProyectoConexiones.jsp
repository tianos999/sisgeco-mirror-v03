<div id="divMantProyectoConexionesCat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE PROYECTO DE CONEXIONES</p>
            <table width="60%" align="center">
                <tr>
                    <th>(*)PROVINCIA</th><th>(*)DISTRITO</th><th></th>
                </tr>
                <tr><td>
                        <input type="text"  id="txtIdProvinciaMPC_Cat" name="txtIdProvinciaMPC_Cat"  maxlength="3" size="5" class="tdCent" />
                        <input type="text"  id="txtDescProvinciaMPC_Cat" name="txtDescProvinciaMPC_Cat"  readonly   class="w60"/>
                    </td>
                    <td>
                        <input type="text"  id="txtIdDistritoMPC_Cat" name="txtIdDistritoMPC_Cat"  maxlength="3" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescDistritoMPC_Cat" name="txtDescDistritoMPC_Cat"  readonly class="w60"/>
                    </td>

                    <td>     
                        <button type="button" id="btnMostrarMPC_Cat" name="btnMostrarMPC_Cat" >BUSCAR</button>
                        <input type="hidden" name="id_flujo_MPC_Cat" id="id_flujo_MPC_Cat" value="${flowExecutionUrl}" />
                    </td>
                </tr>
            </table>
            <hr/><div id="divMensajeMPC_Cat" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr/>
            <br/>
            <form id="formMantProyectoConexionesCat" method="post" action="#">
                <div  id="divTablaProyectoConexionesMPC_Cat" align="center">
                     <table id='tablaProyectoConexionesMPC_Cat'></table><div id='pTablaProyectoConexionesMPC_Cat'></div>
                </div>
                <br/>
                <div align="center">
                    <button type="button" id="btnNuevoProyectoConexionMPC_Cat" name="btnNuevoProyectoConexionMPC_Cat" >NUEVO PROYECTO</button>
                </div>
                <br/>
            </form>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoMantenimientoProyectoConexiones" id="idFlujoMantenimientoProyectoConexiones" value="${flowExecutionUrl}" />
<input type="hidden" name="txtHIdProyectoConexionMPC_Cat" id="txtHIdProyectoConexionMPC_Cat" value="-1"/>
<script type="text/javascript">
    var datosMPC_Cat = {
        listaProvincias: ${listaProvincias},
        usuarioProvincia: ${usuarioProvincia},
        usuarioDistrito: ${usuarioDistrito},
        usuarioZonal: '${usuarioZonal}'
    };
    inicializar_cat_mantenimientoProyectoConexiones();
    $(document).ready(function(){
        after_ready_cat_mantenimientoProyectoConexiones();
    });
</script>
