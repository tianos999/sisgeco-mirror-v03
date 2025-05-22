<%-- 
    Document   : cal_registrarMuestreoCloroResidualRedesDistribución
    Created on : 15/07/2016, 04:37:30 PM
    Author     : Luis Gabriel 
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divRegistrarMCRRD">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR MUESTREO EN REDES DE DISTRIBUCI&Oacute;N</p>
            <hr/>
            <div id="mensajeRegistrarMCRRD" class="mensaje">
                <span class="lbinfo">REGISTRAR MUESTREO REDES DE DISTRIBUCI&Oacute;N</span>
            </div>
            <hr/>
            <div>
                <table class="w97">
                    <tr>
                        <td>PROV.&nbsp;
                            <input id="txt_idProvinciaRMCRRD_Cal" class="tdCent" type="text" tabindex="2" onkeypress="return (event, 'num_car')" maxlength="3" size="2" name="txt_idProvinciaRMCRRD_Cal">
                            <input id="txt_descProvinciaRMCRRD_Cal" class="textUpper" type="text" readonly="" size="10" maxlength="15" name="txt_descProvinciaRMCRRD_Cal">
                        </td>
                        <td>DIST.&nbsp;
                            <input id="txt_idDistritoRMCRRD_Cal" class="tdCent" type="text" tabindex="2" onkeypress="return (event, 'num_car')" maxlength="3" size="2" name="txt_idDistritoRMCRRD_Cal">
                            <input id="txt_descDistritoRMCRRD_Cal" class="textUpper" type="text" readonly="" size="10" maxlength="15" name="txt_descDistritoRMCRRD_Cal">
                        </td>
                        <td class="tdCent">
                            FECHA PROGRAMADA&nbsp;:
                            <input id="txt_fechaProgramadaRegistrarMCRRD" class="w40 tdCent" type="text" tabindex="2"  name="txt_fechaProgramadaRegistrarMCRRD">
                        </td>

                        <td>
                            <button id="btnBuscarRegistrarMCRRD">BUSCAR</button>
                        </td>
                    </tr>
                </table>
            </div>
            <hr/>
            <br/>
            <div id="divRegistrarMCRRD">
                <table id="tbDepPenRegistrarMCRRD">
                </table>
                <div id="p_tbDepPenRegistrarMCRRD"></div>
            </div>
            <br/>
            <!--botones de fin-->
            <button id="btnLimpiarRegistrarMCRRD" class="w15">LIMPIAR</button>
            <button id="btnRegistrarMCRRD" class="w25">GUARDAR INSPECCIÓN</button>
            <!--botones de fin-->
        </div>
    </div>    
</div>
<div id="dialog-ConfirmaGenerarRegistrarMCRRD" ></div> 
<div id="dialog-ConfirmaLimpiarRegistrarMCRRD" ></div> 
<div id="dialogo-siccalRegistrarMCRRD" ></div> 
<script type="text/javascript">
     var fechaActual = '${fechaActual.getFecha()}';
    var listaProvincias =${listaProvincias};
    $(document).ready(function () {
//        $("#divRegistrarIPF").hide();
//        $("#divRegistrarIPF").show("scale", "slow");
        inicializar_cal_registrarMCRRD(listaProvincias);
    });
</script>