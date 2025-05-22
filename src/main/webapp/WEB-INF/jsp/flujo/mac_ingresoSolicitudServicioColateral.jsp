<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divIngSolServCC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <form id="formISSC_Mac">
                <p class="titulo1 ui-widget-header ui-corner-all">INGRESO DE SOLICITUD DE SERVICIO COLATERAL</p>
                <hr /><div  class="tdCent tdBot h20px mensaje" id="mensajeISSC_Mac"></div><hr />
                <br/>
                <div id="tabsISSC_MacDatosIniciales">                    
                    <div class="w95 tdCent h45px">
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w60"></th>
                                    <th class="w40"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="tdIzq">

                                    </td>
                                    <td class="tdDer">
                                        N&deg; SOLICITUD
                                        <input type="text" id="txtNumSolISSC_Mac" name="txtNumSolISSC_Mac" size="10" maxlength="9" readonly class="tdCent" />
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">
                                        <span class="lblInfo" id="txtLugarSolISSC_Mac" >SOLICITUD SE REGISTRAR&Aacute; EN ${provincia} - ${distrito}</span>
                                    </td>
                                    <td class="tdDer">
                                        SUMINISTRO
                                        <input type="text" id="txtNumInscripcionISSC_Mac" name="txtNumInscripcionISSC_Mac" size="15" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                        <button type="button" id="btnBuscarSuministroISSC_Mac" name="btnBuscarSuministroISSC_Mac" >BUSCAR</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                    
                    <br>
                    <div id="tabsISSC_Mac" class="h380px w95" >
                        <ul>
                            <li><a id="tServISSC_Mac" href="#tabsServISSC_Mac">Servicio</a></li>                    
                            <li><a id="tSoliISSC_Mac" href="#tabsSoliISSC_Mac">Solicitante</a></li>
                            <li><a id="tReprISSC_Mac" href="#tabsReprISSC_Mac">Representante</a></li>
                            <li><a id="tPredioISSC_Mac" href="#tabsPredioISSC_Mac">Predio</a></li>
                            <li><a id="tCompISSC_Mac" href="#tabsCompISSC_Mac">Complementarios</a></li>
                        </ul>
                        <div id="tabsServISSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioServiciosColateral.jsp"></c:import>                             
                        </div>                    
                        <div id="tabsSoliISSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioSolicitanteColateral.jsp"></c:import>    
                        </div>
                        <div id="tabsReprISSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioRepresentanteColateral.jsp"></c:import>    
                        </div>
                        <div id="tabsPredioISSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioPredioColateral.jsp"></c:import>    
                        </div>
                        <div id="tabsCompISSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioColateralComp.jsp"></c:import>    
                        </div>
                    </div>
                    <div>
                        <table class="w100"> 
                            <tr>
                                <td class="tdMid">
                                    <div class="tdCent w100">  
                                        <button type="button" id="btnNuevoISSC_Mac" name="btnNuevoISSC_Mac">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnAceptarISSC_Mac" name="btnAceptarISSC_Mac"> GUARDAR </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpSolISSC_Mac" name="btnImpSolISSC_Mac" >IMPRIMIR SOLICITUD </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpRcbISSC_Mac" name="btnImpRcbISSC_Mac" >IMPRIMIR RECIBO </button>&nbsp;&nbsp;&nbsp;                                        
                                        <button type="button" id="btnSalirISSC_Mac" name="btnSalirISSC_Mac" >REGRESAR</button>                                        
                                    </div>
                                </td> 
                            </tr>
                        </table>
                    </div>
                </div>
            </form>
            <div>                
                <input type="hidden" id="txtHFechaActualISSC_Mac" name="txtHFechaActualISSC_Mac" value="${fechaActual.getFecha()}"/>
                <input type="hidden" id="txtHIdProvinciaSolicitudISSC_Mac" name="txtHIdProvinciaSolicitudISSC_Mac" value="${idProvincia}"/>
                <input type="hidden" id="txtHIdDistritoSolicitudISSC_Mac" name="txtHIdDistritoSolicitudISSC_Mac" value="${idDistrito}"/>
                <input type="hidden" id="txtHDescProvinciaSolicitudISSC_Mac" name="txtHDescProvinciaSolicitudISSC_Mac" value="${provincia}"/>
                <input type="hidden" id="txtHDescDistritoSolicitudISSC_Mac" name="txtHDescDistritoSolicitudISSC_Mac" value="${distrito}"/>
                <input type="hidden" id="txtHIdServicioISSC_Mac" name="txtHIdServicioISSC_Mac" value=""/>
                <input type="hidden" id="txtHIdAreaResISSC_Mac" name="txtHIdAreaResISSC_Mac" value=""/>
                <input type="hidden" id="txtHIGVISSC_Mac" name="txtHIGVISSC_Mac" value="${igv}"/>
                <input type="hidden" id="txtHCostoISSC_Mac" name="txtHCostoISSC_Mac" value=""/>
                <input type="hidden" id="txtHNumInscripcionISSC_Mac" name="txtHNumInscripcionISSC_Mac" value=""/>
                <input type="hidden" id="idFlujoISSC_Mac" name="idFlujoISSC_Mac" value="${flowExecutionUrl}"/>
                <input type="hidden" id="txtHflagFacturaISSC_Mac" name="txtHflagFacturaISSC_Mac"/>
            </div>   
        </div>
    </div>
    <div id="dialog-BuscarSuministroISSC_Mac"></div>        
    <div id="dialog-NuevoISSC_Mac"></div>
    <div id="dialog-NuevoReprISSC_Mac"></div>    
    <div id="dialog-CancelarISSC_Mac"></div>
    <div id="dialog-GuardarISSC_Mac"></div>     
    <div id="dialog-GuardarPreguntarFacturaISSC_Mac"></div>     
    <datalist id="datalistManzanasMuniISSC_Mac">        
    </datalist>
</div>
<script>    
    function getProvinciasISSC_Mac(){return ${listaProvinciaSF};}
    function getListaTipoDocISSC_Mac(){return ${listaTipoDocSolicitante};}
    function getListaAreaInicialISSC_Mac(){return ${listaAreaInicial};}
    function getListaManzanasMunicipalesISSC_Mac(){ return ${listaManzanaMunicipal};}           
    $(document).ready(function() {        
        inicia_ISSC_Mac();        
        $("#txtIdServicioISSC_Mac").focus(); 
    });
</script>