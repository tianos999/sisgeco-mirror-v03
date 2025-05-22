<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divAdminSumin_ADIS_VMA">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR VMA DE DESAG&Uuml;E INDUSTRIAL</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionADIS_VMA" name="txtNumInscripcionADIS_VMA" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarADIS_VMA" name="btnBuscarADIS_VMA" title="BUSQUE SUMINISTRO ">BUSCAR</button>
            </div>
            <hr><div id="mensajeADIS_VMA" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <div id="divDatosADIS_VMA">
                <table class="w90 tdCent">
                    <thead>
                        <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w20"></th> </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td><input type="text" class="txtLabel" id="txtnum_inscripcionADIS_VMA" name="txtnum_inscripcionADIS_VMA" disabled/></td>
                            <td class="tdIzq">Cod. catastral</td>
                            <td><input type="text" class="txtLabel" id="txtCodCatADIS_VMA" name="txtCodCatADIS_VMA" disabled /></td>
                            <td class="tdIzq">Tipo Suministro</td>
                            <td ><input type="text" class="txtLabel" id="txtTipoSuministroADIS_VMA" name="txtTipoSuministroADIS_VMA" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente</td>
                            <td colspan="3"><input type="text" class="txtLabel" id="txtNombreADIS_VMA" name="txtNombreADIS_VMA" disabled/></td>
                            <td class="tdIzq">Tipo Servicio</td>
                            <td ><input type="text" class="txtLabel" id="txtTipoServicioADIS_VMA" name="txtTipoServicioADIS_VMA" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtDirADIS_VMA" name="txtDirADIS_VMA" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">&Uacute;ltimo Factor Ajuste facturado</td>
                            <td><input type="text" class="txtLabel" id="txtUltimoFactorAjusteFacturadoADIS_VMA" name="txtUltimoFactorAjusteFacturadoADIS_VMA" disabled/></td>
                            <td class="tdIzq">&Uacute;ltima Facturaci&oacute;n de Factor de Ajuste</td>
                            <td ><input type="text" class="txtLabel" id="txtUltimoPeriodoFacturacionFactorAjusteADIS_VMA" name="txtUltimoPeriodoFacturacionFactorAjusteADIS_VMA" disabled/></td>
                        </tr>
                    </tbody> 
                </table>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">INSPECCIONES REALIZADAS AL SUMINISTRO</p>
            <div>
                <table id='tabla_inspecciones_ADIS_VMA'></table>
                <div id='ptabla_inspecciones_ADIS_VMA'></div>
            </div>
            <!--
            <form id="formADIS_VMA" action="#">
                <table class="w90">
                    <tr>
                        <td></td><td></td><td></td><td></td>
                    </tr>
                   
                    </tr>
                    <tr>
                        <td class="w20 tdIzq">(*)EST. DE INSPECCION</td> 
                        <td class="w30" colspan="3" >
                            <input type="text"  id="txtidEstadoInspeccionADIS_VMA"  name="txtidEstadoInspeccionADIS_VMA" readonly="" class="w10 tdCent textUpper "/> 
                            <input type="text" id="txtDescEstadoInspeccionADIS_VMA"  name="txtDescEstadoInspeccionADIS_VMA" readonly="" class="w50"/>
                        </td>
                    </tr>
                    <tr >
                        <td class="w20 tdIzq">(*)FECHA INSPECCION</td> 
                        <td class="w30">
                            <input type="text"  id="txtFechaInspeccionADIS_VMA"  name="txtFechaInspeccionADIS_VMA" class="tdCent textUpper"/> 

                        </td>
                        <td class="w20 tdIzq">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DBO</td> 
                        <td class="w30" >
                            <input type="text"  id="txt_dbo_ADIS_VMA"  name="txt_dbo_ADIS_VMA" size="10"   maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');"/> 

                        </td>
                    </tr>
                    <tr >
                        <td class="w20 tdIzq">(*)HORA INSPECCION</td> 
                        <td class="w30">
                            <input type="text"  id="txtHoraInspeccionADIS_VMA"  name="txtHoraInspeccionADIS_VMA" class="tdCent w40 textUpper"/> &nbsp;HH:MM AM/PM
                            <div align="left" class="lbFracaso " id="txtFormatoADIS_VMA"></div>

                        </td>

                        <td class="w20 tdIzq">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DQO</td> 
                        <td class="w30">
                            <input type="text"  id="txt_dqo_ADIS_VMA"  name="txt_dqo_ADIS_VMA"  size="10"  maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');"/> 

                        </td>

                    </tr>
                    <tr >
                        <td class="w20 tdIzq">(*)AYG</td> 
                        <td class="w30">
                            <input type="text"  id="txt_ayg_ADIS_VMA"  name="txt_ayg_ADIS_VMA"   size="10"  maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');"/> 

                        </td>
                        <td class="w20 tdIzq">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)SST</td> 
                        <td class="w30">
                            <input type="text"  id="txt_sst_ADIS_VMA"  name="txt_sst_ADIS_VMA" size="10"   maxlength="12" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');"/> 

                        </td>

                    </tr>

  
                    
                </table>
            </form>
            -->
            <br/>
            <br/>
            <br/>
            <div >
                <button type="button" id="btnNuevoADIS_VMA" name="btnNuevoADIS_VMA" title="NUEVO">NUEVO</button>
                <button type="button" id="btnCerrarADIS_VMA" name="btnCerrarADIS_VMA" title="CERRAR">CERRAR</button>
                <input type="hidden" id="idServicio" name="idServicio">
                <input type="hidden" id="txtIdFlujoADIS_VMA" name="txtIdFlujoADIS_VMA" value="${flowExecutionUrl}"/>
                <input type="hidden" id="txtIdADIS_VMA" name="txtIdADIS_VMA" value="${flowExecutionUrl}"/>
            </div>
            <br>
            <input type="hidden"  id="idFlujo_ADIS_VMA" name="idFlujo_ADIS_VMA" value="${flowExecutionUrl}"  />
            <input type="hidden"  id="txtNumInscripADIS_VMA" name="txtNumInscripADIS_VMA" />
            <input type="hidden"  id="txtIdProvADIS_VMA" name="txtIdProvADIS_VMA" />
            <input type="hidden"  id="txtIdDistADIS_VMA" name="txtIdDistADIS_VMA" />    
            <input type="hidden"  id="txthiddenConexion_VMA" name="txthiddenConexion_VMA" />                                
            <input type="hidden"  id="txthiddenConexionDesc_VMA" name="txthiddenConexionDesc_VMA" />                                
            <input type="hidden"  id="txthidennMarcoTapa_VMA" name="txthidennMarcoTapa_VMA" />                                
            <input type="hidden"  id="txthidennMarcoTapaDesc_VMA" name="txthidennMarcoTapaDesc_VMA" />                                
            <input type="hidden"  id="txthiddenMaterial_VMA" name="txthiddenMaterial_VMA" />                                
            <input type="hidden"  id="txthiddenMaterialDesc_VMA" name="txthiddenMaterialDesc_VMA" />                                
            <input type="hidden"  id="txthiddenUbicacion_VMA" name="txthiddenUbicacion_VMA" />                                
            <input type="hidden"  id="txthiddenUbicacionDesc_VMA" name="txthiddenUbicacionDesc_VMA" />                                
            <input type="hidden"  id="txthiddenEstadoCaja_VMA" name="txthiddenEstadoCaja_VMA" />                                
            <input type="hidden"  id="txthiddenEstadoCajaDesc_VMA" name="txthiddenEstadoCajaDesc_VMA" />                                
            <input type="hidden"  id="txthiddenTipoCaja_VMA" name="txthiddenTipoCaja_VMA" />
            <input type="hidden"  id="txthiddenTipoCajaDesc_VMA" name="txthiddenTipoCajaDesc_VMA" />                              
            <input type="checkbox" id="chkhiddenTrampaGrasa_VMA" name="chkhiddenTrampaGrasa_VMA" style="visibility: hidden" class="h0px" />
            <input type="checkbox" id="chkhiddenPuntoMuestreo_VMA" name="chkhiddenPuntoMuestreo_VMA" style="visibility: hidden" class="h0px" />
        </div>
    </div>
</div>
<div id="dialog-salirAdminDesagueIndustrialSuministro_VMA" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
<script type="text/javascript">
                    $(document).ready(function() {
                        inicia_adminDesagueIndustrialSuministro_ADIS_VMA("${num_inscripcion}",${listaDesagueIndustrial},${listaEstadoInspeccionDesagueIndustrial});
                    });
</script>
