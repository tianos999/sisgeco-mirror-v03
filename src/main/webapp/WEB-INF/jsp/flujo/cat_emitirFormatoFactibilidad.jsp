<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divRegistrarFactibilidadEFF_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">EMITIR FORMATO FACTIBILIDAD</p>
            <div>
                <div class="tdCent h30px">N&ordm; SOLICITUD &nbsp;
                    <input type="text" id="txtNumSolicitudEFF_Cat" name="txtNumSolicitudEFF_Cat" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="10" size="40" class="tdCent" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                    <button type="button" id="btnBuscarEFF_Cat" name="btnBuscarEFF_Cat">BUSCAR</button>
                </div>
                
                <div hidden="true">
                <table class="w90">
                    <tr>
                        <td class="tdCent">
                        <input type="checkbox" id="chkFactibleDeudaEFF_Cat"  name="chkFactibleDeudaEFF_Cat" disabled="true"> <label for="chkFactibleDeudaEFF_Cat">CLIENTE CON PREDIO FACTIBLE CON DEUDA</label>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="5">
                            <input type="radio" id="rdBuscarNumeroReclamoEFF_Cat" checked="" name="rdBuscarDocumentoEFF_Cat" class="cl_BusquedaReclamoEFF_Cat"/>
                            <label for="rdBuscarNumeroReclamoEFF_Cat">N&deg; DE RECLAMO&nbsp;</label>
                            &nbsp;&nbsp;&nbsp;&nbsp;                        
                            <input type="radio" id="rdBuscarNumeroRecursoReconsideracionEFF_Cat" name="rdBuscarDocumentoEFF_Cat" class="cl_BusquedaReclamoEFF_Cat"/>
                            <label for="rdBuscarNumeroRecursoReconsideracionEFF_Cat">N&deg; DE RECURSO DE RECONSIDERACI&Oacute;N&nbsp;</label>
                            &nbsp;&nbsp;&nbsp;&nbsp;                        
                            <input type="radio" id="rdBuscarNumeroSolicitudAplicacionEFF_Cat" name="rdBuscarDocumentoEFF_Cat" class="cl_BusquedaReclamoEFF_Cat"/>
                            <label for="rdBuscarNumeroSolicitudAplicacionEFF_Cat">N&deg; DE SOLICITUD DE APLICACI&Oacute;N&nbsp;</label>                                                
                        </td>
                    </tr>                
                    <tr>
                        <td class="tdCent">
                            <input type="text" id="txtNumReclamoEFF_Cat" class="tdCent cl_BusquedaReclamoEFF_Cat" size="20" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3" />
                            &nbsp;&nbsp;&nbsp;&nbsp;
                            <button id="btnBuscarReclamoEFF_Cat" class="cl_BusquedaReclamoEFF_Cat">CONSULTAR</button>
                        </td>
                    </tr>                
                </table>
                <br/>
                </div>
                <hr/><div id="mensaEFF_Cat" class="mensaje "><span class="lbinfo">Ingrese n&uacute;mero de solicitud</span></div>
                <div id="mensajeReporteEFF_Cat" ></div><hr/>
                <table width="90%" align="center">
                    <thead>
                        <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">N&deg; Solicitud </td>
                            <td> <input type="text"  id="lblNumSolicitudEFF_Cat" class="txtLabel rstFactibilidadEFF_Cat " align="left" disabled /></td>
                            <td align="left">Suministro </td>
                            <td> <input type="text"  id="txtNumInscripcionEFF_Cat" class="txtLabel rstFactibilidadEFF_Cat" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">Servicio solicitado </td>
                            <td ><input type="text" id="lblTipoServicioEFF_Cat" class="txtLabel rstFactibilidadEFF_Cat" align="left" disabled /></td>
                            <td align="left">Servicios existentes </td>
                            <td ><input type="text" id="txtServExistEFF_Cat" class="txtLabel rstFactibilidadEFF_Cat" align="left" disabled /></td>
                        </tr>
                        <tr>
                            <td align="left">Solicitante </td>
                            <td  colspan="3"><input type="text" id="lblNombreCLienteEFF_Cat" align="left" class="txtLabel rstFactibilidadEFF_Cat" disabled  /></td>
                        </tr>
                        <tr>
                            <td align="left">Direcci&oacute;n del predio </td>
                            <td  colspan="3"><input type="text" id="lblDireccion_PredioEFF_Cat" align="left" class="txtLabel rstFactibilidadEFF_Cat" disabled  /></td>
                        </tr>
                        <tr id="rowEstablecimientoEFF_Cat">
                            <td align="left">Establecimiento</td>
                            <td  colspan="3">
                                <input type="text" id="lblEstablecimientoEFF_Cat" align="left" class="txtLabel rstFactibilidadEFF_Cat" disabled  />
                            </td>
                        </tr>
                        <tr><td></td></tr>
                        <tr><td><input type="hidden" id="hddTipoConexionEFF_Cat" name="hddTipoConexionEFF_Cat" align="left" />
                                <input type="hidden" id="hddTipoFactibilidad" name="hddTipoFactibilidad" align="left" />
                                <input type="hidden" id="hddTipoServFactEFF_Cat" name="hddTipoServFactEFF_Cat" align="left" />
                                <input type="hidden" id="hddNumInscripcionEFF_Cat" name="hddNumInscripcionEFF_Cat" align="left" />
                                <input type="hidden" id="hddNocEFF_Cat" name="hddNocEFF_Cat" align="left" /></td></tr>
                    </tbody>
                </table>
                <div><p></p>
                    <input type="hidden" id="hhdNumFactEFF_Cat" name="hhdNumFactEFF_Cat" />
                    <input type="hidden" id="hhdNumSolicitudEFF_Cat" name="hhdNumSolicitudEFF_Cat" />
                    <input type="hidden" id="txtIdFlujoEFF_Cat" name="txtIdFlujoEFF_Cat" value="${flowExecutionUrl}"/>
                    <input type="hidden" name="txtHNumDocumentoEFF_Cat" id="txtHNumDocumentoEFF_Cat"/>
                    <input type="hidden" name="txtHTipoDocumentoEFF_Cat" id="txtHTipoDocumentoRSR_Cat"/>
                    
                    <button type="button" id="btnImprimirFormatoFactibilidadEFF_Cat" name="btnImprimirFormatoFactibilidadEFF_Cat">IMPRIMIR</button>&nbsp;&nbsp;&nbsp;&nbsp;
                    <security:authorize access="hasAuthority('PERFIL_CAT_ATESOL')">
                        <button type="button" id="btnAtenderSolicitudEFF_Cat" name="btnAtenderSolicitudEFF_Cat">DERIVAR SOLICITUD</button>
                    </security:authorize>
                    <p></p>
                </div>
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_emitirFormatoFactibilidad();    
    $(document).ready(function() {
        var lista={
            listaTipoServicio:${listaTipoServicio}            
        }
        after_ready_cat_emitirFormatoFactibilidad(lista,this);
        
    });
</script>
