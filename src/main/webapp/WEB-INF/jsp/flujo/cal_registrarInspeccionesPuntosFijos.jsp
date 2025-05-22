<%-- 
    Document   : cal_registrarInspeccionesPuntosFijos
    Created on : 28/06/2016, 08:06:30 AM
    Author     : Luis Gabriel 
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divRegistrarIPF" style="display: none;">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR INSPECCI&Oacute;N PUNTOS FIJOS</p>
            <hr/>
            <div id="mensajeRegistrarIPF" class="mensaje">
                <span class="lbinfo">REGISTRAR INSPECCI&Oacute;N PUNTOS FIJOS</span>
            </div>
            <hr/>
            <div>
                <table class="w97">
                    <tr>
                        <td class="tdCent">
                            FECHA PROGRAMADA&nbsp;:
                            <input id="txt_fechaProgramadaRegistrarIPF" class="w40 tdCent" type="text" tabindex="2"  name="txt_fechaProgramadaRegistrarIPF">
                        </td>
                        <td class="tdCent">PUNTO :
                            <input id="txt_idPuntoRegistrarIPF" class="w20 " type="text" maxlength="50" name="txt_idPuntoRegistrarIPF">
                            <input id="txt_descPuntoRegistrarIPF" class="w40 textUpper " type="text" readonly="" maxlength="40" name="txt_descPuntoRegistrarIPF">
                        </td>
                        <td>
                            <button id="btnBuscarRegistrarIPF">BUSCAR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <hr/>
            <br/>
            <div id="divRegistrarIPFC">
                <table id="tbDepPenRegistrarIPFC">
                </table>
                <div id="p_tbDepPenRegistrarIPFC"></div>
            </div>
            <br/>
            <!--botones de fin-->
            <button id="btnLimpiarRegistrarIPF" class="w15">LIMPIAR</button>
            <button id="btnRegistrarIPF" class="w25">GUARDAR INSPECCIÓN</button>
            <!--botones de fin-->
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGenerarRegistrarIPFC" ></div> 
<div id="dialog-ConfirmaLimpiarRegistrarIPFC" ></div> 
<div id="dialogo-siccalRegistrarIPFC" ></div> 
<script type="text/javascript">
    var fechaActual = '${fechaActual.getFecha()}';
    var listaTodosPuntosCC =${listaTodosPuntosCC};
    $(document).ready(function () {
//        $("#divRegistrarIPF").hide();
//        $("#divRegistrarIPF").show("scale", "slow");
        inicializar_cal_registrarInspeccionesPuntosFijos(listaTodosPuntosCC);
    });
</script>