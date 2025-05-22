<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="div_mantenimientoClienteDetalleCat">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMCD_CAT">MANTENIMIENTO CLIENTE DETALLE</p>
            <hr /><div id="mensajeMCD_Cat"  class="mensaje"><span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span> </div><hr />
            <form id="formMCD_Cat">
                <table class="w95" cellspacing="5">
                    <thead>
                        <tr><th class="w10"></th><th class="w25"></th><th class="w10"></th><th class="w25"></th><th class="w10"></th><th class="w20"></th></tr>
                    </thead>
                    <tbody>
                        <tr><td colspan="6"><div><b>DATOS DEL CLIENTE</b><hr /></div></td></tr>
                        <tr><td></td></tr>
                        <tr>
                            <td class="tdIzq"><label for="txtIdTipoDocMCD_Cat">(*)TIPO DOC.</label></td>
                            <td><input type="text" id="txtIdTipoDocMCD_Cat" name="txtIdTipoDocMCD_Cat" class="w25 textUpper tdCent" disabled />
                                <input type="text" id="txtDescTipoDocMCD_Cat" name="txtDescTipoDocMCD_Cat"  class="w65 textUpper" readonly /></td>
                            <td class="tdIzq"> <label for="txtDocMCD_Cat">(*)NUM. DOC.</label></td>
                            <td><input type="text" id="txtDocMCD_Cat" name="txtDocMCD_Cat" class="w95 tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" disabled /> </td>
                            <td colspan="2"><button type="button" id="btnVerificarClienteMCD_Cat" name="btnVerificarClienteMCD_Cat">BUSCAR</button>
                                <button type="button" id="btnNuevoClienteMCD_Cat" name="btnNuevoClienteMCD_Cat">NUEVO</button></td>
                        </tr>                                
                        <tr id="trClienteNaturalMCD_Cat">
                            <td class="tdIzq"><label for="txtNombresMCD_Cat">(*)NOMBRES</label> </td>
                            <td ><input type="text" id="txtNombresMCD_Cat" name="txtNombresMCD_Cat" maxlength="50" class="w95 textUpper rstClienteMCD_Cat" onkeypress="return permiteOnkeyPress(event, 'car')" /></td>
                            <td class="tdIzq"> <label for="txtApePatMCD_Cat">(*)APE. PAT.</label> </td>
                            <td><input type="text" id="txtApePatMCD_Cat" name="txtApePatMCD_Cat" maxlength="20" class="w95 textUpper rstClienteMCD_Cat" onkeypress="return permiteOnkeyPress(event, 'car')" /> </td>
                            <td class="tdIzq"> <label for="txtApeMatMCD_Cat">(*)APE. MAT.</label>  </td>
                            <td><input type="text" id="txtApeMatMCD_Cat" name="txtApeMatMCD_Cat" maxlength="20" class="w100 textUpper rstClienteMCD_Cat" onkeypress="return permiteOnkeyPress(event, 'car')" /> </td>
                        </tr>
                        <tr id="trClienteRUCMCD_Cat"  style="display:none">
                            <td class="tdIzq"><label for="txtRazSocialMCD_Cat">(*)RAZ. SOCIAL</label></td>
                            <td colspan="3" class="tdIzq"><input type="text" id="txtRazSocialMCD_Cat" name="txtRazSocialMCD_Cat" maxlength="50" style="width:98%" class="textUpper rstClienteMCD_Cat" onkeypress="return permiteOnkeyPress(event, 'num_car')" />  </td>
                            <td colspan="2"></td>
                        </tr>
                        <tr>
                            <td class="tdIzq"><label for="txtTelMCD_Cat">TELF. FIJO</label></td>
                            <td class="tdIzq"><input type="text" id="txtTelFijoMCD_Cat" name="txtTelFijoMCD_Cat" maxlength="10" class="w95 rstClienteMCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num')"> </td>
                            <td class="tdIzq"><label for="txtTelCellMCD_Cat">CELULAR</label> </td>
                            <td class="tdIzq"> <input type="text" id="txtTelCellMCD_Cat" name="txtTelCellMCD_Cat" maxlength="10" class="w95 rstClienteMCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" /> </td>
                            <td colspan="2"></td>
                        </tr>
                        <tr>
                            <td class="tdIzq"><label> E-MAIL</label></td>
                            <td colspan="3"><input type="text" id="txtMailMCD_Cat" name="txtMailMCD_Cat" maxlength="70" class="rstClienteMCD_Cat textUpper"  style="width:98%" /> </td>
                            <td colspan="2"></td>
                        </tr>
                        <tr><td><br /></td> </tr>
                        <tr><td colspan="6">
                                <input type='checkbox'  id="chkRecbirEnCorreoMCD_Cat"  class="rstClienteMCD_Cat" />
                                <label for="chkRecbirEnCorreoMCD_Cat">RECIBIR EN CORREO</label>
                                &nbsp;
                                <input type='checkbox' id="chkDescuentoPlanillaMCD_Cat"  class="rstClienteMCD_Cat" />
                                <label for="chkDescuentoPlanillaMCD_Cat">DESCUENTO PLANILLA</label>
                            </td></tr>
                    </tbody>
                </table>
            </form>
            <table class="w95" cellspacing="5">
                <thead>
                    <tr><th width="10%"></th><th width="40%"></th><th width="10%"></th><th width="10%"></th><th width="10%"></th><th width="20%"></th></tr>
                </thead>
                <tbody>
                    <tr><td colspan="6"><div><b>DATOS DE LA DIRECCI&Oacute;N DEL CLIENTE </b><hr /></div></td></tr>
                    <tr><td colspan="6"></td></tr>
                    <tr>
                        <td class="tdIzq"><label for="txtIdProvinciaMCD_Cat" >(*)PROVINCIA</label></td>
                        <td ><input type="text" id="txtIdProvinciaMCD_Cat" name="txtIdProvinciaMCD_Cat" size="5" class="tdCent textUpper rstClienteMCD_Cat" >
                            <input type="text" id="txtDescProvinciaMCD_Cat" name="txtDescProvinciaMCD_Cat" class="w75 textUpper rstClienteMCD_Cat"readonly>
                        </td>
                        <td class="tdIzq"><label for="txtMznMCD_Cat">MANZANA</label></td>
                        <td class="tdIzq"><input type="text" id="txtMznMCD_Cat" list="datalistManzanasMuniMCD_Cat" name="txtMznMCD_Cat" maxlength="6" class="w80 textUpper rstClienteMCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" />  </td>
                        <td class="tdIzq tdMid">REFERENCIA </td>                                            
                        <td class="tdIzq tdTop" rowspan="3">
                            <textarea rows="3" id="txtRefDirMCD_Cat" name="txtRefDirMCD_Cat" class="textUpper rstClienteMCD_Cat" ></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdIzq"><label for="txtIdDistritoMCD_Cat" >(*)DISTRITO</label></td>
                        <td ><input type="text" id="txtIdDistritoMCD_Cat" name="txtIdDistritoMCD_Cat" size="5" class="tdCent textUpper rstClienteMCD_Cat" />
                            <input type="text" id="txtDescDistritoMCD_Cat" name="txtDescDistritoMCD_Cat" class="w75 textUpper rstClienteMCD_Cat" readonly /></td>
                        <td class="tdIzq"><label for="txtLoteMCD_Cat">LOTE</label></td>
                        <td class="tdIzq"> <input type="text" id="txtLoteMCD_Cat" name="txtLoteMCD_Cat" maxlength="6" class="w80 textUpper rstClienteMCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" /></td>  
                        <td colspan="2"></td>
                    </tr>
                    <tr>
                        <td class="tdIzq"><label for="txtNumZonaMCD_Cat">(*)ZONA</label></td>
                        <td><input type="text" id="txtNumZonaMCD_Cat" size="5" name="txtNumZonaMCD_Cat" class="textUpper tdCent rstClienteMCD_Cat" />
                            <input type="text" id="txtTipoZonaMCD_Cat"   name="txtTipoZonaMCD_Cat" size="4" class="tdCent textUpper rstClienteMCD_Cat" readonly>
                            <input type="text" id="txtDescZonaMCD_Cat" name="txtDescZonaMCD_Cat" class="w60 textUpper rstClienteMCD_Cat" readonly>
                        </td>
                        <td class="tdIzq"><label for="txtNumeroMCD_Cat">N&Uacute;MERO</label></td>
                        <td class="tdIzq"><input type="text" id="txtNumeroMCD_Cat" name="txtNumeroMCD_Cat" maxlength="6" class="w80 rstClienteMCD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" />  </td>                                                                      
                        <td colspan="2"></td>
                    </tr>
                    <tr>
                        <td class="tdIzq"><label for="txtNumViaMCD_Cat">(*)V&Iacute;A</label></td>
                        <td><input type="text" id="txtNumViaMCD_Cat" name="txtNumViaMCD_Cat" size="5" class="textUpper tdCent rstClienteMCD_Cat"> 
                            <input type="text" id="txtTipoViaMCD_Cat" name="txtTipoViaMCD_Cat" size="4" class="rstClienteMCD_Cat tdCent" readonly>
                            <input type="text" id="txtDescViaMCD_Cat" name="txtDescViaMCD_Cat" class="w60 rstClienteMCD_Cat" readonly>
                        </td>
                        <td class="tdIzq"><label for="txtDepartamentoMCD_Cat">DEP.</label></td>
                        <td class="tdIzq"><input type="text" id="txtDepartamentoMCD_Cat" name="txtDepartamentoMCD_Cat" maxlength="6" class="w80 rstClienteMCD_Cat textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" />  </td>                                                                      
                    </tr>  
                    <tr>
                        <td class="tdIzq"><label for="txtDirMCD_Cat" />(*)DIRECCI&Oacute;N</label></td>
                        <td colspan="3" class="tdIzq"><input type="text" id="txtDirMCD_Cat" name="txtDirMCD_Cat" class="w100 textUpper rstClienteMCD_Cat" readonly />  </td>                                                                        
                        <td class="tdIzq" colspan="2"><button type="button" id="btnAceptarDirMCD_Cat" name="btnAceptarDirMCD_Cat">ACEPTA DIRECCI&Oacute;N</button></td>
                    </tr>
                </tbody>
            </table>
            <table class="w95" cellspacing="5">
                <thead>
                    <tr><th width="10%"></th><th width="40%"></th><th width="10%"></th><th width="10%"></th><th width="10%"></th><th width="20%"></th></tr>
                </thead>
                <tbody>
                    <tr><td colspan="6"><div><b>DATOS ADICIONALES </b><hr /></div></td></tr>
                    <tr><td colspan="6"></td></tr>
                    <tr>
                        <td class="tdIzq tdTop">OBSERVACION </td>                                            
                        <td class="tdIzq tdTop" rowspan="3">
                            <textarea rows="3" id="txtObservacionMCD_Cat" name="txtObservacionMCD_Cat" class="textUpper rstClienteMCD_Cat" cols="71"></textarea>
                        </td>
                    </tr>                    
                </tbody>
            </table>
            <br/>
            <table class="w95">
