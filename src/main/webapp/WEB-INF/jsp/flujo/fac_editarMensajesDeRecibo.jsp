<%-- 
    Document   : fac_editarMensajesDeRecibo
    Created on : 12/03/2012, 10:50:30 AM
    Author     : jacosta
--%>
<div id="miDivMensajesRecibo">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MENSAJES DE RECIBO FACTURACI&Oacute;N</p>
            <table class="w100" >
                <tr><td align="center">                 
                        <input type="radio" name="miRadioCritBusqMensRec" value="0"  checked id="rbtNumInscrip_emr" ><label for="rbtNumInscrip_emr"> BUSCAR POR SUMINISTRO</label>
                        <input type="radio" name="miRadioCritBusqMensRec" value="1"  id="rbtCodCatastral_emr" ><label for="rbtCodCatastral_emr"> BUSCAR POR C&Oacute;DIGO CATASTRAL</label>
                        <input type="radio" name="miRadioCritBusqMensRec" value="2" id="rbtRangoCodCatastral_emr" ><label for="rbtRangoCodCatastral_emr">BUSCAR POR RANGO C&Oacute;DIGO CATASTRAL</label>
                        <input type="radio" name="miRadioCritBusqMensRec" value="3" id="rbtZona_emr" ><label for="rbtZona_emr">BUSCAR POR ZONA</label>
                    </td></tr>
                <tr><td><br/></td></tr>                
            </table>

            <hr><div id="mensajeEMR_Fact" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div> <hr>
            <table border="0">
                <thead>
                    <tr>
                        <th class="w100" ></th>                        
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>
                            <table class="w100" align="center">
                                <body>
                                    <tr>
                                        <td>(*)PERIODO</td>
                                        <td>
                                            MES
                                            <input type="text" id="txtMesEMR_Fact" name="txtMesEMR_Fact"  value="" maxlength="3" size="3"  class="w20 tdCent"/>
                                            A&Ntilde;O
                                            <input type="text" id="txtAnioEMR_Fact" name="txtAnioEMR_Fact" value="" maxlength="4" size="4" class="w20 tdCent"/>
                                        </td>
                                    </tr>
                                </body>
                            </table>
                        </td>
                    </tr>                                    
                    <tr>
                        <td></td>
                    </tr>
                    <tr>
                        <td class="tdDer tdTop">
                            <div id="div_1_EMR_Fact" class="tdDer">
                                SUMINISTRO &nbsp;
                                <input type="text" id="txt_numInscripcionEMR_Fact" name="txt_numInscripcionEMR_Fact" title="INGRESE SUMINISTRO" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                            </div>
                            <div id="div_2_EMR_Fact">
                                <table class="w100" align="center"  id="tablaBusqCodCastral">                                    
                                    <tbody>                                        
                                        <tr>
                                            <td></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">(*)PROVINCIA</td>
                                            <td class="tdCent">
                                                <input type="text" id="txt_idProvinciaEMR_Fact" name="txt_idProvinciaEMR_Fact" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/> 
                                                <input type="text" id="txt_descProvinciaEMR_Fact" name="txt_descProvinciaEMR_Fact"  class="w50 tdCent" readonly/>
                                            </td>
                                            <td width="2%" rowspan="11"></td>
                                            <td width="2%" rowspan="3" class="tdCent" style="border-left: 2px solid blue;"></td>
                                            <td class="tdIzq busq_1_2_EMR_Fact" id="lblSectorEMR_Fact">SECTOR</td>
                                            <td class="busq_1_2_EMR_Fact">
                                                <input type="text" id="txt_idSectorEMR_Fact" name="txt_idSectorEMR_Fact" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clasCajasCodCatastral"/>
                                                <input type="text" id="txt_descSectorEMR_Fact" name="txt_descSectorEMR_Fact"  readonly class="w65 tdCent clasCajasCodCatastral"/>
                                            </td>
                                            <td class="tdIzq op_3_xZona_EMR_Fact">ZONA</td>
                                            <td class="op_3_xZona_EMR_Fact" colspan="4">
                                                <table cellspacing="2">
                                                    <body>
                                                    <tr>
                                                        <td>
                                                            <input type="text" id="txtNumZonaEMR_Fact" name="txtNumZonaEMR_Fact" maxlength="3" size="4" class="tdCent textUpper clasCajasEMR_Fact"  >
                                                        </td>
                                                        <td>
                                                            <input type="text" id="txtTipoZonaEMR_Fact" name="txtTipoZonaEMR_Fact" maxlength="3" size="4" class="textUpper clasCajasEMR_Fact" readonly >
                                                        </td>
                                                        <td>
                                                            <input type="text" id="txtDescZonaEMR_Fact" name="txtDescZonaEMR_Fact" maxlength="30" size="30" class="textUpper clasCajasEMR_Fact" readonly >
                                                        </td>
                                                    </tr>
                                                    </body>
                                                </table>
                                                
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">(*)DISTRITO</td>
                                            <td class="tdCent">
                                                <input type="text" id="txt_idDistritoEMR_Fact" name="txt_idDistritoEMR_Fact" size="3" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent"/>  
                                                <input type="text" id="txt_descDistritoEMR_Fact" name="txt_descDistritoEMR_Fact"  readonly  class="w50 tdCent"/>                                                
                                            </td>
                                            <td class="tdIzq busq_1_2_EMR_Fact " id="lblManzanaEMR_Fact">MANZANA</td>
                                            <td class="busq_1_2_EMR_Fact">
                                                <input type="text" id="txt_idManzanaEMR_Fact" name="txt_idManzanaEMR_Fact" size="3" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clasCajasCodCatastral"/> 
                                                <input type="text" id="txt_descManzanaEMR_Fact" name="txt_descManzanaEMR_Fact" readonly class="w65 tdCent clasCajasCodCatastral"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">(*)CICLO</td>
                                            <td class="tdCent">
                                                <input type="text" name="txtIdCicloEMR_Fact" id="txtIdCicloEMR_Fact" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                                <input type="text" name="txtDescCicloEMR_Fact" id="txtDescCicloEMR_Fact"  class="w50 tdCent textUpper" size="10"  readonly />                                                
                                            </td>
                                            <td class="tdIzq busq_1_2_EMR_Fact" id="lblLoteEMR_Fact">LOTE</td>
                                            <td class="tdIzq busq_1_2_EMR_Fact">
                                                <input type="text" id="txt_idLoteEMR_Fact" name="txt_idLoteEMR_Fact" size="5" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clasCajasCodCatastral"/>&nbsp;&nbsp;
                                                <label for="txt_idLoteEMRango_Fact" id="lbl_idLoteRngEMR_Fact"> LOTE F</label>&nbsp;&nbsp;
                                                <input type="text" id="txt_idLoteEMRango_Fact" name="txt_idLoteEMRango_Fact" size="5" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clasCajasCodCatastralRango"/>
                                            </td>                                            
                                        </tr>
                                    </tbody>
                                </table>
                            </div> 
                        </td>                        
                    </tr>
                    <tr>
                        <td class="tdDer tdBot">
                            <button type="button" id="btn_buscarRecibosEditarMensaje_EMR_Fact" name="btn_buscarRecibosEditarMensaje_EMR_Fact">BUSCAR</button>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br />
            <div id="tablaEditarMensajesRecibosFacturacion_fac" >                
            </div>
            <br/>
            <table border="0" id="tablaCajaMensajesEMR_fac" align="center">
                <thead>
                    <tr>
                        <th width="25%"></th>
                        <th width="75%"></th> 
                    </tr>                
                </thead>
                <tbody>
                    <tr>
                        <td><label for="txaMensajeBasicoEMR_fac">MENSAJE BASICO</label>
                        </td>
                        <td>
                            <textarea id="txaMensajeBasicoEMR_fac" name="txaMensajeBasicoEMR_fac" rows="2" cols="50" maxlength ="100" class="textUpper clasTextArea_fac_EMR" onkeydown="return permiteOnkeyDown(event,'num_car');" tabindex="17"  ></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td><label for="txaMensajeAvisoEMR_fac">MENSAJE AVISO</label>
                        </td>
                        <td>
                            <textarea id="txaMensajeAvisoEMR_fac" name="txaMensajeAvisoEMR_fac" rows="2" cols="50" maxlength ="100" class="textUpper clasTextArea_fac_EMR" onkeydown="return permiteOnkeyDown(event,'num_car');" tabindex="17"  ></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td><label for="txaMensajeEspecialEMR_fac">MENSAJE ESPECIAL</label>
                        </td>
                        <td>
                            <textarea id="txaMensajeEspecialEMR_fac" name="txaMensajeEspecialEMR_fac" rows="2" cols="50" maxlength ="100" class="textUpper clasTextArea_fac_EMR" onkeydown="return permiteOnkeyDown(event,'num_car');" tabindex="17"  ></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td><label for="txaMensajeDirigidoEMR_fac">MENSAJE DIRIGIDO</label>
                        </td>
                        <td>
                            <textarea id="txaMensajeDirigidoEMR_fac" name="txaMensajeDirigidoEMR_fac" rows="2" cols="50" maxlength ="100" class="textUpper clasTextArea_fac_EMR" onkeydown="return permiteOnkeyDown(event,'num_car');" tabindex="17"  ></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2" align="right">
                            <button type="button" id="btn_guardarMensajes_EMR_Fact" name="btn_guardarMensajes_EMR_Fact">GUARDAR</button>
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <div id="dialog_editarMensajesDeRecibo_fac"></div>
    <input type="hidden" id="hdd_id_ProvinciaEMR_Fact" name="hdd_id_ProvinciaEMR_Fact" />
    <input type="hidden" id="hdd_id_DistritoEMR_Fact" name="hdd_id_DistritoEMR_Fact" />
    <input type="hidden" id="txtHPeriodoMesEMR_Fact" name="txtHPeriodoMesEMR_Fact"/>
    <input type="hidden" id="txtHPeriodoAnioEMR_Fact" name="txtHPeriodoAnioEMR_Fact"/>
    <input type="hidden"  id="idFlujo_EMR_Fact" name="idFlujo_EMR_Fact" value="${flowExecutionUrl}"  />
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };  
        var listaProvincias = ${listaProvincias};
        var provinciaUsuario = ${usuarioProvincia};
        var distritoUsuario = ${usuarioDistrito};
        inicia_fac_editarMensajesDeRecibo(listaProvincias,provinciaUsuario,distritoUsuario,objPeriodo);
    });
    
</script>