<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="cat_registrarUniFamiliarDatSum">
    <form ID="formRSP_Cat">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE PREDIO</p>        
                <hr><div class="mensaje" id="mensajeRSP_Cat"><span class='lbinfo'>INGRESE EL SUBLOTE DEL PREDIO Y VERIFIQUE DISPONIBILIDAD</span></div><hr />
                <br />
                <table class="w95">
                    <tr><td> 
                            <div align="center">
                                <div align="left"><strong>DATOS B&Aacute;SICOS DEL PREDIO</strong></div><hr/>
                                <table class="w100" align="left" cellspacing="5">
                                    <thead><tr><th style="width: 13%"></th><th style="width: 13%"></th><th style="width: 13%"></th><th style="width: 13%"></th>
                                            <th style="width: 13%"></th><th style="width: 13%"></th><th style="width: 17%"></th><th style="width: 5%"></th></tr></thead>
                                    <tbody>
                                        <tr>
                                            <td align="center">(*)PROVINCIA </td>
                                            <td align="center">(*)DISTRITO </td>
                                            <td align="center">(*)SECTOR </td>
                                            <td align="center">(*)MANZANA </td>
                                            <td align="center">(*)LOTE </td>
                                            <td align="center">(*)SUBLOTE </td>
                                            <td align="center"></td>
                                            <td align="center"></td>
                                        </tr>
                                        <tr>
                                            <td align="center"><input type="text" id="txtProvinciaRSP_Cat" name="txtProvinciaRSP_Cat" value="<c:out value="${predioRSP.idProvincia}"></c:out>" size="4" maxlength="3" disabled class="tdCent"/></td>
                                            <td align="center"><input type="text" id="txtDistritoRSP_Cat" name="txtDistritoRSP_Cat" value="<c:out value="${predioRSP.idDistrito}"></c:out>" size="4" maxlength="3" disabled class="tdCent"/></td>
                                            <td align="center"><input type="text" id="txtSectorRSP_Cat" name="txtSectorRSP_Cat" value="<c:out value="${predioRSP.idSectorComercial}"></c:out>" size="4" maxlength="3" disabled class="tdCent"/></td>
                                            <td align="center"><input type="text" id="txtManzanaRSP_Cat" name="txtManzanaRSP_Cat" value="<c:out value="${predioRSP.idManzana}"></c:out>" size="6" maxlength="5" disabled class="tdCent"/></td>
                                            <td align="center"><input type="text" id="txtLoteRSP_Cat" name="txtLoteRSP_Cat" value="<c:out value="${predioRSP.lote}"></c:out>" size="6" maxlength="5" disabled class="tdCent"/></td>
                                            <td align="center"><input type="text" id="txtSubLoteRSP_Cat" name="txtSubLoteRSP_Cat" size="6" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"/></td>                      
                                            <td><input type="button" id="btnVerificarRSP_Cat" name="btnVerificarRSP_Cat" value="VERIFICAR" class="w100"/></td>                        
                                            <td align="center">                                    
                                            </td>
                                        </tr>                            
                                    </tbody>
                                </table> 
                                <table class="w100" align="left" cellspacing="5">  
                                    <thead>
                                        <tr>
                                            <th class="w40"></th><th class="w50"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td>(*)ESTADO PREDIO&nbsp;&nbsp;&nbsp;&nbsp;
                                                <input type="text" id="txtIdEstadoPredioRSP_Cat" name="txtIdEstadoPredioRSP_Cat" size="4" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="tdCent textUpper blockRSP_Cat"/>
                                                <input type="text" id="txtDescEstadoPredioRSP_Cat" name="txtDescEstadoPredioRSP_Cat" readonly size="20"/>
                                            </td>
                                            <td>(*)TIPO CONSTRUCCI&Oacute;N&nbsp;&nbsp;&nbsp;&nbsp;
                                                <input type="text" id="txtIdTipoConstRSP_Cat" name="txtIdTipoConstRSP_Cat" maxlength="5" size="4" class="tdCent textUpper blockRSP_Cat"/>
                                                <input type="text" id="txtDescTipoConstRSP_Cat" name="txtDescTipoConstRSP_Cat" maxlength="" size="20" readonly class=""/>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>          
                            </div> 
                        </td></tr>
                    <tr><td><br /></td></tr>
                    <tr><td>
                            <div  align="center">
                                <div align="left"><strong>DIRECCI&Oacute;N DEL PREDIO</strong></div><hr/>
                                <table class="w100" cellspacing="3"> 
                                    <thead>
                                        <tr>
                                            <th width="10%"></th><th width="35%"></th><th width="10%"></th><th width="10%"></th><th width="12%"></th><th width="23%"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td>(*)ZONA</td>
                                            <td>
                                                <input type="text" id="txtNumZonaDirRSP_Cat"  name="txtNumZonaDirRSP_Cat"  disabled value="<c:out value="${predioRSP.numZona}"></c:out>" class="w15 tdCent textUpper" maxlength="8"/>
                                                <input type="text" id="txtTipoZonaDirRSP_Cat" name="txtTipoZonaDirRSP_Cat" disabled value="<c:out value="${predioRSP.idTipoZonaT}"></c:out>" class="w10 textUpper"/>
                                                <input type="text" id="txtDescZonaDirRSP_Cat" name="txtDescZonaDirRSP_Cat" disabled value="<c:out value="${predioRSP.descripcionZona}"></c:out>" class="w60 textUpper"/>
                                            </td>
                                            <td>(*)LOTE</td>
                                            <td>
                                                <input type="text" id="txtLoteDirRSP_Cat" name="txtLoteDirRSP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" disabled value="<c:out value="${predioRSP.loteD}"></c:out>" class="w80"/>
                                            </td>
                                            <td>(*)DEPARTAMENTO</td>
                                            <td>
                                                <input type="text" id="txtDepartamentoDirRSP_Cat" name="txtDepartamentoDirRSP_Cat" maxlength="3" class="w20 textUpper blockRSP_Cat"/>                                    
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>(*)V&Iacute;A</td>
                                            <td>
                                                <input type="text" id="txtNumViaDirRSP_Cat"  name="txtNumViaDirRSP_Cat"   disabled value="<c:out value="${predioRSP.numVia}"></c:out>" class="w15 tdCent textUpper"/>
                                                <input type="text" id="txtTipoViaDirRSP_Cat" name="txtTipoViaDirRSP_Cat"  disabled value="<c:out value="${predioRSP.idTipoViaT}"></c:out>" class="w10 textUpper"/>
                                                <input type="text" id="txtDescViaDirRSP_Cat" name="txtDescViaDirRSP_Cat"  disabled value="<c:out value="${predioRSP.descripcionVia}"></c:out>" class="w60 textUpper"/>                              
                                            </td>
                                            <td>(*)N&Uacute;MERO </td>
                                            <td>
                                                <input type="text" id="txtNumeroDirRSP_Cat" name="txtNumeroDirRSP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" disabled value="<c:out value="${predioRSP.numeroMunicipal}"></c:out>" maxlength="6"  class="w80 "/>
                                            </td>                            
                                            <td rowspan="2" valign="middle">
                                                REFERENCIA: 
                                            </td>
                                            <td rowspan="2" valign="top">
                                                <textarea cols="0"  rows="2" id="txtRefDirRSP_Cat" name="txtRefDirRSP_Cat" onkeypress="return permite(event, 'num_car');" class="w90 textUpper blockRSP_Cat"></textarea>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>(*)MANZANA: </td>
                                            <td>
                                                <input type="text" id="txtMznDirRSP_Cat" name="txtMznDirRSP_Cat" maxlength="5" disabled value="<c:out value="${predioRSP.manzana}" default=""></c:out>" class="w30 textUpper "/>
                                            </td>
                                            <td>PISO </td>
                                            <td>
                                                <input type="text" id="txtPisoDirRSP_Cat" name="txtPisoDirRSP_Cat" onkeypress="return permite(event, 'num');" value="1" class="w80 blockRSP_Cat" />
                                            </td>                                
                                        </tr>
                                        <tr><td class="tdIzq">(*)DIRECCI&Oacute;N </td> 
                                            <td colspan="4"> <input type="text" id="txtDireccionRSP_Cat" class="blockRSP_Cat w100" value="<c:out value="${predioRSP.direccion}"></c:out>" name="txtDireccionRSP_Cat" maxlength="100"  readonly /></td>
                                            <td>   <button type="button" id="btnAceptarDireccionRSP_Cat" name="btnAceptarDireccionRSP_Cat" class="blockRSP_Cat">ACEPTA DIRECCI&Oacute;N</button>    </td>
                                        </tr>
                                    </tbody>
                                </table>
                                <div>

                                </div>
                            </div>  
                        </td></tr>
                    <tr><td><br /></td></tr>
                    <tr><td>   
                            <div  align="center">
                                <div align="left"><strong>TITULAR DEL PREDIO</strong></div><hr/>
                                <table class="w100" align="center" cellspacing="3">
                                    <thead>
                                        <tr>
                                            <th class="w10"></th><th class="w5"></th><th class="w20"></th><th class="w10"></th>
                                            <th class="w20"></th><th class="w10"></th><th class="w20"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq">
                                                <label for="txtIdTipoDocTPRSP_Cat">(*)TIPO DOC.</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtIdTipoDocTPRSP_Cat" name="txtIdTipoDocTPRSP_Cat" class="w90 tdCent textUpper blockClienteRSP_Cat" >
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescTipoDocTPRSP_Cat" name="txtDescTipoDocTPRSP_Cat"  class="w100 textUpper blockClienteRSP_Cat" readonly>
                                            </td>
                                            <td class="tdDer">
                                                <label for="txtDocTPRSP_Cat">(*)NUM. DOC.</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDocTPRSP_Cat" name="txtDocTPRSP_Cat" class="w100 tdCent blockClienteRSP_Cat" onkeydown="return permiteOnkeyDown(event, 'num')">
                                            </td>
                                            <td  class="tdDer">
                                                <input type="button" id="btnBuscarClienteRSP_Cat" name="btnBuscarClienteRSP_Cat" value="BUSCAR" class="w95 blockRSP_Cat"/>
                                            </td><td></td>
                                        </tr>                                
                                        <tr>
                                            <td class="tdIzq">
                                                <label for="txtNombresTPRSP_Cat">(*)NOMBRES</label>
                                            </td>
                                            <td colspan="2">
                                                <input type="text" id="txtNombresTPRSP_Cat" name="txtNombresTPRSP_Cat" maxlength="50" class="w100 textUpper blockCliRSP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')">
                                            </td>
                                            <td class="tdDer">
                                                <label for="txtApePatTPRSP_Cat">(*)APE. PAT.</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtApePatTPRSP_Cat" name="txtApePatTPRSP_Cat" maxlength="20" class="w100 textUpper blockCliRSP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')">
                                            </td>
                                            <td class="tdDer">
                                                <label for="txtApeMatTPRSP_Cat">(*)APE. MAT.</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtApeMatTPRSP_Cat" name="txtApeMatTPRSP_Cat" maxlength="20" class="w100 textUpper blockCliRSP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')">
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">
                                                <label for="txtRazSocialTPRSP_Cat">(*)RAZ SOCIAL</label>
                                            </td>
                                            <td colspan="6" class="tdIzq">
                                                <input type="text" id="txtRazSocialTPRSP_Cat" name="txtRazSocialTPRSP_Cat" maxlength="50" class="w100 textUpper blockCliRSP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')">
                                            </td>                            
                                        </tr>                        
                                    </tbody>
                                </table>                
                            </div>
                        </td></tr>
                </table>
                <p>&nbsp;</p>
                <div class="w90" align="left">  <span class="lbinfo">(*) CAMPOS OBLIGATORIOS</span> </div>

                <br/>
                <div class="w90" align="center">
                    <button type="button" id="btnSiguienteRSP_Cat" name="btnSiguienteRSP_Cat" class="blockRSP_Cat">SIGUIENTE</button>&nbsp;
                    <button type="button" id="btnCancelarRSP_Cat" name="btnCancelarRSP_Cat" >REGRESAR</button>
                </div>
            </div>
            <div>                
                <input type="hidden" id="txtHFlujoRSP_Cat" name="txtHFlujoRSP_Cat" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
                <input type="hidden" id="idNumPredio" name="idNumPredio" value="-1"/>
            </div>
        </div>
    </form>
