<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divRegistrarFactibilidadRF_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR FACTIBILIDAD</p>
            <div>
                <!--
                <input type="checkbox" id="chkMasivoRF_Cat" />&nbsp;<label  for="chkNoSolicitadoAguaRF_Cat"><b>Masivo</b></label>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <br/><br/>
                <div class="tdCent h30px" id="porMasivoRF_Cat">                                       
                    <input type="checkbox" id="chkMasivoAguaRF_Cat" />&nbsp;<label  for="chkMasivoAguaRF_Cat"><b>Agua</b></label>
                    &nbsp;&nbsp;
                    <input type="checkbox" id="chkMasivoDesagueRF_Cat" />&nbsp;<label  for="chkMasivoDesagueRF_Cat"><b>Desague</b></label>
                </div>
                -->
                <div class="tdCent h30px" id="porNumSolRF_Cat">                    
                    N&ordm; SOLICITUD &nbsp;
                    <input type="text" id="txtNumSolicitudRF_Cat" name="txtNumSolicitudRF_Cat" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="10" size="40" class="tdCent" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                    <button type="button" id="btnBuscarRF_Cat" name="btnBuscarRF_Cat">BUSCAR</button>                    
                </div>
                <hr><div id="mensaRF_Cat" class="mensaje "><span class="lbinfo">Ingrese n&uacute;mero de solicitud</span></div>
                <div id="mensajeReporteRF_Cat" ></div><hr>
                <table width="90%" align="center">
                    <thead>
                        <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">N° Solicitud </td>
                            <td> <input type="text"  id="lblNumSolicitudRF_Cat" class="txtLabel rstFactibilidadRF_Cat " align="left" disabled /></td>
                            <td align="left">Suministro </td>
                            <td> <input type="text"  id="txtNumInscripcionRF_Cat" class="txtLabel rstFactibilidadRF_Cat" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">Servicio solicitado </td>
                            <td ><input type="text" id="lblTipoServicio" class="txtLabel rstFactibilidadRF_Cat" align="left" disabled /></td>
                            <td align="left">Servicios existentes </td>
                            <td ><input type="text" id="txtServExistRF_Cat" class="txtLabel rstFactibilidadRF_Cat" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">Tipo de uso </td>
                            <td ><input type="text" id="lblTipoUso_RF_Cat" class="txtLabel rstFactibilidadRF_Cat" align="left" disabled /></td>
                            <td align="left">Tipo de edificacion </td>
                            <td ><input type="text" id="txtTipoEdi_RF_Cat" class="txtLabel rstFactibilidadRF_Cat" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">Solicitante </td>
                            <td colspan="3"><input type="text" id="lblNombreCLienteRF_Cat" align="left" class="txtLabel rstFactibilidadRF_Cat" disabled  /></td>
                        </tr>
                        <tr>
                            <td align="left">Direcci&oacute;n del predio </td>
                            <td  colspan="3"><input type="text" id="lblDireccion_PredioRF_Cat" align="left" class="txtLabel rstFactibilidadRF_Cat" disabled  /></td>
                        </tr>
                        <tr id="rowEstablecimientoRF_Cat">
                            <td align="left">Establecimiento</td>
                            <td  colspan="3">
                                <input type="text" id="lblEstablecimientoRF_Cat" align="left" class="txtLabel rstFactibilidadRF_Cat" disabled  />
                            </td>
                        </tr>
                        <tr><td></td></tr>
                        <tr><td><input type="hidden" id="hddTipoConexionRF_Cat" name="hddTipoConexionRF_Cat" align="left" />
                                <input type="hidden" id="hddTipoFactibilidad" name="hddTipoFactibilidad" align="left" />
                                <input type="hidden" id="hddTipoServFactRF_Cat" name="hddTipoServFactRF_Cat" align="left" />
                                <input type="hidden" id="hddNumInscripcionRF_Cat" name="hddNumInscripcionRF_Cat" align="left" />
                                <input type="hidden" id="hddNocRF_Cat" name="hddNocRF_Cat" align="left" /></td></tr>
                    </tbody>
                </table>
                <div id="tabs_Reg_Fact_Cat">
                    <ul>
                        <li><a id="t_tabs_1_RF_Cat" href="#tabs-1_RF_Cat">Generales</a></li>
                        <li><a id="t_tabs_2_RF_Cat" href="#tabs-2_RF_Cat">Materiales de la conexión</a></li>
                        <li><a id="t_tabs_3_RF_Cat" href="#tabs-3_RF_Cat"><div id="">Unidades de Uso</div></a></li>
                        <li><a id="t_tabs_4_RF_Cat" href="#tabs-4_RF_Cat">Datos de Campo</a></li>
                        <li><a id="t_tabs_5_RF_Cat" href="#tabs-5_RF_Cat">Datos Técnicos</a></li>
                        <li><a id="t_tabs_6_RF_Cat" href="#tabs-6_RF_Cat">Croquis</a></li>
                    </ul>
                    <div id="tabs-1_RF_Cat">
                        <form id="formFactibilidadRF_Cat">
                            <table width="100%" align="center" cellspacing="5">
                                <tr><td >
                                        <div id="divMensajeNoSolicitadoAguaRF_Cat">
                                            <input type="checkbox" id="chkNoSolicitadoAguaRF_Cat" ><label  for="chkNoSolicitadoAguaRF_Cat" class="lbinfo ">
                                                EL CLIENTE NO HA SOLICITADO FACTIBILIDAD DE SERV. DE AGUA, PERO PUEDE AGREGARLO SI SE ENCONTR&Oacute; FACTIBLE </label>
                                        </div>
                                    </td></tr>
                                <tr><td id="divConAguaRF_Cat"> 
                                        <table align="center" >
                                            <thead>
                                                <tr>
                                                    <th width="30%"></th>
                                                    <th width="5%"></th>
                                                    <th  width="10%"></th>
                                                    <th  width="5%"></th>
                                                    <th width="30%"></th>
                                                    <th width="5%"></th>
                                                    <th  width="10%"></th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <tr>
                                                    <td width="100%" colspan="7" align="left"><b>FACTIBILIDAD AGUA</b><br /><hr /></td>
                                                </tr>

                                                <tr><td></td></tr>
                                                <tr>
                                                    <td colspan="2"><input type="checkbox" id="chkResFactibilidadAgua" name="chkResFactibilidadAgua" /> <label for="chkResFactibilidadAgua" class="lbinfo">FACTIBILIDAD</label></td>
                                                    <td colspan="5"></td>
                                                </tr>
                                                <tr> <td >(*)ESTADO CONEXI&Oacute;N </td>
                                                    <td align=""><input type="text" id="txtIdEstadoConexCoaguaRF_Cat" name="txtIdEstadoConexCoaguaRF_Cat" size="5" class="tdCent rstFactAguaRF_Cat rstEstConexARF_Cat" maxlength="" tabindex="1"/></td>
                                                    <td><input type="text" id="txtDescEstadoConexCoaguaRF_Cat" name="txtDescEstadoConexCoaguaRF_Cat" maxlength="" class="rstFactAguaRF_Cat rstEstConexARF_Cat" readonly/> </td>
                                                    <td></td>
                                                    <td >(*)TIPO DE TERRENO</td>
                                                    <td align=""><input type="text" id="txtIdTipoTerrenoCoaguaRF_Cat" name="txtIdTipoTerrenoCoaguaRF_Cat" size="5"  class="tdCent rstFactAguaRF_Cat" maxlength="" tabindex="3"/></td>
                                                    <td><input type="text" id="txtDescTipoTerrenoCoaguaRF_Cat" name="txtDescTipoTerrenoCoaguaRF_Cat" class="rstFactAguaRF_Cat" maxlength="" readonly/> </td>
                                                </tr> 
                                                <tr>
                                                    <td ><label for="txtIdDiametroCoaguaRF_Cat">(*)DI&Aacute;METRO DE LA CONEXI&Oacute;N</label></td>
                                                    <td align=""><input type="text" id="txtIdDiametroCoaguaRF_Cat" name="txtIdDiametroCoaguaRF_Cat" size="5" class="tdCent rstFactAguaRF_Cat" maxlength="" tabindex="2"/></td>
                                                    <td><input type="text" id="txtDescDiametroCoaguaRF_Cat" name="txtDescDiametroCoaguaRF_Cat" maxlength="" class="rstFactAguaRF_Cat" readonly/></td>
                                                    <td></td>
                                                    <td >(*)LONG. A LA RED</td>
                                                    <td ><input type="text" id="txtlongredAguaRF_Cat" name="txtlongredRF_Cat"  size="5" maxlength="3" class="rstFactAguaRF_Cat" tabindex="5" /></td>
                                                    <td><label>mts.</label></td>
                                                </tr>
                                                <tr>                                                    
                                                    <td ><label for="txtIdDiametroRedConaguaRF_Cat">(*)DI&Aacute;METRO DE LA RED</label></td>
                                                    <td align=""><input type="text" id="txtIdDiametroRedConaguaRF_Cat" name="txtIdDiametroRedConaguaRF_Cat" size="5" class="tdCent rstFactAguaRF_Cat" maxlength="" tabindex="2"/></td>
                                                    <td><input type="text" id="txtDescDiametroResConaguaRF_Cat" name="txtDescDiametroRedConaguaRF_Cat" maxlength="" class="rstFactAguaRF_Cat" readonly/> </td>                                                                                                        
                                                    <td></td>
                                                    <td class="classLongitudConexEncontrada">(*)LONG. CONEX. ENCONTRADA</td>
                                                    <td class="classLongitudConexEncontrada"><input type="text" id="txtlongAguaSolicRF_Cat" name="txtlongAguaSolicRF_Cat"  size="5"  maxlength="3" class="rstFactAguaRF_Cat"   tabindex="6"/></td>
                                                    <td class="classLongitudConexEncontrada"><label>mts.</label></td>
                                                    <td >(*)PROFUNDIDAD </td>
                                                    <td colspan="2"><input type="text" id="txtprofundidadAguaRF_Cat" name="txtprofundidadAguaRF_Cat" class="rstFactAguaRF_Cat"  maxlength="6"  size="5" tabindex="7" /></td>
                                                    <td></td>
                                                </tr>
                                                <tr>

                                                    <td>(*)ORIGEN DE LA CONEXI&Oacute;N F&Iacute;SICA</td> 
                                                    <td align="">
                                                        <input type="text"  id="txtIdOrigenConexionCoaguaRF_Cat" name="txtIdOrigenConexionCoaguaRF_Cat" class="tdCent rstFactAguaRF_Cat" size="5" tabindex="4"/> 
                                                    </td>
                                                    <td>
                                                        <input type="text" id="txtDescOrigenConexionCoaguaRF_Cat"  readonly="" class="rstFactAguaRF_Cat"/>
                                                    </td>
                                                    <td></td>

                                                </tr>
                                                <tr>
                                                    <td colspan="4"></td>
                                                </tr>
                                            </tbody>
                                        </table>

                                    </td></tr>
                                <tr><td>
                                        <div id="divMensajeNoSolicitadoDesagueRF_Cat">
                                            <input type="checkbox" id="chkNoSolicitadoDesagueRF_Cat" ><label  for="chkNoSolicitadoDesagueRF_Cat" class="lbinfo ">
                                                EL CLIENTE NO HA SOLICITADO FACTIBILIDAD DE SERV. DE DESAG&Uuml;E, PERO PUEDE AGREGARLO SI SE ENCONTR&Oacute; FACTIBLE
                                            </label>
                                        </div>

                                    </td></tr>
                                <tr><td id="divConDesRF_Cat">
                                        <table align="center">
                                            <thead>
                                                <tr>
                                                    <th width="30%"></th>
                                                    <th width="5%"></th>
                                                    <th  width="10%"></th>
                                                    <th  width="5%"></th>
                                                    <th width="30%"></th>
                                                    <th width="5%"></th>
                                                    <th  width="10%"></th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <tr>
                                                    <td width="100%" colspan="7" align="left"><b>FACTIBILIDAD DESAG&Uuml;E</b><br /><hr /></td>
                                                <tr><td></td></tr>

                                                <tr>
                                                    <td colspan="2"><input type="checkbox" id="chkResFactibilidadDesague" name="chkResFactibilidadDesague"  /> <label for="chkResFactibilidadDesague" class="lbinfo" >FACTIBILIDAD</label></td>
                                                    <td colspan="5"></td>
                                                </tr>
                                                <tr>  
                                                    <td >(*)ESTADO  CONEXI&Oacute;N </td>
                                                    <td align=""><input type="text" id="txtIdEstadoConexCodesaRF_Cat" name="txtIdEstadoConexCodesaRF_Cat" size="5" class="tdCent rstFactDesagueRF_Cat rstEstConexDRF_Cat" maxlength="" tabindex="8"/></td>
                                                    <td><input type="text" id="txtDescEstadoConexCodesaRF_Cat" name="txtDescEstadoConexCodesaRF_Cat" maxlength="" class="rstFactDesagueRF_Cat rstEstConexDRF_Cat" readonly/> </td>
                                                    <td></td>
                                                    <td>(*)ORIGEN DE LA CONEXI&Oacute;N F&Iacute;SICA</td> 
                                                    <td align="">
                                                        <input type="text"  id="txtIdOrigenConexionCodesaRF_Cat" name="txtIdOrigenConexionCodesaRF_Cat" class="tdCent rstFactDesagueRF_Cat" size="5" tabindex="11"/> 
                                                    </td>
                                                    <td>
                                                        <input type="text" id="txtDescOrigenConexionCodesaRF_Cat"  readonly class="rstFactDesagueRF_Cat"/>
                                                    </td>
                                                </tr>
                                                <tr> 
                                                    <td >(*)DI&Aacute;METRO DE LA CONEXI&Oacute;N </td>
                                                    <td align=""><input type="text" id="txtIdDiametroCodesaRF_Cat" name="txtIdDiametroCodesaRF_Cat" size="5" class="tdCent rstFactDesagueRF_Cat"  maxlength="" tabindex="9"/></td>
                                                    <td><input type="text" id="txtDescDiametroCodesaRF_Cat" name="txtDescDiametroCodesaRF_Cat" maxlength="" class="rstFactDesagueRF_Cat" readonly/> </td>
                                                    <td></td>
                                                    <td>(*)TIPO DE DESAG&Uuml;E </td> 
                                                    <td>
                                                        <input type="text"  id="txtIdTipoDesagueCodesaRF_Cat"   name="txtIdTipoDesagueCodesaRF_Cat" class="tdCent rstFactDesagueRF_Cat" size="5" tabindex="12" maxlength="6"/>                                                         
                                                    </td>
                                                    <td>
                                                        <input type="text" id="txtDescTipoDesagueCodesaRF_Cat"  readonly class="rstFactDesagueRF_Cat"/>
                                                    </td>
                                                </tr>
                                                <tr>
                                                    <td ><label for="txtIdDiametroRedCodesaRF_Cat">(*)DI&Aacute;METRO DE LA RED</label></td>
                                                    <td align=""><input type="text" id="txtIdDiametroRedCondesaRF_Cat" name="txtIdDiametroRedCondesaRF_Cat" size="5" class="tdCent rstFactDesagueRF_Cat" maxlength="" tabindex="2"/></td>
                                                    <td><input type="text" id="txtDescDiametroRedCondesaRF_Cat" name="txtDescDiametroRedCondesaRF_Cat" maxlength="" class="rstFactDesagueRF_Cat" readonly/> </td>                                                                                                        
                                                    <td></td>
                                                    <td>(*)LONG. A LA RED </td>
                                                    <td><input type="text" id="txtlongredDesagueRF_Cat" name="txtlongredDesagueRF_Cat" class="rstFactDesagueRF_Cat"  size="5"  maxlength="3"  tabindex="13" /></td>
                                                    <td><label>mts.</label><label class="lbFracaso" ></label></td>
                                                </tr>
                                                <tr>    
                                                    <td >(*)TIPO DE TERRENO</td>
                                                    <td align=""><input type="text" id="txtIdTipoTerrenoCodesaRF_Cat" name="txtIdTipoTerrenoCodesaRF_Cat" size="5" class="tdCent rstFactDesagueRF_Cat" maxlength="" tabindex="10"/></td>
                                                    <td><input type="text" id="txtDescTipoTerrenoCodesaRF_Cat" name="txtDescTipoTerrenoCodesaRF_Cat" class="rstFactDesagueRF_Cat" maxlength="" readonly/> </td> 
                                                    <td></td>
                                                    <td class="classLongitudConexEncontrada">(*)LONG. CONEX. ENCONTRADA</td>
                                                    <td class="classLongitudConexEncontrada"><input type="text" id="txtlongDesaSolicRF_Cat" name="txtlongDesaSolicRF_Cat"  size="5"  maxlength="3" class="rstFactDesagueRF_Cat" tabindex="14"  /></td>
                                                    <td class="classLongitudConexEncontrada"><label>mts.</label></td>
                                                    <td>(*)PROFUNDIDAD</td>
                                                    <td colspan="2"><input type="text" id="txtprofundidadDesagueRF_Cat" name="txtprofundidadDesagueRF_Cat"  maxlength="6"  size="5" class="rstFactDesagueRF_Cat"  tabindex="15"  /></td>
                                                </tr>
                                                <tr>
                                                     
                                                </tr>
                                                <tr>
                                                    
                                                </tr>                                                
                                            </tbody>
                                        </table>
                                    </td>
                                </tr>
                                <tr><td style="position: relative">
                                        <table width="100%" align="center">
                                            <thead>
                                                <tr>
                                                    <th width="25%"></th>
                                                    <th width="15%"></th>
                                                    <th width="20%"></th>
                                                    <th width="40%"></th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <tr><td colspan="4"><b>CONDICIONES</b><br><hr></td></tr>
                                                <tr><td></td></tr>
                                                <tr>
                                                    <td><div id="lblContinuidadRF_Cat">CONTINUIDAD SERVICIO</div></td>
                                                    <td>
                                                        <input type="text" id="txtcontinuidadRF_Cat" size="5" maxlength="2" name="txtcontinuidadRF_Cat" onkeydown="return permiteOnkeyDown(event,'num');"  tabindex="15"/><label >&nbsp;hr.</label>
                                                    </td>
                                                    <td><div id="lblPresionAguaRF_Cat">PRESI&Oacute;N DE AGUA</div></td>
                                                    <td><input type="text" id="txtpresionRF_Cat" name="txtpresionRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');" size="5" maxlength="6"  tabindex="16" /><label >&nbsp;m.c.a</label></td>
                                                </tr>
                                                <tr>
                                                    <td><div id="lblRazonFactNegAguaRF_Cat">(*)RAZ&Oacute;N FACT. NEGATIVA AGUA</div></td>
                                                    <td colspan="3"><textarea  id="txtrazonnegAguaRF_Cat" name="txtrazonnegAguaRF_Cat"  rows="3" cols="50" maxlength ="300" class="textUpper" onkeydown="return permiteOnkeyDown(event,'all');" tabindex="17" disabled=""></textarea></td>
                                                </tr>
                                                <tr>
                                                    <td><div id="lblRazonFactNegDesagueRF_Cat">(*)RAZ&Oacute;N FACT. NEGATIVA DESAGUE</div></td>
                                                    <td colspan="3"><textarea  id="txtrazonnegDesagueRF_Cat" name="txtrazonnegDesagueRF_Cat"  rows="3" cols="50" maxlength ="300" class="textUpper" onkeydown="return permiteOnkeyDown(event,'all');" tabindex="17" disabled=""></textarea></td>
                                                </tr>
                                                <tr>
                                                    <td>OBSERVACIONES </td>
                                                    <td colspan="3">
                                                        <textarea id="txtobserRF_Cat" name="txtobserRF_Cat" rows="3" cols="50" maxlength ="500" class="textUpper" tabindex="18"  ></textarea>
                                                    </td>
                                                </tr>
                                                                                                  
                                                <tr>
                                                    <td colspan="7"><input type="checkbox" id="chkServidumbre_RF_Cat" name="chkServidumbre_RF_Cat" value="1"/><label>Se necesita documento de autorización para el paso de la cañería (Servidumbre) </label></td>
                                                </tr>
