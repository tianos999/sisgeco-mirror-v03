<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<form id="formTitularSuminstro">
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w10"></th><th class="w25"></th><th class="w10"></th><th class="w25"></th><th class="w10"></th><th class="w20"></th></tr>               
        </thead>
        <tbody>
            <tr><td colspan="6"><div><b>DATOS DEL TITULAR DEL SUMINISTRO <c:out value="${datosSuministro.descTipoSuministro}"></c:out></b><hr /></div></td></tr>
                <tr><td></td></tr>
                <tr><td colspan="6" >
                        <input type="checkbox"  id="radIgualTitularSuministroRS_Cat" name="radTitularSuministroRS_Cat" checked   <c:if test="${datosSuministro.tipoSuministro ne '4' }">disabled</c:if>  />
                        <label for="radIgualTitularSuministroRS_Cat" >IGUAL A TITULAR PREDIO</label>
                    </td></tr>
                <tr>
                    <td class="tdIzq"><label for="txtIdTipoDocTitularRS_Cat">(*)TIPO DOC.</label></td>
                    <td><input type="text" id="txtIdTipoDocTitularRS_Cat" name="txtIdTipoDocTitularRS_Cat" class="w25 textUpper  tdCent rstTitularRS_Cat rstTitularBusqRS_Cat" disabled />
                        <input type="text" id="txtDescTipoDocTitularRS_Cat" name="txtDescTipoDocTitularRS_Cat"  class="w65 textUpper rstTitularRS_Cat rstTitularBusqRS_Cat" readonly /></td>
                    <td class="tdIzq"> <label for="txtDocTitularRS_Cat">(*)NUM. DOC.</label></td>
                    <td><input type="text" id="txtDocTitularRS_Cat" name="txtDocTitularRS_Cat" class="w95 tdCent rstTitularRS_Cat rstTitularBusqRS_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" disabled maxlength="8" value="<c:out value="${datosSuministro.to_cliente.tbClientePK.idCliente}"></c:out>"/> </td>
                    <c:if test="${datosSuministro.tipoSuministro eq '4'}">
                    <td class="tdIzq" colspan="2"><button type="button" id="btnBuscarTitularRS_Cat" name="btnBuscarTitularRS_Cat" >BUSCAR</button>
                        <button type="button" id="btnNuevoTitularRS_Cat" name="btnNuevoTitularRS_Cat"  >NUEVO</button>
                    </td>
                </c:if>
            </tr>                                
            <tr id="trClienteNaturalRS_Cat" >
                <td><label for="txtNombreTitularRS_Cat">(*)NOMBRES</label> </td>
                <td ><input type="text" id="txtNombreTitularRS_Cat" name="txtNombreTitularRS_Cat" class="w95 textUpper rstTitularRS_Cat" disabled value="<c:out value="${datosSuministro.to_cliente.nombreCliente}"></c:out>"/></td>
                    <td class="tdIzq"> <label for="txtApPaternoTitularRS_Cat">(*)APE. PAT.</label> </td>
                    <td><input type="text" id="txtApPaternoTitularRS_Cat" name="txtApPaternoTitularRS_Cat"  class="w95 textUpper rstTitularRS_Cat" disabled value="<c:out value="${datosSuministro.to_cliente.apellidoPaterno}"></c:out>"/> </td>
                    <td class="tdIzq"> <label for="txtApMaternoTitularRS_Cat">(*)APE. MAT.</label>  </td>
                    <td><input type="text" id="txtApMaternoTitularRS_Cat" name="txtApMaternoTitularRS_Cat" class="w100 textUpper rstTitularRS_Cat" disabled value="<c:out value="${datosSuministro.to_cliente.apellidoMaterno}"></c:out>"/> </td>
                </tr>
                <tr  id="trClienteRUCRS_Cat">
                    <td class="tdIzq"><label for="txtRazSocialTitularS_Cat">(*)RAZ. SOCIAL</label></td>
                    <td colspan="3" class="tdIzq"><input type="text" id="txtRazSocialTitularS_Cat" name="txtRazSocialTitularS_Cat" maxlength="50" style="width:98%" class="textUpper rstTitularRS_Cat"  value="<c:out value="${datosSuministro.to_cliente.nombreCliente}"></c:out>" disabled/>  </td>
                    <td colspan="2"></td>
                </tr>
                <tr>
                    <td class="tdIzq"><label for="txtTelefonoTitularRS_Cat">TELF. FIJO</label></td>
                    <td class="tdIzq"><input type="text" id="txtTelefonoTitularRS_Cat" name="txtTelefonoTitularRS_Cat" maxlength="12" class="w95 rstTitularRS_Cat" disabled /> </td>
                    <td class="tdIzq"><label for="txtCelularTitularRS_Cat">CELULAR</label> </td>
                    <td class="tdIzq"> <input type="text" id="txtCelularTitularRS_Cat" name="txtCelularTitularRS_Cat" maxlength="12" class="w95 rstTitularRS_Cat" disabled /> </td>
                </tr>
                <tr ><td colspan="6"></td></tr>
                <tr>
                    <td><label for="txtIdTipoResponsableRS_Cat">TIPO DE RESPONSABLE</label></td>
                    <td > <input type="text" id="txtIdTipoResponsableRS_Cat" name="txtIdTipoResponsableRS_Cat"   class="textUpper tdCent w25 "   <c:if test="${datosSuministro.tipoSuministro ne '4' }">disabled</c:if> />
                    <input type="text" id="txtDescTipoResponsableRS_Cat" name="txtDescTipoResponsableRS_Cat" maxlength="30"  <c:if test="${datosSuministro.tipoSuministro ne '4' }">disabled</c:if> readonly  class="textUpper w65 "/></td>
                    <td ></td>
                </tr>
            </tbody>
        </table>
    </form>
    <p></p>
    <form id="formTitularDirSuminstro">
        <table class="w100" cellspacing="5"> 
            <thead>
                <tr><th width="10%"></th><th width="40%"></th><th width="10%"></th><th width="10%"></th><th width="10%"></th><th width="20%"></th></tr>
            </thead>
            <tbody>
                <tr><td colspan="6"><div><b>DATOS DE LA DIRECCI&Oacute;N DEL TITULAR DEL SUMINISTRO <c:out value="${datosSuministro.descTipoSuministro}"></c:out></b><hr /></div></td></tr>
                <tr><td></td></tr>
                <tr> <td colspan="6" >
                        <input type="checkbox"  id="radIgualDirSuministroRS_Cat" name="radIgualDirSuministroRS_Cat" checked  <c:if test="${datosSuministro.tipoSuministro eq '3' }">disabled</c:if> />
                        <label for="radIgualDirSuministroRS_Cat" >IGUAL A DIRECCI&Oacute;N DEL PREDIO</label>
                    </td></tr>
                <tr>
                    <td class="tdIzq" ><label for="txtIdProvinciaTitularRS_Cat">(*)PROVINCIA</label></td>
                    <td>
                        <input type="text" id="txtIdProvinciaTitularRS_Cat" name="txtIdProvinciaTitularRS_Cat" size="5" class="textUpper rstTitularDirRS_Cat tdCent"  value="<c:out value="${datosSuministro.to_clienteDireccion.idProvincia}"></c:out>"/>
                    <input type="text" id="txtDescProvinciaTitularRS_Cat" name="txtDescProvinciaTitularRS_Cat" class="w75 textUpper  rstTitularDirRS_Cat"readonly  value="<c:out value="${datosSuministro.to_clienteDireccion.descProvincia}"></c:out>" />
                    </td>
                    <td>(*)MANZANA </td>
                    <td><input type="text" id="txtManzanaTitularRS_Cat" list ="datalistManzanasMuniRS_Cat" name="txtManzanaTitularRS_Cat" maxlength="5"  onkeypress="return permite(event, 'num_car');" class="w80 textUpper rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.manzana}"></c:out>"/></td>

                    <td>DPTO</td>
                    <td><input type="text" id="txtNroDepartamentoTitularRS_Cat" name="txtNroDepartamentoTitularRS_Cat" maxlength="5"  onkeypress="return permite(event, 'num_car');" class="w35 textUpper rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.departamento}"></c:out>"/></td>
                </tr>
                <tr>
                    <td><label for="txtIdDistritoTitularRS_Cat">(*)DISTRITO</label></td>
                    <td class="tdIzq">
                        <input type="text" id="txtIdDistritoTitularRS_Cat" name="txtIdDistritoTitularRS_Cat"  size="5" class="textUpper rstTitularDirRS_Cat tdCent"   value="<c:out value="${datosSuministro.to_clienteDireccion.idDistrito}"></c:out>"/>
                    <input type="text" id="txtDescDistritoTitularRS_Cat" name="txtDescDistritoTitularRS_Cat"  class="w75 textUpper rstTitularDirRS_Cat" readonly  value="<c:out value="${datosSuministro.to_clienteDireccion.descDistrito}"></c:out>" />
                    </td>  
                    <td>(*)LOTE</td>
                    <td>
                        <input type="text" id="txtLoteTitularRS_Cat" name="txtLoteTitularRS_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" class="w80 rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.lote}"></c:out>"/>
                    </td>
                    <td class="tdMid">REFERENCIA</td>
                    <td rowspan="2" valign="top">
                    <textarea  rows="3" id="txtReferenciaTitularRS_Cat" name="txtReferenciaTitularRS_Cat" onkeypress="return permite(event, 'num_car');"class="textUpper rstTitularDirRS_Cat"><c:out value="${datosSuministro.to_clienteDireccion.referencia}"></c:out></textarea>
                    </td>
                </tr>
                <tr>
                    <td>(*)ZONA</td>
                    <td>
                        <input type="text" id="txtIdZonaTitularRS_Cat"  name="txtIdZonaTitularRS_Cat" size="5"  onkeydown="return permiteOnkeyDown(event, 'num_car');" class=" tdCent textUpper rstTitularDirRS_Cat" maxlength="8" value="<c:out value="${datosSuministro.to_clienteDireccion.numZona}"></c:out>"/>
                    <input type="text" id="txtTipoZonaTitularRS_Cat" name="txtTipoZonaTitularRS_Cat" size="6"  class="tdCent textUpper rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.tipoZona}"></c:out>" readonly/>
                    <input  type="text" id="txtDescZonaTitularRS_Cat" name="txtDescZonaTitularRS_Cat" class="w55 textUpper rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.descZona}"></c:out>" readonly/>
                    </td>
                    <td>(*)N&Uacute;MERO </td>
                    <td>
                        <input type="text" id="txtNroMunicipalTitularRS_Cat" name="txtNroMunicipalTitularRS_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="6"  class="w80 rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.numero}"></c:out>" />
                    </td>     
                </tr>
                <tr>
                    <td>(*)V&Iacute;A</td>
                    <td>
                        <input type="text" id="txtIdViaTitularRS_Cat"  name="txtIdViaTitularRS_Cat"  size="5"   onkeydown="return permiteOnkeyDown(event, 'num_car');" maxlength="8" class="textUpper tdCent rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.numVia}"></c:out>"/>
                    <input type="text" id="txtTipoViaTitularRS_Cat" name="txtTipoViaTitularRS_Cat"  size="6"  class="tdCent textUpper rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.tipoVia}"></c:out>" readonly/>
                    <input type="text" id="txtDescViaTitularRS_Cat" name="txtDescViaTitularRS_Cat"  class="w55 textUpper rstTitularDirRS_Cat" value="<c:out value="${datosSuministro.to_clienteDireccion.descVia}"></c:out>" readonly/>                              
                    </td>   
                    <td>PISO </td>
                    <td>
                        <input type="text" id="txtPisoTitularRS_Cat" name="txtPisoTitularRS_Cat" onkeypress="return permite(event, 'num');"  class="w80 rstTitularDirRS_Cat"  value=" <c:if test="${datosSuministro ne null}"><c:out value="${datosSuministro.to_clienteDireccion.piso}"></c:out></c:if>" />
                        </td> 
                    </tr>
                    <tr>
                        <td class="tdIzq"><label for="txtDirTitularRS_Cat" />(*)DIRECCI&Oacute;N</label></td>
                        <td colspan="4" class="tdIzq"><input type="text" id="txtDirTitularRS_Cat" name="txtDirTitularRS_Cat" class="w100 textUpper rstTitularDirRS_Cat" readonly  value="<c:out value="${datosSuministro.to_clienteDireccion.direccionCompleta}"></c:out>" />  </td>                                                                        
                    <td><button type="button" id="btnAceptarDirTitular_Cat" name="btnAceptarDirTitular_Cat">ACEPTA DIRECCI&Oacute;N </button></td>
                </tr>
            </tbody>
        </table>
    </form>
    <script language="javascript">        
//        $("#txtReferenciaTitularRS_Cat").html(decodificaHtml($("#txtReferenciaTitularRS_Cat").val()));        
    </script>