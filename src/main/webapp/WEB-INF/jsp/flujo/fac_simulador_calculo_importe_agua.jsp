<%-- 
    Document   : fac_simulador_calculo_importe_agua
    Created on : 09/08/2013, 10:25:40 AM
    Author     : jacosta
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divSimuladorCalculaImporteSCIA_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SIMULADOR C&Aacute;LCULO DE IMPORTE DE AGUA</p>
            <div>
                <input type="radio" name="miRadioTipoSCIA_Fac" value="0"  checked id="rbtNumInscripcionSCIA_Fac" /><label for="rbtNumInscripcionSCIA_Fac"> BUSCAR POR SUMINISTRO</label>
                <input type="radio" name="miRadioTipoSCIA_Fac" value="1"  id="rbtCategoriSCIA_Fac" /><label for="rbtCategoriSCIA_Fac"> BUSCAR POR CATEGOR&iacute;A</label>
            </div>
            <br/>
            <hr/><div id="mensajeSCIA_Fac" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr/>            
            <br/>
            <table align="center" class="w100">
                <tr>
                    <td>
                            <div id="busq_1_SCIA_Fac">
                                <table width="95%" align="center" cellspacing="5" id="tablaBusNumInscripcionSCIA_Fac">
                                    <tr>
                                        <td colspan="2" class="tdCent">SUMINISTRO &nbsp;
                                            <input id="txtNumInscripcionSCIA_Fac" name="txtNumInscripcionSCIA_Fac" title="INGRESE SUMINISTRO" size="40" class="tdCent " onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/> 
                                        </td>
                                    </tr>
                                </table>                                
                            </div>
                            <div id="busq_2_SCIA_Fac">
                                <table width="95%" align="center"  id="tablaCategoriSCIA_Fac">
                                    <tbody> 
                                        <tr><td></td></tr>
                                        <tr>
                                            <td align="center"><label for="txt_idProvinciSCIA_Fac">(*)PROVINCIA</label></td>
                                            <td align="center"><label for="txt_idDistritoSCIA_Fac">(*)DISTRITO</label></td>
                                            <td align="center"><label for="txt_idCategoriSCIA_Fac">(*)CATEGOR&Iacute;A</label></td>           
                                        </tr>

                                        <tr>
                                            <td align="center"><input type="text" id="txt_idProvinciSCIA_Fac" name="txt_idProvinciSCIA_Fac" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car')"/> <input type="text" id="txt_descProvinciSCIA_Fac" name="txt_descProvinciSCIA_Fac" class="w70 tdCent" readonly/></td>
                                            <td align="center"><input type="text" id="txt_idDistritoSCIA_Fac" name="txt_idDistritoSCIA_Fac" size="3" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent "/>  <input type="text" id="txt_descDistritoSCIA_Fac" name="txt_descDistritoSCIA_Fac" readonly  class="w70 tdCent"  /></td>
                                            <td align="center"><input type="text" id="txt_idCategoriSCIA_Fac" name="txt_idCategoriSCIA_Fac" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent "/>  <input type="text" id="txt_descCategoriSCIA_Fac" name="txt_descCategoriSCIA_Fac" class="w70 tdCent" readonly /></td>
                                            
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
                            <div align="center">
                                <button type="button" id="btnBuscarSCIA_Fac" name="btnBuscarSCIA_Fac" title="BUSQUE SUMINISTRO">BUSCAR</button>
                            </div>
                    </td>
                </tr>
            </table>
            
            <div id="tabs_SimuladorCalculoImporteSCIA_Fac" style="display: none;">
                <ul>
                    <li><a id="t_adAVPS_tabs_1" href="#t_AVPS_tabs1">Simulador C&aacute;lculo</a></li>
                    <li><a id="t_adAVPS_tabs_2" href="#t_AVPS_tabs2">Importe Calculado</a></li>
                </ul> 
                <div id="t_AVPS_tabs1">
                    <div id="divDatosSCIA_Fac">                        
                        <table class="w90 tdCent">
                            <caption class="w90"> <div class="tdIzq"> <B>DATOS DEL SUMINISTRO</B></div><hr/></caption>
                            <thead>
                                <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w15"></th> </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="tdIzq">Suministro</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCIA_Fac" id="txtnum_inscripcionSCIA_Fac" name="txtnum_inscripcionSCIA_Fac" disabled/></td>
                                    <td class="tdIzq">Cod. catastral</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCIA_Fac" id="txtCodCatSCIA_Fac" name="txtCodCatSCIA_Fac" disabled /></td>
                                    <td class="tdIzq">Tipo servicio</td>
                                    <td ><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCIA_Fac" id="txtTipoServicioSCIA_Fac" name="txtTipoServicioSCIA_Fac" disabled/></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Tipo Suministro</td>
                                    <td colspan="3"><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCIA_Fac" id="txtTipoSuministroSCIA_Fac" name="txtTipoSuministroSCIA_Fac" disabled/></td>
                                    <td class="tdIzq">Estado Suministro</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCIA_Fac" id="txtEstadoSuministroSCIA_Fac" name="txtEstadoSuministroSCIA_Fac" disabled /></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Cliente</td>
                                    <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCIA_Fac" id="txtNombreSCIA_Fac" name="txtNombreSCIA_Fac" disabled/></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Direcci&oacute;n predio</td>
                                    <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCIA_Fac" id="txtDirSCIA_Fac" name="txtDirSCIA_Fac" disabled /></td>
                                </tr>
                                <tr>
                                    <td>
                                        <input type="hidden"  id="idFlujo_SCIA_Fac" name="idFlujo_SCIA_Fac" value="${flowExecutionUrl}"  />
                                        <input type="hidden"  id="txtNumInscripSCIA_Fac" name="txtNumInscripSCIA_Fac" />
                                        <input type="hidden"  id="txtVolumenPromedioUltimoSuministroSCIA_Fac" name="txtIdProvSCIA_Fac" />
                                        <input type="hidden"  id="txtIdProvSCIA_Fac" name="txtIdProvSCIA_Fac" />
                                        <input type="hidden"  id="txtIdDistSCIA_Fac" name="txtIdDistSCIA_Fac" />
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                    <br/>
                    <form id="formSCIA_Fac" action="#">
                        <table class="w90 tdCent">
                            <caption class="w90"> <div class="tdIzq"> <B>CONSUMO E IMPORTE CALCULADO</B></div><hr/></caption>
                            <tr>
                                <td class="w10 tdIzq">(*)CONSUMO DE AGUA</td> 
                                <td class="w35 tdIzq" colspan="3">
                                    <input type="text"  id="txtConsumoAguaSCIA_Fac" maxlength="5"  name="txtConsumoAguaSCIA_Fac" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                    &nbsp;&nbsp;<i class="lbinfoCursivo">(m<sup>3</sup>)</i>&nbsp;&nbsp;&nbsp;&nbsp;
                                    <button type="button" id="btnCalcularImporteSCIA_Fac" name="btnCalcularImporteSCIA_Fac" title="CALCULAR IMPORTE">CALCULAR</button>
                                </td>
                            </tr>                            
                        </table>
                    </form>
                    <table width="100%" align="center" cellspacing="5">
                        <thead></thead>
                        <tbody>
                            <tr><td colspan="3" class="lbinfo">(*) Campo obligatorio.</td></tr>
                        </tbody>
                    </table>
                </div>
                <div id="t_AVPS_tabs2">
                    <div id="divTablaBusquedaPorCategoriaSCIA_Fac">
                        <table id="listResultadosBusquedaPorCategoriaSCIA_Fac"></table>
                            <div id="plistResultadosBusquedaPorCategoriaSCIA_Fac"></div>
                    </div>
                    <div id="divTablaBusquedaPorSuministroSCIA_Fac">
                        <table id="listResultadosBusquedaPorSuministroSCIA_Fac"></table>
                            <div id="plistResultadosBusquedaPorSuministroSCIA_Fac"></div>
                    </div>
                </div>
            </div>
            <br />
            <div >                
                <input type="hidden" id="txtIdFlujoSCIA_Fac" name="txtIdFlujoSCIA_Fac" value="${flowExecutionUrl}"/>
                <button id="btnCerrarSCIA_Fac" type="button" >CERRAR</button>
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        var listas = {
            listaProvincias :${listaProvincias},
            listaCategorias :${listaCategorias},
            usuarioProvincia:  ${usuarioProvincia},
            usuarioDistrito:${usuarioDistrito}
        };
        inicializar_fac_simulador_calculo_importe_agua(listas);
    });
</script>
