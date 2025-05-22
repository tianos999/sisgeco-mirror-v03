<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="cat_Mant_Tabla_RUTAS_LECTURASD" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">ADMINISTRAR RUTA DE LECTURA</p>
            <div style="height: 10px"><label id="msjMant_Tabla_RutaD_MTS"></label></div>
            <table width="100%">
                <thead>


                </thead>
                <tbody>

                    <tr><td colspan="4"><hr />    <input type="hidden" id="id_flujoMRLD" name="id_flujoMRLD" value="${flowExecutionUrl}" />    </td></tr>
                    <tr><td align="center" colspan="4" ><div id="mensaje_MRLD" class="mensaje"  style="height: auto"><p class="lbinfo">CREAR RUTA</p></div></td></tr>
                    <tr><td colspan="4"><hr /></td></tr>

                </tbody>
            </table>
            <table align="center" width="60%">
                <tr>
                    <td>(*)PROVINCIA</td>
                    <td><input type="text" maxlength="2" size="1" id="txtId_Provincia_MRLD" name="txtId_Provincia_MRLD" value="${idProvincia}" class="tdCent w10"/>
                        <input type="text" maxlength="15" size="20" id="txtDesc_Provincia_MRLD" name="txtDesc_Provincia_MRLD" class="tdCent w70" readonly/>
                    </td>
                </tr>
                <tr>
                    <td>(*)DISTRITO</td>
                    <td>
                        <input type="text" maxlength="2" size="1" id="txtId_Distrito_MRLD" name="txtId_Distrito_MRLD" value="${idDistrito}" class="tdCent w10"/>
                        <input type="text" maxlength="15" size="20" id="txtDesc_Distrito_MRLD" name="txtDesc_Distrito_MRLD" class="tdCent w70" readonly/>

                    </td>
                </tr>
                <tr>
                    <td>(*)SECTOR COMERCIAL:</td>
                    <td><input type="text" maxlength="3" size="1" id="txtId_Sector_MRLD" name="txtId_Sector_MRLD"  class="tdCent w10" />
                        <input type="text" maxlength="15" size="20" id="txtDesc_Sector_MRLD" name="txtDesc_Sector_MRLD" class="tdCent w70" readonly/>
                    </td>
                </tr>
                <tr>
                    <td>GRUPO :</td>
                    <td><input type="text" maxlength="3" size="1" id="txtId_Grupo_MRLD" name="txtId_Grupo_MRLD"  class="tdCent w10"/>
                        <input type="text" maxlength="15" size="20" id="txtDesc_Grupo_MRLD" name="txtDesc_Grupo_MRLD" class="tdCent w70" readonly/>
                    </td>
                </tr>
                <tr>

                    <td><br/>ID CORREL RUTA</td>
                    <td><input type="text" maxlength="2" size="1" id="txtId_Corr_Ruta_MRLD" name="txtId_Corr_Ruta_MRLD" value="${idCorrelRuta}" class="tdCent w30 txtLabel" disabled />

                    </td>
                </tr>
                <tr><td colspan="2"><hr/></td></tr>
            </table>
            <br/>
            <br/>
            <table align="center" width="60%">
                <tr>
                    <td>(*)ID RUTA</td>
                    <td><input type="text" maxlength="5" size="5" id="txtId_Ruta_MRLD" name="txtId_Ruta_MRLD"  class="tdCent w40"/>
                        <input type="hidden" id="txtCantSec_MRLD" name="txtCantSec_MRLD" />
                    </td>
                </tr>              


                <tr>
                    <td>(*)DESCRIPCI&Oacute;N :</td>
                    <td>
                        <input type="text" maxlength="35" size="35" id="txtDescripcion_MRLD" name="txtDescripcion_MRLD" class="textUpper"  />
                    </td>
                </tr>
                <tr>
                    <td>(*)ID RUTA ANTERIOR</td>
                    <td>
                        <input type="text" maxlength="14" size="14" id="txtNombreAnt_MRLD" name="txtNombreAnt_MRLD" class="tdCent w20 textUpper"  />
                    </td>
                </tr>
                <tr>
                    <td>FECHA ALTA</td>
                    <td>
                        <input type="text" maxlength="15" size="15" id="txtFechaAlta_MRLD" name="txtFechaAlta_MRLD" class="tdCent w40"  />
                    </td>
                </tr>
                <tr>
                    <td>FECHA BAJA</td>
                    <td>
                        <input type="text" maxlength="15" size="15" id="txtFechaBaja_MRLD" name="txtFechaBaja_MRLD" class="tdCent w40"  />
                    </td>
                </tr>
                <tr>
                    <td colspan="2">&nbsp;</td>

                </tr>
                <tr>

                    <td colspan="2" align="center">
                        <button type="button"  id="btn_Guardar_MRLD" name="btn_Guardar_MRLD" title="GUARDAR" >GUARDAR</button>
                        <button type="button"  id="btn_darBaja_MRLD" name="btn_darBaja_MRLD" title="DAR DE BAJA;SE BLOQUEARAN LAS SECUENCIAS" >DAR DE BAJA</button>
                        <button type="button"  id="btn_Regresar_MRLD" name="btn_Regresar_MRLD"  title="REGRESAR" >REGRESAR</button>
                    </td>
                </tr>

            </table>



        </div>
    </div>
</div>
<div id="dialog-divRutaLectura_MRLD">

</div>
<div id="dialog-darBajaRutaLectura_MRLD">

</div>

<script type="text/javascript">
    inicializar_med_mantenimientoRutaLectura_detalle();
    $(document).ready(function() {
        after_ready_med_mantenimientoRutaLectura_detalle(${listaProvincias},${usuarioProvincia},'${usuarioDistrito}','${usuarioZonal}','${idCorrelRuta}');
    });

</script>