<!--                                                <tr>
                                                    <td colspan="7"><input type="checkbox" id="chkAmpliacionInfraestructura_RF_Cat"  name="chkAmpliacionInfraestructura_RF_Cat" /><label>Se necesita ampliación de la red debido a la inexistencia de los mismos en la zona</label></td>                           
                                                </tr>-->
<!--                                                <tr>
                                                     <td align="center" colspan="3">
                                                         <input type="checkbox" id="chkAmplitudAgua_RF_Cat" name="chkAmplitudAgua_RF_Cat" class="amplitud_RF amplitud_agua_RF" /><label for="chkAmplitudAgua_RF_Cat" class="amplitud_agua_RF amplitud_RF" id="etiquetaAgua">Agua metros tendido Tuberia</label>
                                                        <input type="text" id="txtMetrosTendidoTuberiaAgua"  size="3" class="amplitud_RF amplitud_agua_RF" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                                                        <input type="text" id="txtMontoAmpliacionAgua"  size="3" class="amplitud_RF amplitud_agua_RF"/> 
                                                        <input type="checkbox" id="chkAmplitudDesague_RF_Cat" name="chkAmplitudDesague_RF_Cat" class="amplitud_RF amplitud_desague_RF" /><label for="chkAmplitudDesague_RF_Cat" class="amplitud_RF amplitud_desague_RF" id="etiquetaDesague">Desague metros tendido Tuberia</label>
                                                        <input type="text" id="txtMetrosTendidoTuberiaDesague"  size="3" class="amplitud_RF amplitud_desague_RF" onkeydown="return permiteOnkeyDown(event, 'num');"/> 
                                                        <input type="text" id="txtMontoAmpliacionDesagueAmplitud"  size="3" class="amplitud_RF amplitud_desague_RF"/> 
                                                    </td>
                                                </tr>-->
