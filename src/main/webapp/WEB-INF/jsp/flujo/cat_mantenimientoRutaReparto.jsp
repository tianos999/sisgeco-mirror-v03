<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="cat_Mant_Tabla_RutasReparto" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">MANTENIMIENTO DE RUTAS DE REPARTO</p>
            <div style="height: 0px"><label id="msjMant_Tabla_Serv_MTS"></label></div>
            <table width="100%">
                <thead>
                </thead>
                <tbody>
                    <tr><td colspan="4"><hr /></td></tr>
                    <tr><td align="center" colspan="4" ><div id="mensaje_MRR" class="mensaje"  style="height: auto"><p class="lbinfo">LISTA DE RUTAS</p></div></td></tr>
                    <tr><td colspan="4"><hr /></td></tr>
                </tbody>
            </table>
            <table align="center" width="60%">
                <tr>
                    <td>PROVINCIA</td>
                    <td>DISTRITO</td>
                    <td>&nbsp;</td>
                </tr>
                <tr>
                    <td><input type="text" maxlength="2" size="1" id="txtId_Provincia_MRR" name="txtId_Provincia_MRR" class="tdCent w10" />
                        <input type="text" maxlength="15" size="20" id="txtDesc_Provincia_MRR" name="txtDesc_Provincia_MRR" class="tdCent w70" disabled/>
                    </td>
                    <td>
                        <input type="text" maxlength="2" size="1" id="txtId_Distrito_MRR" name="txtId_Distrito_MRR" class="tdCent w10" />
                        <input type="text" maxlength="15" size="20" id="txtDesc_Distrito_MRR" name="txtDesc_Distrito_MRR" class="tdCent w70" disabled/>
                    </td>
                    <th><button type="button" title="BUSCAR" id="btn_BuscarRuta_MRR" name="btn_BuscarRuta_MRR" >BUSCAR</button></th>
                </tr>
            </table>
            <br/>
            <table width="100%" id="lista_MantTabRutaReparto_MRR" ></table>
            <div style="width:100%;" id="plista_MantTabRutaReparto_MRR" align="center"></div>
            <br/>
            <div ><button type="button" id="btn_NuevaRutasReparto_MRR" name="btn_NuevaRutasReparto_MRR" title="NUEVO" >NUEVA RUTA</button>
                <input type="hidden" id="id_flujoMRR" name="id_flujoMRR" value="${flowExecutionUrl}" />    

            </div>
        </div>
    </div>
</div>

<script type="text/javascript">
    inicializar_cat_mantenimientoRutaReparto();
    $(document).ready(function() {
        after_ready_med_mantenimientoRutaReparto(${listaProvincias},${usuarioProvincia},
        '${usuarioDistrito}','${usuarioZonal}');
    });
</script>
