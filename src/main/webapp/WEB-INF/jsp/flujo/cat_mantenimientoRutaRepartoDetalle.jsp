<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="cat_Mant_Tabla_ruta_reparto_detalle" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">MANTENIMIENTO DE RUTA DE REPARTO</p>
            <div style="height: 0px"><label id="msjMant_Tabla_RutaD_MTS"></label></div>
            <table width="100%">
                <thead>
                </thead>
                <tbody>
                    <tr><td colspan="4"><hr />    <input type="hidden" id="id_flujoMRRD" name="id_flujoMRRD" value="${flowExecutionUrl}" />    </td></tr>
                    <tr><td align="center" colspan="4" ><div id="mensaje_MRRD" class="mensaje"  style="height: auto"><p class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</p></div></td></tr>
                    <tr><td colspan="4"><hr /></td></tr>
                </tbody>
            </table>
            <table align="center" width="60%">
                <tr>
                    <td>(*)PROVINCIA</td>
                    <td><input type="text" maxlength="2" size="1" id="txtId_Provincia_MRRD" name="txtId_Provincia_MRRD" value="${idProvincia}" class="tdCent w10"/>
                        <input type="text" maxlength="15" size="20" id="txtDesc_Provincia_MRRD" name="txtDesc_Provincia_MRRD" readonly class="tdCent w50"/>
                    </td>
                </tr>
                <tr>
                    <td>(*)DISTRITO</td>
                    <td>
                        <input type="text" maxlength="2" size="1" id="txtId_Distrito_MRRD" name="txtId_Distrito_MRRD" value="${idDistrito}" class="tdCent w10"/>
                        <input type="text" maxlength="15" size="20" id="txtDesc_Distrito_MRRD" name="txtDesc_Distrito_MRRD" readonly class="tdCent w50"/>

                    </td>
                </tr>               
                <tr>
                    <td>(*)SECTOR COMERCIAL:</td>
                    <td><input type="text" maxlength="2" size="1" id="txtId_Sector_MRRD" name="txtId_Sector_MRRD"  class="tdCent w10" />
                        <input type="text" maxlength="15" size="20" id="txtDesc_Sector_MRRD" name="txtDesc_Sector_MRRD" readonly class="tdCent w50"/>
                    </td>
                </tr>
                <tr>
                    <td>GRUPO :</td>
                    <td><input type="text" maxlength="2" size="1" id="txtId_Grupo_MRRD" name="txtId_Grupo_MRRD"  class="tdCent w10"/>
                        <input type="text" maxlength="15" size="20" id="txtDesc_Grupo_MRRD" name="txtDesc_Grupo_MRRD" readonly class="tdCent w50"/>
                    </td>
                </tr>
                <tr>

                    <!--                    <td><br/>ID CORREL RUTA</td>-->
                    <td><input type="hidden" maxlength="2" size="1" id="txtId_Corr_Ruta_MRRD" name="txtId_Corr_Ruta_MRRD" value="${idCorrelRuta}" class="tdCent w30 txtLabel" disabled />

                    </td>
                </tr>
                <tr><td colspan="2"><hr/></td></tr>
                <tr>
                    <td>(*)ID RUTA</td>
                    <td><input type="text" maxlength="5" size="5" id="txtId_Ruta_MRRD" name="txtId_Ruta_MRRD"  class="tdCent w40"/>
                        <input type="hidden" id="txtCantSec_MRRD" name="txtCantSec_MRRD" />
                    </td>
                </tr>                
                <tr>
                    <td>(*)DESCRIPCI&Oacute;N :</td>
                    <td>
                        <input type="text" maxlength="20" size="35" id="txtDescripcion_MRRD" class="textUpper w40" name="txtDescripcion_MRRD"  />
                    </td>
                </tr>
                <tr>
                    <td>(*)ID RUTA ANTERIOR</td>
                    <td>
                        <input type="text" maxlength="14" size="14" id="txtNombreAnt_MRRD" name="txtNombreAnt_MRRD" class="tdCent w40 textUpper"  />
                    </td>
                </tr>
                <tr>
                    <td>FECHA ALTA</td>
                    <td>
                        <input type="text" maxlength="15" size="15" id="txtFechaAlta_MRRD" name="txtFechaAlta_MRRD" class="tdCent w40" readonly  />
                    </td>
                </tr>
                <tr>
                    <td>FECHA BAJA</td>
                    <td>
                        <input type="text" maxlength="15" size="15" id="txtFechaBaja_MRRD" name="txtFechaBaja_MRRD" class="tdCent w40" readonly />
                    </td>
                </tr>
                <tr>
                    <td colspan="2">&nbsp;</td>

                </tr>
                <tr>

                    <td colspan="2" align="center">
                        <button type="button"  id="btn_Guardar_MRRD" name="btn_Guardar_MRRD" title="GUARDAR" >GUARDAR</button>
                        <button type="button"  id="btn_darBaja_MRRD" name="btn_darBaja_MRRD" title="DAR DE BAJA;SE BLOQUEARAN LAS SECUENCIAS" >DAR DE BAJA</button>
                        <button type="button"  id="btn_Regresar_MRRD" name="btn_Regresar_MRRD"  title="REGRESAR" >REGRESAR</button>
                    </td>
                </tr>
            </table>
            <br/>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-divRutaReparto_MRRD">

</div>
<div id="dialog-darBajaRutaReparto_MRRD">

</div>

<script type="text/javascript">
    inicializar_cat_mantenimientoRutaReparto_detalle();
    $(document).ready(function() {        
        after_ready_cat_mantenimientoRutaReparto_detalle(${listaProvincias},${usuarioProvincia},'${usuarioDistrito}','${usuarioZonal}','${idCorrelRuta}','${idProvinciaRuta}','${idDistritoRuta}');
    });

</script>