<!--                                                <tr >
                                                    <td colspan="2"><input type="checkbox" id="chkSupervisionObras_RF_Cat"  name="chkSupervisionObras_RF_Cat" value="2"/><label>Supervisión de obras        </label>
                                               
                                                    </td>  
                                                    <td colspan="2">
                                                      <label>N° de horas</label>
                                                      <input type="text" id="txtNumHorasSupervisionObrasRF_Cat" disabled size="3"/>
                                                    </td>
                                                    
                                                </tr>-->
<!--                                                <tr >
                                                    <td colspan="2"><input type="checkbox" id="chkRevisionProyecto_RF_Cat"  name="chkRevisionProyecto_RF_Cat" value="2"/><label>Revisión de proyectos</label><br/><br/></td>                           
                                                     <td colspan="2">
                                                      <label>N° de horas</label>
                                                      <input type="text" id="txtNumHorasRevisionProyectoRF_Cat" disabled size="3"/>
                                                    </td>
                                                </tr>-->
                                                
                                            </tbody>
                                        </table>
                                    </td></tr>
                                <tr><td colspan="3" class="lbinfo">(*) Datos obligatorios.</td></tr>
                                <tr>
                                    <td colspan="3" align="center"> </td>
                                </tr>
                                </tbody>
                            </table>
                        </form>
                    </div>
                    <div id="tabs-2_RF_Cat">

                        <div class="tdIzq w95"><p/><b> MATERIALES REQUERIDOS PARA LA INSTALACION DE CONEXIONES</b><br><hr></div>
                        <br/>
                        <div id="tabs_Materiales_Cat" class="h380px w95" >
                            <ul>
                                <li><a id="tabs_MatAguaRegFac_Cat" href="#tabsMatAguaRegFac_Cat">MATERIALES AGUA</a></li>
                                <li><a id="tabs_MatDesagueFac_Mac" href="#tabsMatDesagueRegFac_Cat">MATERIALES ALCANTARILLADO</a></li>
                            </ul>
<!--                            <div id="tabsMatAguaRegFac_Cat" align="center">
                                <table id="listMatAguaRegFac_Cat" ></table>
                                <div id="plistMatAguaRegFac_Cat"></div>
                            </div>                    -->
