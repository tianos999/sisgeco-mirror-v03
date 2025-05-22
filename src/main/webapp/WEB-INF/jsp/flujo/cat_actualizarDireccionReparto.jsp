<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="miDivActualizarDireccionreparto">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR DIRECCI&Oacute;N DE REPARTO DE RECIBO</p>
            <table align="center" class="w100"><tr><td>                     
                        <div align="center">
                            N&deg; DE SUMINISTRO &nbsp;
                            <input id="txt_suministroADR_Cat" name="txt_suministroADR_Cat" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="10" size="20" placeholder="B&Uacute;SQ. AVANZ. F3"/>                        
                            <button type="button" id="btn_buscarSuministroADR_Cat" name="btn_buscarSuministroADR_Cat">BUSCAR</button>
                        </div>
                    </td>
                </tr>  
            </table>           
            <hr/><div id="mensajeADR_Cat" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE SUMINISTRO</span></div> <hr/>
            <br />
            <table class="w95" cellspacing="5">
                <thead>
                    <tr>
                        <th class="w20"></th>
                        <th class="w30"></th>
                        <th class="w15"></th>
                        <th class="w35"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td><strong>SUMINISTRO: </strong></td>
                        <td><input type="hidden" id="hddIdCRE_Cat" />
                            <input type="text" class="txtLabel" id="txtSuministroADR_Cat" name="txtSuministroADR_Cat" disabled />
                        </td>
                        <td><strong>C&Oacute;D. CATASTRAL: </strong></td>
                        <td>
                            <input type="text" class="txtLabel" id="txtCodCatastralADR_Cat" name="txtCodCatastralADR_Cat" disabled />
                        </td>
                    </tr>
                    <tr>
                        <td><strong>CLIENTE: </strong></td>
                        <td colspan="3">
                            <input  type="text" class="txtLabel" id="txtNombreClienteADR_Cat" name="txtNombreClienteADR_Cat" disabled />
                        </td>
                    </tr>
                    <tr>
                        <td><strong>DIRECCI&Oacute;N DEL PREDIO: </strong></td>
                        <td colspan="3">
                            <input type="text" class="txtLabel" id="txtDireccionPredioADR_Cat" name="txtDireccionPredioADR_Cat" disabled/>
                        </td>
                    </tr>
                    <tr>
                        <td><strong>DIRECCI&Oacute;N DE REPARTO: </strong></td>
                        <td colspan="3">
                            <input type="text" class="txtLabel" id="txtDireccionRepartoADR_Cat" name="txtDireccionRepartoADR_Cat" disabled/>
                        </td>
                    </tr>
                    <tr>
                        <td><strong>CATEGOR&Iacute;A(S): </strong></td>
                        <td>
                            <input type="text" class="txtLabel" id="txtCategoriaADR_Cat" name="txtCategoriaADR_Cat" disabled />
                        </td>
                        <td><strong>ESTADO :</strong></td>
                        <td>
                            <input type="text" class="txtLabel" id="txtHabilitadoADR_Cat" name="txtHabilitadoADR_Cat" disabled />
                        </td>
                    </tr>
                </tbody>
            </table>
            <br>
            <table id="tbDireccionRepartoReciboADR_Cat" border="0" class="w95" cellspacing="5">
                <caption style="width: 95%;"> <div align="left"> <strong>ESPECIFIQUE NUEVA DIRECCI&Oacute;N DE REPARTO DE RECIBO</strong><hr></caption>
                        <thead>
                            <tr><th width="15%"></th><th width="40%"></th><th width="10%"></th><th width="10%"></th><th width="10%"></th><th width="15%"></th></tr>
                        </thead>
                        <tbody>
                            <tr class="dirRepSumADR_Cat">
                                <td class="dirRepSumADR_Cat">(*)PROVINCIA</td>
                                <td class="dirRepSumADR_Cat">
                                    <input type="text"  id="txtIdProvinciaDirRepADR_Cat"  name="txtIdProvinciaDirRepADR_Cat" readonly style="width:15% "  class="tdCent"  />
                                    <input type="text" id="txtDescProvinciaDirRepADR_Cat" name="txtDescProvinciaDirRepADR_Cat"  readonly style="width:78% " /></td>
                                <td class="dirRepSumADR_Cat">(*)MANZANA</td>
                                <td class="dirRepSumADR_Cat">
                                    <input type="text" id="txtMznDirRepADR_Cat" list="datalistManzanasMuniADR_Cat" class="textUpper" name="txtMznDirRepADR_Cat" maxlength="8" style="width: 80%"  />
                                </td>
                                <td colspan="2" class="dirRepSumADR_Cat"><input type="checkbox" id="chkMismaDePredioADR_Cat" class="tdMid"> <label for="chkMismaDePredioADR_Cat" class="tdMid">MISMA DE PREDIO</label></td>

                            </tr>
                            <tr class="dirRepSumADR_Cat">
                                <td class="dirRepSumADR_Cat">(*)DISTRITO</td>
                                <td class="dirRepSumADR_Cat">
                                    <input type="text"  id="txtIdDistritoDirRepADR_Cat"  name="txtIdDistritoDirRepADR_Cat"  readonly  style="width:15% "  class="tdCent"  />
                                    <input type="text" id="txtDescDistritoDirRepADR_Cat" name="txtDescDistritoDirRepADR_Cat"  readonly style="width:78% " /></td>
                                <td class="dirRepSumADR_Cat">(*)LOTE</td>
                                <td class="dirRepSumADR_Cat">
                                    <input type="text" id="txtLoteDirRepADR_Cat" name="txtLoteDirRepADR_Cat" class="textUpper" maxlength="10" style="width: 80%" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"/>
                                </td>
                                <td class="dirRepSumADR_Cat">DEPARTAMENTO</td>
                                <td class="dirRepSumADR_Cat"> 
                                    <input type="text" id="txtDepartamentoDirRepADR_Cat" name="txtDepartamentoDirRepADR_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');" maxlength="3" class="w30 textUpper blockRP_Cat" tabindex="9"/>
                                </td>
                            </tr>

                            <tr class="dirRepSumADR_Cat">
                                <td class="dirRepSumADR_Cat"><label for="txtIdZonaDirRepADR_Cat">(*)ZONA  </label></td>
                                <td class="dirRepSumADR_Cat">
                                    <input type="text"  id="txtIdZonaDirRepADR_Cat" name="txtIdZonaDirRepADR_Cat"  maxlength="5" style="width:15%;text-transform: uppercase " class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                    <input type="text"  id="txtTipoZonaDirRepADR_Cat" name="txtTipoZonaDirRepADR_Cat" size="3"  readonly style="width: 15%;text-transform: uppercase "  />
                                    <input type="text"  id="txtDescZonaDirRepADR_Cat" name="txtDescZonaDirRepADR_Cat"  style="width:60% " readonly class="toDisabledRegPredio"/>
                                </td>
                                <td class="dirRepSumADR_Cat">(*)N&Uacute;MERO</td>
                                <td class="dirRepSumADR_Cat">
                                    <input type="text" id="txtNumDirRepADR_Cat" name="txtNumDirRepADR_Cat"  class="textUpper" maxlength="6" style="width: 80%" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"/>
                                </td> 
