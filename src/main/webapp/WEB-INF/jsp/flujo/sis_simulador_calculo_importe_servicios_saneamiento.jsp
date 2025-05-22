<%-- 
    Document   : sis_simulador_calculo_importe_servicios_saneamiento
    Created on : 04/09/2019, 03:13:28 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divSimuladorCalculaImporteSCISS_SIS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SIMULADOR C&Aacute;LCULO DE IMPORTES DE SERVICIOS DE SANEAMIENTO</p>
            <div>
                <input type="radio" name="miRadioTipoSCISS_SIS" value="0"  checked id="rbtNumInscripcionSCISS_SIS" /><label for="rbtNumInscripcionSCISS_SIS"> BUSCAR POR SUMINISTRO</label>
                <input type="radio" name="miRadioTipoSCISS_SIS" value="1"  id="rbtCategoriSCISS_SIS" /><label for="rbtCategoriSCISS_SIS"> BUSCAR POR CATEGOR&iacute;A</label>
            </div>
            <br/>
            <hr/><div id="mensajeSCISS_SIS" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr/>            
            <br/>
            <table align="center" class="w100">
                <tr>
                    <td>
                            <div id="busq_1_SCISS_SIS">
                                <table width="95%" align="center" cellspacing="5" id="tablaBusNumInscripcionSCISS_SIS">
                                    <tr>
                                        <td colspan="2" class="tdCent">SUMINISTRO &nbsp;
                                            <input id="txtNumInscripcionSCISS_SIS" name="txtNumInscripcionSCISS_SIS" title="INGRESE SUMINISTRO" size="40" class="tdCent " onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/> 
                                        </td>
                                    </tr>
                                </table>                                
                            </div>
                            <div id="busq_2_SCISS_SIS">
                                <table width="95%" align="center"  id="tablaCategoriSCISS_SIS">
                                    <tbody> 
                                        <tr><td></td></tr>
                                        <tr>
                                            <td align="center"><label for="txt_idProvinciSCISS_SIS">(*)PROVINCIA</label></td>
                                            <td align="center"><label for="txt_idDistritoSCISS_SIS">(*)DISTRITO</label></td>
                                            <td align="center"><label for="txt_idCategoriSCISS_SIS">(*)CATEGOR&Iacute;A</label></td>           
                                        </tr>

                                        <tr>
                                            <td align="center"><input type="text" id="txt_idProvinciSCISS_SIS" name="txt_idProvinciSCISS_SIS" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car')"/> <input type="text" id="txt_descProvinciSCISS_SIS" name="txt_descProvinciSCISS_SIS" class="w70 tdCent" readonly/></td>
                                            <td align="center"><input type="text" id="txt_idDistritoSCISS_SIS" name="txt_idDistritoSCISS_SIS" size="3" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent "/>  <input type="text" id="txt_descDistritoSCISS_SIS" name="txt_descDistritoSCISS_SIS" readonly  class="w70 tdCent"  /></td>
                                            <td align="center"><input type="text" id="txt_idCategoriSCISS_SIS" name="txt_idCategoriSCISS_SIS" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent "/>  <input type="text" id="txt_descCategoriSCISS_SIS" name="txt_descCategoriSCISS_SIS" class="w70 tdCent" readonly /></td>
                                            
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
                                <button type="button" id="btnBuscarSCISS_SIS" name="btnBuscarSCISS_SIS" title="BUSQUE SUMINISTRO">BUSCAR</button>
                            </div>
                    </td>
                </tr>
            </table>
            
            <div id="tabs_SimuladorCalculoImporteSCISS_SIS" style="display: none;">
                <ul>
                    <li><a id="t_SCISS_SIS_tabs_1" href="#t_SCISS_SIS_tabs1">Simulador C&aacute;lculo</a></li>
                    <li><a id="t_SCISS_SIS_tabs_2" href="#t_SCISS_SIS_tabs2">Importe Calculado</a></li>
                </ul> 
                <div id="t_SCISS_SIS_tabs1">
                    <div id="divDatosSCISS_SIS">                        
                        <table class="w90 tdCent">
                            <caption class="w90"> <div class="tdIzq"> <B>DATOS DEL SUMINISTRO</B></div><hr/></caption>
                            <thead>
                                <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w15"></th> </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="tdIzq">Suministro</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCISS_SIS" id="txtnum_inscripcionSCISS_SIS" name="txtnum_inscripcionSCISS_SIS" disabled/></td>
                                    <td class="tdIzq">Cod. catastral</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCISS_SIS" id="txtCodCatSCISS_SIS" name="txtCodCatSCISS_SIS" disabled /></td>
                                    <td class="tdIzq">Tipo servicio</td>
                                    <td ><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCISS_SIS" id="txtTipoServicioSCISS_SIS" name="txtTipoServicioSCISS_SIS" disabled/></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Tipo Suministro</td>
                                    <td colspan="3"><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCISS_SIS" id="txtTipoSuministroSCISS_SIS" name="txtTipoSuministroSCISS_SIS" disabled/></td>
                                    <td class="tdIzq">Estado Suministro</td>
                                    <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCISS_SIS" id="txtEstadoSuministroSCISS_SIS" name="txtEstadoSuministroSCISS_SIS" disabled /></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Cliente</td>
                                    <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCISS_SIS" id="txtNombreSCISS_SIS" name="txtNombreSCISS_SIS" disabled/></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">Direcci&oacute;n predio</td>
                                    <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroSCISS_SIS" id="txtDirSCISS_SIS" name="txtDirSCISS_SIS" disabled /></td>
                                </tr>
                                <tr>
                                    <td>
                                        <input type="hidden"  id="idFlujo_SCISS_SIS" name="idFlujo_SCISS_SIS" value="${flowExecutionUrl}"  />
                                        <input type="hidden"  id="txtNumInscripSCISS_SIS" name="txtNumInscripSCISS_SIS" />
                                        <input type="hidden"  id="txtVolumenPromedioUltimoSuministroSCISS_SIS" name="txtIdProvSCISS_SIS" />
                                        <input type="hidden"  id="txtIdProvSCISS_SIS" name="txtIdProvSCISS_SIS" />
                                        <input type="hidden"  id="txtIdDistSCISS_SIS" name="txtIdDistSCISS_SIS" />
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                    <br/>
                    <form id="formSCISS_SIS" action="#">
                        <table class="w90 tdCent">
                            <caption class="w90"> <div class="tdIzq"> <B>CONSUMO E IMPORTE CALCULADO</B></div><hr/></caption>
                            <tr>
                                <td class="w10 tdIzq">(*)CONSUMO DE AGUA</td> 
                                <td class="w35 tdIzq" colspan="3">
                                    <input type="text"  id="txtConsumoAguaSCISS_SIS" maxlength="5"  name="txtConsumoAguaSCISS_SIS" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                    &nbsp;&nbsp;<i class="lbinfoCursivo">(m<sup>3</sup>)</i>&nbsp;&nbsp;&nbsp;&nbsp;
                                    <button type="button" id="btnCalcularImporteSCISS_SIS" name="btnCalcularImporteSCISS_SIS" title="CALCULAR IMPORTE">CALCULAR</button>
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
                <div id="t_SCISS_SIS_tabs2">
                    <div id="divTablaBusquedaPorCategoriaSCISS_SIS">
                        <table id="listResultadosBusquedaPorCategoriaSCISS_SIS"></table>
                            <div id="plistResultadosBusquedaPorCategoriaSCISS_SIS"></div>
                    </div>
                    <div id="divTablaBusquedaPorSuministroSCISS_SIS">
                        <table id="listResultadosBusquedaPorSuministroSCISS_SIS"></table>
                            <div id="plistResultadosBusquedaPorSuministroSCISS_SIS"></div>
                    </div>
                </div>
            </div>
            <br />
            <div >                
                <input type="hidden" id="txtIdFlujoSCISS_SIS" name="txtIdFlujoSCISS_SIS" value="${flowExecutionUrl}"/>
                <button id="btnCerrarSCISS_SIS" type="button" >CERRAR</button>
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
        inicializar_sis_simulador_calculo_importe_servicios_saneamiento(listas);
    });
</script>
