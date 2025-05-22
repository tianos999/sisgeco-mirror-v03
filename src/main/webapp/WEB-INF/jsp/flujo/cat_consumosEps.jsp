<%-- 
    Document   : fac_simulador_calculo_importe_agua
    Created on : 09/08/2013, 10:25:40 AM
    Author     : jacosta
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divSimuladorCalculaImporteCEPS_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSUMOS DE AGUA</p>
            <div id="divRadio">
                <input type="radio" name="miRadioTipoCEPS_Cat" value="0"  checked id="rbtNumInscripcionCEPS_Cat" /><label for="rbtNumInscripcionCEPS_Cat"> BUSCAR POR SUMINISTRO</label>
            </div>
            <br/>
            <hr/><div id="mensajeCEPS_Cat" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr/>            
            <br/>
            <table align="center" class="w100">
                <tr>
                    <td>
                            <div id="busq_1_CEPS_Cat">
                                <table width="95%" align="center" cellspacing="5" id="tablaBusNumInscripcionCEPS_Cat">
                                    <tr>
                                        <td colspan="2" class="tdCent">SUMINISTRO &nbsp;
                                            <input id="txtNumInscripcionCEPS_Cat" name="txtNumInscripcionCEPS_Cat" title="INGRESE SUMINISTRO" size="40" class="tdCent " onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/> 
                                        </td>
                                    </tr>
                                </table>                                
                            </div>
                            <div id="busq_2_CEPS_Cat">
                                <table width="95%" align="center"  id="tablaCategoriCEPS_Cat">
                                    <tbody> 
                                        <tr><td></td></tr>
                                        <tr>
                                            <td align="center"><label for="txt_idProvinciCEPS_Cat">(*)PROVINCIA</label></td>
                                            <td align="center"><label for="txt_idDistritoCEPS_Cat">(*)DISTRITO</label></td>
                                            <td align="center"><label for="txt_idCategoriCEPS_Cat">(*)CATEGOR&Iacute;A</label></td>           
                                        </tr>

                                        <tr>
                                            <td align="center"><input type="text" id="txt_idProvinciCEPS_Cat" name="txt_idProvinciCEPS_Cat" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car')"/> <input type="text" id="txt_descProvinciCEPS_Cat" name="txt_descProvinciCEPS_Cat" class="w70 tdCent" readonly/></td>
                                            <td align="center"><input type="text" id="txt_idDistritoCEPS_Cat" name="txt_idDistritoCEPS_Cat" size="3" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent "/>  <input type="text" id="txt_descDistritoCEPS_Cat" name="txt_descDistritoCEPS_Cat" readonly  class="w70 tdCent"  /></td>
                                            <td align="center"><input type="text" id="txt_idCategoriCEPS_Cat" name="txt_idCategoriCEPS_Cat" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent "/>  <input type="text" id="txt_descCategoriCEPS_Cat" name="txt_descCategoriCEPS_Cat" class="w70 tdCent" readonly /></td>
                                            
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
                                <button type="button" id="btnBuscarCEPS_Cat" name="btnBuscarCEPS_Cat" title="BUSQUE SUMINISTRO">BUSCAR</button>
                            </div>
                    </td>
                </tr>
            </table>
            
            <div id="tabs_SimuladorCalculoImporteCEPS_Cat" style="display: none;">
                <ul>
                    <li><a id="t_adAVPS_tabs_1" href="#t_AVPS_tabs1">Datos del suministro</a></li>
                    <li><a id="t_adAVPS_tabs_2" href="#t_AVPS_tabs2">Datos del consumo</a></li>
                </ul> 
                <div id="t_AVPS_tabs1">
                    <div id="divDatosCEPS_Cat">                        
                        <table class="w90 tdCent">
                            <caption class="w90"> <div class="tdIzq"> <B>DATOS DEL SUMINISTRO</B></div><hr/></caption>
                            <thead>
                                <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w15"></th> </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="tdIzq">Suministro</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroCEPS_Cat" id="txtnum_inscripcionCEPS_Cat" name="txtnum_inscripcionCEPS_Cat" disabled/></td>
                                    <td class="tdIzq">Cod. catastral</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroCEPS_Cat" id="txtCodCatCEPS_Cat" name="txtCodCatCEPS_Cat" disabled /></td>
                                    <td class="tdIzq">Tipo servicio</td>
                                    <td ><input type="text" class="txtLabel cajasAsignarVolumenSuministroCEPS_Cat" id="txtTipoServicioCEPS_Cat" name="txtTipoServicioCEPS_Cat" disabled/></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Tipo Suministro</td>
                                    <td colspan="3"><input type="text" class="txtLabel cajasAsignarVolumenSuministroCEPS_Cat" id="txtTipoSuministroCEPS_Cat" name="txtTipoSuministroCEPS_Cat" disabled/></td>
                                    <td class="tdIzq">Estado Suministro</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroCEPS_Cat" id="txtEstadoSuministroCEPS_Cat" name="txtEstadoSuministroCEPS_Cat" disabled /></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Cliente</td>
                                    <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroCEPS_Cat" id="txtNombreCEPS_Cat" name="txtNombreCEPS_Cat" disabled/></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Direcci&oacute;n predio</td>
                                    <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroCEPS_Cat" id="txtDirCEPS_Cat" name="txtDirCEPS_Cat" disabled /></td>
                                </tr>
                                <tr>
                                    <td>
                                        <input type="hidden"  id="idFlujo_CEPS_Cat" name="idFlujo_CEPS_Cat" value="${flowExecutionUrl}"  />
                                        <input type="hidden"  id="txtNumInscripCEPS_Cat" name="txtNumInscripCEPS_Cat" />
                                        <input type="hidden"  id="txtVolumenPromedioUltimoSuministroCEPS_Cat" name="txtIdProvCEPS_Cat" />
                                        <input type="hidden"  id="txtIdProvCEPS_Cat" name="txtIdProvCEPS_Cat" />
                                        <input type="hidden"  id="txtIdDistCEPS_Cat" name="txtIdDistCEPS_Cat" />
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                    <br/>
                    <form id="formCEPS_Cat" action="#">
                        <table class="w90 tdCent">
                            <caption class="w90"> <div class="tdIzq"> <B>CONSUMO E IMPORTE CALCULADO</B></div><hr/></caption>
                            <tr>
                                <td class="w10 tdIzq">(*)CONSUMO DE AGUA</td> 
                                <td class="w35 tdIzq" colspan="3">
                                    <input type="text"  id="txtConsumoAguaCEPS_Cat" maxlength="5"  name="txtConsumoAguaCEPS_Cat" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                    &nbsp;&nbsp;<i class="lbinfoCursivo">(m<sup>3</sup>)</i>&nbsp;&nbsp;&nbsp;&nbsp;
                                    <button type="button" id="btnCalcularImporteCEPS_Cat" name="btnCalcularImporteCEPS_Cat" title="CALCULAR IMPORTE">CALCULAR</button>
                                </td>
                            </tr> 
                            <tr>
                                <td class="w10 tdIzq">OBSERVACI&Oacute;N</td> 
                                <td class="w35 tdIzq">
                                    <textarea type="text"  id="txtObservacionCEPS_Cat"   name="txtObservacionCEPS_Cat" class="w85 textUpper"></textarea>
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
                    <div id="divTablaBusquedaPorCategoriaCEPS_Cat">
                        <table id="listResultadosBusquedaPorCategoriaCEPS_Cat"></table>
                            <div id="plistResultadosBusquedaPorCategoriaCEPS_Cat"></div>
                    </div>
                    <div id="divTablaBusquedaPorSuministroCEPS_Cat">
                        <br/>
                        <table id="listResultadosBusquedaPorSuministroCEPS_Cat"></table>
                        <div id="plistResultadosBusquedaPorSuministroCEPS_Cat"></div>
                        <div>
                           <br/>
                            <table class="w90" align="center">
                                <caption class="w90"> <div class="tdIzq"> <B>DATOS DEL CONSUMO</B></div><hr/></caption>
                                <tr>
                                    <td class="w30 tdCent"> 
                                        &nbsp;&nbsp;&nbsp;(*)MES
                                        <input id="txt_id_mes_Cat" name="txt_id_mes_Cat" class="w10 textUpper tdCent campo_registro" />
                                        <input id="txt_desc_mes_Cat" name="txt_desc_mes_Cat" class="w35 textUpper campo_registro" readonly />  
                                    </td>
                                    <td class="w30 tdCent">
                                        <!--div id="txtAnioRep_Mac"-->
                                        &nbsp;&nbsp;&nbsp;(*)A&Ntilde;O
                                        <input id="txt_id_anio_Cat" name="txt_id_anio_Cat" class="w10 campo_registro textUpper tdCent" />
                                        <input id="txt_desc_anio_Cat" name="txt_desc_anio_Cat" class="w35 textUpper " readonly /> 
                                        <!--/div-->
                                    </td> 
                                    <td class="w30 tdCent">
                                        N° TRABAJADORES
                                        <input type="text" class=" campo_registro" id="txtNumTrabajadoresCEPS_Cat" name="txtNumTrabajadoresCEPS_Cat" size="3" onkeydown="return permiteOnkeyDown(event,'num');" />
                                    </td>
                                    <td>
                                          <input type="text"  id="importeAgua" maxlength="5"  name="importeAgua" class="campo_oculto"/>
                                          <input type="text"  id="importeDesague" maxlength="5"  name="importeDesague" class="campo_oculto" />
                                          <input type="text"  id="total" maxlength="5"  name="total" class="campo_oculto"/>
                                          <input type="text"  id="cargoFijo" maxlength="5"  name="cargoFijo" class="campo_oculto"/>
                                    </td>
                                </tr>
                              </table>  
                           
                        </div>
                    </div>
                </div>
            </div>
            <br />
            <div >                
                <input type="hidden" id="txtIdFlujoCEPS_Cat" name="txtIdFlujoCEPS_Cat" value="${flowExecutionUrl}"/>
                <button type="button" id="btnNuevoCEPS_Cat" name="btnNuevoCEPS_Cat" title="CALCULAR IMPORTE">NUEVO</button>
                <button id="btnCerrarCEPS_Cat" type="button" >CERRAR</button>
               <button id="btnRegistrarCEPS_Cat" name="btnRegistrarCEPS_Cat" type="button" >Registrar</button>
            </div>
            <div id="dialog-guardarCEPS_Cat"></div>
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
        inicializar_fac_simulador_consumo_eps(listas,${listaAnio},${listaMes});
    });
</script>