<!--                                <td class="dirRepSumADR_Cat">REFERENCIA</td>
                                <td rowspan="2" valign="top" class="dirRepSumADR_Cat">
                                    <textarea  rows="2" cols="15" id="txtRefDirRepADR_Cat" name="txtRefDirRepADR_Cat" style="text-transform: uppercase;"> </textarea>
                                </td>-->
                            </tr>
                            <tr class="dirRepSumADR_Cat">
                                <td class="dirRepSumADR_Cat"><label for="txtIdViaDatSumRUF_Cat">(*)V&Iacute;A </label></td>
                                <td class="dirRepSumADR_Cat">
                                    <input type="text"  id="txtIdViaDirRepADR_Cat" name="txtIdViaDirRepADR_Cat" maxlength="5" style="width:15%;text-transform: uppercase "  class="tdCent"   onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                    <input type="text"  id="txtTipoViaDirRepADR_Cat" name="txtTipoViaDirRepADR_Cat" size="3" style="width: 15%;text-transform: uppercase "  readonly />
                                    <input type="text"  id="txtDescripDescTipoViaDirRepADR_Cat" name="txtDescripDescTipoViaDirRepADR_Cat"  style="width:60% " readonly class="toDisabledRegPredio"/>
                                </td>
                                <td class="dirRepSumADR_Cat">PISO</td>
                                <td class="dirRepSumADR_Cat">
                                    <input type="text" id="txtPisoDirRepADR_Cat" name="txtPisoDirRepADR_Cat" maxlength="2" style="width: 80%" onkeydown="return permiteOnkeyDown(event, 'num');" />
                                </td>
                            </tr>
                            <tr>
                                <td ><label for="txtIdViaDatSumRUF_Cat">(*)DIRECCI&Oacute;N</label></td>
                                <td colspan="3">
                                    <input type="text"  id="txtDirConjRepADR_Cat" name="txtDirConjRepADR_Cat" maxlength="100" style="width: 97%" class="textUpper" readonly   onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                </td>                                
                                <td colspan="2" align="center" class="dirRepSumADR_Cat"><button type="button" id="btnAceptarDirRepADR_Cat" name="btnAceptarDirRepADR_Cat">ACEPTAR DIRECCI&Oacute;N</button></td>
                            </tr>
                        </tbody>
                        </table>
                        <table class="w95">
                            <tr ><td  colspan="4" >&nbsp;</td></tr>
                            <tr><td colspan="4" class="lbinfo tdIzq">(*) Datos obligatorios.</td></tr>
                            <tr>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr><td>&nbsp;</td></tr>
                            <tr>
                                <td colspan="4" align="center">
                                </td>
                            </tr>
                        </table>
                        <table>
                            <tr>
                                <td><button type="button" id="btnGuardarDirRepADR_Cat" name="btnGuardarDirRepADR_Cat">GUARDAR DIRECCI&Oacute;N DE REPARTO</button></td>
                            </tr>
                        </table>
                    </div>
                    </div>
                    <div id="dialog-confirmarGuardarADR_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
                    <datalist id="datalistManzanasMuniADR_Cat"></datalist>
                    </div>
                    <script type="text/javascript">
                        function getListaManzanasMunicipalesADR_Cat() {
                            return ${listaManzanaMunicipal};
                        }
                        inicializar_cat_administrarClienteRucEstablecimiento_ADR_Cat();
                        $(document).ready(function () {
                            after_ready_ADR_Cat();
                        });
                    </script>