<!--                            <div id="tabsMatDesagueRegFac_Cat">
                                <table id="listMatDesagueRegFac_Cat"></table>
                                <div id="plistMatDesagueRegFac_Cat"></div>
                            </div>-->
                            <!--<br/>-->
                            <div id="tabsMatAguaRegFac_Cat">
                                <!--                                <input type="text" id="txtDiaTuberiaAgua_RF_Cat" name="txtDiaTuberiaAgua_RF_Cat" size="5" maxlength="5" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num')"/>-->
                                <div class="tdIzq" style="width: 600px; padding-bottom: 8px">
                                    <input type="checkbox" id="chkMaterialesAguaRegFac_cat" name="chkMaterialesAguaRegFac_cat" class="tdIzq"/>
                                    <label for="chkMaterialesAguaRegFac_cat" class="lblBold">&iquest;REQUIERE MATERIALES PARA CONEXI&Oacute;N DE AGUA&#63</label>
                                </div>                                
                                <table id="tablaMatAguaRegFac_Cat">
                                    <thead>
                                        <tr>
                                            <th>idMaterial</th>
                                            <th>cantidad</th>
                                            <th>unidadDeMedida</th>
                                            <th>descripcion</th>
                                            <th>tipoMaterial</th>                                            
                                            <th>diametro</th>                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td id="txtIdTuberiaAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanTuberiaAgua_RF_Cat" name="txtCanTuberiaAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>MI</td>
                                            <td>Tuberia</td>
                                            <td>
                                                <input type="text" id="txtTipoMatTuberiaAgua_RF_Cat" name="txtTipoMatTuberiaAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatTuberiaAgua_RF_Cat" name="txtDescTipoMatTuberiaAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>                                            
                                            <td>
                                                <input type="text" id="txtDiaTuberiaAgua_RF_Cat" name="txtDiaTuberiaAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaTuberiaAgua_RF_Cat" name="txtDescDiaTuberiaAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdAbrazAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanAbrazAgua_RF_Cat" name="txtCanAbrazAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Abrazadera</td>
                                            <td>
                                                <input type="text" id="txtTipoMatAbrazAgua_RF_Cat" name="txtTipoMatAbrazAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatAbrazAgua_RF_Cat" name="txtDescTipoMatAbrazAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaAbrazAgua_RF_Cat" name="txtDiaAbrazAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaAbrazAgua_RF_Cat" name="txtDescDiaAbrazAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdLLavCorpAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanLLavCorpAgua_RF_Cat" name="txtCanLLavCorpAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Llave Corporation</td>
                                            <td>
                                                <input type="text" id="txtTipoMatLLavCorpAgua_RF_Cat" name="txtTipoMatLLavCorpAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatLLavCorpAgua_RF_Cat" name="txtDescTipoMatLLavCorpAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaLLavCorpAgua_RF_Cat" name="txtDiaLLavCorpAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaLLavCorpAgua_RF_Cat" name="txtDescDiaLLavCorpAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdMedidorAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanMedidorAgua_RF_Cat" name="txtCanMedidorAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Medidor</td>
                                            <td>
                                                <input type="text" id="txtTipoMatMedidorAgua_RF_Cat" name="txtTipoMatMedidorAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatMedidorAgua_RF_Cat" name="txtDescTipoMatMedidorAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaMedidorAgua_RF_Cat" name="txtDiaMedidorAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaMedidorAgua_RF_Cat" name="txtDescDiaMedidorAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdMarTapAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanMarTapAgua_RF_Cat" name="txtCanMarTapAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Juego</td>
                                            <td>Marco-Tapa</td>
                                            <td>
                                                <input type="text" id="txtTipoMatMarTapAgua_RF_Cat" name="txtTipoMatMarTapAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatMarTapAgua_RF_Cat" name="txtDescTipoMatMarTapAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaMarTapAgua_RF_Cat" name="txtDiaMarTapAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaMarTapAgua_RF_Cat" name="txtDescDiaMarTapAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdCajMedAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanCajMedAgua_RF_Cat" name="txtCanCajMedAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Caja de medidor</td>
                                            <td>
                                                <input type="text" id="txtTipoMatCajMedAgua_RF_Cat" name="txtTipoMatCajMedAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatCajMedAgua_RF_Cat" name="txtDescTipoMatCajMedAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaCajMedAgua_RF_Cat" name="txtDiaCajMedAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaCajMedAgua_RF_Cat" name="txtDescDiaCajMedAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdRacorAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanRacorAgua_RF_Cat" name="txtCanRacorAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Racor(Niple, Tuerca y empaque)</td>
                                            <td>
                                                <input type="text" id="txtTipoMatRacorAgua_RF_Cat" name="txtTipoMatRacorAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatRacorAgua_RF_Cat" name="txtDescTipoMatRacorAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaRacorAgua_RF_Cat" name="txtDiaRacorAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaRacorAgua_RF_Cat" name="txtDescDiaRacorAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdUPRAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanUPRAgua_RF_Cat" name="txtCanUPRAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>UPR(Adaptador)</td>
                                            <td>
                                                <input type="text" id="txtTipoMatUPRAgua_RF_Cat" name="txtTipoMatUPRAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatUPRAgua_RF_Cat" name="txtDescTipoMatUPRAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaUPRAgua_RF_Cat" name="txtDiaUPRAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaUPRAgua_RF_Cat" name="txtDescDiaUPRAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdUniMixtasAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanUniMixtasAgua_RF_Cat" name="txtCanUniMixtasAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Uniones mixtas</td>
                                            <td>
                                                <input type="text" id="txtTipoMatUniMixtasAgua_RF_Cat" name="txtTipoMatUniMixtasAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatUniMixtasAgua_RF_Cat" name="txtDescTipoMatUniMixtasAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaUniMixtasAgua_RF_Cat" name="txtDiaUniMixtasAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaUniMixtasAgua_RF_Cat" name="txtDescDiaUniMixtasAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdLLavPasoAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanLLavPasoAgua_RF_Cat" name="txtCanLLavPasoAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Llaves de Paso</td>
                                            <td>
                                                <input type="text" id="txtTipoMatLLavPasoAgua_RF_Cat" name="txtTipoMatLLavPasoAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatLLavPasoAgua_RF_Cat" name="txtDescTipoMatLLavPasoAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaLLavPasoAgua_RF_Cat" name="txtDiaLLavPasoAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaLLavPasoAgua_RF_Cat" name="txtDescDiaLLavPasoAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdCinTeflonAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanCinTeflonAgua_RF_Cat" name="txtCanCinTeflonAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Cinta Teflón</td>
                                            <td>
                                                <input type="text" id="txtTipoMatCinTeflonAgua_RF_Cat" name="txtTipoMatCinTeflonAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatCinTeflonAgua_RF_Cat" name="txtDescTipoMatCinTeflonAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaCinTeflonAgua_RF_Cat" name="txtDiaCinTeflonAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaCinTeflonAgua_RF_Cat" name="txtDescDiaCinTeflonAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdPegamentoAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanPegamentoAgua_RF_Cat" name="txtCanPegamentoAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Gln</td>
                                            <td>Pegamento</td>
                                            <td>
                                                <input type="text" id="txtTipoMatPegamentoAgua_RF_Cat" name="txtTipoMatPegamentoAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatPegamentoAgua_RF_Cat" name="txtDescTipoMatPegamentoAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaPegamentoAgua_RF_Cat" name="txtDiaPegamentoAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaPegamentoAgua_RF_Cat" name="txtDescDiaPegamentoAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdCodoAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanCodoAgua_RF_Cat" name="txtCanCodoAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Codo 90°</td>
                                            <td>
                                                <input type="text" id="txtTipoMatCodoAgua_RF_Cat" name="txtTipoMatCodoAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatCodoAgua_RF_Cat" name="txtDescTipoMatCodoAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaCodoAgua_RF_Cat" name="txtDiaCodoAgua_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaCodoAgua_RF_Cat" name="txtDescDiaCodoAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdCementoAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanCementoAgua_RF_Cat" name="txtCanCementoAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Bls</td>
                                            <td>Cemento</td>
                                            <td>
                                                <input type="text" id="txtTipoMatCementoAgua_RF_Cat" name="txtTipoMatCementoAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatCementoAgua_RF_Cat" name="txtDescTipoMatCementoAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaCementoAgua_RF_Cat" name="txtDiaCementoAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaCementoAgua_RF_Cat" name="txtDescDiaCementoAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdArenaGruesaAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanArenaGruesaAgua_RF_Cat" name="txtCanArenaGruesaAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Latas</td>
                                            <td>Arena gruesa</td>
                                            <td>
                                                <input type="text" id="txtTipoMatArenaGruesaAgua_RF_Cat" name="txtTipoMatArenaGruesaAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatArenaGruesaAgua_RF_Cat" name="txtDescTipoMatArenaGruesaAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaArenaGruesaAgua_RF_Cat" name="txtDiaArenaGruesaAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaArenaGruesaAgua_RF_Cat" name="txtDescDiaArenaGruesaAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdPieChanAgua_RF_Cat"></td>
                                            <td><input type="text" id="txtCanPieChanAgua_RF_Cat" name="txtCanPieChanAgua_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Latas</td>
                                            <td>Piedra Chancada de 1/2"</td>
                                            <td>
                                                <input type="text" id="txtTipoMatPieChanAgua_RF_Cat" name="txtTipoMatPieChanAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatPieChanAgua_RF_Cat" name="txtDescTipoMatPieChanAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" />
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaPieChanAgua_RF_Cat" name="txtDiaPieChanAgua_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatAgua_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaPieChanAgua_RF_Cat" name="txtDescDiaPieChanAgua_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>

                                    </tbody>
                                </table>
                            </div>

                            <div id="tabsMatDesagueRegFac_Cat">
                                <div class="tdIzq" style="width: 600px; padding-bottom: 8px">
                                    <input type="checkbox" id="chkMaterialesDesagueRegFac_cat" name="chkMaterialesDesagueRegFac_cat" class="tdIzq"/>
                                    <label for="chkMaterialesDesagueRegFac_cat" class="lblBold">&iquest;REQUIERE MATERIALES PARA CONEXI&Oacute;N DE DESAG&Uuml;E&#63</label>
                                </div>                                
                                <table id="tablaMatDesagueRegFac_Cat">
                                    <thead>
                                        <tr>
                                            <th>idMaterial</th>
                                            <th>cantidad</th>
                                            <th>unidadDeMedida</th>
                                            <th>descripcion</th>
                                            <th>tipoMaterial</th>
                                            <th>diametro</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td id="txtIdTuberiaDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanTuberiaDes_RF_Cat" name="txtCanTuberiaDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>MI</td>
                                            <td>Tuberia</td>
                                            <td>
                                                <input type="text" id="txtTipoMatTuberiaDes_RF_Cat" name="txtTipoMatTuberiaDes_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatTuberiaDes_RF_Cat" name="txtDescTipoMatTuberiaDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaTuberiaDes_RF_Cat" name="txtDiaTuberiaDes_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaTuberiaDes_RF_Cat" name="txtDescDiaTuberiaDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdCachimbaDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanCachimbaDes_RF_Cat" name="txtCanCachimbaDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Cachimba</td>
                                            <td>
                                                <input type="text" id="txtTipoMatCachimbaDes_RF_Cat" name="txtTipoMatCachimbaDes_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatCachimbaDes_RF_Cat" name="txtDescTipoMatCachimbaDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaCachimbaDes_RF_Cat" name="txtDiaCachimbaDes_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaCachimbaDes_RF_Cat" name="txtDescDiaCachimbaDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdAnillosDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanAnillosDes_RF_Cat" name="txtCanAnillosDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Anillos</td>
                                            <td>
                                                <input type="text" id="txtTipoMatAnillosDes_RF_Cat" name="txtTipoMatAnillosDes_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatAnillosDes_RF_Cat" name="txtDescTipoMatAnillosDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaAnillosDes_RF_Cat" name="txtDiaAnillosDes_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaAnillosDes_RF_Cat" name="txtDescDiaAnillosDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdMarTapDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanMarTapDes_RF_Cat" name="txtCanMarTapDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Juego</td>
                                            <td>Marco - Tapa</td>
                                            <td>
                                                <input type="text" id="txtTipoMatMarTapDes_RF_Cat" name="txtTipoMatMarTapDes_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatMarTapDes_RF_Cat" name="txtDescTipoMatMarTapDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaMarTapDes_RF_Cat" name="txtDiaMarTapDes_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaMarTapDes_RF_Cat" name="txtDescDiaMarTapDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdCajRegDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanCajRegDes_RF_Cat" name="txtCanCajRegDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Unidad</td>
                                            <td>Caja de Registro</td>
                                            <td>
                                                <input type="text" id="txtTipoMatCajRegDes_RF_Cat" name="txtTipoMatCajRegDes_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatCajRegDes_RF_Cat" name="txtDescTipoMatCajRegDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaCajRegDes_RF_Cat" name="txtDiaCajRegDes_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaCajRegDes_RF_Cat" name="txtDescDiaCajRegDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdPegamentoDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanPegamentoDes_RF_Cat" name="txtCanPegamentoDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Gln</td>
                                            <td>Pegamento</td>
                                            <td>
                                                <input type="text" id="txtTipoMatPegamentoDes_RF_Cat" name="txtTipoMatPegamentoDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatPegamentoDes_RF_Cat" name="txtDescTipoMatPegamentoDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaPegamentoDes_RF_Cat" name="txtDiaPegamentoDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaPegamentoDes_RF_Cat" name="txtDescDiaPegamentoDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdAlambreDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanAlambreDes_RF_Cat" name="txtCanAlambreDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Kg</td>
                                            <td>Alambre N&ordm; 16</td>
                                            <td>
                                                <input type="text" id="txtTipoMatAlambreDes_RF_Cat" name="txtTipoMatAlambreDes_RF_Cat" size="3" maxlength="3" class="tdCent txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatAlambreDes_RF_Cat" name="txtDescTipoMatAlambreDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaAlambreDes_RF_Cat" name="txtDiaAlambreDes_RF_Cat" size="3" maxlength="3" class="tdCent txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaAlambreDes_RF_Cat" name="txtDescDiaAlambreDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdYesoDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanYesoDes_RF_Cat" name="txtCanYesoDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Bls</td>
                                            <td>Yeso</td>
                                            <td>
                                                <input type="text" id="txtTipoMatYesoDes_RF_Cat" name="txtTipoMatYesoDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatYesoDes_RF_Cat" name="txtDescTipoMatYesoDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaYesoDes_RF_Cat" name="txtDiaYesoDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaYesoDes_RF_Cat" name="txtDescDiaYesoDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdCementoDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanCementoDes_RF_Cat" name="txtCanCementoDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>Bls</td>
                                            <td>Cemento</td>
                                            <td>
                                                <input type="text" id="txtTipoMatCementoDes_RF_Cat" name="txtTipoMatCementoDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatCementoDes_RF_Cat" name="txtDescTipoMatCementoDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaCementoDes_RF_Cat" name="txtDiaCementoDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaCementoDes_RF_Cat" name="txtDescDiaCementoDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdArenaGruesaDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanArenaGruesaDes_RF_Cat" name="txtCanArenaGruesaDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>latas</td>
                                            <td>Arena Gruesa</td>
                                            <td>
                                                <input type="text" id="txtTipoMatArenaGruesaDes_RF_Cat" name="txtTipoMatArenaGruesaDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatArenaGruesaDes_RF_Cat" name="txtDescTipoMatArenaGruesaDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaArenaGruesaDes_RF_Cat" name="txtDiaArenaGruesaDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaArenaGruesaDes_RF_Cat" name="txtDescDiaArenaGruesaDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td id="txtIdPiedraChancadaDes_RF_Cat"></td>
                                            <td><input type="text" id="txtCanPiedraChancadaDes_RF_Cat" name="txtCanPiedraChancadaDes_RF_Cat" size="6" maxlength="4" class="tdCent txtCantidadDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                            <td>latas</td>
                                            <td>Piedra Chancada de 1/2"</td>
                                            <td>
                                                <input type="text" id="txtTipoMatPiedraChancadaDes_RF_Cat" name="txtTipoMatPiedraChancadaDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtTipoMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescTipoMatPiedraChancadaDes_RF_Cat" name="txtDescTipoMatPiedraChancadaDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDiaPiedraChancadaDes_RF_Cat" name="txtDiaPiedraChancadaDes_RF_Cat" size="3" maxlength="3" class="tdCent hiddenMaterialesOcultar_RF_Cat txtDiametroMatDes_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                                <input type="text" id="txtDescDiaPiedraChancadaDes_RF_Cat" name="txtDescDiaPiedraChancadaDes_RF_Cat" size="6" maxlength="6" disabled class="tdCent hiddenMaterialesOcultar_RF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </div>

                            <!--
                            <table width="650px" cellspacing="5" align="center">
                                <thead>
                                    <tr>
                                        <th width="5%"></th>
                                        <th width="15%"></th>
                                        <th width="35%"></th>
                                        <th width="15%"></th>
                                        <th width="30%"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr><td></td></tr>
                                    <tr><td></td>
                                        <td>(*) TIPO SERVICIO </td>
                                        <td><input type="text" id="txtIdTipoConexionRF_Cat" name="txtIdTipoConexionRF_Cat" size="5" maxlength="3" class="tdCent rstMaterialesRF_Cat rstTipoConexRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="19"/>
                                            <input type="text" id="txtDescTipoConexionRF_Cat" name="txtDescTipoConexionRF_Cat" disabled size="23" class="rstMaterialesRF_Cat rstTipoConexRF_Cat"/>
                                        </td>
                                        <td>DIAMETRO </td>
                                        <td>
                                            <input type="text" id="txtDiametroRF_Cat" name="txtDiametroRF_Cat" size="5" maxlength="3" class="tdCent rstMaterialesRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="22"/>
                                            <input type="text" id="txtDiametroRF_Cat2" name="txtDiametroRF_Cat2" size="15" disabled class="rstMaterialesRF_Cat" />
                                        </td>
                                    </tr>
                                    <tr><td></td>
                                        <td >(*) MATERIAL </td>
                                        <td>    <input type="text" id="txtIdMaterialRF_Cat" name="txtIdMaterialRF_Cat"  maxlength="3" size="5" class="tdCent rstMaterialesRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="20"/>
                                            <input type="text" id="txtTipoMaterialRF_Cat" name="txtTipoMaterialRF_Cat" maxlength="3"  size="5" class="tdCent rstMaterialesRF_Cat" disabled/>
                                            <input type="text" id="txtDescMaterialRF_Cat" name="txtDescMaterialRF_Cat" size="15" disabled class ="rstMaterialesRF_Cat"/>
                                        </td>
                                        <td>(*) CANTIDAD </td>
                                        <td>
                                            <input type="text" id="txtCantidadRF_Cat" name="txtCantidadRF_Cat" size="5" maxlength="3" class="tdCent rstMaterialesRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="23"/>
                                        </td>
                                    </tr>
                                    <tr><td></td>  
                                        <td> TIPO MATERIAL </td><td>
                                            <input type="text" id="txttipo_materialRF_Cat" name="txttipo_materialRF_Cat" size="5" maxlength="3" class="tdCent rstMaterialesRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="21"/>
                                            <input type="text" id="txttipo_materialRF_Cat2" name="txttipo_materialRF_Cat2" size="23" disabled class="rstMaterialesRF_Cat" />
                                        </td>
                                    </tr>
                                    <tr>
                                        <td colspan="5" align="right"><button type="button" id="btnAgregarMat_RF_Cat" name="btnAgregarMat_RF_Cat" tabindex="24">AGREGAR MATERIAL</button></td>
                                    </tr>
                                    <tr><td colspan="5" align="center">
                                            <p /><div id="divTablaMaterialesRF_Cat"></div><p />
                                        </td></tr>
                                    <tr>
                                        <td colspan="5" class="lbinfo" align="left">(*) Datos Obligatorios.</td>
                                    </tr>
                                </tbody>
                            </table>
                            -->
                        </div>
                    </div>
                    <div id="tabs-3_RF_Cat">
                        <div class="tdIzq w95"><p /><b>UNIDADES DE USO</b><br><hr></div>
                        <table width="650px" cellspacing="5">
                            <tr><td align="center">
                                    <table cellspacing="5" align="center">
                                        <tr><td></td></tr>
                                        <tr>
                                            <td>(*)CATEGOR&Iacute;A </td>
                                            <td><input type="text" id="txtUnidUsoRF_Cat" name="txtUnidUsoRF_Cat" size="5" maxlength="3" class="tdCent rstUniUsoRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');" tabindex="26"/>
                                                <input type="text" id="txtUnidUsoRF_Cat2" name="txtUnidUsoRF_Cat2" size="12" disabled class="rstUniUsoRF_Cat"/>
                                                &nbsp;
                                                <input type="checkbox" id="chkUnidUsoTemRF_Cat" name="chkUnidUsoTemRF_Cat" tabindex="27"/>                                                
                                                <label for="chkUnidUsoTemRF_Cat" style="font-size: 9px ; text-align: justify">TEMPORAL</label>
                                                &nbsp;&nbsp;&nbsp;
                                                <label id="lblUniUsoRF_cat">DURACION</label>&nbsp;
                                                <input type="text" id="txtDurTemUniUsoR_Cat" name="txtDurTemUniUsoR_Cat" maxlength="2" size="5" class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num');" disabled/>
                                                Meses.
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>(*)DESCRIPCI&Oacute;N</td>
                                            <td><textarea tabindex="28" type="text" id="txtdescUsoRF_Cat" name="txtdescUsoRF_Cat" maxlength="50"  rows="1" cols="56" class="textUpper rstUniUsoRF_Cat" onkeydown="return permiteOnkeyDown(event,'car');"  ></textarea></td>
                                        </tr>
                                        <tr>
                                            <td class="tdTop"><div id ="lblCiiuRF_Cat">CIIU </div></td>
                                            <td>
                                                <input class="tdTop" tabindex="29" type="text" id="txtciiuRF_Cat" name="txtciiuRF_Cat" size="5" maxlength="10" class="tdCent rstUniUsoRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');"/>
                                                <textarea type="text" id="txtciiuRF_Cat2" cols="50" rows="4" name="txtciiuRF_Cat2" disabled class="tdTop"></textarea>                                                
                                            </td>
                                        </tr>
                                        <tr></tr>
                                        <tr>
                                            <td class="tdTop" colspan="2" align="center"><button class="tdTop" type="button" id="btnAgregarUnidUsuRF_Cat" name="btnAgregarUnidUsuRF_Cat" tabindex="30">Agregar</button></td>
                                        </tr>
                                    </table>
                                </td>
                            </tr>
                            <!--                            <tr><td align="right" ></td> </tr>-->
                            <tr><td align="center"><p /><div id="divTablaUnidUsoRF_Cat"></div><p/></td></tr>
                            <tr><td class="lbinfo" align="left">(*) Datos obligatorios.</td></tr>
                        </table>
                    </div>
                    <div id="tabs-4_RF_Cat">
                        <div class="tdIzq w95"><p/><b>TIPO DE PREDIO</b><br><hr></div>
                        <br/>
                        <table>
                            <tr>
                                <td><input type="checkbox" id="chkHabitado_RF_Cat" name="chkHabitado_RF_Cat" value="1"/><label for="chkHabitado_RF_Cat">HABITADO</label></td>
                                <td><input type="checkbox" id="chkDeshabitado_RF_Cat"  name="chkDeshabitado_RF_Cat" value="2"/><label for="chkDeshabitado_RF_Cat">DESHABITADO</label></td>                                                                        
                            </tr>
                            <tr>
                                <td><input type="checkbox" id="chkTerrenoAConstruir_RF_Cat"  name="chkTerrenoAConstruir_RF_Cat" value="3"/><label for="chkTerrenoAConstruir_RF_Cat">TERRENO A CONSTRUIR</label></td>
                                <td><input type="checkbox" id="chkConstruccionParalizada_RF_Cat"  name="chkConstruccionParalizada_RF_Cat" value="6"/><label for="chkConstruccionParalizada_RF_Cat">CONTRUCCI\xD3N PARALIZADA</label></td>                                                                        
                            </tr>                                
                            <tr>
                                <td><input type="checkbox" id="chkAConstruir2Nivel_RF_Cat" name="chkAConstruir2Nivel_RF_Cat" value="5"/><label for="chkAConstruir2Nivel_RF_Cat">A CONSTRUIR HASTA 2° NIVEL</label></td>

                                <td><div id="div_chkCajaMedidorTapaAgua_RF_Cat">
                                        <input type="checkbox" id="chkCajaMedidorTapaAgua_RF_Cat"  name="chkCajaMedidorTapaAgua_RF_Cat" value="4" disabled="true"/><label for="chkCajaMedidorTapaAgua_RF_Cat">CON CAJA MEDIDOR Y TAPA(AGUA)</label>
                                    </div></td>
                            </tr>
                            <tr>
                                <td><input type="checkbox" id="chkConPuntoAguaInterno_RF_Cat"  name="chkConPuntoAguaInterno_RF_Cat" value="7"/><label for="chkConPuntoAguaInterno_RF_Cat">CON PUNTO DE AGUA INTERNO</label></td>
                                <td><div id="div_chkCajaMedidorTapaDesague_RF_Cat">                                    
                                        <input type="checkbox" id="chkCajaMedidorTapaDesague_RF_Cat"  name="chkCajaMedidorTapaDesague_RF_Cat" value="8" disabled="true"/><label for="chkCajaMedidorTapaDesague_RF_Cat">CON CAJA MEDIDOR Y TAPA(DESAG\xDCE)</label>
                                    </div></td>

                            </tr>
                        </table>                            
                        <br/>

                        <div class="tdIzq w95"><p/><b>CASOS ESPECIALES</b><br><hr></div>
                        <br/>
                        <table>
                            <tr>
                                <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkNoDomestico_RF_Cat"  name="chkNoDomestico_RF_Cat" value="10"/><label for="chkNoDomestico_RF_Cat">USUARIOS DE TIPO COMERCIAL O INDUSTRIAL</label></td><!--antes POTENCIAL USUARIO NO DOMESTICO-->
                                 <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkEdiProHor_RF_Cat"  name="chkEdiProHor_RF_Cat" value="11"/><label for="chkEdiProHor_RF_Cat">PROPIEDAD HORINZONTAL</label></td><!--antes EDIFICIO MULTIFAMILIAR-->
                                <!-- <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkDomestico_RF_Cat" name="chkDomestico_RF_Cat" value="9"/><label for="chkDomestico_RF_Cat">CONJUNTO HABITACIONAL</label></td>-->   <!--antes DOMESTICO-->
                            </tr>
                            <tr>
                                <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkSolicita2ConexAMAs_RF_Cat"  name="chkSolicita2ConexAMAs_RF_Cat" value="15"/><label for="chkSolicita2ConexAMAs_RF_Cat">SOLICITA DE DOS CONEXIONES A M\xC1S</label></td><!--antes CONEXIONES ADICIONALES A LA EXISTENTE-->
                                <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkAcumulacionPredios_RF_Cat"  name="chkAcumulacionPredios_RF_Cat" value="14"/><label for="chkAcumulacionPredios_RF_Cat">ACUMULACI\xD3N DE PREDIOS</label></td>
                            </tr>
                            <tr>
                                <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkNuevasHabUrb_RF_Cat"  name="chkNuevasHabUrb_RF_Cat" value="18" /><label for="chkNuevasHabUrb_RF_Cat">NUEVAS HABILITACIONES URBANAS</label></td><!--antes HABILITACION URBANA-->
                                <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkAmpliacionDiaCon_RF_Cat"  name="chkAmpliacionDiaCon_RF_Cat" value="16" /><label for="chkAmpliacionDiaCon_RF_Cat">AMPLIACI\xD3N DE DI\xC1METRO</label></td><!--antes AMPLIACION DE DIAMETRO DE LAS CONEXIONES  -->
                            </tr>
                            <tr>
                                <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkPiletasPublicas_RF_Cat"  name="chkPiletasPublicas_RF_Cat" value="17"/><label for="chkPiletasPublicas_RF_Cat">PILETAS P\xDABLICAS</label></td>
                                <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkServicioTemporal_RF_Cat"  name="chkServicioTemporal_RF_Cat" value="17"/><label for="chkServicioTemporal_RF_Cat">SERVICIO TEMPORAL</label></td>
                            </tr>
                            <tr>
                                <td><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkReubicacionConex_RF_Cat"  name="chkReubicacionConex_RF_Cat" value="17"/><label for="chkReubicacionConex_RF_Cat">REUBICACI\xD3N DE CONEXIONES</label></td>  <!--   -->
                            </tr>
                            <tr>
                                <td colspan="2"><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkIndep_RF_Cat"  name="chkIndep_RF_Cat" value="12" /><label for="chkIndep_RF_Cat">INDEPENDIZACI\xD3N DE CONEXIONES DE PREDIOS BAJO EL R\xC9GIMEN DE LA LEY N° 27157)</label></td>  <!-- antes INDEPENDIZACION -->
                            </tr>
                            <tr>
                                <td colspan="2"><input class="cls_casEsp_RF_Cat" type="checkbox" id="chkSubDivPropiedad_RF_Cat" name="chkSubDivPropiedad_RF_Cat" value="13"/><label for="chkSubDivPropiedad_RF_Cat">INDEPENDIZACI\xD3N DE CONEXIONES DE PREDIOS QUE NO EST\xC1N BAJO EL R\xC9GIMEN DE LA LEY N° 27157</label></td>   <!-- SUB DIVISION DE LA PROPIEDAD -->
                            </tr>
                            <!--
                            <tr>
                                <td colspan="2">
                                    <input type="checkbox" id="chkServTemp_RF_Cat"  name="chkServTemp_RF_Cat" value="19"/><label for="chkServTemp_RF_Cat">SERVICIO TEMPORAL</label>&nbsp;&nbsp;
                                <input type="text" id="txtServTempDesc_RF_Cat" name="txtServTempDesc_RF_Cat" disabled="false" size="65"/>
                                </td>
                            </tr>
                            -->
                        </table>
                        <br/>

                        <div class="tdIzq w95"><p/><b> PARA POTENCIALES USUARIO NO DOM\xC9STICO</b><br><hr></div>
                        <br/>
                        <table class="w50">
                            <tr><td>
                                    <table>
                                        <tr>
                                            <td>POTENCIAL USUARIO NO DOM\xC9STICO</td>
                                            <td><input type="checkbox" id="chkNoDomesticoCasEsp_RF_Cat"  name="chkNoDomesticoCasEsp_RF_Cat" /><label for="chkNoDomesticoCasEsp_RF_Cat"></label></td><!--antes NO DOMESTICO-->
                                            <td><input type="checkbox" id="chkDomesticoCasEsp_RF_Cat" name="chkDomesticoCasEsp_RF_Cat" hidden="true"/><label for="chkDomesticoCasEsp_RF_Cat" hidden="true">DOMESTICO</label></td>
                                        </tr>
                                    </table>
                                </td>
                            </tr>
                            <tr><td>
                                    <table>
                                        <tr>
                                            <td class="tdTop"><div id ="lblCiiuCasEspRF_Cat">CIIU </div></td>
                                            <td>&nbsp;</td>
                                            <td class="tdTop">
                                                <input class="tdTop" type="text" id="txtIdCiiuCasEspRF_Cat" name="txtIdCiiuCasEspRF_Cat" size="5" maxlength="10" class="tdCent rstUniUsoRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num_car');"/>
                                            </td>
                                            <td>
                                                <textarea type="text" id="txtDesCiiuCasEspRF_Cat" cols="45" rows="4" name="txtDesCiiuCasEspRF_Cat" disabled class="tdTop"></textarea>                                                
                                            </td>
                                        </tr>
                                    </table>
                                </td>
                            </tr>

                            <tr>
                                <td>
                                    <table>
                                        <!--
                                        <tr>
                                            <td>TRATAMIENTO Y PUNTO DE MUESTREO</td>
                                            <td><input type="radio" name="rbtTraPunMuestreoRF_Cat" value="1"  id="rbtSiTraPunMuestreoRF_Cat"/> <label for="rbtSiTraPunMuestreoRF_Cat"> Si</label></td>
                                            <td><input type="radio" name="rbtTraPunMuestreoRF_Cat" value="0"  id="rbtNoTraPunMuestreoRF_Cat"/><label for="rbtNoTraPunMuestreoRF_Cat"> No</label></td>
                                            <td></td>

                                            <td>
                                                <div id="div_tienePtoMuestreo" hidden="true">
                                                    <input type="checkbox" id="chkPtoMuestreoExt_RF_Cat" name="chkPtoMuestreoExt_RF_Cat" value="9"/><label for="chkPtoMuestreoExt_RF_Cat">Externo</label>
                                                    <input type="checkbox" id="chkPtoMuestreoInt_RF_Cat"  name="chkPtoMuestreoInt_RF_Cat" value="10"/><label for="chkPtoMuestreoExt_RF_Cat">Interno</label>
                                                </div>
                                            </td>
                                            </div>
                                        </tr>
                                        -->
                                        <tr>
                                            <td>Las instalaciones sanitarias de alcantarillado de descargas de aguas residuales internas NO DOM\xC9STICAS est\xE1n independientes de las descargas de aguas residuales producto del aseo personal y desechos fisiol\xF3gicos.</td>
                                            <td><input type="radio" name="rbtAIRNDIndARAPYD_RF_Cat" value="1"  id="rbtSiAIRNDIndARAPYD_RF_Cat"/> <label for="rbtAIRNDIndARAPYD_RF_Cat"> Si</label></td>
                                            <td><input type="radio" name="rbtAIRNDIndARAPYD_RF_Cat" value="0"  id="rbtNoAIRNDIndARAPYD_RF_Cat"/><label for="rbtAIRNDIndARAPYD_RF_Cat"> No</label></td>
                                            <td></td>
                                        </tr>
                                        <tr>
                                            <td>Cuenta con caja de registro para las descargas internas de las aguas residuales No Dom\xE9sticas.</td>
                                            <td><input type="radio" name="rbtCCDIARND_RF_Cat" value="1"  id="rbtSiCCDIARND_RF_Cat"/> <label for="rbtCCDIARND_RF_Cat"> Si</label></td>
                                            <td><input type="radio" name="rbtCCDIARND_RF_Cat" value="0"  id="rbtNoCCDIARND_RF_Cat"/><label for="rbtCCDIARND_RF_Cat"> No</label></td>
                                            <td></td>
                                        </tr>
                                        <tr>
                                            <td>Cuenta con caja de registro para las descargas internas de las aguas residuales producto del aseo personal y desechos fisiológicos</td>
                                            <td><input type="radio" name="rbtCCDIARAPDF_RF_Cat" value="1"  id="rbtSiCCDIARAPDF_RF_Cat"/> <label for="rbtCCDIARAPDF_RF_Cat"> Si</label></td>
                                            <td><input type="radio" name="rbtCCDIARAPDF_RF_Cat" value="0"  id="rbtNoCCDIARAPDF_RF_Cat"/><label for="rbtCCDIARAPDF_RF_Cat"> No</label></td>
                                            <td></td>
                                        </tr>
                                        
                                    </table>
                                </td>
                            </tr>

                        </table>
                        <br/>
                    </div>

                    <div id="tabs-5_RF_Cat">
                        <div class="tdIzq w95"><p/><b>DATOS TECNICOS PARA LA FACTIBILIDAD DEL SERVICIO</b><br><hr></div>
                        <br/>
                        <table id="tablaTipoPavimentoRF_Cat">
                            <thead>
                                <tr>
                                    <th>tipoPavimentoAgua</th>
                                    <th>m2agua</th>
                                    <th>tipoPavimentoDesague</th>
                                    <th>m2desague</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>Asf&aacute;ltico</td>
                                    <td><input type="text" id="txtAsfaltoAguaRF_Cat" name="txtAsfaltoAguRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Asf&aacute;ltico</td>
                                    <td><input type="text" id="txtAsfaltoDesagueRF_Cat" name="txtAsfaltoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Concreto</td>
                                    <td><input type="text" id="txtConcretoAguaRF_Cat" name="txtConcretoAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Concreto</td>
                                    <td><input type="text" id="txtConcretoDesagueRF_Cat" name="txtConcretoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Mixto Asfalto en caliente y concreto</td>
                                    <td><input type="text" id="txtAsfaltoCalAguaRF_Cat" name="txtAsfaltoCalAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Mixto Asfalto en caliente y concreto</td>
                                    <td><input type="text" id="txtAsfaltoCalDesagueRF_Cat" name="txtAsfaltoCalDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Veredas de concreto</td>
                                    <td><input type="text" id="txtVeredasAguaRF_Cat" name="txtVeredasAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Veredas de concreto</td>
                                    <td><input type="text" id="txtVeredasDesagueRF_Cat" name="txtVeredasDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Sardinel</td>
                                    <td><input type="text" id="txtSardinelAguaRF_Cat" name="txtSardinelAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Sardinel</td>
                                    <td><input type="text" id="txtSardinelDesagueRF_Cat" name="txtSardinelDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Bloquetas</td>
                                    <td><input type="text" id="txtBloquetasAguaRF_Cat" name="txtBloquetasAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Bloquetas</td>
                                    <td><input type="text" id="txtBloquetasDesagueRF_Cat" name="txtBloquetasDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                            </tbody>
                        </table>
                        <br/>
                        <table id="tablaTipoTerrenoRF_Cat">
                            <thead>
                                <tr>
                                    <th>tipoTerrenoAgua</th>
                                    <th>l(m)agua</th>
                                    <th>a(m)agua</th>
                                    <th>h(m)agua</th>
                                    <th>tipoTerrenoDesague</th>
                                    <th>l(m)desague</th>
                                    <th>a(m)desague</th>
                                    <th>h(m)desague</th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>Normal</td>
                                    <td><input type="text" id="txtNormalLarAguaRF_Cat" name="txtNormalAgua_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno LargoA txtDatosTecnicosAguaTipoTerrenoNormal" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtNormalAncAguaRF_Cat','^((0)|(0.)|(0.6|0.8)|(0.60|0.80))$');" id="txtNormalAncAguaRF_Cat" name="txtNormalAgua_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno AnchoA txtDatosTecnicosAguaTipoTerrenoNormal" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtNormalAltAguaRF_Cat','^((1|2)|(1.|2.)|(1.0|1.5|2.0|2.5)|(1.00|1.50|2.00|2.50))$');" id="txtNormalAltAguaRF_Cat" name="txtNormalAgua_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno AltoA txtDatosTecnicosAguaTipoTerrenoNormal" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Normal</td>
                                    <td><input type="text" id="txtNormalLarDesagueRF_Cat" name="txtNormalDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno LargoD txtDatosTecnicosDesagueTipoTerrenoNormal" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtNormalAncDesagueRF_Cat','^((0)|(0.)|(0.6|0.8)|(0.60|0.80))$');" id="txtNormalAncDesagueRF_Cat" name="txtNormalDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno AnchoD txtDatosTecnicosDesagueTipoTerrenoNormal" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtNormalAltDesagueRF_Cat','^((1|2)|(1.|2.)|(1.0|1.5|2.0|2.5)|(1.00|1.50|2.00|2.50))$');" id="txtNormalAltDesagueRF_Cat" name="txtNormalDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno AltoD txtDatosTecnicosDesagueTipoTerrenoNormal" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Rocoso</td>
                                    <td><input type="text" id="txtRocosoLarAguaRF_Cat" name="txtRocosoAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno LargoA txtDatosTecnicosAguaTipoTerrenoRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtRocosoAncAguaRF_Cat','^((0)|(0.)|(0.6|0.8)|(0.60|0.80))$');" id="txtRocosoAncAguaRF_Cat" name="txtRocosoAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno AnchoA txtDatosTecnicosAguaTipoTerrenoRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtRocosoAltAguaRF_Cat','^((1|2)|(1.|2.)|(1.0|1.5|2.0|2.5)|(1.00|1.50|2.00|2.50))$');" id="txtRocosoAltAguaRF_Cat" name="txtRocosoAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno AltoA txtDatosTecnicosAguaTipoTerrenoRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Rocoso</td>
                                    <td><input type="text" id="txtRocosoLarDesagueRF_Cat" name="txtRocosoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno LargoD txtDatosTecnicosDesagueTipoTerrenoRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtRocosoAncDesagueRF_Cat','^((0)|(0.)|(0.6|0.8)|(0.60|0.80))$');" id="txtRocosoAncDesagueRF_Cat" name="txtRocosoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno AnchoD txtDatosTecnicosDesagueTipoTerrenoRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtRocosoAltDesagueRF_Cat','^((1|2)|(1.|2.)|(1.0|1.5|2.0|2.5)|(1.00|1.50|2.00|2.50))$');" id="txtRocosoAltDesagueRF_Cat" name="txtRocosoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno AltoD txtDatosTecnicosDesagueTipoTerrenoRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Semirocoso</td>
                                    <td><input type="text" id="txtSemiRocosoLarAguaRF_Cat" name="txtSemiRocosoAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno LargoA txtDatosTecnicosAguaTipoTerrenoSemiRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtSemiRocosoAncAguaRF_Cat','^((0)|(0.)|(0.6|0.8)|(0.60|0.80))$');" id="txtSemiRocosoAncAguaRF_Cat" name="txtSemiRocosoAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno AnchoA txtDatosTecnicosAguaTipoTerrenoSemiRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtSemiRocosoAltAguaRF_Cat','^((1|2)|(1.|2.)|(1.0|1.5|2.0|2.5)|(1.00|1.50|2.00|2.50))$');" id="txtSemiRocosoAltAguaRF_Cat" name="txtSemiRocosoAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat tipoTerreno AltoA txtDatosTecnicosAguaTipoTerrenoSemiRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Semirocoso</td>
                                    <td><input type="text" id="txtSemiRocosoLarDesagueRF_Cat" name="txtSemiRocosoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno LargoD txtDatosTecnicosDesagueTipoTerrenoSemiRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtSemiRocosoAncDesagueRF_Cat','^((0)|(0.)|(0.6|0.8)|(0.60|0.80))$');" id="txtSemiRocosoAncDesagueRF_Cat" name="txtSemiRocosoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno AnchoD txtDatosTecnicosDesagueTipoTerrenoSemiRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" onkeyup="verificarExpresionOnKeyUp('#txtSemiRocosoAltDesagueRF_Cat','^((1|2)|(1.|2.)|(1.0|1.5|2.0|2.5)|(1.00|1.50|2.00|2.50))$');" id="txtSemiRocosoAltDesagueRF_Cat" name="txtSemiRocosoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat tipoTerreno AltoD txtDatosTecnicosDesagueTipoTerrenoSemiRocoso" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                            </tbody>
                        </table>
                        <br/>
                        <table id="tablaMovimientoTierrasRF_Cat">
                            <thead> 
                                <tr>
                                    <th>movimientoTierraAgua</th>
                                    <th>m2agua</th>
                                    <th>movimientoTierraDesague</th>
                                    <th>m2desague</th>
                                </tr>
                            </thead>
                            <tbody>    
                                <tr>
                                    <td>Excavaci&oacute;n y refine</td>
                                    <td><input type="text" id="txtExcavacionAguaRF_Cat" name="txtExcavacionAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat txtAguaMovimientoTierraRF_Cat " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Excavaci&oacute;n y refine</td>
                                    <td><input type="text" id="txtExcavacionDesagueRF_Cat" name="txtExcavacionDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat txtDesagueMovimientoTierraRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Cama de apoyo relleno y compactacion</td>
                                    <td><input type="text" id="txtCamaApoyoAguaRF_Cat" name="txtCamaApoyoAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat txtAguaMovimientoTierraRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Cama de apoyo relleno y compactacion</td>
                                    <td><input type="text" id="txtCamaApoyoDesagueRF_Cat" name="txtCamaApoyoDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat txtDesagueMovimientoTierraRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Eliminaci&oacute;n de desmonte</td>
                                    <td><input type="text" id="txtEliDesmonteAguaRF_Cat" name="txtEliDesmonteAguaRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaRF_Cat txtAguaMovimientoTierraRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Eliminaci&oacute;n de desmonte</td>
                                    <td><input type="text" id="txtEliDesmonteDesagueRF_Cat" name="txtEliDesmonteDesagueRF_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueRF_Cat txtDesagueMovimientoTierraRF_Cat" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                            </tbody>
                        </table>
                        <br/>
                    </div>
                    <div id="tabs-6_RF_Cat">
                        <div class="tdIzq w95"><p/><b>CROQUIS</b><br><hr></div>
                        <br/>
                        <div>
                            <jsp:include page="cat_registrarFactibilidad_croquis.jsp" />
                        </div>
                        <input type="hidden" id="hddURLD" name="hddURLD" align="left" />
                    </div>
                </div>
                        <br><input type="checkbox" id="chkFactibilidadGis_RF_Cat" name="chkFactibilidadGis_RF_Cat" class="tdMid" /><label for="chkFactibilidadGis_RF_Cat" class="tdMid lblBold">ESTA FACTIBILIDAD SE HA INGRESADO USANDO DATOS DE GIS EPS SEDACUSCO</label>
                <div><p></p>
                    <input type="hidden" id="hhdNumFactRS_Cat" name="hhdNumFactRS_Cat" />
                    <input type="hidden" id="hhdNumSolicitudRS_Cat" name="hhdNumSolicitudRS_Cat" />
                    <input type="hidden" id="txtHIdOrigenConexionFisicaAguaRF_Cat" name="txtHIdOrigenConexionFisicaAguaRF_Cat" />
                    <input type="hidden" id="txtHIdOrigenConexionFisicaDesagueRF_Cat" name="txtHIdOrigenConexionFisicaDesagueRF_Cat" />
                    <input type="hidden" id="txtIdFlujoRF_Cat" name="txtIdFlujoRF_Cat" value="${flowExecutionUrl}"/>
                    <button type="button" id="btnNuevaFactibilidadRF_Cat" name="btnNuevaFactibilidadRF_Cat">NUEVO</button>
                    <button type="button" id="btnGuardarFactibilidadRF_Cat" name="btnGuardarFactibilidadRF_Cat" >GUARDAR FACTIBILIDAD</button>
                    <security:authorize access="hasAuthority('PERFIL_OPE_ATESOL')">
                        <button type="button" id="btnAtenderSolicitudRF_Cat" name="btnAtenderSolicitudRF_Cat">DERIVAR SOLICITUD</button>
                    </security:authorize>                    
                    <button type="button" id="btnImprimirRF_Cat" name="btnImprimirRF_Cat">IMPRIMIR FACTIBILIDAD</button>
