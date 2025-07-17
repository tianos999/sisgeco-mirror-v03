<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="id_div_AdminPredioDetalleAPD_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                
            <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR PREDIO</p>
            <hr/>
            <div id="mensajeAPD_Cat" class="mensaje"><span class="lbinfo2">PREDIO ENCONTRADO ${mensajePredio}</span></div>
            <hr/>
            <table width="90%" align="center" >
                <thead> <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr></thead>
                <tbody>
                    <tr>
                        <td align="left">Num. predio</td>
                        <td ><input type="text"  id="txtnumPredioAPD_Cat" name="txtnumPredioAPD_Cat" class="txtLabel" align="left" disabled> </td>
                        <td align="left">Cod. catastral</td>
                        <td ><input type="text" id="txtcodCatastralAPD_Cat" name="txtcodCatastralAPD_Cat" class="txtLabel" align="left" disabled></td>
                    </tr>
                    <tr>
                        <td  align="left">Cliente </td>
                        <td colspan="3"><input type="text" id="txtsuministroAPD_Cat" name="txtsuministroAPD_Cat" align="left" class="txtLabel" disabled></td>
                    </tr>
                    <tr><td align="left">Direcci&oacute;n predio</td>
                        <td  colspan="3"><input type="text" id="txtDireccionAPD_Cat" name="txtDireccionAPD_Cat" align="left" class="txtLabel" disabled></td>
                    </tr>
                    <tr><td align="left">N&uacute;mero de Factibilidad</td>
                        <td  colspan="3"><input type="text" id="txtNumFactibilidadAPD_Cat" name="txtNumFactibilidadAPD_Cat" align="left" class="txtLabel" disabled></td>
                    </tr>
                </tbody>                    
            </table>
            <br/>
            <div id="tabs_APD_Cat" style="width:98%">
                <ul>
                    <li><a id="t_tabs_1_APD_Cat" href="#tabs-1_APD_Cat"><div id="">Datos del predio</div></a></li>
                    <li><a id="t_tabs_2_APD_Cat" href="#tabs-2_APD_Cat"><div id="">Direcci&oacute;n del predio</div></a></li>
                    <li><a id="t_tabs_3_APD_Cat" href="#tabs-3_APD_Cat"><div id="">Titular del predio</div></a></li>

                </ul>
                <div id="tabs-1_APD_Cat">
                    <p></p>
                    <table width="90%" align="center" cellspacing="5">
                        <caption> <div align="left"><b> DATOS B&Aacute;SICOS DEL PREDIO</b></div><hr></caption>
                        <thead>
                        <th width="19%"></th>
                        <th width="5%"></th>
                        <th width="20%"></th>
                        <th width="5%"></th>
                        <th width="15%"></th>
                        <th width="6%"></th>
                        <th width="4%"></th>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)ESTADO PREDIO</td>
                                <td><input type="text" id="txtIdEstadoPredioAPD_Cat" name="txtIdEstadoPredioAPD_Cat" size="6" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent"/></td>
                                <td><input type="text" id="txtDescEstadoPredioAPD_Cat" name="txtDescEstadoPredioAPD_Cat"  style="width: 100%;"  readonly/></td>
                                <td></td>
                                <td>N&deg; SUMINISTRO EL&Eacute;CTRICO</td>
                                <td><input type="text" id="txtNumSuministroElectricoAPD_Cat" name="txtNumSuministroElectricoAPD_Cat"  style="width: 100%;"  size="12" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            </tr>
                            <tr>
                                <td>(*)TIPO CONSTRUCCI&Oacute;N</td>
                                <td><input type="text" id="txtIdTipoConstAPD_Cat" name="txtIdTipoConstAPD_Cat" size="6" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent"/></td>
                                <td><input type="text" id="txtDescTipoConstAPD_Cat" name="txtDescTipoConstAPD_Cat"  style="width: 100%;"  readonly/></td>
                                <td></td>
                                <td></td>
                                <td></td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                    <table width="90%" align="center" cellspacing="5">
                        <caption> <div align="left"><b> DATOS COMPLEMENTARIOS DEL PREDIO</b></div><hr></caption>
                        <thead>
                        <th width="17%"></th>
                        <th width="4%"></th>
                        <th width="15%"></th>
                        <th width="1%"></th>
                        <th width="13%"></th>
                        <th width="4%"></th>
                        <th width="10%"></th>
                        </thead>
                        <tbody>
                            <tr>
                                <td>TIPO PROPIEDAD</td>
                                <td><input type="text" id="txtIdTipoPropAPD_Cat" name="txtIdTipoPropAPD_Cat"  style="width: 100%;"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent"/></td>
                                <td><input type="text" id="txtDescTipoPropAPD_Cat" name="txtDescTipoPropAPD_Cat"  style="width: 100%;"  readonly/></td>
                                <td></td>
                                <td>&Aacute;REA DEL LOTE</td>
                                <td><input type="text" id="txtAreaAPD_Cat" name="txtAreaAPD_Cat"  style="width: 100%;"  maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                <td>m<sup>2</sup></td>
                            </tr>

                            <tr>
                                <td>RESERVORIO</td>
                                <td><input type="text" id="txtIdTipoResAPD_Cat" name="txtIdTipoResAPD_Cat"  style="width: 100%;"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent"/></td>
                                <td><input type="text" id="txtDescTipoResAPD_Cat" name="txtDescTipoResAPD_Cat"  style="width: 100%;"  readonly/></td>
                                <td></td>
                                 <td>FRONTERA</td>
                                <td><input type="text" id="txtFrenteraAPD_Cat" name="txtFrenteraAPD_Cat"  style="width: 100%;"  maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                <td>m</td>                              
                            </tr>
                            <tr>
                                <td>PISCINA</td>
                                <td><input type="text" id="txtIdPiscinaAPD_Cat" name="txtIdPiscinaAPD_Cat"  style="width: 100%;"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent"/></td>
                                <td><input type="text" id="txtDescPiscinaAPD_Cat" name="txtDescPiscinaAPD_Cat"  style="width: 100%;" readonly/></td>
                                <td></td>
                                <td>&Aacute;REA CONSTRUIDA</td>
                                <td><input type="text" id="txtAreaConstAPD_Cat" name="txtAreaConstAPD_Cat"  style="width: 100%;"  maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                <td>m<sup>2</sup></td>
                            </tr>
                            <tr>
                                <td>MATERIAL DE CONST.</td>
                                <td><input type="text" id="txtIdMatConstAPD_Cat" name="txtIdMatConstAPD_Cat"  style="width: 100%;"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent"/></td>
                                <td><input type="text" id="txtDescMatConstAPD_Cat" name="txtDescMatConstAPD_Cat"  style="width: 100%;"  readonly /></td>
                                <td></td><!--<td>m</td>-->
                                <td>PISTA</td>
                                <td><input type="text" id="txtIdFlagPistaAPD_Cat" name="txtIdFlagPistaAPD_Cat" style="width: 90%;" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" /></td>
                                <td><input type="text" id="txtDescFlagPistaAPD_Cat" name="txtDescFlagPistaAPD_Cat" style="width: 70%;" readonly /></td>
                            </tr>
                            <tr>
                                <td>TIPO COLECTOR DESAG&Uuml;E</td>
                                <td><input type="text" id="txtIdTipoColDesAPD_Cat" name="txtIdTipoColDesAPD_Cat"  style="width: 100%;"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" /></td>
                                <td><input type="text" id="txtDescTipoColDesAPD_Cat" name="txtDescTipoColDesAPD_Cat"  style="width: 100%;"  readonly /></td>
                                <td></td>
                                <td>MATERIAL DE PISTA</td>
                                <td><input type="text" id="txtIdMaterialPistaAPD_Cat" name="txtIdMaterialPistaAPD_Cat" style="width: 90%;" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" /></td>
                                <td><input type="text" id="txtDescMaterialPistaAPD_Cat" name="txtDescMaterialPistaAPD_Cat" style="width: 70%;" readonly /></td>
                            </tr>                            
                            <tr>
                                <td>HUERTO/JARD&Iacute;N</td>
                                <td><input type="text" id="txtIdTipoHuertoJardinAPD_Cat" name="txtIdTipoHuertoJardinAPD_Cat"  style="width: 100%;"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent"/></td>
                                <td><input type="text" id="txtDescTipoHuertoJardinAPD_Cat" name="txtDescTipoHuertoJardinAPD_Cat"  style="width: 100%;"  readonly /></td>
                                <td></td>
                                <td>VEREDA</td>
                                <td><input type="text" id="txtIdFlagVeredaAPD_Cat" name="txtIdFlagVeredaAPD_Cat" style="width: 90%;" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" /></td>
                                <td><input type="text" id="txtDescFlagVeredaAPD_Cat" name="txtDescFlagVeredaAPD_Cat" style="width: 70%;" readonly /></td>
                            </tr>
                            <tr>
                                <td>N&Uacute;MERO DE HABITANTES</td>
                                <td colspan="2"><input type="text" id="txtNumHabitantesAPD_Cat" name="txtNumHabitantesAPD_Cat"  style="width: 30%;"  maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                <td></td>
                                <td colspan="3">
                                    <input type="checkbox" id="chckFlagHabitadoAPD_Cat" name="chckFlagHabitadoAPD_Cat"/>
                                    <label for="chckFlagHabitadoAPD_Cat">HABITADO</label>
                                </td>
                            </tr>
                            <tr>
                                <td>N&Uacute;MERO DE PISOS</td>
                                <td colspan="2"><input type="text" id="txtNumPisosAPD_Cat" name="txtNumPisosAPD_Cat"  style="width: 30%;"  maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                <td></td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                    <table width="90%" align="center" cellspacing="5">
                        <caption> <div align="left"><b> DATOS DE LAS CONEXIONES DEL PREDIO</b></div><hr></caption>
                        <thead>
                            <th width="22%"></th>
                            <th width="25%"></th>
                            <th width="22%"></th>
                            <th width="31%"></th>
                        </thead>
                        <tbody>
                            <tr>
                                <td colspan="4">
                                    <label for="chkFlagEsConexionMasivaAPD_Cat"><strong>&iquest;ES CONEXI&Oacute;N MASIVA&#63</strong></label>
                                    &nbsp;<input type="checkbox" id="chkFlagEsConexionMasivaAPD_Cat" name="chkFlagEsConexionMasivaAPD_Cat"/>
                                    &nbsp;<label id="lblInfoConexionMasivaAPD_Cat" class="lbinfo"></label>
                                </td>                                            
                            </tr>
                            <tr>
                                <td>(*)PROYECTO CONEXI&Oacute;N</td>
                                <td colspan="3">
                                    <input type="text" id="txtIdCorrProyectoConexionAPD_Cat" name="txtIdCorrProyectoConexionAPD_Cat"  size="2" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" disabled readonly/>
                                    <input type="text" id="txtDescCorrProyectoConexionAPD_Cat" name="txtDescCorrProyectoConexionAPD_Cat"  size="70" readonly />
                                </td>
                            </tr>
                            <tr>
                                <td >
                                    (*)SERVICIO
                                </td>
                                <td>
                                    <input type="text" size="2" id="txtIdServicioAPD_Cat" name="txtIdServicioAPD_Cat" class="tdCent" readonly/>
                                    <input type="text" size="15" id="txtDescServicioAPD_Cat" name="txtDescServicioAPD_Cat" readonly />                                                
                                </td>
                                <td>
                                    <label for="txtIdOrigenConexionAPD_Cat">(*)ORIG. CONEXI&Oacute;N AGUA</label>
                                </td>
                                <td>
                                    <input type="text" size="2" id="txtIdOrigenConexionAPD_Cat" name="txtIdOrigenConexionAPD_Cat" class="tdCent" readonly/>
                                    <input type="text" size="20" id="txtDescOrigenConexionAPD_Cat" name="txtDescOrigenConexionAPD_Cat" readonly />
                                </td>
                            </tr>                                                                               
                            <tr class="tdServicioFaltanteAPD_Cat">
                                <td colspan="4"><label id="lblServicioFaltanteAPD_Cat" class="lblBold">DATOS DEL SERVICIO FALTANTE: </label> (Si no existe la conexi&oacute;n deje los campos vacios)</td>
                            </tr>
                            <tr class="tdServicioFaltanteAPD_Cat">
                                <td>(*)PROYECTO CONEXI&Oacute;N</td>
                                <td colspan="3">
                                    <input type="text" id="txtIdCorrProyectoConexionFAPD_Cat" name="txtIdCorrProyectoConexionFAPD_Cat"  size="2" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" disabled readonly/>
                                    <input type="text" id="txtDescCorrProyectoConexionFAPD_Cat" name="txtDescCorrProyectoConexionFAPD_Cat"  size="70" readonly />
                                </td>
                            </tr>
                            <tr class="tdServicioFaltanteAPD_Cat">
                                <td >
                                    (*)SERVICIO
                                </td>
                                <td>
                                    <input type="text" size="2" id="txtIdServicioFAPD_Cat" name="txtIdServicioFAPD_Cat" class="tdCent" readonly/>
                                    <input type="text" size="15" id="txtDescServicioFAPD_Cat" name="txtDescServicioFAPD_Cat" readonly />                                                
                                </td>
                                <td>
                                    <label for="txtIdOrigenConexionFAPD_Cat"></label>
                                </td>
                                <td>
                                    <input type="text" size="2" id="txtIdOrigenConexionFAPD_Cat" name="txtIdOrigenConexionFAPD_Cat" class="tdCent" readonly/>
                                    <input type="text" size="20" id="txtDescOrigenConexionFAPD_Cat" name="txtDescOrigenConexionFAPD_Cat" readonly />
                                </td>
                            </tr>
                            <tr><td colspan="4"></td></tr>
                            <tr><td colspan="4"></td></tr>
                        </tbody>
                    </table>
                </div>
                <p></p>
                <div id="tabs-2_APD_Cat"> 
                    <table border="0" width="100%" cellspacing="5">
                        <caption style="width: 100%;"> <div align="left"> <strong>DIRECCI&Oacute;N DEL PREDIO</strong></div><hr></caption>
                        <thead>
                            <tr><th width="15%"></th><th width="40%"></th><th width="10%"></th><th width="10%"></th><th width="10%"></th><th width="15%"></th></tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>(*)PROVINCIA</td>
                                <td>
                                    <input type="text"  id="txtIdProvinciaDirAPD_Cat"  name="txtIdProvinciaDirAPD_Cat" disabled style="width:15% "  class="tdCent"  />
                                    <input type="text" id="txtDescProvinciaDirAPD_Cat" name="txtDescProvinciaDirAPD_Cat"  disabled style="width:78% " /></td>
                                <td>(*)MANZANA</td>
                                <td>
                                    <input type="text" id="txtMznDirAPD_Cat" list="datalistManzanasMuniAPD_Cat" class="textUpper" name="txtMznDirAPD_Cat" maxlength="8" style="width: 80%"  />
                                </td>
                                <td>DEPARTAMENTO</td>
                                <td> 
                                    <input type="text" id="txtDepartamentoDirAPD_Cat" name="txtDepartamentoDirAPD_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');" maxlength="3" class="w30 textUpper blockRP_Cat" tabindex="9"/>
                                </td>
                                <!--                                <td>REFERENCIA</td>
                                                                    <td rowspan="3" valign="top">
                                                                        <textarea  rows="3" cols="15" id="txtRefDirAPD_Cat" name="txtRefDirAPD_Cat" style="text-transform: uppercase;"> </textarea>
                                                                    </td>-->
                            </tr>
                            <tr>
                                <td>(*)DISTRITO</td>
                                <td >
                                    <input type="text"  id="txtIdDistritoDirAPD_Cat"  name="txtIdDistritoDirAPD_Cat"  disabled  style="width:15% "  class="tdCent"  />
                                    <input type="text" id="txtDescDistritoDirAPD_Cat" name="txtDescDistritoDirAPD_Cat"  disabled style="width:78% " /></td>
                                <td>(*)LOTE</td>
                                <td>
                                    <input type="text" id="txtLoteDirAPD_Cat" name="txtLoteDirAPD_Cat" class="textUpper" maxlength="10" style="width: 80%" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"/>
                                </td>
                                <td>REFERENCIA</td>
                                <td rowspan="3" valign="top">
                                    <textarea  rows="3" cols="15" id="txtRefDirAPD_Cat" name="txtRefDirAPD_Cat" style="text-transform: uppercase;"> </textarea>
                                </td>
                            </tr>

                            <tr>
                                <td><label for="txtIdZonaDirAPD_Cat">(*)ZONA  </label></td>
                                <td>
                                    <input type="text"  id="txtIdZonaDirAPD_Cat" name="txtIdZonaDirAPD_Cat"  maxlength="5" style="width:15%;text-transform: uppercase " class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                    <input type="text"  id="txtTipoZonaDirAPD_Cat" name="txtTipoZonaDirAPD_Cat" size="3"  disabled style="width: 15%;text-transform: uppercase "  />
                                    <input type="text"  id="txtDescZonaDirAPD_Cat" name="txtDescZonaDirAPD_Cat"  style="width:60% " readonly class="toDisabledRegPredio"/>
                                </td>
                                <td>(*)N&Uacute;MERO</td>
                                <td>
                                    <input type="text" id="txtNumDirAPD_Cat" name="txtNumDirAPD_Cat"  class="textUpper" maxlength="6" style="width: 80%" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"/>
                                </td>                                    
                            </tr>
                            <tr>
                                <td><label for="txtIdViaDatSumRUF_Cat">(*)V&Iacute;A </label></td>
                                <td>
                                    <input type="text"  id="txtIdViaDirAPD_Cat" name="txtIdViaDirAPD_Cat" maxlength="5" style="width:15%;text-transform: uppercase "  class="tdCent"   onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                    <input type="text"  id="txtTipoViaDirAPD_Cat" name="txtTipoViaDirAPD_Cat" size="3" style="width: 15%;text-transform: uppercase "  disabled />
                                    <input type="text"  id="txtDescripDescTipoViaDirAPD_Cat" name="txtDescripDescTipoViaDirAPD_Cat"  style="width:60% " readonly class="toDisabledRegPredio"/>
                                </td>
                                <td>PISO</td>
                                <td>
                                    <input type="text" id="txtPisoDirAPD_Cat" name="txtPisoDirAPD_Cat" maxlength="2" style="width: 80%" onkeydown="return permiteOnkeyDown(event, 'num');" />
                                </td>
                            </tr>
                            <tr>
                                <td ><label for="txtIdViaDatSumRUF_Cat">(*)DIRECCI&Oacute;N </label></td>
                                <td colspan="3">
                                    <input type="text"  id="txtDirConjAPD_Cat" name="txtDirConjAPD_Cat" maxlength="100" style="width: 97%" class="textUpper" readonly   onkeydown="return permiteOnkeyDown(event, 'num_car');" />
                                </td>                                
                                <td colspan="2" align="center"><button type="button" id="btnAceptarDirAPD_Cat" name="btnAceptarDirAPD_Cat">ACEPTAR DIRECCI&Oacute;N</button></td>
                            </tr>
                            <tr ><td  colspan="4" >&nbsp;</td></tr>
                            <tr><td colspan="4" class="lbinfo">(*) Datos obligatorios.</td></tr>
                            <tr>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr><td>&nbsp;</td></tr>
                            <tr>
                                <td colspan="4" align="center">
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <div id="tabs-3_APD_Cat">
                    <p></p>
                    <div id="divAPT_Cat">
                        <form id="formAPT_Cat" >
                            <div align="left"><strong>DATOS B&Aacute;SICOS DEL TITULAR</strong></div><hr/>
                            <table class="w100 tdCent" cellspacing="4">        
                                <thead>
                                    <tr><th class="w10"></th>
                                        <th class="w5"></th>
                                        <th class="w20"></th>
                                        <th class="w10"></th>
                                        <th class="w20"></th>
                                        <th class="w10"></th>
                                        <th class="w20"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td class="tdIzq">(*)TIPO DOC.</td>
                                        <td><input type="text" id="txtIdTipoDocAPT_Cat" name="txtIdTipoDocAPT_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="w90 textUpper tdCent clDocCliAPT" value="<c:if test="${predioTitular ne null}"> <c:out value="${predioTitular.idTipoDocumentoT}" default=""></c:out></c:if>" /></td>
                                        <td><input type="text" id="txtDescTipoDocAPT_Cat" name="txtDescTipoDocAPT_Cat"  class="w100 textUpper clDocCliAPT" readonly ></td>                                                    
                                        <td class="tdIzq">&nbsp;(*)NUM.DOC.</td>
                                        <td><input type="text" id="txtDocAPT_Cat" name="txtDocAPT_Cat" class="w100 tdCent clDocCliAPT" onkeydown="return permiteOnkeyDown(event, 'num');" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.idCliente}" default=""></c:out></c:if>"></td>
                                        <td align="right" colspan="2"><button type="button" id="btnBuscarClienteAPT_Cat" name="btnBuscarClienteAPT_Cat" class="tdCent" style="width:200px">BUSCAR</button></td>
                                    </tr>                                
                                    <tr id="rowPersonaNatural">
                                        <td class="tdIzq">(*)NOMBRES</td>
                                        <td align="" colspan="2"><input type="text" id="txtNombresAPT_Cat" name="txtNombresAPT_Cat" maxlength="50" class="w100 textUpper clDatCliAPT" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:if test="${predioTitular ne null }"><c:if test="${ predioTitular.idTipoDocumentoT ne '2'}"> <c:out value="${predioTitular.nombre}" default=""></c:out></c:if></c:if>"></td>
                                        <td class="tdIzq">&nbsp;(*)APE.PAT.</td>
                                        <td><input type="text" id="txtApePatAPT_Cat" name="txtApePatAPT_Cat" maxlength="30" class="w100 textUpper clDatCliAPT" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.apellidoPaterno}" default=""></c:out></c:if>"></td>
                                        <td class="tdDer">(*)APE. MAT.</td>
                                        <td><input type="text" id="txtApeMatAPT_Cat" name="txtApeMatAPT_Cat" maxlength="30" class="w100 textUpper clDatCliAPT" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.apellidoMaterno}" default=""></c:out></c:if>"></td>
                                    </tr>
                                    <tr id="rowPersonaJuridica">
                                        <td class="tdIzq">(*)RAZ. SOCIAL</td>
                                        <td colspan="4" class="tdIzq"><input type="text" id="txtRazSocialAPT_Cat" name="txtRazSocialAPT_Cat" maxlength="50" class="w100 textUpper clDatCliAPT" value="<c:if test="${predioTitular ne null }"><c:if test="${ predioTitular.idTipoDocumentoT eq '2'}"><c:out value="${predioTitular.nombre}" default=""></c:out></c:if></c:if>" >
                                        </td>
                                        <td colspan="2"></td>
                                    </tr>
                                    <tr>
                                        <td class="tdIzq">(*)PROVINCIA</td>
                                        <td class="tdIzq">
                                            <input type="text" id="txtIdProvinciaAPT_Cat" name="txtIdProvinciaAPT_Cat" class="w90 tdCent textUpper clDatCliAPT" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.idProvincia}" default=""></c:out></c:if>">
                                        </td>
                                        <td class="tdIzq">
                                            <input type="text" id="txtDescProvinciaAPT_Cat" name="txtDescProvinciaAPT_Cat"  class="w100 tdCent textUpper clDatCliAPT"  value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.provincia}" default=""></c:out></c:if>" readonly >
                                        </td>
                                        <td class="tdIzq">&nbsp;(*)DISTRITO</td>
                                        <td class="tdIzq">
                                            <input type="text" id="txtIdDistritoAPT_Cat" name="txtIdDistritoAPT_Cat" class="w20 tdCent textUpper clDatCliAPT" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.idDistrito}" default=""></c:out></c:if>" >
                                            <input type="text" id="txtDescDistritoAPT_Cat" name="txtDescDistritoAPT_Cat" style="width:66%" class=" tdCent textUpper clDatCliAPT" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.distrito}" default=""></c:out></c:if>" readonly >
                                        </td>                
                                    </tr>
                                    <tr><td colspan="6">&nbsp;</td></tr>
                                    <tr><td colspan="6">&nbsp;</td></tr>
                                    <tr><td colspan="6">&nbsp;</td></tr>
                                    <tr>
                                        <td class="tdDer"> <input type="checkbox" id="chkAceptaCambioAPT_Cat" name="chkAceptaCambioAPT_Cat" /> </td>

                                        <td class="tdIzq" colspan="6"><label for="chkAceptaCambioAPT_Cat" id="lblAceptaCambioAPT_Cat"><span class='lbinfo'>LOS DOCUMENTOS PRESENTADOS CONFIRMAN LA TITULARIDAD DEL CLIENTE, PARA ACTUALIZAR AL TITULAR DEL PREDIO</span></label></td>                
                                    </tr>
                                </tbody>
                            </table>
                            <br/>
                        </form>
                    </div>
                </div>
            </div>
            <br/>
            <div class="center">
                <security:authorize access="hasAuthority('PERFIL_CAT_MODPRE')">
                    <button type="button" id="btnGuardarAPD_Cat" name="btnGuardarAPD_Cat">GUARDAR</button>                                
                </security:authorize>
                <button type="button" id="btnCancelarAPD_Cat" name="btnCancelarAPD_Cat" >REGRESAR</button>                    
            </div>
        </div>
        <div>
            <input type="hidden" id="txtHProvinciaAPD_Cat" name="txtHProvinciaAPD_Cat" />
            <input type="hidden" id="txtHDistritoAPD_Cat" name="txtHDistritoAPD_Cat" />
            <input type="hidden"  id="idFlujo_APD_Cat" name="idFlujo_APD_Cat" value="${flowExecutionUrl}"  />             
            <datalist id="datalistManzanasMuniAPD_Cat"></datalist>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarPredioAPD_Cat">
