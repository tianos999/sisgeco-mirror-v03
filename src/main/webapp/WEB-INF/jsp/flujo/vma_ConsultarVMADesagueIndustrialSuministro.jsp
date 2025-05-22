<%-- 
    Document   : vma_ConsultarVMADesagueIndustrialSuministro
    Created on : 05/04/2019, 02:29:07 PM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divAdminSumin_CDESAIND_VMA">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR VMA DE DESAG&Uuml;E INDUSTRIAL</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionCDESAIND_VMA" name="txtNumInscripcionCDESAIND_VMA" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarCDESAIND_VMA" name="btnBuscarCDESAIND_VMA" title="BUSQUE SUMINISTRO ">BUSCAR</button>
            </div>
            <hr><div id="mensajeCDESAIND_VMA" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <div id="divDatosCDESAIND_VMA">
                <table class="w90 tdCent">
                    <thead>
                        <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w20"></th> </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td><input type="text" class="txtLabel" id="txtnum_inscripcionCDESAIND_VMA" name="txtnum_inscripcionCDESAIND_VMA" disabled/></td>
                            <td class="tdIzq">Cod. catastral</td>
                            <td><input type="text" class="txtLabel" id="txtCodCatCDESAIND_VMA" name="txtCodCatCDESAIND_VMA" disabled /></td>
                            <td class="tdIzq">Tipo Suministro</td>
                            <td ><input type="text" class="txtLabel" id="txtTipoSuministroCDESAIND_VMA" name="txtTipoSuministroCDESAIND_VMA" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente</td>
                            <td colspan="3"><input type="text" class="txtLabel" id="txtNombreCDESAIND_VMA" name="txtNombreCDESAIND_VMA" disabled/></td>
                            <td class="tdIzq">Tipo Servicio</td>
                            <td ><input type="text" class="txtLabel" id="txtTipoServicioCDESAIND_VMA" name="txtTipoServicioCDESAIND_VMA" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtDirCDESAIND_VMA" name="txtDirCDESAIND_VMA" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">&Uacute;ltimo Factor Ajuste facturado</td>
                            <td><input type="text" class="txtLabel" id="txtUltimoFactorAjusteFacturadoCDESAIND_VMA" name="txtUltimoFactorAjusteFacturadoCDESAIND_VMA" disabled/></td>
                            <td class="tdIzq">&Uacute;ltima Facturaci&oacute;n de Factor de Ajuste</td>
                            <td ><input type="text" class="txtLabel" id="txtUltimoPeriodoFacturacionFactorAjusteCDESAIND_VMA" name="txtUltimoPeriodoFacturacionFactorAjusteCDESAIND_VMA" disabled/></td>
                        </tr>
                    </tbody> 
                </table>
            </div>
            <p class="titulo1 ui-widget-header ui-corner-all">INSPECCIONES REALIZADAS AL SUMINISTRO</p>
            <div>
                <table id='tabla_inspecciones_CDESAIND_VMA'></table>
                <div id='ptabla_inspecciones_CDESAIND_VMA'></div>
            </div>
            <br/>
            <br/>
            <br/>
            <div >
                <button type="button" id="btnCerrarCDESAIND_VMA" name="btnCerrarCDESAIND_VMA" title="CERRAR">CERRAR</button>
                <input type="hidden" id="idServicio" name="idServicio">
                <input type="hidden" id="txtIdFlujoCDESAIND_VMA" name="txtIdFlujoCDESAIND_VMA" value="${flowExecutionUrl}"/>
                <input type="hidden" id="txtIdCDESAIND_VMA" name="txtIdCDESAIND_VMA" value="${flowExecutionUrl}"/>
            </div>
            <br>
            <input type="hidden"  id="idFlujo_CDESAIND_VMA" name="idFlujo_CDESAIND_VMA" value="${flowExecutionUrl}"  />
            <input type="hidden"  id="txtNumInscripCDESAIND_VMA" name="txtNumInscripCDESAIND_VMA" />
            <input type="hidden"  id="txtIdProvCDESAIND_VMA" name="txtIdProvCDESAIND_VMA" />
            <input type="hidden"  id="txtIdDistCDESAIND_VMA" name="txtIdDistCDESAIND_VMA" />    
            <input type="hidden"  id="txthiddenConexion_VMA" name="txthiddenConexion_VMA" />                                
            <input type="hidden"  id="txthiddenConexionDesc_CDESAIND_VMA" name="txthiddenConexionDesc_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthidennMarcoTapa_CDESAIND_VMA" name="txthidennMarcoTapa_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthidennMarcoTapaDesc_CDESAIND_VMA" name="txthidennMarcoTapaDesc_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthiddenMaterial_CDESAIND_VMA" name="txthiddenMaterial_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthiddenMaterialDesc_CDESAIND_VMA" name="txthiddenMaterialDesc_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthiddenUbicacion_CDESAIND_VMA" name="txthiddenUbicacion_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthiddenUbicacionDesc_CDESAIND_VMA" name="txthiddenUbicacionDesc_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthiddenEstadoCaja_CDESAIND_VMA" name="txthiddenEstadoCaja_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthiddenEstadoCajaDesc_CDESAIND_VMA" name="txthiddenEstadoCajaDesc_CDESAIND_VMA" />                                
            <input type="hidden"  id="txthiddenTipoCaja_CDESAIND_VMA" name="txthiddenTipoCaja_CDESAIND_VMA" />
            <input type="hidden"  id="txthiddenTipoCajaDesc_CDESAIND_VMA" name="txthiddenTipoCajaDesc_CDESAIND_VMA" />                              
            <input type="checkbox" id="chkhiddenTrampaGrasa_CDESAIND_VMA" name="chkhiddenTrampaGrasa_CDESAIND_VMA" style="visibility: hidden" class="h0px" />
            <input type="checkbox" id="chkhiddenPuntoMuestreo_CDESAIND_VMA" name="chkhiddenPuntoMuestreo_CDESAIND_VMA" style="visibility: hidden" class="h0px" />
        </div>
    </div>
</div>
<div id="dialog-salirAdminDesagueIndustrialSuministro_CDESAIND_VMA" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
<script type="text/javascript">
    $(document).ready(function() {
        inicia_adminDesagueIndustrialSuministro_CDESAIND_VMA("${num_inscripcion}",${listaDesagueIndustrial},${listaEstadoInspeccionDesagueIndustrial});
    });
</script>
