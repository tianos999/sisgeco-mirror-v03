<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<div id="divUnidUsoRS_Cat">
    <div>
        <div id="divDatUURS_Cat">
            <table width="100%" align="center" cellspacing="6" >
                <thead>
                    <tr><th width="10%"></th>
                        <th width="20%"></th>
                        <th width="10%"></th>
                        <th width="25%"></th>
                        <th width="14%"></th><!--10%    -->
                        <th width="%"></th></tr><!--20%-->
                </thead>
                <tbody>
                    <tr><td colspan="6"> <div align="left"><b> DATOS DE LA UNIDAD DE USO</b></div><hr /> </td></tr>
                    <tr>
                        <td>(*)CATEGOR&Iacute;A</td>
                        <td>
                            <input type="text"  id="txtIdCategoriaUU_Cat" name="txtIdCategoriaUU_Cat"  class="tdCent w20" maxlength="3"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                            <input type="text"  id="txtDescCategoriaUURS_Cat" name="txtDescCategoriaUURS_Cat" class="w60"  readonly />
                        </td>
                        <td>(*)CONSUMO</td>
                        <td>
                            <input type="text"  id="txtIdConsumoUURS_Cat" name="txtIdConsumoUURS_Cat"  maxlength="3"  class="w20 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                            <input type="text"  id="txtDescConsumoUURS_Cat" name="txtDescConsumoUURS_Cat"  class="w50" readonly />
                        </td>                        
                        <td class="classVolAsig">(*)VOL. ASIGNADO  </td>
                        <td class="classVolAsig">
                            <input type="text"  id="txtIdVolAsigUURS_Cat" name="txtIdVolAsigUURS_Cat"  maxlength="3"  class="w20 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" readonly/>
                            <input type="text"  id="txtDescVolAsigUURS_Cat" name="txtDescVolAsigUURS_Cat"  style="width:70%" readonly />
                        </td>                        
                    </tr>
                    <tr >
                        <td> (*)N&deg; HABITANTES  </td>
                        <td>
                            <input type="text" id="txtNumHabitantesUURS_Cat" name="txtNumHabitantesUURS_Cat" maxlength="4" size="5"   onkeydown="return permiteOnkeyDown(event,'num')" class="tdCent"/>
                        </td>
                        <td>(*)PRORRATEO  </td>
                        <td>
                            <input type="text" id="txtProrrateoUURS_Cat" name="txtProrrateoUURS_Cat" maxlength="5" size="5"  onkeydown="return permiteOnkeyDown(event,'num')" class="w20" />&nbsp; %                            
                            <label id="lblFracasoProrrateoUURS_Cat" class="lbFracaso" class=""></label>
                        </td>
                        <td>
                            <input type="checkbox" id="chkUnidUsoTemUURS_Cat" name="chkUnidUsoTemUURS_Cat"/>
                            <label for="chkUnidUsoTemUURS_Cat" style="font-size: 9px ; text-align: justify">TEMPORAL</label>&nbsp;&nbsp;&nbsp;
                        </td>
                        <td>
                            <label id="lblUniUsoUURS_cat">DURACION</label>&nbsp;
                            <input type="text" id="txtDurTemUniUsoUURS_Cat" name="txtDurTemUniUsoUURS_Cat" size="5" class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" disabled/>
                            Meses
                        </td>
                        
                    </tr>
                    <tr>
                        <td> TIPO DE CIIU  </td>
                        <td colspan="3">
                            <input type="text"  id="txtIdCiiuUURS_Cat" name="txtIdCiiuUURS_Cat" maxlength="8" class="w10  tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                            <input type="text"  id="txtDescCiiuRS_Cat" name="txtDescCiiuRS_Cat"  readonly  class="w80"/>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
        <form id="formRegClienteUnidUso">
            <table class="w100" cellspacing="5">
                <thead>
                    <tr><th class="w10"></th><th class="w25"></th><th class="w10"></th><th class="w25"></th><th class="w10"></th><th class="w20"></th></tr>
                </thead>
                <tbody>
                    <tr><td colspan="6"><div><b>DATOS DEL RESPONSABLE DE LA UNIDAD DE USO</b><hr /></div></td></tr>
                    <tr><td colspan="6" >
                            <input type="checkbox"  id="radIgualTitularSuministroUURS_Cat" name="radIgualTitularSuministroUURS_Cat"  />
                            <label for="radIgualTitularSuministroUURS_Cat" >IGUAL A NOMBRE TITULAR SUMINISTRO</label>
                        </td></tr>
                    <tr>
                        <td class="tdIzq">(*)TIPO DOC.</td>
                        <td><input type="text" id="txtIdTipoDocClienteUURS_Cat" name="txtIdTipoDocClienteUURS_Cat" class="w25 textUpper tdCent rstClienteUnidUsoRS_Cat rstClienteBusqUURS_Cat"  />
                            <input type="text" id="txtDescTipoDocClienteUURS_Cat" name="txtDescTipoDocClienteUURS_Cat"  class="w65 textUpper  rstClienteUnidUsoRS_Cat rstClienteBusqUURS_Cat" readonly /></td>
                        <td class="tdIzq"> (*)NUM. DOC.</td>
                        <td><input type="text" id="txtDocClienteUURS_Cat" name="txtDocClienteUURS_Cat" class="w95 tdCent rstClienteUnidUsoRS_Cat rstClienteBusqUURS_Cat" onkeydown="return permiteOnkeyDown(event, 'num')"  maxlength="8"/> </td>
                        <td class="tdIzq" colspan="2"> <button type="button" id="btnBuscarClienteUURS_Cat" name="btnBuscarClienteUURS_Cat" >BUSCAR</button>
                            <button type="button" id="btnNuevoClienteUURS_Cat" name="btnNuevoClienteUURS_Cat" >NUEVO</button>
                        </td>
                    </tr>                                
                    <tr id="trClienteNaturalUURS_Cat">
                        <td class="tdIzq">(*)NOMBRES </td>
                        <td><input type="text" id="txtNombresClienteUURS_Cat" name="txtNombresClienteUURS_Cat" maxlength="50" class="w95 textUpper rstClienteUnidUsoRS_Cat" onkeydown="return permiteOnkeyDown(event, 'car')" /></td>
                        <td class="tdIzq"> (*)APE. PAT. </td>
                        <td><input type="text" id="txtApePatClienteUURS_Cat" name="txtApePatClienteUURS_Cat" maxlength="20" class="w95 textUpper rstClienteUnidUsoRS_Cat" onkeydown="return permiteOnkeyDown(event, 'car')" /> </td>
                        <td class="tdIzq"> (*)APE. MAT.  </td>
                        <td><input type="text" id="txtApeMatClienteUURS_Cat" name="txtApeMatClienteUURS_Cat" maxlength="20" class="w100 textUpper rstClienteUnidUsoRS_Cat" onkeydown="return permiteOnkeyDown(event, 'car')" /> </td>
                    </tr>
                    <tr id="trClienteRUCUURS_Cat" style="display:none">
                        <td class="tdIzq">(*)RAZ.SOCIAL</td>
                        <td colspan="3" class="tdIzq"><input type="text" id="txtRazSocialClienteUURS_Cat" name="txtRazSocialClienteUURS_Cat" maxlength="50" style="width:98%" class="textUpper rstClienteUnidUsoRS_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" />  </td>
                        <td colspan="2"></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">TELF. FIJO</td>
                        <td class="tdIzq"><input type="text" id="txtTelFijoRS_Cat" name="txtTelFijoRS_Cat" maxlength="12" class="w95 rstClienteUnidUsoRS_Cat" onkeydown="return permiteOnkeyDown(event, 'num')"> </td>
                        <td class="tdIzq">CELULAR </td>
                        <td class="tdIzq"> <input type="text" id="txtCelularClienteUURS_Cat" name="txtCelularClienteUURS_Cat" maxlength="12" class="w95 rstClienteUnidUsoRS_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" /> </td>
                    </tr>
                </tbody>
            </table>

    </div>
    <div>
        <table class="w100" cellspacing="5"> 
            <thead>
                <tr><th width="10%"></th><th width="40%"></th><th width="10%"></th><th width="10%"></th><th width="10%"></th><th width="20%"></th></tr>
            </thead>
            <tbody>
                <tr>
                    <td colspan="6"><hr></td></tr>
                <tr>
                    <td></td></tr>
                <tr>
                    <td colspan="6" >
                        <input type="checkbox"  id="radIgualDirUUS_Cat" name="radIgualDirUUS_Cat"/>
                        <label for="radIgualDirUUS_Cat" >IGUAL A DIRECCI&Oacute;N </label>
                        <div id="divIgualDirUURS_Cat" class="inLine">
                            <input type="radio"  id="radIgualDirSuministroUUS_Cat" name="radIgualDirecUUS_Cat"/>
                            <label for="radIgualDirSuministroUUS_Cat" >IGUAL A DIRECCI&Oacute;N PREDIO</label>
                            <input type="radio"  id="radIgualDirTitularUURS_Cat" name="radIgualDirecUUS_Cat"/>
                            <label for="radIgualDirTitularUURS_Cat" >IGUAL A DIRECCI&Oacute;N TITULAR</label>
                        </div>
                    </td>
                </tr>
                <tr>
                    <td class="tdIzq" >(*)PROVINCIA</td>
                    <td>
                        <input type="text" id="txtIdProvinciaClienteUURS_Cat" name="txtIdProvinciaClienteUURS_Cat" size="5" class="textUpper rstClienteDirUnidUsoRS_Cat tdCent" />
                        <input type="text" id="txtDescProvinciaClienteUURS_Cat" name="txtDescProvinciaClienteUURS_Cat" class="w75 textUpper  rstClienteDirUnidUsoRS_Cat" readonly   />
                    </td>
                    <td>(*)MANZANA </td>
                    <td>
                        <input type="text" id="txtMznClienteUURS_Cat" name="txtMznClienteUURS_Cat" maxlength="5"  onkeypress="return permite(event, 'num_car');" class="w80 textUpper rstClienteDirUnidUsoRS_Cat" />
                    </td>
                    <td>DPTO</td>
                    <td><input type="text" id="txtNroDptoClienteUURS_Cat" name="txtNroDptoClienteUURS_Cat" maxlength="5"  onkeypress="return permite(event, 'num_car');" class="w35 textUpper rstClienteDirUnidUsoRS_Cat"/></td>

                </tr>
                <tr>
                    <td>(*)DISTRITO</td>
                    <td class="tdIzq">
                        <input type="text" id="txtIdDistritoClienteUURS_Cat" name="txtIdDistritoClienteUURS_Cat"  size="5" class="textUpper rstClienteDirUnidUsoRS_Cat tdCent"  />
                        <input type="text" id="txtDescDistritoClienteUURS_Cat" name="txtDescDistritoClienteUURS_Cat" class="w75 textUpper rstClienteDirUnidUsoRS_Cat" readonly  />
                    </td>  
                    <td>(*)LOTE</td>
                    <td>
                        <input type="text" id="txtLoteClienteUURS_Cat" name="txtLoteClienteUURS_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" class="w80 rstClienteDirUnidUsoRS_Cat"/>
                    </td>
                    <td valign="middle">REFERENCIA </td>
                    <td rowspan="2" valign="top">
                        <textarea cols="0"  rows="2" id="txtRefDirRS_Cat" name="txtRefDirRS_Cat" onkeypress="return permite(event, 'num_car');"class="w90 textUpper rstClienteDirUnidUsoRS_Cat" ></textarea>
                    </td>
                </tr>
                <tr>
                    <td>(*)ZONA</td>
                    <td>
                        <input type="text" id="txtNumZonaClienteUURS_Cat"  name="txtNumZonaClienteUURS_Cat"  size="5" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent textUpper rstClienteDirUnidUsoRS_Cat" maxlength="8" />
                        <input type="text" id="txtTipoZonaClienteUURS_Cat" name="txtTipoZonaClienteUURS_Cat" size="6" class="tdCent textUpper rstClienteDirUnidUsoRS_Cat" readonly/>
                        <input type="text" id="txtDescZonaClienteUURS_Cat" name="txtDescZonaClienteUURS_Cat" class="w55 textUpper rstClienteDirUnidUsoRS_Cat" readonly />
                    </td>
                    <td>(*)N&Uacute;MERO </td>
                    <td>
                        <input type="text" id="txtNroMunicipalClienteUURS_Cat" name="txtNroMunicipalClienteUURS_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="6"  class="w80 rstClienteDirUnidUsoRS_Cat"  />
                    </td>     
                </tr>
                <tr>
                    <td>(*)V&Iacute;A</td>
                    <td>
                        <input type="text" id="txtNumViaClienteUURS_Cat"  name="txtNumViaClienteUURS_Cat"  size="5" onkeydown="return permiteOnkeyDown(event, 'num_car');" maxlength="8" class="textUpper tdCent rstClienteDirUnidUsoRS_Cat" />
                        <input type="text" id="txtTipoViaClienteUURS_Cat" name="txtTipoViaClienteUURS_Cat"  size="6" class="tdCent textUpper rstClienteDirUnidUsoRS_Cat" readonly />
                        <input type="text" id="txtDescViaClienteUURS_Cat" name="txtDescViaClienteUURS_Cat"  class="w55 textUpper rstClienteDirUnidUsoRS_Cat" readonly />                              
                    </td>
                    <td>PISO </td>
                    <td>
                        <input type="text" id="txtPisoClienteUURS_Cat" name="txtPisoClienteUURS_Cat" onkeypress="return permite(event, 'num');"  class="w80 rstClienteDirUnidUsoRS_Cat" maxlength="3"/>
                    </td> 
                </tr>
                <tr>
                    <td class="tdIzq"><label for="txtDirClienteUURS_Cat" >(*)DIRECCI&Oacute;N</td>
                    <td colspan="3" class="tdIzq"><input type="text" id="txtDirClienteUURS_Cat" name="txtDirClienteUURS_Cat" class="w100 textUpper rstClienteDirUnidUsoRS_Cat" readonly />  </td>                                                                        
                    <td  colspan="2" ><button type="button" id="btnAceptarDirClienteUURS_Cat" name="btnAceptarDirClienteUURS_Cat" >ACEPTA DIRECCI&Oacute;N</button></td>
                </tr>
            </tbody>
        </table>
        </form>
    </div>
    <br/>
    <div align="right">
        <button type="button" id="btnActualizarUnidUsoRF_Cat" name="btnActualizarUnidUsoRF_Cat">ACTUALIZAR UNID.USO</button>
        <button type="button" id="btnCancelarUnidUsoRF_Cat" name="btnCancelarUnidUsoRF_Cat">CANCELAR EDICI&Oacute;N</button>
    </div>
</div>
<div id="dialog-RegClienteUnidUsoRS_Cat" title="REGISTRAR CLIENTE UNIDAD DE USO">
</div>