<!--                    <button onclick="fn_ver_png(true);">Ver Imagen PNG 1</button>-->
                    <p></p>
                </div>
            </div>
        </div>
        <div id="dialog-ConfirmaGuardarRF_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N">
            <div><p><b>VA GUARDAR EL REGISTRO DE FACTIBILIDAD CON LOS SIGUIENTES RESULTADOS :</b></p></div>
            <div id="datosConfirmaChkRF_Cat"><br /></div>   
            <div><p>&iquest; SEGURO QUE DESEA GUARDAR ?</p></div>
        </div>
        <div id="dialog-ConfirmaEliminarMaterialRF_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N">
            <p></p><div id="mensajeConfirmacionRF_Cat"></div>           
        </div>
        <div id="dialog-ConfirmaNuevaFactibilidadRF_Cat" ></div>  
    </div>
</div>
<script type="text/javascript">
    var esConexionMasiva = false, requiereMatAgua = false, requiereMatDes = false;
    inicializar_cat_registrarFactibilidad();    
    $(document).ready(function() {
        var lista={
            listaDiametroConagua:${listaDiametroConagua},
            listaDiametroRedConagua:${listaDiametroRedConagua},
            listaDiametroCondesa:${listaDiametroCondesa},
            listaDiametroRedCondesa:${listaDiametroRedCondesa},
            listaTipoMaterial:${listaTipoMaterial},
            listaTipoTerreno:${listaTipoTerreno},
            listaOrigenConexionFisicaDatComp:${listaOrigenConexionFisicaDatComp},
            listaTipoDesagueDatComp:${listaTipoDesagueDatComp},
            listaCIIUFact:${listaCIIUFact},
            listaMateriales:${listaMateriales},
            listaCategorias:${listaCategorias},
            listaTipoEstadoConexionFact:${listaTipoEstadoConexionFact},
            listaTipoServicio:${listaTipoServicio}            
        };
        after_ready_cat_registrarFactibilidad(lista,this);
        
    });
</script>