</div>
<div id="dialog-ConfirmaCancelarPredioAPD_Cat">
</div>

<script type="text/javascript">  
    function getListaManzanasMunicipalesAPD_Cat(){ return ${listaManzanaMunicipal};}    
    var datosAPD_Cat = {
        listProyectoConexiones : ${listProyectoConexiones},
        listTOProyectoConexiones : getListaTOProyectoConexiones(${listProyectoConexiones}),
        listaTipoServicio : ${listaTipoServicio},
        listaOrigenConexionFisica : ${listaOrigenConexionFisica}
    };
    $(document).ready(function() {
        var tod = JSON.parse('${miTOPredio}').to_PredioDireccion;
        $("#txtHProvinciaAPD_Cat").val(tod.idProvincia);
        $("#txtHDistritoAPD_Cat").val(tod.idDistrito);
        inicializar_cat_administrarPredio_detalle(${listaTipoPropiedadPredio},${listaTipoConstruccionPredio},
        ${listaTipoReservorioPredio},${listaTipoPiscinaPredio},${listaTipoMaterialConstruccionPredio},
        ${listaTipoColectorDesaguePredio},${listaEstadoPredioPredio},
        ${listaProvinciasPredio},${listaZonas},${listaVias},'${miTOPredio}',
        ${listaProvinciaSF},'${miPredioTitularJson}',${listaTipoDocSolicitante}, ${listaTipoHuertoJardin}, ${listaTipoMaterialPista}, ${listaRespuestaBasica});
    });    
    
    <c:choose>
        <c:when test="${predioTitular ne null and predioTitular.idTipoDocumentoT ne ''}">
            evento_change_chkAceptaCambioAPDT_Cat(true,${predioTitular.idTipoDocumentoT});
        </c:when>
        <c:otherwise>
            evento_change_chkAceptaCambioAPDT_Cat(false);
        </c:otherwise>
    </c:choose>
</script>

