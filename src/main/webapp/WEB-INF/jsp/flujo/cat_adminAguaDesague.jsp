<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divAdminAguaDesague">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR CONEXIONES DE AGUA Y DESAG&Uuml;E</p>
            <div class="tdCent h30px">
                N&deg; SUMINISTRO
                <input id="txtNumInscripcionAAD_Cat" name="txtNumInscripcionAAD_Cat" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarAAD_Cat" name="btnBuscarAAD_Cat" title="BUSQUE SUMINISTRO">BUSCAR</button>
            </div>
            <hr><div id="mensajeAAD_Cat" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <div id="divDatosAAD_Cat">
                <table class="w90 tdCent">
                    <thead>
                        <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w15"></th> </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td><input type="text" class="txtLabel" id="txtnum_inscripcionAAD_Cat" name="txtnum_inscripcionAAD_Cat" disabled/></td>
                            <td class="tdIzq">Cod. catastral</td>
                            <td><input type="text" class="txtLabel" id="txtCodCatAAD_Cat" name="txtCodCatAAD_Cat" disabled /></td>
                            <td class="tdIzq">Tipo servicio</td>
                            <td ><input type="text" class="txtLabel" id="txtTipoServicioAAD_Cat" name="txtTipoServicioAAD_Cat" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente</td>
                            <td colspan="3"><input type="text" class="txtLabel" id="txtNombreAAD_Cat" name="txtNombreAAD_Cat" disabled/></td>
                            <td class="tdIzq">Numero de Contrato</td>
                            <td ><input type="text" class="txtLabel" id="txtNContratoAAD_Cat" name="txtNContratoAAD_Cat" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtDirAAD_Cat" name="txtDirAAD_Cat" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Descripci&oacute;n del grupo</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtDescGrupoAAD_Cat" name="txtDescGrupoAAD_Cat" disabled /></td>
                        </tr>
                        <tr>
                            <td>
                                <input type="hidden"  id="idFlujo_AAD_Cat" name="idFlujo_AAD_Cat" value="${flowExecutionUrl}"  />
                                <input type="hidden"  id="txtNumInscripAAD_Cat" name="txtNumInscripAAD_Cat" />
                                <input type="hidden"  id="txtIdProvAAD_Cat" name="txtIdProvAAD_Cat" />
                                <input type="hidden"  id="txtIdDistAAD_Cat" name="txtIdDistAAD_Cat" />                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <div id="tabs_AdAguaDesague" style="display: none;">
                <ul>
                    <li><a id="t_adAD_tabs_1" href="#t_adAD_tabs1">Conexi&oacute;n de agua</a></li>
                    <li><a id="t_adAD_tabs_2" href="#t_adAD_tabs2">Conexi&oacute;n de desag&uuml;e</a></li>                      
                </ul> 
                <div id="t_adAD_tabs1">
                    <form id="formAAAD_Cat" action="#">
                        <table align="center" class="w70">
                            <tr>
                                <td class="w20 tdIzq">(*)SITUACI&Oacute;N DE CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdSituacionAAAD_Cat" maxlength="2"  name="txtIdSituacionAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescSituacionAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)DI&Aacute;METRO DE CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdDiametroAAAD_Cat" maxlength="2"  name="txtIdDiametroAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescDiametroAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)MATERIAL DE LA CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdMaterialAAAD_Cat" maxlength="2"  name="txtIdMaterialAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescMaterialAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)FECHA DE LA CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text" id="txtFechaConexionAAAD_Cat" name="txtFechaConexionAAAD_Cat" class="w50 txtLabel lbinfo" disabled/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)N&Uacute;MERO DE SECTOR</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdSectorAAAD_Cat" maxlength="2"  name="txtIdSectorAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescSectorAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)CARACTER&Iacute;STICA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdCaracteristicaAAAD_Cat" maxlength="2"  name="txtIdCaracteristicaAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescCaracteristicaAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)DI&Aacute;METRO DE RED</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdDiametroRedAAAD_Cat" maxlength="2"  name="txtIdDiametroRedAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescDiametroRedAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>                                                                                                                                                                         
                            <tr>
                                <td class="w20 tdIzq">(*)MATERIAL DE CAJA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdMaterialCajaAAAD_Cat" maxlength="2"  name="txtIdMaterialCajaAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescMaterialCajaAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr> 
                            <tr>
                                <td class="w20 tdIzq">(*)UBICACI&Oacute;N DE CAJA </td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdUbicacionCajaAAAD_Cat" maxlength="2"  name="txtIdUbicacionCajaAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescUbicacionCajaAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)TIPO ABASTASTECIMIENTO</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdTipoAbasAAAD_Cat" maxlength="2"  name="txtIdTipoAbasAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescTipoAbasAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)MARCO TAPA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdMarcoTapaAAAD_Cat" maxlength="2"  name="txtIdMarcoTapaAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescMarcoTapaAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)ENTIDAD EJECUTORA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdEntidadAAAD_Cat" maxlength="2"  name="txtIdEntidadAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescEntidadAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)ORIGEN DE LA CONEXI&Oacute;N F&Iacute;SICA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdOrigenConexionAAAD_Cat" maxlength="2"  name="txtIdOrigenConexionAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescOrigenConexionAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)SITUACI&Oacute;N DE LA CAJA DE AGUA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdSituacionCajaAguaAAAD_Cat" maxlength="2"  name="txtIdSituacionCajaAguaAAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescSituacionCajaAguaAAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)LONGITUD DE LA CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdLongitudAAAD_Cat" maxlength="5"  name="txtIdLongitudAAAD_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/> 
                                    m
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">DISTANCIA CAJA DE IZQUIERDA A DERECHA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtdistanciaCajaIzquierdaDerechaAAAD_Cat" maxlength="6"  name="txtdistanciaCajaIzquierdaDerechaAAAD_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/> 
                                    m
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">DISTANCIA CAJA DENTRO FUERA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtdistanciaCajaDentroFueraAAAD_Cat" maxlength="6"  name="txtdistanciaCajaDentroFueraAAAD_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/> 
                                    m
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">DISTANCIA CAJA AL PREDIO</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtdistanciaCajaAlPredioAAAD_Cat" maxlength="6"  name="txtdistanciaCajaAlPredioAAAD_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/> 
                                    m
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">NUM PAPELETA INSCRIPCION</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtNumPapeletaInscripcionAAAD_Cat" maxlength="10"  name="txtNumPapeletaInscripcionAAAD_Cat" class="w20 tdCent textUpper"/> 
                                </td>
                            </tr>
                        </table>
                    </form>
                </div>
                <div id="t_adAD_tabs2">
                    <form id="formDAAD_Cat" action="#">
                        <table align="center" class="w70">
                            <tr>
                                <td class="w20 tdIzq">(*)SITUACI&Oacute;N DE CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdSituacionDAAD_Cat" maxlength="2"  name="txtIdSituacionDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescSituacionDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)DI&Aacute;METRO DE CONEXI&Oacute;N </td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdDiametroDAAD_Cat" maxlength="2"  name="txtIdDiametroDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescDiametroDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)MATERIAL DE LA CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdMaterialDAAD_Cat" maxlength="2"  name="txtIdMaterialDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescMaterialDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)FECHA DE LA CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text" id="txtFechaConexionDAAD_Cat" name="txtFechaConexionDAAD_Cat" class="w50 txtLabel lbinfo" disabled/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)N&Uacute;MERO DE SECTOR</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdSectorDAAD_Cat" maxlength="2"  name="txtIdSectorDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescSectorDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>                              
                            <tr>
                                <td class="w20 tdIzq">(*)CARACTER&Iacute;STICA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdCaracteristicaDAAD_Cat" maxlength="2"  name="txtIdCaracteristicaDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescCaracteristicaDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>                             
                            <tr>
                                <td class="w20 tdIzq">(*)DI&Aacute;METRO DE RED</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdDiametroRedDAAD_Cat" maxlength="2"  name="txtIdDiametroRedDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescDiametroRedDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>                             
                            <tr>
                                <td class="w20 tdIzq">(*)MATERIAL DE CAJA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdMaterialCajaDAAD_Cat" maxlength="2"  name="txtIdMaterialCajaDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescMaterialCajaDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr> 
                            <tr>
                                <td class="w20 tdIzq">(*)UBICACI&Oacute;N DE CAJA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdUbicacionCajaDAAD_Cat" maxlength="2"  name="txtIdUbicacionCajaDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescUbicacionCajaDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            
                            <tr>
                                <td class="w20 tdIzq">(*)TIPO DE VERTIMENTOS</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdTipoDesechoDAAD_Cat" maxlength="2"  name="txtIdTipoDesechoDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescTipoDesechoDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)TIPO DE DESAG&Uuml;E</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdTipoDesagueDAAD_Cat" maxlength="2"  name="txtIdTipoDesagueDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescTipoDesagueDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)ENTIDAD EJECUTORA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdEntidadDAAD_Cat" maxlength="2"  name="txtIdEntidadDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescEntidadDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)ORIGEN DE LA CONEXI&Oacute;N F&Iacute;SICA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdOrigenConexionDAAD_Cat" maxlength="2"  name="txtIdOrigenConexionDAAD_Cat" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescOrigenConexionDAAD_Cat"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            
                            <tr>
                                <td class="w20 tdIzq">MARCO TAPA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txt_marco_tapa_agua_desague_SD_Cat"  name="txt_marco_tapa_agua_desague_SD_Cat" class="tdCent w20 textUpper" />
                                    <input type="text"  id="txt_marco_tapa_agua_desague_desc_SD_Cat"  readonly="" name="txt_marco_tapa_agua_desague_desc_SD_Cat" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">ESTADO DE LA CAJA</td>
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtEstadoAguaCajaDesagueADISD_Cat"  name="txtEstadoAguaCajaDesagueADISD_Cat" class="tdCent w20 textUpper" /> 
                                    <input type="text"  id="txtEstadoCajaAguaDesagueDescADISD_Cat" readonly="" name="txtEstadoCajaAguaDesagueDescADISD_Cat" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">TIPO DE CAJA</td>
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txt_tipo_caja_desague_SD_Cat"  name="txt_tipo_caja_desague_SD_Cat" class="w20 tdCent textUpper"/>
                                    <input type="text"  id="txt_tipo_caja_desc_desague_SD_Cat" readonly="" name="txt_tipo_caja_desc_desague_SD_Cat"  class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">(*)LONGITUD DE LA CONEXI&Oacute;N</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdLongitudDAAD_Cat" maxlength="6"  name="txtIdLongitudDAAD_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/> 
                                    m
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">DISTANCIA CAJA DE IZQUIERDA A DERECHA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtdistanciaCajaIzquierdaDerechaDAAD_Cat" maxlength="6"  name="txtdistanciaCajaIzquierdaDerechaDAAD_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/> 
                                    m
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">DISTANCIA CAJA DENTRO FUERA</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtdistanciaCajaDentroFueraDAAD_Cat" maxlength="5"  name="txtdistanciaCajaDentroFueraDAAD_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/> 
                                    m
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">DISTANCIA CAJA AL PREDIO</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtdistanciaCajaAlPredioDAAD_Cat" maxlength="5"  name="txtdistanciaCajaAlPredioDAAD_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/> 
                                    m
                                </td>
                            </tr>
                            <tr>
                                <td class="w20 tdIzq">NUM PAPELETA INSCRIPCION</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtNumPapeletaInscripcionDASS_Cat" maxlength="10"  name="txtNumPapeletaInscripcionDASS_Cat" class="w20 tdCent textUpper"/> 
                                </td>
                            </tr>
                            <!--tr>
                                <td class="w45 tdIzq" colspan="3">
                                     <input type="checkbox" id="chkTrampaGrasa_Cat" name="chkTrampaGrasa_Cat"/>POSEE TRAMPA GRASA                                    
                                </td>                        
                            </tr-->
                        </table>
                    </form>
                </div>
            </div>
            <table width="100%" align="center" cellspacing="5">
                <thead></thead>
                <tbody>
                    <tr><td colspan="3" class="lbinfo">(*) Datos obligatorios.</td></tr>
                </tbody>
            </table>
            <security:authorize access="hasAuthority('PERFIL_CAT_MODCONFISSUM')">
                <br />
                <div >
                    <button type="button" id="btnNuevoAAD_Cat" name="btnNuevoAAD_Cat" title="NUEVO">NUEVO</button>
                    <button type="button" id="btnAceptarAAD_Cat" name="btnAceptarAAD_Cat" title="ACEPTAR MODIFICACI&Oacute;N">ACTUALIZAR</button>
                    <input type="hidden" id="idServicio" name="idServicio">
                    <input type="hidden" id="txtIdFlujoAAD_Cat" name="txtIdFlujoAAD_Cat" value="${flowExecutionUrl}"/>
                </div>
                <br>
            </security:authorize>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarAAD_Cat" ></div>
