<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divPIPF" style="display: none;">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PROGRAMAR INSPECCI&Oacute;N PUNTOS FIJOS</p>
            <hr/>
            <div id="mensajePIPF" class="mensaje">
                <span class="lbinfo">PROGRAMAR INSPECCI&Oacute;N PUNTOS FIJOS</span>
            </div>
            <hr/>
            <div>
                <table class="w97">
                    <tr>
                        <td>PROVINCIA&nbsp;</td>
                        <td>
                            <input id="txt_idZonalPIPF" class="w15 tdCent" type="text" tabindex="2" maxlength="20" name="txt_idZonalPIPF">
                            <input id="txt_descZonalPIPF" class="w70 textUpper" type="text" readonly="" maxlength="15" name="txt_descZonalPIPF">
                        </td>
                        <td>DISTRITO&nbsp;</td>
                        <td>
                            <input id="txt_idLocalidadPIPF" class="w15 tdCent" type="text" tabindex="2" maxlength="20" name="txt_idLocalidadPIPF">
                            <input id="txt_descLocalidadPIPF" class="w70 textUpper" type="text" readonly="" maxlength="14" name="txt_descLocalidadPIPF">
                        </td>
                        <td>
                            TIPO FUENTE&nbsp;
                        </td>
                        <td>
                            <input id="txt_idTipoFuentePIPF" class="w15 tdCent" type="text" tabindex="2" maxlength="20" name="txt_idTipoFuentePIPF">
                            <input id="txt_descTipoFuentePIPF" class="w70 textUpper" type="text" readonly="" maxlength="15" name="txt_descTipoFuentePIPF">
                        </td>
                        <td>
                            <button id="btnBuscarPIPF">BUSCAR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <hr/>
            <br/>
            <div>
                <table class="w100">
                    <tr>
                        <td class="w97 tdCent">SELECCIONE UN PUNTO E INGRESE LA FRECUENCIA Y LA FECHA DE INICIO DE INSPECCIÓN DE CADA PARÁMETRO </td>
                    </tr>
                    <tr>
                        <td class="w97 tdCent">
                            <input id="txt_idPuntoPIPF" class="w15 " type="text" maxlength="10" name="txt_idPuntoPIPF">
                            <input id="txt_descPuntoPIPF" class="w30 textUpper " type="text" readonly="" maxlength="14" name="txt_descPuntoPIPF">

                            <select id="select_herramientas_PIPFC" onchange="seleccionar_herramienta_PIPFC();">
                                <option value="0">(Opcional) Seleccione Herramienta</option>
                                <option value="1">Asignar Frecuencia por Defecto</option>
                                <option value="2">Asignar Fecha de Inicio por Defecto</option>
                            </select>

                        </td>
                        <td></td>
                        <td></td>
                        <td></td>
                    </tr>
                </table>
            </div>
            <div id="divPIPFC">
                <table id="tbDepPenPIPFC">
                </table>
                <div id="p_tbDepPenPIPFC"></div>
            </div>
            <br/>
            <!--botones de fin-->
            <button id="btnLimpiarPIPF" class="w15">LIMPIAR</button>
            <button id="btnGenerarPIPF" class="w25">GENERAR PROGRAMA</button>
            <!--botones de fin-->
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGenerarPIPFC"></div> 
<div id="dialog-ConfirmaLimpiarPIPFC"></div> 
<div id="dialog-AsignarFrecuenciaTodosPIPFC"></div> 
<div id="dialog-AsignarFechaInicioTodosPIPFC"></div> 
<div id="dialogo-siccalPIPFC" ></div> 
<script type="text/javascript">
    var fechaActual = '${fechaActual.getFecha()}';
    $(document).ready(function () {
        inicializar_cal_programarInspeccionesPuntosFijos(${listaProvincias}, quitarElementosDeListaById(${listaTipoFuente}, [3]));
    });
</script>