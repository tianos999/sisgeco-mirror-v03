<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="ofin_duplicados">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Cat">DOCUMENTOS DUPLICADOS  </p> 
            <hr><div id="msjDuplicadosDUP_Mac" class="mensaje"><span class='lbinfo'>SELECCIONE EL TIPO DE DOCUMENTO PARA GENERAR DUPLICADO</span></div><hr>
            <br>
            <div class="w100 tdCent">
                <table class="w100 tdCent" >
                    <thead>
                    <th class="w50"></th><th class="w50"></th>
                    </thead>
                    <tbody>
                        <tr>
                            <td>
                                <table id="listDuplicados_Mac">
                                    <thead>
                                        <tr>
                                            <th>id</th>
                                            <th>duplicado</th>
                                            
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr><td>1</td>                                            
                                            <td>
                                                <input type='radio' id='radSolicitudDUP_Mac' name='radDuplicados_Mac' value="1"/><label class="w95"> SOLICITUD</label>
                                            </td>                                            
                                        </tr>
                                        <tr><td>2</td>
                                            <td>
                                                <input type='radio' id='radContratoDUP_Mac' name='radDuplicados_Mac' value="2"/><label class="w95"> CONTRATO</label>
                                            </td>
                                        </tr>
                                        <tr><td>3</td>
                                            <td>
                                                <input type='radio' id='radRecColateralDUP_Mac' name='radDuplicados_Mac' value="3"/><label class="w95"> RECIBO COLATERAL POR NUM. SOLICITUD</label>
                                            </td>
                                        </tr>
                                        <tr><td>4</td>
                                            <td>
                                                <input type='radio' id='radOficioRptaDUP_Mac' name='radDuplicados_Mac' value="4"/><label > OFICIO DE RESPUESTA </label>
                                            </td>
                                        </tr>
                                        <tr><td>5</td>
                                            <td>
                                                <input type='radio' id='radFactibilidadDUP_Mac' name='radDuplicados_Mac' value="5"/><label > FACTIBILIDAD </label>
                                            </td>
                                        </tr>
                                        <tr><td>6</td>
                                            <td>
                                                <input type='radio' id='radRecColateralNumeroDUP_Mac' name='radDuplicados_Mac' value="6"/><label class="w95"> RECIBO COLATERAL POR NUM. RECIBO</label>
                                            </td>
                                        </tr>
                                        <tr><td>7</td>
                                            <td>
                                                <input type='radio' id='radRecConvenioFactibilidadDUP_Mac' name='radDuplicados_Mac' value="7"/><label class="w95"> CONVENIO POR FACTIBILIDAD</label>
                                            </td>
                                        </tr>
                                        <tr><td>8</td>
                                            <td>
                                                <input type='radio' id='radRecNotaDUP_Mac' name='radDuplicados_Mac' value="8"/><label class="w95"> NOTA DE PAGO POR CONVENIO DE NUEVA CONEXION</label>
                                            </td>
                                        </tr>
                                        <tr><td>9</td>
                                            <td>
                                                <input type='radio' id='radCertFactDUP_Mac' name='radDuplicados_Mac' value="9"/><label class="w95"> CERTIFICADO DE FACTIBILIDAD</label>
                                            </td>
                                        </tr>
                                        <tr><td>10</td>
                                            <td>
                                                <input type='radio' id='radDeclaracinJuradaConvenioDUP_Mac' name='radDuplicados_Mac' value="10"/><label class="w95"> CONVENIO POR DEUDA</label>
                                            </td>
                                        </tr>
                                        <tr><td>11</td>
                                            <td>
                                                <input type='radio' id='radFormato7DUP_Mac' name='radDuplicados_Mac' value="11"/><label class="w95"> FORMATO 7 - CONTRASTACI&Oacute;N DE MEDIDOR</label>
                                            </td>
                                        </tr>
                                        <tr><td>12</td>
                                            <td>
                                                <input type='radio' id='radProblemaDUP_Mac' name='radDuplicados_Mac' value="12"/><label class="w95"> PROBLEMA</label>
                                            </td>
                                        </tr>
                                        <tr><td>13</td>
                                            <td>
                                                <input type='radio' id='radReclamoDUP_Mac' name='radDuplicados_Mac' value="13"/><label class="w95"> RECLAMO</label>
                                            </td>
                                        </tr>
                                        <tr><td>14</td>
                                            <td>
                                                <input type='radio' id='radNegociacionDUP_Mac' name='radDuplicados_Mac' value="14"/><label class="w95"> NEGOCIACI&Oacute;N/RESOLUCI&Oacute;N</label>
                                            </td>
                                        </tr>
                                        <tr><td>15</td>
                                            <td>
                                                <input type='radio' id='radReconsideracionDUP_Mac' name='radDuplicados_Mac' value="15"/><label class="w95"> RECONSIDERACI&Oacute;N</label>
                                            </td>
                                        </tr>
                                        <tr><td>16</td>
                                            <td>
                                                <input type='radio' id='radApelacionDUP_Mac' name='radDuplicados_Mac' value="16"/><label class="w95"> APELACI&Oacute;N</label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>17</td>
                                            <td>
                                                <input type='radio' id='radActaExtrajudicialDUP_Mac' name='radDuplicados_Mac' value="17"/><label class="w95"> ACTA EXTRAJUDICIAL</label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>18</td>
                                            <td>
                                                <input type='radio' id='radValesAguaDUP_Mac' name='radDuplicados_Mac' value="18"/><label class="w95"> VALES DE AGUA</label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>19</td>
                                            <td>
                                                <input type='radio' id='radResolucionSunassDUP_Mac' name='radDuplicados_Mac' value="19"/><label class="w95"> RESOLUCI&Oacute;N DE SUNASS<p id="pruebaWO2" class="inLine">&nbsp;</p></label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>20</td>
                                            <td>
                                                <input type='radio' id='radOficioRefacturacionDUP_Mac' name='radDuplicados_Mac' value="20"/><label class="w95"> OFICIO DE REFACTURACI&Oacute;N</label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>21</td>
                                            <td>
                                                <input type='radio' id='radCedulaNotificacionDUP_Mac' name='radDuplicados_Mac' value="21"/><label class="w95"> C&Eacute;DULA DE NOTIFICACI&Oacute;N</label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>22</td>
                                            <td>
                                                <input type='radio' id='radInformeTecOpeDUP_Mac' name='radDuplicados_Mac' value="22"/><label class="w95"> INFORME T&Eacute;CNICO OPERACIONAL</label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>23</td>
                                            <td>
                                                <input type='radio' id='radQuejaDUP_Mac' name='radDuplicados_Mac' value="23"/><label class="w95"> QUEJA</label>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>                                 
                            </td>
                            <td class="tdTop">
                                <div id="divReciboColateral" class="divOpcionesDuplicadoMac">
                                    <table align="center">
                                        <tr>
                                            <td><b>Serie</b></td><td><b>N&uacute;mero Recibo</b></td><td><b>Verificaci&oacute;n</b></td><td></td>
                                        </tr>
                                        <tr>
                                            <td class="tdCent"><input id="txt_codigoreciboDUP1" type="text" size="5" maxlength="4" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num_car');" /></td>
                                            <td class="tdCent"><input id="txt_codigoreciboDUP2" type="text" size="10" maxlength="8" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                                            <td class="tdCent"><input id="txt_codigoreciboDUP3" type="text" size="4" maxlength="2" class="tdCent"  onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                                        </tr>
                                    </table>
                                </div>
                                <br/>
                                <div id="divOpcionesDupNegociacionMac" class="tdCent divOpcionesDuplicadoMac">
                                    <input type='radio' id='radPorReclamoDUP_Mac' name='radOpcionesDupNegociacion_Mac' checked /><label for='radPorReclamoDUP_Mac' class="w95">POR RECLAMO</label>
                                    <input type='radio' id='radPorReconsideracionDUP_Mac' name='radOpcionesDupNegociacion_Mac' /><label for='radPorReconsideracionDUP_Mac' class="w95">POR RECONSIDERACI&Oacute;N</label>
                                </div>
                                <div id="divOpcionesDupResolucionSunassMac" class="tdCent divOpcionesDuplicadoMac">
                                    <input type='radio' id='radPorResolucionSunassRS_DUP_Mac' name='radOpcionesResolucionSunassRS_DUP_Mac' checked /><label for='radPorResolucionSunassRS_DUP_Mac' class="w95">RESOLUCI&Oacute;N</label>
                                    <input type='radio' id='radPorApelacionRS_DUP_Mac' name='radOpcionesResolucionSunassRS_DUP_Mac' /><label for='radPorApelacionRS_DUP_Mac' class="w95">POR APELACI&Oacute;N</label>
                                    <input type='radio' id='radPorReclamoRS_DUP_Mac' name='radOpcionesResolucionSunassRS_DUP_Mac' /><label for='radPorReclamoRS_DUP_Mac' class="w95">POR RECLAMO</label>
                                </div>
                                <div id="divOpcionesDupInformeTecOpe_DUP_Mac" class="tdCent divOpcionesDuplicadoMac">
                                    <input type='radio' id='radPorNumInformeTecOpe_DUP_Mac' name='radOpcionesInformeTecOpe_DUP_Mac' checked /><label for='radPorNumInformeTecOpe_DUP_Mac' class="w95"> POR N&Uacute;MERO DE INFORME</label>
                                    <input type='radio' id='radPorReclamoTecOpe_DUP_Mac' name='radOpcionesInformeTecOpe_DUP_Mac' /><label for='radPorReclamoTecOpe_DUP_Mac' class="w95">POR RECLAMO</label>
                                </div>
                                <div id="divNumDocumento" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong> N&Uacute;MERO DE SOLICITUD</strong> &nbsp;
                                    <input type="text" id="txtNumeroDUP_Mac" name="txtNumeroDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="15" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                                    <button type="button" id="btnBusqAvanzSolicitudDUP_Mac" name="btnBusqAvanzSolicitudDUP_Mac" title="BUSQ. AVANZ.">B&Uacute;SQ. AVANZ.</button>
                                </div>
                                <div id="divNumConvenio" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong> N&Uacute;MERO DE CONVENIO </strong> &nbsp;
                                    <input type="text" id="txtConvenioDUP_Mac" name="txtConvenioDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="15" />                                    
                                </div>
                                <div id="divNumOficio" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&deg; OFICIO</strong> &nbsp;
                                    <input type="text" id="txtOficioDUP_Mac" name="txtOficioDUP_Mac" size="10" class="tdCent" placeholder="B&Uacute;SQ. AVANZ. F3" />
                                    <input type="text" id="txtIdCorrZonalDUP_Mac" name="txtIdCorrZonalDUP_Mac" size="2" class="tdCent h15px" />
                                    <input type="text" id="txtDescZonalDUP_Mac" name="txtDescZonalDUP_Mac" size="20" class="tdIzq h15px" disabled="" placeholder="SELECCIONE ZONAL"/>
                                    <button type="button" id="btnBusqAvanzOficioDUP_Mac" name="btnBusqAvanzOficioDUP_Mac" title="BUSQ. AVANZ.">B&Uacute;SQ. AVANZ.</button>
                                    <br/><br/><div id="divTablaDocumentosAdjuntosDUP_Mac" class="tdCent W90"></div>
                                </div>
                                <div id="divNumContrato" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&Uacute;MERO DE CONTRATO</strong> &nbsp;
                                    <input type="text" id="txtNumContratoDUP_Mac" name="txtNumContratoDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"  />                                    
                                </div>
                                <div id="divNumReclamo" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&Uacute;MERO DE RECLAMO</strong> &nbsp;
                                    <input type="text" id="txtNumReclamoDUP_Mac" name="txtNumReclamoDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"  placeholder="B&Uacute;SQ. AVANZ. F3" />
                                    <button type="button" id="btnBusqAvanzReclamoDUP_Mac" name="btnBusqAvanzReclamoDUP_Mac" title="BUSQ. AVANZ.">B&Uacute;SQ. AVANZ.</button>
                                </div>
                                <div id="divNumProblema" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&Uacute;MERO DE PROBLEMA</strong> &nbsp;
                                    <input type="text" id="txtNumProblemaDUP_Mac" name="txtNumProblemaDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"  placeholder="B&Uacute;SQ. AVANZ. F3" />
                                    <button type="button" id="btnBusqAvanzProblemaDUP_Mac" name="btnBusqAvanzProblemaDUP_Mac" title="BUSQ. AVANZ.">B&Uacute;SQ. AVANZ.</button>
                                </div>
                                <div id="divNumReconsideracion" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&Uacute;MERO DE RECONSIDERACI&Oacute;N</strong> &nbsp;
                                    <input type="text" id="txtNumReconsideracionDUP_Mac" name="txtNumReconsideracionDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"  placeholder="B&Uacute;SQ. AVANZ. F3" />
                                    <button type="button" id="btnBusqAvanzReconsideracionDUP_Mac" name="btnBusqAvanzReconsideracionDUP_Mac" title="B&Uacute;SQ. AVANZ.">B&Uacute;SQ. AVANZ.</button>
                                </div>
                                <div id="divNumApelacion" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&Uacute;MERO DE APELACI&Oacute;N</strong> &nbsp;
                                    <input type="text" id="txtNumApelacionDUP_Mac" name="txtNumApelacionDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"  placeholder="B&Uacute;SQ. AVANZ. F3" />
                                    <button type="button" id="btnBusqAvanzApelacionDUP_Mac" name="btnBusqAvanzApelacionDUP_Mac" title="B&Uacute;SQ. AVANZ.">B&Uacute;SQ. AVANZ.</button>
                                </div>                                
                                <div id="divNumResolucionSunass" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&Uacute;MERO DE RESOLUCI&Oacute;N DE SUNASS</strong> &nbsp;
                                    <input type="text" id="txtNumResolucionSunassDUP_Mac" name="txtNumResolucionSunassDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" />
                                </div>                                
                                <div id="divCedulaNotificacion" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>DOCUMENTO NOTIFICADO</strong> &nbsp;
                                    <input type="text" id="txtIdTipoDocumentoNotificarTDUP_Mac" name="txtIdTipoDocumentoNotificarTDUP_Mac" size="2" class="tdCent h15px" />
                                    <input type="text" id="txtDesDocumentoNotificarTDUP_Mac" name="txtDesDocumentoNotificarTDUP_Mac" size="25" class="tdIzq h15px" disabled="" placeholder="SELECCIONE TIPO DOCUMENTO"/>
                                    <br/><br/>
                                    <strong>N° RECLAMO / RECONSIDERACI&Oacute;N&nbsp;</strong>
                                    <input type="text" id="txtNumReclamoReconsideracionDUP_Mac" name="txtNumReclamoReconsideracionDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="20" class="tdCent" maxlength="15"/>
                                </div>
                                <div id="divInformeTecOpe" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&Uacute;MERO DE INFORME</strong>
                                    <input type="text" id="txtNumInformeTecOpeDUP_Mac" name="txtNumInformeTecOpeDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" />
                                </div>
                                <div id="divQueja" class="tdCent divOpcionesDuplicadoMac"> 
                                    <strong>N&Uacute;MERO DE QUEJA</strong>
                                    <input type="text" id="txtNumQuejaDUP_Mac" name="txtNumQuejaDUP_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" />
                                </div>
                                <br/>
                                <div class="tdCent">
                                    <button type="button" id="btnImprimirDOCDUP_Mac" name="btnImprimirDOCDUP_Mac" >IMPRIMIR DUPLICADO</button> 
                                    <input type="hidden" id="hddOpcionDUP_Mac" name="hddOpcionDUP_Mac" />
                                    <input type="hidden" id="hddNumDup_Mac" name="hddNumDup_Mac" />
                                    <input type="hidden" id="hddAnioDup_Mac" name="hddAnioDup_Mac" />
                                    <input type="hidden" id="hddtipoServicio_Mac" name="hddtipoServicio_Mac" />  
                                </div>
                                <div id="hddDivDup_Mac"></div>
                            </td>
                        </tr>
                    </tbody>
                </table>                
            </div>
        </div>
    </div>
</div>

<script type="text/javascript">
    inicializar_mac_duplicados(${listaZonales}, ${listaDocumentoNotificar});
    $(document).ready(function(){
        after_ready_mac_duplicados();
    });    
</script>
