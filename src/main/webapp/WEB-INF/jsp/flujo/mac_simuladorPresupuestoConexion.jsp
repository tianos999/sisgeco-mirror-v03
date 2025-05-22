<%-- 
    Document   : mac_simuladorPresupuesto
    Created on : 08/03/2017, 03:01:24 PM
    Author     : Pk
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c"%>
<%@ page import="java.util.*"%>
<jsp:useBean id="now" class="java.util.Date"/>

<div id="divSimuladorPresupuesto">
    <div class="toggler">
        <div id="effect"  class="ui-widget-content ui-corner-all">
            <div id="titulo" class="w100">
                <p class="titulo1 ui-widget-header ui-corner-all">SIMULADOR DE PRESUPUESTO</p>                    
            </div>

            <hr>
            <div id="mensajeSP_Mac" class="mensaje">
                <span class="lbinfo">
                    SELECCIONE EL TIPO DE SERVICIO PARA GENERAR PRESUPUESTO
                </span>
            </div>
            <hr>
            <br/>
            <!--            <div id="divDatosSP_Mac">                  
                            <input type="text"  id="txtIdTipoServicioSP_Mac" name="txtIdTipoServicioSP_Mac" size="5" class="tdCent"/>
                            <input type="text"  id="txtDescTipoServicioSP_Mac" name="txtDescTipoServicioSP_Mac" readonly />
                        </div>-->
            <div>
                <table class='centro' style="width: 700px" >
                    <thead>
                        <tr>
                            <th class="w30"></th>
                            <th class="w35"></th>
                            <th class="w35"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>

                            </td>
                            <td>
                                <input type="checkbox" id="chkServicioAguaSP_Mac" name="chkServicioAguaSP_Mac" /><label for="chkServicioAguaSP_Mac" class="lbinfo">AGUA</label>
                            </td>
                            <td>
                                <input type="checkbox" id="chkServicioDesagueSP_Mac" name="chkServicioDesagueSP_Mac" /><label for="chkServicioDesagueSP_Mac" class="lbinfo">DESAGÜE</label>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                (*)ORIGEN DE LA CONEXI&Oacute;N F&Iacute;SICA
                            </td>
                            <td>

                                <input type="text"  id="txtIdOrigenConexionCoaguaSP_Mac" name="txtIdOrigenConexionCoaguaSP_Mac" class="tdCent txtDatosTecnicosAguaSP_Mac" size="5"/> 
                                <input type="text" id="txtDescOrigenConexionCoaguaSP_Mac" name="txtDescOrigenConexionCoaguaSP_Mac" readonly/>
                            </td>
                            <td>                                
                                <input type="text"  id="txtIdOrigenConexionCodesaSP_Mac" name="txtIdOrigenConexionCodesaSP_Mac" class="tdCent txtDatosTecnicosDesagueSP_Mac" size="5"/> 
                                <input type="text" id="txtDescOrigenConexionCodesaSP_Mac" name="txtDescOrigenConexionCodesaSP_Mac"  readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                (*)DI&Aacute;METRO DE LA CONEXI&Oacute;N
                            </td> 
                            <td>                                
                                <input type="text"  id="txtIdDiametroCoaguaSP_Mac" name="txtIdDiametroCoaguaSP_Mac" class="tdCent txtDatosTecnicosAguaSP_Mac" size="5"/> 
                                <input type="text" id="txtDescDiametroCoaguaSP_Mac" name="txtDescDiametroCoaguaSP_Mac" readonly/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDiametroCodesaSP_Mac" name="txtIdDiametroCodesaSP_Mac" class="tdCent txtDatosTecnicosDesagueSP_Mac" size="5"/> 
                                <input type="text" id="txtDescDiametroCodesaSP_Mac" name="txtDescDiametroCodesaSP_Mac"  readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                (*)DI&Aacute;METRO DE RED
                            </td>
                            <td>
                                <input type="text"  id="txtIdDiametroRedConaguaSP_Mac" name="txtIdDiametroRedConaguaSP_Mac" class="tdCent txtDatosTecnicosAguaSP_Mac" size="5"/> 
                                <input type="text" id="txtDescDiametroResConaguaSP_Mac" name="txtDescDiametroResConaguaSP_Mac" readonly/>
                            </td>
                            <td>
                                <input type="text"  id="txtIdDiametroRedCondesaSP_Mac" name="txtIdDiametroRedCondesaSP_Mac" class="tdCent txtDatosTecnicosDesagueSP_Mac" size="5"/> 
                                <input type="text" id="txtDescDiametroRedCondesaSP_Mac" name="txtDescDiametroRedCondesaSP_Mac" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                (*)TIPO TERRENO
                            </td>
                            <td>
                                <input type="text" id="txtIdTipoTerrenoCoaguaSP_Mac" name="txtIdTipoTerrenoCoaguaSP_Mac" class="tdCent txtDatosTecnicosAguaSP_Mac" size="5"/>
                                <input type="text" id="txtDescTipoTerrenoCodesaSP_Mac" name="txtDescTipoTerrenoCodesaSP_Mac" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txtIdTipoTerrenoCodesaSP_Mac" name="txtIdTipoTerrenoCodesaSP_Mac" class="tdCent txtDatosTecnicosDesagueSP_Mac" size="5"/>
                                <input type="text" id="txtDescTipoTerrenoCodesaSP_Mac" name="txtDescTipoTerrenoCodesaSP_Mac" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                (*)LONGITUD A LA RED
                            </td>
                            <td>
                                <input type="text"  id="txtlongredAguaSP_Mac" name="txtlongredAguaSP_Mac" class="tdCent txtDatosTecnicosAguaSP_Mac" size="5"/>                                 
                            </td>
                            <td>
                                <input type="text"  id="txtlongredDesagueSP_Mac" name="txtlongredDesagueSP_Mac" class="tdCent txtDatosTecnicosDesagueSP_Mac" size="5"/>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <table id="tablaTipoPavimentoSP_Mac">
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
                            <td><input type="text" id="txtAsfaltoAguaSP_Mac" name="txtAsfaltoAguSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            <td>Asf&aacute;ltico</td>
                            <td><input type="text" id="txtAsfaltoDesagueSP_Mac" name="txtAsfaltoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                        </tr>
                        <tr>
                            <td>Concreto</td>
                            <td><input type="text" id="txtConcretoAguaSP_Mac" name="txtConcretoAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            <td>Concreto</td>
                            <td><input type="text" id="txtConcretoDesagueSP_Mac" name="txtConcretoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                        </tr>
                        <tr>
                            <td>Mixto Asfalto en caliente y concreto</td>
                            <td><input type="text" id="txtAsfaltoCalAguaSP_Mac" name="txtAsfaltoCalAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            <td>Mixto Asfalto en caliente y concreto</td>
                            <td><input type="text" id="txtAsfaltoCalDesagueSP_Mac" name="txtAsfaltoCalDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                        </tr>
                        <tr>
                            <td>Veredas de concreto</td>
                            <td><input type="text" id="txtVeredasAguaSP_Mac" name="txtVeredasAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            <td>Veredas de concreto</td>
                            <td><input type="text" id="txtVeredasDesagueSP_Mac" name="txtVeredasDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                        </tr>
                        <tr>
                            <td>Sardinel</td>
                            <td><input type="text" id="txtSardinelAguaSP_Mac" name="txtSardinelAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            <td>Sardinel</td>
                            <td><input type="text" id="txtSardinelDesagueSP_Mac" name="txtSardinelDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                        </tr>
                        <tr>
                            <td>Bloquetas</td>
                            <td><input type="text" id="txtBloquetasAguaSP_Mac" name="txtBloquetasAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                            <td>Bloquetas</td>
                            <td><input type="text" id="txtBloquetasDesagueSP_Mac" name="txtBloquetasDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <table id="tablaTipoTerrenoSP_Mac">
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
                                    <td><input type="text" id="txtNormalLarAguaSP_Mac" name="txtNormalAgua_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno LargoA txtDatosTecnicosAguaTipoTerrenoNormalSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                    <td><input type="text" id="txtNormalAncAguaSP_Mac" name="txtNormalAgua_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno AnchoA txtDatosTecnicosAguaTipoTerrenoNormalSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtNormalAltAguaSP_Mac" name="txtNormalAgua_Cat" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno AltoA txtDatosTecnicosAguaTipoTerrenoNormalSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Normal</td>
                                    <td><input type="text" id="txtNormalLarDesagueSP_Mac" name="txtNormalDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno LargoD txtDatosTecnicosDesagueTipoTerrenoNormalSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtNormalAncDesagueSP_Mac" name="txtNormalDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno AnchoD txtDatosTecnicosDesagueTipoTerrenoNormalSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtNormalAltDesagueSP_Mac" name="txtNormalDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno AltoD txtDatosTecnicosDesagueTipoTerrenoNormalSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Semirocoso</td>
                                    <td><input type="text" id="txtSemiRocosoLarAguaSP_Mac" name="txtSemiRocosoAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno LargoA txtDatosTecnicosAguaTipoTerrenoSemiRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtSemiRocosoAncAguaSP_Mac" name="txtSemiRocosoAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno AnchoA txtDatosTecnicosAguaTipoTerrenoSemiRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtSemiRocosoAltAguaSP_Mac" name="txtSemiRocosoAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno AltoA txtDatosTecnicosAguaTipoTerrenoSemiRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Semirocoso</td>
                                    <td><input type="text" id="txtSemiRocosoLarDesagueSP_Mac" name="txtSemiRocosoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno LargoD txtDatosTecnicosDesagueTipoTerrenoSemiRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtSemiRocosoAncDesagueSP_Mac" name="txtSemiRocosoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno AnchoD txtDatosTecnicosDesagueTipoTerrenoSemiRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtSemiRocosoAltDesagueSP_Mac" name="txtSemiRocosoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno AltoD txtDatosTecnicosDesagueTipoTerrenoSemiRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Rocoso</td>
                                    <td><input type="text" id="txtRocosoLarAguaSP_Mac" name="txtRocosoAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno LargoA txtDatosTecnicosAguaTipoTerrenoRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtRocosoAncAguaSP_Mac" name="txtRocosoAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno AnchoA txtDatosTecnicosAguaTipoTerrenoRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtRocosoAltAguaSP_Mac" name="txtRocosoAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac tipoTerreno AltoA txtDatosTecnicosAguaTipoTerrenoRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Rocoso</td>
                                    <td><input type="text" id="txtRocosoLarDesagueSP_Mac" name="txtRocosoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno LargoD txtDatosTecnicosDesagueTipoTerrenoRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtRocosoAncDesagueSP_Mac" name="txtRocosoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno AnchoD txtDatosTecnicosDesagueTipoTerrenoRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td><input type="text" id="txtRocosoAltDesagueSP_Mac" name="txtRocosoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac tipoTerreno AltoD txtDatosTecnicosDesagueTipoTerrenoRocosoSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>                                
                            </tbody>
                    </table>
                    <br/>
                    <table id="tablaMovimientoTierrasSP_Mac">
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
                                    <td><input type="text" id="txtExcavacionAguaSP_Mac" name="txtExcavacionAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac txtAguaMovimientoTierraSP_Mac " onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Excavaci&oacute;n y refine</td>
                                    <td><input type="text" id="txtExcavacionDesagueSP_Mac" name="txtExcavacionDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac txtDesagueMovimientoTierraSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Cama de apoyo relleno y compactacion</td>
                                    <td><input type="text" id="txtCamaApoyoAguaSP_Mac" name="txtCamaApoyoAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac txtAguaMovimientoTierraSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Cama de apoyo relleno y compactacion</td>
                                    <td><input type="text" id="txtCamaApoyoDesagueSP_Mac" name="txtCamaApoyoDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac txtDesagueMovimientoTierraSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                                <tr>
                                    <td>Eliminaci&oacute;n de desmonte</td>
                                    <td><input type="text" id="txtEliDesmonteAguaSP_Mac" name="txtEliDesmonteAguaSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosAguaSP_Mac txtAguaMovimientoTierraSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                    <td>Eliminaci&oacute;n de desmonte</td>
                                    <td><input type="text" id="txtEliDesmonteDesagueSP_Mac" name="txtEliDesmonteDesagueSP_Mac" size="3" maxlength="4" class="tdCent txtDatosTecnicosDesagueSP_Mac txtDesagueMovimientoTierraSP_Mac" onkeydown="return permiteOnkeyDown(event, 'num');"/></td>
                                </tr>
                            </tbody>
                        </table>                    
            </div>
            <br>                    
            <button id="btnGenerarSP_Mac" name="btnGenerarSP_Mac">GENERAR PRESUPUESTO</button>