<!--                <tr><td align="left"><p><span class="lbinfo">(*) CAMPOS OBLIGATORIOS</span></p></td></tr>-->
                <tr><td align="center" >
                        <button type="button" id="btnGuardarMCD_Cat" name="btnGuardarMCD_Cat" >GUARDAR</button>
                        <button type="button" id="btnRegresarMCD_Cat" name="btnRegresarMCD_Cat" >REGRESAR</button>
                        <input type="hidden" name="idFlujoMC_Cat" id="idFlujoMC_Cat" value="${flowExecutionUrl}" />
                        <input type="hidden" name="hddIsNuevoMCD_Cat" id="hddIsNuevoMCD_Cat" value="${isNuevo}" />
                        <input type="hidden" name="hddTipoDocMCD_Cat" id="hddTipoDocMCD_Cat" value="${tipoDoc}" />
                        <datalist id="datalistManzanasMuniMCD_Cat"></datalist>
                    </td></tr>

            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarClienteMCD_Cat">
</div>
<script type="text/javascript">
    inicializar_cat_mantenimientoClienteDetalle();
    $(document).ready(function(){
        after_ready_cat_mantenimientoClienteDetalle(${listaTipoDocumentoCliente},${listaProvincias},'${usuarioDistrito}','${idCliente}','${tipoDoc}', ${listaManzanaMunicipal});
    });
</script>