</div>
<div id="dialog-ConfirmaCancelarRSP_Cat"></div>
<div id="dialog-ConfirmaGuardarRSP_Cat"></div>
<script type="text/javascript">    
    $(document).ready(function(){
        var datosSuministro = null;
        var datosPredio = null;
        var numPredio = null;
        <c:if test="${datosCamposSuministro ne null}" >   
                datosSuministro = ${datosCamposSuministro};
    </c:if>
        <c:if test="${datosCamposPredio ne null}" >
            datosPredio = ${datosCamposPredio};
    </c:if>
    <c:if test="${numPredio ne null}" >
                numPredio = ${numPredio};
    </c:if>                    
            var objRSP_Cat = {
                listaEstadoPredioSPredio : ${listaEstadoPredioSPredio},
                listaTipoConstruccionSPredio: ${listaTipoConstruccionSPredio},
                listaTipoDocumento: ${listaTipoDocumento},
                numInscripcionPadreRSP:${numInscripcionPadreRSP},
                estadoPredioRSP: ${estadoPredioRSP},
                tipoConstruccionRSP: ${tipoConstruccionRSP},
                predioRSP:${predioJSonRSP},
                numContrato:${numContrato},
                tipoSuministro:${tipoSuministro},
                datosCompletarSuministro: datosSuministro,
                datosCompletarPredio: datosPredio,
                numPredio: numPredio            
            }
            inicia_registrarSuministroPredio(objRSP_Cat);    
        });
</script>
