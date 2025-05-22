<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<c:set var="vieneFact" value="${predio!=null}"></c:set>
    <div>    
        <form id="formRP_Cat">  
            <div class="toggler">
                <div id="effect" class="ui-widget-content ui-corner-all">
                    <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE PREDIO<c:if test="${vieneFact}"> - FACTIBILIDAD ${numFactibilidad}</c:if></p>
                    <hr><div id="mensajeRP_Cat" class="mensaje "><span class="lbinfo">INGRESE EL SUBLOTE DEL PREDIO Y VERIFIQUE DISPONIBILIDAD</span></div><hr>
                    <br />
                    <table class="w95" align="center">
                        <tr><td> 
                                <div align="center">
                                    <div align="left"><strong>DATOS B&Aacute;SICOS DEL PREDIO</strong></div><hr/>
                                    <table class="w100" align="left" cellspacing="5">            
                                        <tbody>
                                            <tr>
                                                <td align="center">(*)PROVINCIA </td><td align="center">(*)DISTRITO </td><td align="center">(*)SECTOR </td>
                                                <td align="center">(*)MANZANA </td><td align="center">(*)LOTE </td><td align="center">(*)SUBLOTE </td>
                                                <td align="center"></td><td align="center"></td>
                                            </tr>
                                            <tr>
                                                <td align="center"><input type="text" id="txtProvinciaRP_Cat" name="txtProvinciaRP_Cat" value="<c:out value="${idProvinciaPredio}"></c:out>" size="4" maxlength="3" disabled class="tdCent"/></td>
                                            <td align="center"><input type="text" id="txtDistritoRP_Cat" name="txtDistritoRP_Cat" value="<c:out value="${idDistritoPredio}"></c:out>" size="4" maxlength="3" disabled class="tdCent"/></td>
                                                <td align="center"><input type="text" id="txtSectorRP_Cat" name="txtSectorRP_Cat" size="4" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent blockDBP_Cat" tabindex="1"/> <input type="hidden" id="txtSectorRP_Cat2" name="txtSectorRP_Cat2" disabled/></td>
                                                <td align="center"><input type="text" id="txtManzanaRP_Cat" name="txtManzanaRP_Cat" size="6" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent blockDBP_Cat" tabindex="2"/> <input type="hidden" id="txtManzanaRP_Cat2" name="txtManzanaRP_Cat2" disabled/></td>
                                                <td align="center"><input type="text" id="txtLoteRP_Cat" name="txtLoteRP_Cat" size="6" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent blockDBP_Cat" tabindex="3"/> <input type="hidden" id="txtLoteRP_Cat2" name="txtLoteRP_Cat2" disabled/></td>
                                                <td align="center"><input type="text" id="txtSubLoteRP_Cat" name="txtSubLoteRP_Cat" size="6" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent blockDBP_Cat"  value="1" tabindex="4"/> <input type="hidden" id="txtSubLoteRP_Cat2" name="txtSubLoteRP_Cat2" disabled/></td>                      
                                                <td><button type="button" id="btnVerificarRP_Cat" name="btnVerificarRP_Cat" tabindex="5">VERIFICAR</button></td>                        
                                                <td align="center">                                    
                                                </td>
                                            </tr>                            
                                        </tbody>
                                    </table> 
                                    <table class="w100" align="left" cellspacing="5">  
                                        <thead>
                                            <tr>
                                                <th class="w45"></th><th class="w50"></th><th class="w5"></th>
                                            </tr>
                                        </thead>
                                        <tbody>
                                            <tr class="w100">
                                                <td colspan="2" class="w100">(*)ESTADO PREDIO&nbsp;&nbsp;&nbsp;
                                                    <input type="text" id="txtIdEstadoPredioRP_Cat" name="txtIdEstadoPredioRP_Cat" size="4" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="6" class="tdCent textUpper blockRP_Cat"/>
                                                    <input type="text" id="txtDescEstadoPredioRP_Cat" name="txtDescEstadoPredioRP_Cat" readonly size="12"/> 
                                                    (*)TIPO CONSTRUCCI&Oacute;N&nbsp;&nbsp;
                                                    <input type="text" id="txtIdTipoConstRP_Cat" name="txtIdTipoConstRP_Cat" maxlength="5" size="4" class="tdCent textUpper blockRP_Cat" tabindex="7"/>
                                                    <input type="text" id="txtDescTipoConstRP_Cat" name="txtDescTipoConstRP_Cat" size="18" readonly class=""/>
                                                </td>
                                            </tr>
                                            <tr class="w100">
                                                <td class="w100">
                                                    N&deg; SUMINISTRO EL&Eacute;CTRICO
                                                    <input type="text" id="txtNumSuministroElectricoRP_Cat" name="txtNumSuministroElectricoRP_Cat" size="12" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                </td>
                                            </tr>
                                        </tbody>
                                    </table>          
                                </div> 
                            </td></tr>
                        <tr><td><br /></td></tr>
                        <tr><td>
                                <div align="center" >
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
                                                    <input type="text" id="txtNumZonaDirRP_Cat"  name="txtNumZonaDirRP_Cat"  <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getNumZona()}"></c:out>"</c:if> <c:if test="${predio==null}">onkeydown="return permiteOnkeyDown(event, 'num_car');"</c:if> class="clDirRP_Cat w15 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>" maxlength="8"/>
                                                <input type="text" id="txtTipoZonaDirRP_Cat" name="txtTipoZonaDirRP_Cat" <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getIdTipoZonaT()}"></c:out>"</c:if> <c:if test="${predio==null}">readonly</c:if>   class="clDirRP_Cat w10 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>"/>
                                                <input type="text" id="txtDescZonaDirRP_Cat" name="txtDescZonaDirRP_Cat" <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getDescZona()}"></c:out>"</c:if> <c:if test="${predio==null}">readonly</c:if>   class="w60 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>"/>
                                                    </td>
                                                    <td>(*)LOTE</td>
                                                    <td>
                                                                <input type="text" id="txtLoteDirRP_Cat" name="txtLoteDirRP_Cat" <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getLote()}" default=""></c:out>"</c:if> <c:if test="${predio==null}">onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"</c:if> maxlength="6" class="clDirRP_Cat w80 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>"/>
                                                    </td>
                                                    <td>DEPARTAMENTO</td>
                                                    <td> 
                                                                <input type="text" id="txtDepartamentoDirRP_Cat" name="txtDepartamentoDirRP_Cat" <c:if test="${predio==null}">onkeydown="return permiteOnkeyDown(event, 'num_car');"</c:if> maxlength="3" class="clDirRP_Cat w20 textUpper blockRP_Cat" tabindex="9"/>                                    
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>(*)V&Iacute;A</td>
                                                <td>
                                                    <input type="text" id="txtNumViaDirRP_Cat"  name="txtNumViaDirRP_Cat"   <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getNumVia()}"></c:out>"</c:if> <c:if test="${predio==null}">onkeydown="return permiteOnkeyDown(event, 'num_car');"</c:if> maxlength="8" class="clDirRP_Cat w15 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>"/>
                                                <input type="text" id="txtTipoViaDirRP_Cat" name="txtTipoViaDirRP_Cat"  <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getIdTipoViaT()}"></c:out>"</c:if> <c:if test="${predio==null}">readonly</c:if> class="w10 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>"/>
                                                <input type="text" id="txtDescViaDirRP_Cat" name="txtDescViaDirRP_Cat"  <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getDescVia()}"></c:out>"</c:if> <c:if test="${predio==null}">readonly</c:if> class="w60 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>"/>                              
                                                    </td>
                                                    <td>(*)N&Uacute;MERO </td>
                                                    <td>
                                                                <input type="text" id="txtNumeroDirRP_Cat" name="txtNumeroDirRP_Cat" <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getNumMunicipal()}" default=""></c:out>"</c:if> <c:if test="${predio==null}">onkeydown="return permiteOnkeyDown(event, 'num_car_guion');"</c:if> maxlength="6"  class="clDirRP_Cat w80 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>"/>
                                                    </td>                            
                                                    <td rowspan="2" valign="middle">
                                                        REFERENCIA 
                                                    </td>
                                                    <td rowspan="2" valign="top">
                                                                <textarea cols="0" tabindex="10"  rows="2" id="txtRefDirRP_Cat" name="txtRefDirRP_Cat"  onkeypress="return permite(event, 'num_car')" class="w90 textUpper blockRP_Cat" ><c:out value="${predio.referencia}" default=""></c:out></textarea>
                                                </td>
                                            </tr>
                                            <tr>
                                                <td>(*)MANZANA</td>
                                                <td>
                                                    <input type="text" id="txtMznDirRP_Cat" list ="datalistManzanasMuniIRP_Cat" name="txtMznDirRP_Cat" maxlength="8" <c:if test="${predio!=null}">disabled value="<c:out value="${predio.getManzana()}" default=""></c:out>"</c:if>  <c:if test="${predio==null}"> onkeypress="return permite(event, 'num_car');"</c:if>  class="clDirRP_Cat w30 textUpper <c:if test="${predio==null}"> blockRP_Cat </c:if>"/>
                                                    </td>
                                                    <td>PISO </td>
                                                    <td>
                                                        <input type="text" id="txtPisoDirRP_Cat" name="txtPisoDirRP_Cat" onkeypress="return permite(event, 'num');"  class="clDirRP_Cat w80 blockRP_Cat" tabindex="8" />
                                                    </td>                                
                                                </tr>
                                                <tr><td class="tdIzq">(*)DIRECCI&Oacute;N </td> 
                                                    <td colspan="4"> <input type="text" id="txtDireccionRP_Cat" class="" name="txtDireccionRP_Cat" maxlength="100" style="width: 100%" readonly /></td>
                                                    <td><button type="button" id="btnAceptarDireccionRP_Cat" name="btnAceptarDireccionRP_Cat" class="blockRP_Cat" tabindex="11">ACEPTAR DIRECCI&Oacute;N</button></td>
                                                </tr>
                                            </tbody>
                                        </table>
                                    </div>  
                                </td></tr>
                            <tr><td><br /></td></tr>
                            <tr><td>
                                    <div align="center">
                                        <div align="left"><strong>DATOS COMPLEMENTARIOS DEL PREDIO</strong></div><hr/>
                                        <table class="w100" align="center" cellspacing="5">                                   
                                            <thead>
                                                <tr>
                                                    <th width="15%"></th><th width="4%"></th><th width="15%"></th><th width="1%"></th><th width="12%"></th><th width="4%"></th><th width="15%"></th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <tr>
                                                    <td>TIPO PROPIEDAD </td>
                                                    <td><input type="text" tabindex="12" id="txtIdTipoPropRP_Cat" name="txtIdTipoPropRP_Cat" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car')" class="w100 tdCent textUpper blockRP_Cat"/></td>
                                                    <td><input type="text" id="txtDescTipoPropRP_Cat" name="txtDescTipoPropRP_Cat" readonly class="w100 blockRP_Cat"/></td>
                                                    <td></td>
                                                    <td>AREA DEL LOTE </td>
                                                    <td><input type="text" tabindex="18" id="txtAreaRP_Cat" name="txtAreaRP_Cat" maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num')" class="w100 blockRP_Cat"/></td>
                                                    <td>m<sup>2</sup></td>
                                                </tr>
                                                <tr><td>RESERVORIO </td>
                                                    <td><input type="text" tabindex="13" id="txtIdTipoResRP_Cat" name="txtIdTipoResRP_Cat" maxlength="3" class="w100 tdCent textUpper blockRP_Cat"/></td>
                                                    <td><input type="text" id="txtDescTipoResRP_Cat" name="txtDescTipoResRP_Cat" readonly class="w100 blockRP_Cat"/></td>
                                                    <td></td>                                
                                                    <td>FRONTERA </td>
                                                    <td><input type="text" tabindex="19" id="txtFrenteraRP_Cat" name="txtFrenteraRP_Cat" maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num')" class="w100 blockRP_Cat"  /></td>
                                                    <td>m</td>
                                                </tr>
                                                <tr>
                                                    <td>PISCINA </td>
                                                    <td><input type="text" tabindex="14" id="txtIdPiscinaRP_Cat" name="txtIdPiscinaRP_Cat" maxlength="3" class="w100 tdCent textUpper blockRP_Cat"/></td>
                                                    <td><input type="text" id="txtDescPiscinaRP_Cat" name="txtDescPiscinaRP_Cat" maxlength="" readonly class="w100 blockRP_Cat"/></td>
                                                    <td></td>
                                                    <td>&Aacute;REA CONSTRUIDA </td>
                                                    <td><input type="text" tabindex="20" id="txtAreaConstRP_Cat" name="txtAreaConstRP_Cat" maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num')" class="w100 blockRP_Cat"/></td>
                                                    <td>m<sup>2</sup></td>
                                                </tr>
                                                <tr>
                                                    <td>MATERIAL DE CONST. </td>
                                                    <td><input type="text" tabindex="15" id="txtIdMatConstRP_Cat" name="txtIdMatConstRP_Cat" maxlength="3" class="w100 tdCent textUpper blockRP_Cat"/></td>
                                                    <td><input type="text" id="txtDescMatConstRP_Cat" name="txtDescMatConstRP_Cat" readonly class="w100 blockRP_Cat"/></td>
                                                    <td></td>
                                                    <td>PISTA</td>
                                                    <td><input type="text" id="txtIdFlagPistaRP_Cat" name="txtIdFlagPistaRP_Cat" style="width: 90%;" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" /></td>
                                                    <td><input type="text" id="txtDescFlagPistaRP_Cat" name="txtDescFlagPistaRP_Cat" style="width: 70%;" readonly /></td>
                                                </tr>                            
                                                <tr>
                                                    <td>TIPO COLECTOR DESAG&Uuml;E </td>
                                                    <td><input type="text" tabindex="16" id="txtIdTipoColDesRP_Cat" name="txtIdTipoColDesRP_Cat" maxlength="3" class="w100 tdCent textUpper blockRP_Cat"/></td>
                                                    <td><input type="text" id="txtDescTipoColDesRP_Cat" name="txtDescTipoColDesRP_Cat" readonly class="w100 blockRP_Cat"/></td>
                                                    <td></td>
                                                    <td>MATERIAL DE PISTA</td>
                                                    <td><input type="text" id="txtIdMaterialPistaRP_Cat" name="txtIdMaterialPistaRP_Cat" style="width: 90%;" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" /></td>
                                                    <td><input type="text" id="txtDescMaterialPistaRP_Cat" name="txtDescMaterialPistaRP_Cat" style="width: 70%;" readonly /></td>
                                                </tr>                                        
                                                <tr>
                                                    <td>HUERTO/JARD&Iacute;N</td>
                                                    <td><input type="text" tabindex="16" id="txtIdTipoHuertoJardinRP_Cat" name="txtIdTipoHuertoJardinRP_Cat" maxlength="3" class="w100 tdCent textUpper blockRP_Cat"/></td>
                                                    <td><input type="text" id="txtDescTipoHuertoJardinRP_Cat" name="txtDescTipoHuertoJardinRP_Cat" readonly class="w100 blockRP_Cat"/></td>
                                                    <td></td>
                                                    <td>VEREDA</td>
                                                    <td><input type="text" id="txtIdFlagVeredaRP_Cat" name="txtIdFlagVeredaRP_Cat" style="width: 90%;" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" /></td>
                                                    <td><input type="text" id="txtDescFlagVeredaRP_Cat" name="txtDescFlagVeredaRP_Cat" style="width: 70%;" readonly /></td>
                                                </tr>                                        
                                                <tr>
                                                    <td>N&Uacute;MERO DE HABITANTES </td>
                                                    <td colspan="2"><input type="text" tabindex="17" id="txtNumHabitantesRP_Cat" name="txtNumHabitantesRP_Cat" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num')" class="w30 blockRP_Cat"/>
                                                    </td>
                                                    <td></td>
                                                            <td colspan="3" align="left"><input type="checkbox" id="chckFlagHabitadoRP_Cat" name="chckFlagHabitadoRP_Cat" class="blockRP_Cat" <c:if test="${(vieneFact && predio.flagHabitado) || !vieneFact}"> checked </c:if>/>
                                                    <label for="chckFlagHabitadoRP_Cat">HABITADO</label>
                                                </td>
                                            </tr>                                        
                                            <tr>
                                                <td>N&Uacute;MERO DE PISOS </td>
                                                <td colspan="2"><input type="text" tabindex="17" id="txtNumPisosRP_Cat" name="txtNumPisosRP_Cat" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num')" class="w30 blockRP_Cat"/>
                                                </td>
                                                <td></td>
                                            </tr>                                        
                                            <tr><td></td></tr>
                                            <tr><td></td></tr>                                        
                                        </tbody>
                                    </table>
                                </div>
                            </td>
                        </tr>
                    <c:if test="${predio == null}">
                        <tr>
                            <td>
                                <div align="center">
                                    <div align="left"><strong>DATOS COMPLEMENTARIOS DEL PREDIO</strong></div><hr/>
                                    <table width="100%" align="center" cellspacing="5">
                                        <thead>
                                        <th width="22%"></th>
                                        <th width="25%"></th>
                                        <th width="22%"></th>
                                        <th width="31%"></th>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td colspan="4">
                                                    <label for="chkFlagEsConexionMasivaRP_Cat"><strong>&iquest;ES CONEXI&Oacute;N MASIVA&#63</strong></label>
                                                    &nbsp;<input type="checkbox" id="chkFlagEsConexionMasivaRP_Cat" name="chkFlagEsConexionMasivaRP_Cat"/>
                                                    &nbsp;<label id="lblInfoConexionMasivaRP_Cat" class="lbinfo"></label>
                                                </td>                                            
                                            </tr>
                                            <tr>
                                                <td>(*)PROYECTO DE CONEXI&Oacute;N</td>
                                                <td colspan="3">
                                                    <input type="text" id="txtIdCorrProyectoConexionRP_Cat" name="txtIdCorrProyectoConexionRP_Cat"  size="2" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" disabled readonly/>
                                                    <input type="text" id="txtDescCorrProyectoConexionRP_Cat" name="txtDescCorrProyectoConexionRP_Cat"  size="80" readonly />
                                                </td>
                                            </tr>
                                            <tr>
                                                <td >
                                                    (*)SERVICIO
                                                </td>
                                                <td>
                                                    <input type="text" size="2" id="txtIdServicioRP_Cat" name="txtIdServicioRP_Cat" class="tdCent" readonly/>
                                                    <input type="text" size="17" id="txtDescServicioRP_Cat" name="txtDescServicioRP_Cat" readonly />                                                
                                                </td>
                                                <td>
                                                    <label for="txtIdOrigenConexionRP_Cat">(*)ORIG. CONEXI&Oacute;N AGUA</label>
                                                </td>
                                                <td>
                                                    <input type="text" size="2" id="txtIdOrigenConexionRP_Cat" name="txtIdOrigenConexionRP_Cat" class="tdCent" readonly/>
                                                    <input type="text" size="25" id="txtDescOrigenConexionRP_Cat" name="txtDescOrigenConexionRP_Cat" readonly />
                                                </td>
                                            </tr>
                                            <tr class="tdServicioFaltanteRP_Cat">
                                                <td colspan="4"><label id="lblServicioFaltanteRP_Cat" class="lblBold">DATOS DEL SERVICIO FALTANTE: </label> (Si no existe la conexi&oacute;n deje los campos vacios)</td>
                                            </tr>
                                            <tr class="tdServicioFaltanteRP_Cat">
                                                <td>(*)PROYECTO DE CONEXI&Oacute;N</td>
                                                <td colspan="3">
                                                    <input type="text" id="txtIdCorrProyectoConexionFRP_Cat" name="txtIdCorrProyectoConexionFRP_Cat"  size="2" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="tdCent" disabled readonly/>
                                                    <input type="text" id="txtDescCorrProyectoConexionFRP_Cat" name="txtDescCorrProyectoConexionFRP_Cat"  size="80" readonly />
                                                </td>
                                            </tr>
                                            <tr class="tdServicioFaltanteRP_Cat">
                                                <td >
                                                    (*)SERVICIO
                                                </td>
                                                <td>
                                                    <input type="text" size="2" id="txtIdServicioFRP_Cat" name="txtIdServicioFRP_Cat" class="tdCent" readonly/>
                                                    <input type="text" size="17" id="txtDescServicioFRP_Cat" name="txtDescServicioFRP_Cat" readonly />                                                
                                                </td>
                                                <td>
                                                    <label for="txtIdOrigenConexionFRP_Cat"></label>
                                                </td>
                                                <td>
                                                    <input type="text" size="2" id="txtIdOrigenConexionFRP_Cat" name="txtIdOrigenConexionFRP_Cat" class="tdCent" readonly/>
                                                    <input type="text" size="25" id="txtDescOrigenConexionFRP_Cat" name="txtDescOrigenConexionFRP_Cat" readonly />
                                                </td>
                                            </tr>
                                            <tr><td colspan="4"></td></tr>
                                            <tr><td colspan="4"></td></tr>
                                        </tbody>
                                    </table>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div align="center">
                                    <div align="left"><strong>DATOS DEL TITULAR DEL PREDIO</strong></div><hr/>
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
                                                <td><input type="text" id="txtIdTipoDocRP_Cat" name="txtIdTipoDocRP_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');" class="w90 textUpper tdCent clDocCliRP_Cat" value="<c:if test="${predioTitular ne null}"> <c:out value="${predioTitular.idTipoDocumentoT}" default=""></c:out></c:if>" /></td>
                                                        <td><input type="text" id="txtDescTipoDocRP_Cat" name="txtDescTipoDocRP_Cat"  class="w100 textUpper clDocCliRP_Cat" readonly disabled></td>                                                    
                                                        <td class="tdIzq">&nbsp;(*)NUM.DOC.</td>
                                                        <td>
                                                            <input type="text" id="txtDocRP_Cat" name="txtDocAPT_Cat" class="w100 tdCent clDocCliRP_Cat" onkeydown="return permiteOnkeyDown(event, 'num');" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.idCliente}" default=""></c:out></c:if>">                                                
                                                        </td>
                                                        <td colspan="2" class="tdIzq">&nbsp;&nbsp;&nbsp;<button type="button" id="btnBuscarClienteRP_Cat" name="btnBuscarClienteRP_Cat">BUSCAR</button></td>
                                                    </tr>                                
                                                    <tr id="rowPersonaNaturalRP_Cat">
                                                        <td class="tdIzq">(*)NOMBRES</td>
                                                        <td align="" colspan="2"><input type="text" id="txtNombresRP_Cat" name="txtNombresRP_Cat" maxlength="80" class="w100 textUpper clDatCliRP_Cat" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:if test="${predioTitular ne null }"><c:if test="${ predioTitular.idTipoDocumentoT ne '2'}"> <c:out value="${predioTitular.nombre}" default=""></c:out></c:if></c:if>"></td>
                                                            <td class="tdIzq">&nbsp;(*)APE.PAT.</td>
                                                            <td><input type="text" id="txtApePatRP_Cat" name="txtApePatRP_Cat" maxlength="30" class="w100 textUpper clDatCliRP_Cat" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.apellidoPaterno}" default=""></c:out></c:if>"></td>
                                                        <td class="tdDer">(*)APE. MAT.</td>
                                                        <td><input type="text" id="txtApeMatRP_Cat" name="txtApeMatRP_Cat" maxlength="30" class="w100 textUpper clDatCliRP_Cat" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.apellidoMaterno}" default=""></c:out></c:if>"></td>
                                                    </tr>
                                                    <tr id="rowPersonaJuridicaRP_Cat">
                                                        <td class="tdIzq">(*)RAZ. SOCIAL</td>
                                                        <td colspan="4" class="tdIzq"><input type="text" id="txtRazSocialRP_Cat" name="txtRazSocialRP_Cat" maxlength="50" class="w100 textUpper clDatCliRP_Cat" value="<c:if test="${predioTitular ne null }"><c:if test="${ predioTitular.idTipoDocumentoT eq '2'}"><c:out value="${predioTitular.nombre}" default=""></c:out></c:if></c:if>" >
                                                            </td>
                                                            <td colspan="2"></td>
                                                        </tr>
                                                    </tbody>
                                                </table>
                                            </div>
                                        </td>
                                    </tr>
                    </c:if>
                    <tr>
                        <td>
                            <div align="center">
                                <table class="w100">
                                    <td class="lbinfo tdIzq">(*) Datos obligatorios.</td>
                                    <td align="right">
                                        <c:if test="${predio==null}">
                                            <input type="checkbox" id="chkMasivoRP_Cat" name="chkMasivoRP_Cat" class="blockRP_Cat"/>
                                            <label for="chkMasivoRP_Cat">MASIVO</label>                         
                                        </c:if>                                    
                                    </td>
                                </table>
                            </div>
                        </td>                        
                    </tr>
                </table>
                <br/>
                <div class="w90" align="center" >    
                    <c:if test="${predio==null}">
                        <button type="button" id="btnLimpiarRP_Cat" name="btnLimpiarRP_Cat" class="blockRP_Cat">NUEVO</button>
                    </c:if>
                    <button type="button" id="btnGuardarRP_Cat" name="btnGuardarRP_Cat" tabindex="21" class="blockRP_Cat">GUARDAR</button>

                    <button type="button" id="btnRegresarRP_Cat" name="btnRegresarRP_Cat">REGRESAR</button>

                    <button type="button" id="btnCancelarRP_Cat" name="btnCancelarRP_Cat">CERRAR</button>
                </div>
            </div>
            <div>
                <input type="hidden" id="txtHProvinciaRP_Cat" name="txtHProvinciaRP_Cat" value="<c:out value="${idProvinciaPredio}"></c:out>"/>
                <input type="hidden" id="txtHDistritoRP_Cat" name="txtHDistritoRP_Cat" value="<c:out value="${idDistritoPredio}"></c:out>"/>

                    <input type="hidden" id="txtHNumFactRP_Cat" name="txtHNumFactRP_Cat" value="<c:out value="${numFactibilidad}"></c:out>"/>
                <input type="hidden" id="txtHFlujoRP_Cat" name="txtHFlujoRP_Cat" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
                </div>
            </div>
        </form>
    </div>
    <div id="dialog-ConfirmaCancelarRP_Cat"></div>
    <div id="dialog-ConfirmaRegresarRP_Cat"></div>
    <div id="dialog-ConfirmaGuardarRP_Cat"></div>
    <datalist id="datalistManzanasMuniIRP_Cat">

    </datalist>
    <script type="text/javascript">
        var datosRP_Cat = {
        listProyectoConexiones : <c:if test="${predio ne null}">[]</c:if><c:if test="${predio eq null}">${listProyectoConexiones}</c:if>,
                listTOProyectoConexiones : <c:if test="${predio ne null}">[]</c:if><c:if test="${predio eq null}">getListaTOProyectoConexiones(${listProyectoConexiones})</c:if>
        };
        $(document).ready(function(){
        var lista = {
        listaZonasDirPredio :<c:if test="${listaZonasDirPredio eq null}">[]</c:if><c:if test="${listaZonasDirPredio ne null}">${listaZonasDirPredio}</c:if>,
                listaViasDirPredio :<c:if test="${listaViasDirPredio eq null}">[]</c:if><c:if test="${listaViasDirPredio ne null}">${listaViasDirPredio}</c:if>,
                listaSectorPredio :${listaSectorPredio},
                listaTipoConstruccionPredio :${listaTipoConstruccionPredio},
                listaTipoPropiedadPredio :${listaTipoPropiedadPredio},
                listaTipoReservorioPredio :${listaTipoReservorioPredio},
                listaTipoPiscinaPredio :${listaTipoPiscinaPredio},
                listaTipoMaterialConstruccionPredio :${listaTipoMaterialConstruccionPredio},
                listaTipoColectorDesaguePredio :${listaTipoColectorDesaguePredio},
                listaEstadoPredioPredio :${listaEstadoPredioPredio},
                listaManzanaMunicipal :${listaManzanaMunicipal},
                listaTipoServicio : <c:if test="${predio ne null}">[]</c:if><c:if test="${predio eq null}">${listaTipoServicio}</c:if>,
                listaOrigenConexionFisica : <c:if test="${predio ne null}">[]</c:if><c:if test="${predio eq null}">${listaOrigenConexionFisica}</c:if>,
                listaTipoDocSolicitante : <c:if test="${predio ne null}">[]</c:if><c:if test="${predio eq null}">${listaTipoDocSolicitante}</c:if>,
                listaTipoMaterialPista :${listaTipoMaterialPista},
                listaTipoHuertoJardin :${listaTipoHuertoJardin},
                listaRespuestaBasica :${listaRespuestaBasica}
        }
        inicializar_cat_registrarPredio('${predio}', lista);
        after_ready_cat_registrarPredio();
        });
</script>