<!--<input class="tdCent" type="hidden" id="txtFecha_SAP" name="txtFecha_SAP" size="15" readonly value="<fmt:formatDate value="${now}" pattern="dd/MM/yyyy"></fmt:formatDate>">
<input class="tdCent" type="hidden" id="txtHora_SAP" name="txtHora_SAP" size="10" readonly value="<fmt:formatDate type="time" value="${now}" pattern="h:mm:ss a"></fmt:formatDate>">
<input type="hidden" id="txtIdFlujoSAP_reclamos" name="txtIdFlujoSAP_reclamos" value="${flowExecutionUrl}"/>-->            
        </div>
        <div id="dialog-ConfirmarSimularPresupuesto"></div>
    </div>
    <script type="text/javascript">
        $(document).ready(function () {
            var lista={
                listaTipoServicio:${listaTipoServicio},
                listaOrigenConexionFisica:${listaOrigenConexionFisica},
                listaDiametroConagua:${listaDiametroConagua},
                listaDiametroCondesa:${listaDiametroCondesa},
                listaDiametroRedConagua:${listaDiametroRedConagua},                
                listaDiametroRedCondesa:${listaDiametroRedCondesa},
                listaTipoTerreno:${listaTipoTerreno}
            };
            after_ready_mac_simuladorPresupuesto(lista);
        });
    </script>
    <!--</html>-->

