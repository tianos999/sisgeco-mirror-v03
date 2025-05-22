<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="miDivAdminPredio">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR PREDIO</p>
            <div>
                <input type="radio" name="miRadiotipo" value="0"  checked id="rbtNumPredio" ><label for="rbtNumPredio"> BUSCAR POR N&deg; PREDIO</label>
                <input type="radio" name="miRadiotipo" value="1"  id="rbtCodCatastral" ><label for="rbtCodCatastral"> BUSCAR POR C&Oacute;DIGO CATASTRAL</label>
                <input type="radio" name="miRadiotipo" value="2" id="rbtDirecc" ><label for="rbtDirecc">BUSCAR POR DIRECCI&Oacute;N</label>
                <input type="radio" name="miRadiotipo" value="3" id="rbtSuministro" ><label for="rbtSuministro">BUSCAR POR SUMINISTRO</label>
            </div>
            <br/>
            <hr/><div id="mensajeAP_Cat" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE PREDIO</span></div> <hr/>
            <br />
            <table align="center" class="w100"><tr><td>
                        <div id="div_1_AP_Cat">
                            <table width="95%" align="center" cellspacing="5" id="tablaNumPredio">
                                <tr>
                                    <td colspan="2" class="tdCent">N&Uacute;MERO DE PREDIO &nbsp;
                                        <input type="text" id="txt_numPredioAP_Cat" name="txt_numPredioAP_Cat" title="Ingrese n&uacute;mero de predio" class="txtNADM tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" style="width:20%;text-transform: uppercase;"/>                        
                                        <input type="hidden" id="hdd_id_Provincia" name="hdd_id_Provincia" />
                                        <input type="hidden" id="hdd_id_Distrito" name="hdd_id_Distrito" />
                                        <input type="hidden"  id="idFlujo_AP_Cat" name="idFlujo_AP_Cat" value="${flowExecutionUrl}"  /> 
                                    </td>
                                </tr>               
                            </table>
                        </div>
                        <div id="div_2_AP_Cat">
                            <table width="95%" align="center"  id="tablaCodCastral">
                                <tbody> 
                                    <tr><td></td></tr>
                                    <tr>
                                        <td align="center"><label for="txt_idProvinciaAP_Cat">(*)PROVINCIA</label></td>
                                        <td align="center"><label for="txt_idDistritoAP_Cat">(*)DISTRITO</label></td>
                                        <td align="center"><label for="txt_idSectorAP_Cat">(*)SECTOR</label></td>
                                        <td align="center"><label for="txt_idManzanaAP_Cat">(*)MANZANA</label></td>
                                        <td align="center"><label for="txt_idLoteAP_Cat">LOTE</label></td>
                                        <td align="center"><label for="txt_idSubLoteAP_Cat">SUBLOTE</label></td>                            
                                    </tr>

                                    <tr>
                                        <td align="center"><input type="text" id="txt_idProvinciaAP_Cat" name="txt_idProvinciaAP_Cat" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car');"/> <input type="text" id="txt_descProvinciaAP_Cat" name="txt_descProvinciaAP_Cat" class="w65 tdCent" readonly/></td>
                                        <td align="center"><input type="text" id="txt_idDistritoAP_Cat" name="txt_idDistritoAP_Cat" size="3" maxlength="3" onkeypress="return (event, 'num_car');" class="tdCent "/>  <input type="text" id="txt_descDistritoAP_Cat" name="txt_descDistritoAP_Cat" readonly  class="w65 tdCent"  /></td>
                                        <td align="center"><input type="text" id="txt_idSectorAP_Cat" name="txt_idSectorAP_Cat" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/>  <input type="text" id="txt_descSectorAP_Cat" name="txt_descSectorAP_Cat" class="w65 tdCent" readonly /></td>
                                        <td align="center"><input type="text" id="txt_idManzanaAP_Cat" name="txt_idManzanaAP_Cat" size="3" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/> <input type="text" id="txt_descManzanaAP_Cat" name="txt_descManzanaAP_Cat" class="w65 tdCent" readonly/></td>
                                        <td align="center"><input type="text" id="txt_idLoteAP_Cat" name="txt_idLoteAP_Cat" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/>  </td>
                                        <td align="center"><input type="text" id="txt_idSubLoteAP_Cat" name="txt_idSubLoteAP_Cat" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/></td>                            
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
                        <div id="div_3_AP_Cat">
                            <table width="95%" align="center" cellspacing="5" id="tablaDireccion">
                                <tr>
                                    <td colspan="2" class="tdCent">DIRECCI&Oacute;N &nbsp;
                                        <input id="txt_direccionAP_Cat" name="txt_direccionAP_Cat" title="Ingrese Direcci&oacute;n" class="txtNADM" onkeydown="return permiteOnkeyDown(event,'num_car');" maxlength="100" style="width:60%;text-transform: uppercase;"/>                        
                                    </td>
                                </tr>               
                            </table>
                        </div>
                        
                        <div id="div_4_AP_Cat">
                            <table width="95%" align="center" cellspacing="5" id="tablaSuministro">
                                <tr>
                                    <td colspan="2" class="tdCent">N&deg; DE SUMINISTRO &nbsp;
                                        <input id="txt_suministroAP_Cat" name="txt_suministroAP_Cat" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num_car');" maxlength="9" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                                    </td>
                                </tr>               
                            </table>
                        </div>

                        <div align="center">
                            <button type="button" id="btn_buscarPredio_AP_Cat" name="btn_buscarPredio_AP_Cat">BUSCAR</button>
                        </div>
                    </td>
                </tr>  
            </table>           
            <br />
            <br />
            <div id="id_tabla_Predios_AP_Cat" >

            </div>

        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_administrarPredio(${listaProvinciasPredio},'${usuarioProvincia}','${usuarioDistrito}');    
    $(document).ready(function(){
        after_ready_cat_administrarPredio();        
    }); 
</script>
