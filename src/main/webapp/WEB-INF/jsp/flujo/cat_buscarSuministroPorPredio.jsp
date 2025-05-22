<div id="cat_buscarSuministroPorPredio">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloBSP_Cat">B&Uacute;SQUEDA DE INFORMACI&Oacute;N POR PREDIO</p>
            <div>
                <table>
                    <tr>
                        <th class="w15"></th>
                        <th class="w15"></th>
                        <th class="w20"></th>
                        <th class="w20"></th>
                        <th class="w5"></th>
                        <th class="w5"></th>
                        <th class="w5"></th>
                    </tr>
                    <tr>
                        <td class="tdCent"><label for="txtIdProvinciaBSP_Cat">(*)PROVINCIA </label></td>
                        <td class="tdCent"><label for="txtIdDistritoBSP_Cat">(*)DISTRITO </label></td>
                        <td class="tdCent"><label for="txtNumZonaBSP_Cat">(*)ZONA  </label></td>
                        <td class="tdCent"><label for="txtNumViaBSP_Cat">(*)V&Iacute;A </label></td>
                        <td class="tdCent"><label for="txtMznBSP_Cat">MANZANA </label></td>
                        <td class="tdCent"><label for="txtLoteBSP_Cat">LOTE </label></td>
                        <td class="tdCent"><label for="txtNumeroBSP_Cat">N&Uacute;MERO </label></td>
                    </tr>
                    <tr>
                        <td>
                            <input type="text"  id="txtIdProvinciaBSP_Cat"  name="txtIdProvinciaBSP_Cat" size="2" class="textUpper tdCent" tabindex="1"/>
                            <input type="text" id="txtDescProvinciaBSP_Cat"  readonly size="10"/>
                        </td>
                        <td>
                            <input type="text"  id="txtIdDistritoBSP_Cat"  name="txtIdDistritoBSP_Cat" size="2" class="textUpper tdCent" tabindex="2" />
                            <input type="text" id="txtDescDistritoBSP_Cat" readonly size="10" /></td>
                        </td>
                        <td>
                            <input type="text"  id="txtNumZonaBSP_Cat" name="txtIdZonaBSP_Cat"  maxlength="5" size="2" class="textUpper tdCent" tabindex="3" onkeydown="return permiteOnkeyDown(event, 'num_car')"  />
                            <input type="text"  id="txtTipoZonaBSP_Cat" name="txtTipoZonaBSP_Cat" readonly size="3" class="tdCent textUpper"/>
                            <input type="text"  id="txtDescZonaBSP_Cat" name="txtDescZonaBSP_Cat" readonly size="10"/>
                            <input type="hidden"  id="txtIdZonaBSP_Cat" name="txtIdZonaBSP_Cat" />
                        </td>
                        <td>
                            <input type="text"  id="txtNumViaBSP_Cat" name="txtIdViaBSP_Cat" maxlength="5" size="2" class="textUpper tdCent" tabindex="4" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                            <input type="text"  id="txtTipoViaBSP_Cat" name="txtTipoViaBSP_Cat"  readonly size="3" class="tdCent textUpper"/>
                            <input type="text"  id="txtDescViaBSP_Cat" name="txtDescViaBSP_Cat"  size="10" readonly />
                            <input type="hidden"  id="txtIdViaBSP_Cat" name="txtIdViaBSP_Cat"  />
                        </td>
                        <td>
                            <input type="text" id="txtMznBSP_Cat"  name="txtMznBSP_Cat" maxlength="5" size="5" tabindex="5"  onkeydown="return permiteOnkeyDown(event,'num_car')" class="textUpper tdCent"/>
                        </td>
                        <td>
                            <input type="text" id="txtLoteBSP_Cat" name="txtLoteBSP_Cat" maxlength="5" size="5" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" size="5" class="tdCent textUpper" tabindex="6"/>
                        </td>
                        <td>
                            <input type="text" id="txtNumeroBSP_Cat" name="txtNumeroBSP_Cat" maxlength="5" size="5" class="center tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="7"/>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="7" class="tdCent"><button type="button" id="btnBuscarPredioBSP_Cat" name="btnBuscarPredioBSP_Cat" tabindex="8">BUSCAR</button></td>
                    </tr>
                </table>
            </div>
            <br/>
            <div id="cat_buscarSuministroPorPredioPadre" >
                <hr><div id="mensajeBSP_Cat" class="mensaje">
                    <span class="lbinfo">INGRESE DIRECCI&Oacute;N</span>
                </div><hr>
                <form>
                    <table  class="w100 tdCent" cellspacing="5">
                        <thead>
                            <tr><th class="w40"></th><th class="w60"></th> </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <!--
                                <td class="tdCent tdTop">                                    
                                    <table class="w100" >
                                        <caption class="w100"> <div class="tdIzq"><strong> DIRECCI&Oacute;N DEL PREDIO</strong></div><hr></caption>
                                        <thead>
                                            <tr><th class="w30"></th><th class="w15"></th><th class="w10"></th><th class="w45"></th></tr>
                                        </thead>
                                        <tbody>
                                            <tr><td></td></tr>
                                            <tr>
                                                <td class="tdIzq"><label for="txtIdProvinciaBSP_Cat">(*)PROVINCIA </label></td>
                                                <td class="tdIzq"><input type="text"  id="txtIdProvinciaBSP_Cat"  name="txtIdProvinciaBSP_Cat" size="5" class="textUpper tdCent" tabindex="1"/> </td>
                                                <td colspan="2">
                                                    <input type="text" id="txtDescProvinciaBSP_Cat"  readonly="" class="w100"/></td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq"><label for="txtIdDistritoBSP_Cat">(*)DISTRITO </label></td>
                                                <td class="tdIzq"><input type="text"  id="txtIdDistritoBSP_Cat"  name="txtIdDistritoBSP_Cat" size="5" class="textUpper tdCent" tabindex="2" /> </td>
                                                <td colspan="2">
                                                    <input type="text" id="txtDescDistritoBSP_Cat" readonly="" class="w100" /></td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq"><label for="txtNumZonaBSP_Cat">(*)ZONA  </label></td>
                                                <td class="tdIzq"><input type="text"  id="txtNumZonaBSP_Cat" name="txtIdZonaBSP_Cat"  maxlength="5" size="5" class="textUpper tdCent" tabindex="3" onkeydown="return permiteOnkeyDown(event, 'num_car')"  /></td>
                                                <td><input type="text"  id="txtTipoZonaBSP_Cat" name="txtTipoZonaBSP_Cat" readonly   size="5" class="tdCent textUpper"/></td>
                                                <td>
                                                    <input type="text"  id="txtDescZonaBSP_Cat" name="txtDescZonaBSP_Cat" readonly class="w100"/>
                                                    <input type="hidden"  id="txtIdZonaBSP_Cat" name="txtIdZonaBSP_Cat" />
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq"><label for="txtNumViaBSP_Cat">(*)V&Iacute;A </label></td>
                                                <td class="tdIzq"><input type="text"  id="txtNumViaBSP_Cat" name="txtIdViaBSP_Cat" maxlength="5" size="5" class="textUpper tdCent" tabindex="4" onkeydown="return permiteOnkeyDown(event, 'num_car')" /></td>
                                                <td><input type="text"  id="txtTipoViaBSP_Cat" name="txtTipoViaBSP_Cat"  readonly size="5" class="tdCent textUpper"/></td>
                                                <td>
                                                    <input type="text"  id="txtDescViaBSP_Cat" name="txtDescViaBSP_Cat"  class="w100" readonly />
                                                    <input type="hidden"  id="txtIdViaBSP_Cat" name="txtIdViaBSP_Cat"  />
                                                </td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq"><label for="txtMznBSP_Cat">MANZANA </label></td>
                                                <td class="tdIzq"><input type="text" id="txtMznBSP_Cat"  name="txtMznBSP_Cat" maxlength="5" size="5" tabindex="5"  onkeydown="return permiteOnkeyDown(event,'num_car')" class="textUpper tdCent"/>
                                                </td><td colspan="2"></td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq"><label for="txtLoteBSP_Cat">LOTE </label></td>
                                                <td class="tdIzq"><input type="text" id="txtLoteBSP_Cat" name="txtLoteBSP_Cat" maxlength="5" size="5" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" size="5" class="tdCent textUpper" tabindex="6"/>
                                                </td><td colspan="2"></td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq"><label for="txtNumeroBSP_Cat">N&Uacute;MERO </label></td>
                                                <td class="tdIzq"><input type="text" id="txtNumeroBSP_Cat" name="txtNumeroBSP_Cat" maxlength="5" size="5" class="center tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" tabindex="7" >
                                                </td><td colspan="2"></td>
                                            </tr>
                                            <tr>
                                                <td colspan="4" class="tdCent">
                                                    <br>
                                                    <button type="button" id="btnBuscarPredioBSP_Cat" name="btnBuscarPredioBSP_Cat" tabindex="8">BUSCAR</button>
                                                </td>
                                            </tr>
                                        </tbody>
                                    </table>                                    
                                </td>
                                -->
                                <td class="tdTop" colspan="2">
                                    <div id="tablaPredioBSP_Cat" class="w100">                                            
                                    </div> 
                                </td>
                            </tr>
                            <tr><td><br></td></tr>
                            <tr>
                                <td class=" tdTop">
                                    <table class="w100 tdTop">
                                        <thead><tr><th class="w40"></th><th class="w55"></th></tr></thead>
                                        <tr><td colspan="2" align="left" ><strong>INFORMACI&Oacute;N DE PREDIO</strong><hr></td></tr>
                                        <tr><td></td></tr>
                                        <tr>
                                            <td class="tdIzq">C&Oacute;DIGO CATASTRAL</td>
                                            <td ><input type="text"  id="txtCodigoCatastral_Cat" class="txtLabel" align="left" disabled /></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">ESTADO DE PREDIO</td>
                                            <td ><input type="text"  id="txtEstadoPredio_Cat" class="txtLabel" align="left" disabled /></td>
                                        </tr>
                                    </table>
                                    <div id="divInfoConAgua">
                                        <table class="w100 tdTop">
                                            <thead><tr><th class="w40"></th><th class="w55"></th></tr></thead>
                                            <tr><td colspan="2" align="left" ><strong>INFORMACI&Oacute;N DE LA CONEXI&Oacute;N DE AGUA</strong><hr></td></tr>
                                            <tr><td></td></tr>
                                            <tr>
                                                <td class="tdIzq">SITUACI&Oacute;N</td>
                                                <td ><input type="text"  id="txtSituacionConagua_Cat" class="txtLabel" align="left" disabled /></td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq">DI&Aacute;METRO</td>
                                                <td ><input type="text"  id="txtDiametroConagua_Cat" class="txtLabel" align="left" disabled /></td>
                                            </tr>
                                        </table>
                                    </div>
                                    <div id="divInfoConDesague">
                                        <table class="w100 tdTop">
                                            <thead><tr><th class="w40"></th><th class="w55"></th></tr></thead>
                                            <tr><td colspan="2" align="left" ><strong>INFORMACI&Oacute;N DE LA CONEXI&Oacute;N DE DESAG&Uuml;E</strong><hr></td></tr>
                                            <tr><td></td></tr>
                                            <tr>
                                                <td class="tdIzq">SITUACI&Oacute;N</td>
                                                <td ><input type="text"  id="txtSituacionCodesa_Cat" class="txtLabel" align="left" disabled /></td>
                                            </tr>
                                            <tr>
                                                <td class="tdIzq">DI&Aacute;METRO</td>
                                                <td ><input type="text"  id="txtDiametroCodesa_Cat" class="txtLabel" align="left" disabled /></td>
                                            </tr>
                                        </table>
                                    </div>
                                </td>
                                <td class="tdTop">
                                    <table class="w100 tdTop ">
                                        <thead><tr><th class="w10"></th><th class="w30"></th><th class="w60"></th></tr></thead>
                                        <tr><td></td><td colspan="2" align="left" ><strong>INFORMACI&Oacute;N DE SUMINISTRO</strong><hr></td></tr>
                                        <tr><td></td></tr>
                                        <tr> 
                                            <td></td>
                                            <td class="tdIzq" >ESTADO DE SUMINISTRO</td>
                                            <td class="tdIzq" ><input type="text"  id="txtPoseeSuministro_Cat" class="txtLabel w50" align="left" disabled /></td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td class="tdIzq" >SUMINISTRO</td>
                                            <td class="tdIzq"><input type="text"  id="txtNumSuministro_Cat" class="w40 txtLabel" align="left" disabled /></td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td class="tdIzq" >TITULAR DE SUMINISTRO</td>
                                            <td class="tdIzq"><input type="text"  id="txtTitularSuministro_Cat" class="w100 txtLabel" align="left" disabled /></td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td class="tdIzq" >TIPO DE SUMINISTRO</td>
                                            <td class="tdIzq" ><input type="text"  id="txtTipoSuministro_Cat" class="w100 txtLabel" align="left" disabled /></td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td class="tdIzq" >TIPO DE SERVICIO</td>
                                            <td class="tdIzq"><input type="text"  id="txtTipoServicio_Cat" class="w40 txtLabel" align="left" disabled /></td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td class="tdIzq" >POSEE DEUDA</td>
                                            <td class="tdIzq"><input type="text"  id="txtPoseeDeuda_Cat" class="w20 txtLabel" align="left" disabled />
                                                S/<input type="text"  id="txtMontoDeuda_Cat" class="w40 txtLabel" align="left" disabled />
                                            </td>
                                        </tr>
                                         <tr>
                                            <td></td>
                                            <td class="tdIzq" >CATEGOR&Iacute;A</td>
                                            <td class="tdIzq"><input type="text"  id="txtCategoria_Cat" class="w100 txtLabel" align="left" disabled /></td>
                                        </tr>
                                    </table>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </form>
            </div>

        </div>
    </div>
</div> 
<script type="text/javascript">
    inicializar_cat_buscarSuministroPorPredio();
    $(document).ready(function(){
        after_ready_cat_buscarSuministroPorPredio(${listaProvincias},${usuarioProvincia},${usuarioDistrito},'${usuarioZonal}');        
    });
    
</script>