<div id="dialog-ConfirmaNuevoAAD_Cat" ></div>
<script type="text/javascript">
    $(document).ready(function(){
        var listas = {
            listaSituacionAguaDatComp :${listaSituacionAguaDatComp},
            listaCaracConexAguaDatComp :${listaCaracConexAguaDatComp},
            listaMaterialConaguaDatComp :${listaMaterialConaguaDatComp},
            listaDiametroConAguaDatComp :${listaDiametroConAguaDatComp},
            listaMaterialCajaAguaDatComp :${listaMaterialCajaAguaDatComp},
            listaUbicacionCajaAguaDatComp :${listaUbicacionCajaAguaDatComp},
            listaMarcoTapaAguaDatComp :${listaMarcoTapaAguaDatComp},
            listaDiametroRedConAguaDatComp :${listaDiametroRedConAguaDatComp},
            listaTipoAbasteAguaDatComp :${listaTipoAbasteAguaDatComp},
            listaEntidadesEjecutorasDatComp :${listaEntidadesEjecutorasDatComp},
            listaOrigenConexionFisicaDatComp :${listaOrigenConexionFisicaDatComp},            
            listaCaracConexDesagueDatComp :${listaCaracConexDesagueDatComp},
            listaMaterialDesagueDatComp :${listaMaterialDesagueDatComp},
            listaDiametroRedConDesaDatComp :${listaDiametroRedConDesaDatComp},
            listaMaterialCajaDesagueDatComp :${listaMaterialCajaDesagueDatComp},
            listaUbicacionCajaDesagueDatComp :${listaUbicacionCajaDesagueDatComp},
            listaDiametroConDesaDatComp :${listaDiametroConDesaDatComp},
            listaTipoAbasteDesagueDatComp :${listaTipoAbasteDesagueDatComp},
            listaTipoDesagueDatComp :${listaTipoDesagueDatComp},
            listaSituacionCajaAguaDatComp :${listaSituacionCajaAguaDatComp},
            listaMarcoTapa :${listaMarcoTapa}  ,          
            listaEstado :${listaEstado},
            listaTipoCaja :${listaTipoCaja}
        };
        inicia_cat_adminAguaDesague(listas);
    });
</script>
