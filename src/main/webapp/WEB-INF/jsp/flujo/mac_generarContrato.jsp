<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="Mac_generarContrato" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">

            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">CONFIRMAR CONTRATO DE NUEVO SUMINISTRO</p>

            <div class="tdCent h30px">
                <label for="txt_numContratoGC_Mac">N° CONTRATO &nbsp; </label>
                <input  type="text" id="txt_numContratoGC_Mac" name="txt_numContratoGC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="40" class="tdCent" maxlength="15" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button  type="button" id="btnBuscarFactibilidadGC_Mac" name="btnBuscarFactibilidadGC_Mac" >BUSCAR </button>
            </div>
            <hr><input type="hidden" id="txt_tipo_busqueda_GC_Mac" name="txt_tipo_busqueda_GC_Mac"  />
            <div id="mensajeGC_Mac" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE CONTRATO</span></div>
            <div id="msjReporteMacGeneraContrato"></div><hr>
            <table class="w90" align="center" >
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w20"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td align="left">N° Contrato </td>
                        <td><input type="text"  id="txtNumContratoGC_Mac" class="txtLabel rstGC_Mac" align="left" disabled /></td>
                        <td ></td>
                        <td ></td>
                    </tr>
                    <tr>
                        <td align="left">N° Factibilidad </td>
                        <td><input type="text"  id="txtNumFactibilidadGC_Mac" class="txtLabel rstGC_Mac" align="left" disabled /></td>
                        <td align="left">Nº Solicitud </td>
                        <td ><input type="text" id="txtNumSolicitudGC_Mac" class="txtLabel rstGC_Mac" align="left" disabled /></td>
                    </tr>
                    <tr>
                        <td align="left">Servicio solicitado </td>
                        <td ><input type="text" id="txtTipoServicioGC_Mac" class="txtLabel rstGC_Mac" align="left" disabled /></td>
                        <td align="left">Servicios factibles</td>
                        <td><input type="text" id="txtServiciosFactiblesGC_Mac" class="txtLabel rstGC_Mac" align="left" disabled /></td>
                    </tr>
                    <tr>
                        <td align="left">Cliente </td>
                        <td colspan="5"><input type="text" id="txtNombreClienteGC_Mac" align="left" class="txtLabel rstGC_Mac" disabled /></td>
                    </tr>
                    <tr>
                        <td align="left">Direcci&oacute;n del predio </td>
                        <td colspan="5"><input type="text" id="txtDireccionPredioGC_Mac" align="left" class="txtLabel rstGC_Mac" disabled /></td>
                    </tr>
                    <tr id="rowEstablecimientGC_Mac">
                        <td align="left">Establecimiento </td>
                        <td colspan="3"><input type="text" id="txtEstablecimientoGC_Mac" align="left" class="txtLabel rstGC_Mac" disabled /></td>
                    </tr>
                    <tr><td><input type="hidden" id="hddTipoConexionGC_Mac" name="hddTipoConexionGC_Mac" align="left" ></td></tr>
                    <tr><td><input type="hidden" id="hddNumContratoGenerado_Mac" name="hddNumContratoGenerado_Mac" align="left" ></td></tr>
                </tbody>
            </table>
            </td></tr>

            <tr><td colspan="4"></td></tr>
            </table>
            <div width="100%" align="center"  >
                <table width="90%"  align="center" border="0">
                    <tr><td colspan="6"><hr /></td></tr>
                    <tr>
                        <td width="20%" align="left">MODALIDAD DE SERVICIO </td>
                        <td width="25%">
                            <input type="text" id="txtIdDuracionServGC_Mac" name="txtIdDuracionServGC_Mac" class="tdCent" size="5">
                            <input type="text" id="txtDescDuracionServGC_Mac" name="txtDescDuracionServGC_Mac" readonly size="15">
                        </td>
                        <td width="15%" align="left">N° DE MESES </td>
                        <td width="15%"><input type="text" id="id_nro_meses_tempGC_Mac" name="id_nro_meses_tempGC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"class="tdIzq" readonly maxlength="2" size="15"/></td>
                        <td width="15%" align="left">EXISTEN PTOS. DE AGUA</td>
                        <td width="5%"><input type="checkbox"  id="id_chk_ptoGC_Mac" name="id_chk_ptoGC_Mac"  /></td>
                    <tr><td colspan="6"><hr /></td></tr>
                    <tr>
                        <td width="20%" align="left">FORMA DE PAGO </td>
                        <td width="25%" colspan="3">
                            <input type="text" id="txtIdFormaPagoGC_Mac" name="txtIdFormaPagoGC_Mac" class="tdCent" size="5">
                            <input type="text" id="txtDescFormaPagoGC_Mac" name="txtDescFormaPagoGC_Mac" size="15" readonly>
                        </td>
                    </tr>

                </table>
                <table width="90%"  align="center" border="0">                    
                    <tr>
                        <td width="10%" align="left">MONTO </td>
                        <td width="12%"><input type="text"  id="id_montoGC_Mac" name="id_montoGC_Mac"  class="txtLabel rstGC_Mac" align="left" disabled/></td>
                        <td width="12%" align="left">CUOTA INICIAL </td>
                        <td width="10%"><input type="text"  id="id_cuotaInicialGC_Mac" name="id_cuotaInicialGC_Mac"  class="txtLabel rstGC_Mac" align="left" disabled/></td>
                        <td width="13%" align="left">MONTO INICIAL</td>
                        <td width="15%"><input type="text"  id="id_montoInicialGC_Mac" name="id_montoInicialGC_Mac"  align="left" onkeydown="return permiteOnkeyDown(event, 'num')" size="15"  /></td>
                        <td width="18%" align="left">MONTO INICIAL MIN.</td>
                        <td width="10%"><input type="text"  id="id_montoInicialGCMin_Mac" name="id_montoInicialGCMin_Mac"  class="txtLabel rstGC_Mac" align="left" disabled/></td>
                    </tr>
                    <tr>
                        <td  align="left">MONTO A PLAZO </td>
                        <td ><input type="text"  id="id_plazoGC_Mac" name="id_plazoGC_Mac"  class="txtLabel rstGC_Mac" disabled/></td> 
                        <td align="left">N° DE CUOTAS </td>
                        <td ><input type="text"  id="nro_coutasGC_Mac" name="nro_coutasGC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="15" maxlength="2"/></td>
                        <td  colspan="2"><input type="text"  id="nro_maxCoutasGC_Mac" name="nro_maxCoutasGC_Mac"  class="txtLabel rstGC_Mac" disabled/></td>
                    </tr>
                </table>
                <table width="90%"  align="center" border="0">
                    <tr>
                        <td width="20%" align="left">CUOTA MENSUAL </td><td><input type="text"  id="id_coutaGC_Mac" name="id_coutaGC_Mac"   maxlength="6" readonly/></td>
                    </tr>
                    <tr>
                        <td width="20%" align="left">INTER&Eacute;S (%) </td><td><input type="text"  id="interesGC_Mac" name="interesGC_Mac"   maxlength="6" readonly/></td>
                    </tr>
                    <tr><td colspan="2"><hr /></td></tr>
                    <tr>
                        <td colspan="2" width="100" align="left">(S&Oacute;LO PARA SERVICIOS TEMPORALES)</td>
                    </tr>
                    <tr>
                        <td width="20%" align="left">FONDO DE GARANT&Iacute;A </td><td><input type="text"  id="fondoGarantiaGC_Mac" name="fondoGarantiaGC_Mac"  readonly maxlength="6"/></td>
                    </tr>
                    <tr>
                        <td width="20%" align="left">PENALIDAD </td><td><input type="text"  id="penalidadGC_Mac" name="penalidadGC_Mac" readonly maxlength="6"/></td>
                    </tr>
                </table>
            </div>
            <br>
            <table class="w100"> 
                <tr>
                    <td class="tdMid">
                        <div class="tdCent w100">                
                            <button type="button" id="btnNuevoContratoGC_Mac" name="btnNuevoContratoGC_Mac" >NUEVO</button>&nbsp;&nbsp;&nbsp;
                            <button type="button" id="btnGuardarContratoGC_Mac" name="btnGuardarContratoGC_Mac" >GUARDAR</button>&nbsp;&nbsp;&nbsp;
                            <security:authorize access="hasAuthority('PERFIL_MAC_ATESOL')">
                                <button type="button" id="btnAtenderSolicitudGC_Mac" name="btnAtenderSolicitudGC_Mac">DERIVAR SOLICITUD</button>&nbsp;&nbsp;&nbsp;
                            </security:authorize>                                
                            <input type="hidden" id="hddNumSolicitudGC_Mac" name="hddNumSolicitudGC_Mac" />
                            <input type="hidden" id="hddInicialPagarGC_Mac" name="hddInicialPagarGC_Mac" />
                            <!--<button type="button" id="btnCancelarGC_Mac" name="btnCancelarGC_Mac">CERRAR</button>-->
                            <input type="hidden" id="hddIdFlujoGC_Mac" value="${flowExecutionUrl}" >                                
                        </div>
                    </td>
                </tr>
                <tr>
                    <td class="tdMid">
                        <div class="tdCent w100">                                
                            <button type="button" id="btnImprimirGC_Mac" name="btnImprimirGC_Mac">IMPRIMIR CONTRATO</button>&nbsp;&nbsp;&nbsp;
                            <button type="button" id="btnImprimirConvenioGC_Mac" name="btnImprimirConvenioGC_Mac">IMPRIMIR CONVENIO</button>&nbsp;&nbsp;&nbsp;
                            <button type="button" id="btnImprimirReciboNotaPagoGC_Mac" name="btnImprimirReciboNotaPagoGC_Mac">IMPRIMIR NOTA DE PAGO</button>&nbsp;&nbsp;&nbsp;                                
                        </div>
                    </td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-generarContratoSuministro" title="MENSAJE DE CONFIRMACI&Oacute;N">
</div>
<script  type="text/javascript">
        $(document).ready(function() {
            inicializar_mac_generarContrato('${numSolicitud}', ${listaDuracionContrato} , ${listaFormaPago},${TAM});
        });
</script>
