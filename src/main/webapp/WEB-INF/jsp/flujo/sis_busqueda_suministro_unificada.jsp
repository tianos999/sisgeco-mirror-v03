<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="miDivBusquedaSuministro_BSU">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">B&Uacute;SQUEDA DE SUMINISTROS</p>
            <div>
                BUSCAR POR:
                <input type="radio" name="miRadiotipo_BSU" value="0"  checked id="rbtNumInscripcion_BSU" ><label for="rbtNumInscripcion_BSU"> SUMINISTRO</label>
                <input type="radio" name="miRadiotipo_BSU" value="1"  id="rbtCodCatastral_BSU" ><label for="rbtCodCatastral_BSU"> C&Oacute;DIGO CATASTRAL</label>
                <input type="radio" name="miRadiotipo_BSU" value="2" id="rbtDirecc_BSU" ><label for="rbtDirecc_BSU">NOMBRE-DIRECCI&Oacute;N</label>
                <input type="radio" name="miRadiotipo_BSU" value="3" id="rbtDocumento_BSU" ><label for="rbtDocumento_BSU">N&Uacute;MERO DOCUMENTO</label>
                <input type="radio" name="miRadiotipo_BSU" value="4" id="rbtGrupo_BSU" ><label for="rbtGrupo_BSU">GRUPO</label>
            </div>
            <br/>
            <hr><div id="mensajeBusquedaSuministro_BSU" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div> <hr>
            <br />
            <table align="center" class="w100"><tr><td>
                        <div id="div_1_BusquedaSuministro_BSU">
                            <table width="95%" align="center" cellspacing="5" id="tablaNumPredio_BSU">
                                <tr>
                                    <td colspan="2" class="tdCent">SUMINISTRO &nbsp;
                                        <input type="text" id="txt_numInscripcion_BSU" name="txt_numInscripcion_BSU" title="Ingrese n&uacute;mero de Insripci&oacute;n" class="tdCent class_div1_BSU" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                                    </td>
                                </tr>
                            </table>
                        </div>
                        <div id="div_2_BusquedaSuministro_BSU">
                            <table width="95%" align="center"  id="tablaCodCastral_BSU">
                                <tbody>
                                    <tr><td></td></tr>
                                    <tr>
                                        <td align="center"><label for="txt_idProvincia_BSU">(*)PROVINCIA</label></td>
                                        <td align="center"><label for="txt_idDistrito_BSU">(*)DISTRITO</label></td>
                                        <td align="center"><label for="txt_idSector_BSU">(*)SECTOR</label></td>
                                        <td align="center"><label for="txt_idManzana_BSU">(*)MANZANA</label></td>
                                        <td align="center"><label for="txt_idLote_BSU">LOTE</label></td>
                                        <td align="center"><label for="txt_idSubLote_BSU">SUBLOTE</label></td>
                                    </tr>

                                    <tr>
                                        <td align="center"><input type="text" id="txt_idProvincia_BSU" name="txt_idProvincia_BSU" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car')"/> <input type="text" id="txt_descProvincia_BSU" name="txt_descProvincia_BSU" class="w65 tdCent" readonly/></td>
                                        <td align="center"><input type="text" id="txt_idDistrito_BSU" name="txt_idDistrito_BSU" size="3" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent "/>  <input type="text" id="txt_descDistrito_BSU" name="txt_descDistrito_BSU" readonly  class="w65 tdCent"  /></td>
                                        <td align="center"><input type="text" id="txt_idSector_BSU" name="txt_idSector_BSU" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2_BSU"/>  <input type="text" id="txt_descSector_BSU" name="txt_descSector_BSU" class="w65 tdCent class_div2_BSU" readonly /></td>
                                        <td align="center"><input type="text" id="txt_idManzana_BSU" name="txt_idManzana_BSU" size="3" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2_BSU"/> <input type="text" id="txt_descManzana_BSU" name="txt_descManzana_BSU" class="w65 tdCent class_div2_BSU" readonly/></td>
                                        <td align="center"><input type="text" id="txt_idLote_BSU" name="txt_idLote_BSU" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2_BSU"/>  </td>
                                        <td align="center"><input type="text" id="txt_idSubLote_BSU" name="txt_idSubLote_BSU" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2_BSU"/></td>
                                        <td></td>
                                    </tr>
                                    <tr>
                                        <td colspan="6">
                                            <span class="lbinfo">(*) Campos obligatorios.</span>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>
                        <div id="div_3_BusquedaSuministro_BSU">
                            <table cellspacing="4" align="center" class="tdCent w75" >
                                    <thead>
                                        <tr>
                                            <th class="w10"></th>
                                            <th class="w10"></th>
                                            <th class="w30"></th>
                                            <th class="w10"></th>
                                            <th class="w10"></th>
                                            <th class="w30"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq" colspan="2" >APELLIDO-NOMBRE</td>
                                            <td colspan="4" class="tdIzq" >
                                                <input type="text" id="txtNombre_BSU" name="txtNombre_BSU" class="textUpper w100 class_div3_BSU" />
                                            </td>


                                        </tr>
                                        <tr>
                                            <td class="tdCent" colspan="2">DIRECCI&Oacute;N</td>
                                            <td colspan="4">
                                                <input type="text" id="txtDireccion_BSU" name="txtDireccion_BSU" class="textUpper w100 class_div3_BSU" >
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                        </div>
                        <div id="div_4_BusquedaSuministro_BSU">
                            <table width="95%" align="center" cellspacing="5" id="tablaNumDocumento_BSU">
                                <tr>
                                    <td colspan="2" class="tdCent">TIPO DE DOCUMENTO &nbsp;
                                        <input type="text" id="txt_TipoDocumento_BSU" name="txt_TipoDocumento_BSU" title="Ingrese Tipo de Documento" class="txtNADM tdCent class_div4_BSU" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:10%;text-transform: uppercase;"/>
                                        <input type="text" id="txt_TipoDocumentoDesc_BSU" disabled name="txt_TipoDocumentoDesc_BSU" class="txtNADM tdCent class_div4_BSU" style="width:30%;text-transform: uppercase;"/>
                                    </td>
                                    <td colspan="2" class="tdCent">N&Uacute;MERO DE DOCUMENTO &nbsp;
                                        <input type="text" id="txt_NumeroDocumento_BSU" name="txt_NumeroDocumento_BSU" title="Ingrese N&uacute;mero de Docuemento" class="txtNADM tdCent class_div4_BSU" onkeydown="return permiteOnkeyDown(event,'num')" style="width:30%;text-transform: uppercase;"/>
                                    </td>
                                </tr>
                            </table>
                        </div>
                        <div id="div_5_BusquedaSuministro_BSU">
                            <table width="95%" align="center" cellspacing="5">
                                <tr>
                                    <td colspan="2" class="tdCent">GRUPO &nbsp;
                                        <input type="text" id="txt_IdGrupo_BSU" name="txt_IdGrupo_BSU" class="txtNADM tdCent class_div5_BSU" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:10%;text-transform: uppercase;"/>
                                        <input type="text" id="txt_DescGrupo_BSU" disabled name="txt_DescGrupo_BSU" class="txtNADM tdCent class_div5_BSU" style="width:30%;text-transform: uppercase;"/>
                                    </td>                          
                                </tr>
                            </table>
                        </div>
                        <div align="center">
                            <button type="button" id="btn_buscarSuministro_BSU" name="btn_buscarSuministro_BSU">BUSCAR</button>
                        </div>
                    </td></tr>
            </table>
            <br />
            <div id="id_tabla_Suministros_BSU" >

            </div>
            <input type="hidden"  id="idFlujo_AP_BSU" name="idFlujo_AP_BSU" value="${flowExecutionUrl}"  /> 
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_sis_busqueda_suministro_unificada(${listaProvincias_BSU},'${usuarioProvincia}','${usuarioDistrito}',${listaTipoDocumentoCliente},${listaGrupos});
    $(document).ready(function(){
        after_ready_sis_busqueda_suministro_unificada();
    }); 
</script>
