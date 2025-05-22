<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divIngSolServCC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <form id="formISSCC_Mac">
                <p class="titulo1 ui-widget-header ui-corner-all">INGRESO DE SOLICITUD DE SERVICIO CON COSTO</p>
                <hr /><div  class="tdCent tdBot h20px mensaje" id="mensajeISSCC_Mac"></div><hr />
                <br/>
                <div id="tabsISSCC_MacDatosIniciales">                    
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
                                        <input type="text" id="txtNumSolISSCC_Mac" name="txtNumSolISSCC_Mac" size="10" maxlength="9" readonly class="tdCent" />
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">
                                        <span class="lblInfo" id="txtLugarSolISSCC_Mac" >SOLICITUD SE REGISTRAR&Aacute; EN ${provincia} - ${distrito}</span>
                                    </td>
                                    <td class="tdDer">
                                        SUMINISTRO
                                        <input type="text" id="txtNumInscripcionISSCC_Mac" name="txtNumInscripcionISSCC_Mac" size="15" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                        <button type="button" id="btnBuscarSuministroISSCC_Mac" name="btnBuscarSuministroISSCC_Mac" >BUSCAR</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                    
                    <br>
                    <div id="tabsISSCC_Mac" class="h380px w95" >
                        <ul>
                            <li><a id="tServISSCC_Mac" href="#tabsServISSCC_Mac">Servicio</a></li>                    
                            <li><a id="tSoliISSCC_Mac" href="#tabsSoliISSCC_Mac">Solicitante</a></li>
                            <li><a id="tReprISSCC_Mac" href="#tabsReprISSCC_Mac">Representante</a></li>
                            <li><a id="tPredISSCC_Mac" href="#tabsPredISSCC_Mac">Predio</a></li>
                            <li><a id="tCompISSCC_Mac" href="#tabsCompISSCC_Mac">Complementarios</a></li>
                        </ul>
                        <div id="tabsServISSCC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioServiciosConCosto.jsp"></c:import>                             
                        </div>                    
                        <div id="tabsSoliISSCC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioSolicitanteConCosto.jsp"></c:import>    
                        </div>
                        <div id="tabsReprISSCC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioRepresentanteConCosto.jsp"></c:import>    
                        </div>
                        <div id="tabsPredISSCC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioPredioConCosto.jsp"></c:import>    
                        </div>
                        <div id="tabsCompISSCC_Mac">
                        </div>
                    </div>
                    <div>
                        <table class="w100"> 
                            <tr>
                                <td class="tdMid">
                                    <div class="tdCent w100">  
                                        <button type="button" id="btnNuevoISSCC_Mac" name="btnNuevoISSCC_Mac">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnAceptarISSCC_Mac" name="btnAceptarISSCC_Mac"> GUARDAR </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpSolISSCC_Mac" name="btnImpSolISSCC_Mac" >IMPRIMIR SOLICITUD </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpRcbISSCC_Mac" name="btnImpRcbISSCC_Mac" >IMPRIMIR RECIBO </button>&nbsp;&nbsp;&nbsp;                                        
                                        <button type="button" id="btnSalirISSCC_Mac" name="btnSalirISSCC_Mac" >REGRESAR</button>                                        
                                    </div>
                                </td> 
                            </tr>
                        </table>
                    </div>
                </div>
            </form>
            <div>                
                <input type="hidden" id="txtHFechaActualISSCC_Mac" name="txtHFechaActualISSCC_Mac" value="${fechaActual.getFecha()}"/>
                <input type="hidden" id="txtHIdProvinciaSolicitudISSCC_Mac" name="txtHIdProvinciaSolicitudISSCC_Mac" value="${idProvincia}"/>
                <input type="hidden" id="txtHIdDistritoSolicitudISSCC_Mac" name="txtHIdDistritoSolicitudISSCC_Mac" value="${idDistrito}"/>
                <input type="hidden" id="txtHDescProvinciaSolicitudISSCC_Mac" name="txtHDescProvinciaSolicitudISSCC_Mac" value="${provincia}"/>
                <input type="hidden" id="txtHDescDistritoSolicitudISSCC_Mac" name="txtHDescDistritoSolicitudISSCC_Mac" value="${distrito}"/>
                <input type="hidden" id="txtHIdServicioISSCC_Mac" name="txtHIdServicioISSCC_Mac" value=""/>
                <input type="hidden" id="txtHIdAreaResISSCC_Mac" name="txtHIdAreaResISSCC_Mac" value=""/>
                <input type="hidden" id="txtHIGVISSCC_Mac" name="txtHIGVISSCC_Mac" value="${igv}"/>
                <input type="hidden" id="txtHCostoISSCC_Mac" name="txtHCostoISSCC_Mac" value=""/>
                <input type="hidden" id="txtHNumInscripcionISSCC_Mac" name="txtHNumInscripcionISSCC_Mac" value=""/>
                <input type="hidden" id="txtHIdBaseISSCC_Mac" name="txtHIdBaseISSCC_Mac" value=""/>
                <input type="hidden" id="idFlujoISSCC_Mac" name="idFlujoISSCC_Mac" value="${flowExecutionUrl}"/>
                <input type="hidden" id="txtHflagFacturaISSCC_Mac" name="txtHflagFacturaISSCC_Mac"/>
            </div>   
        </div>
    </div>
    <div id="dialog-BuscarSuministroISSCC_Mac"></div>        
    <div id="dialog-NuevoISSCC_Mac"></div>
    <div id="dialog-NuevoReprISSCC_Mac"></div>    
    <div id="dialog-CancelarISSCC_Mac"></div>
    <div id="dialog-GuardarISSCC_Mac"></div>   
    <div id="dialog-GuardarPreguntarFacturaISSCC_Mac"></div>     
    <datalist id="datalistManzanasMuniISSCC_Mac">        
    </datalist>
</div>
<script>    
    function getProvinciasISSCC_Mac(){return ${listaProvinciaSF};}
    function getListaTipoDocISSCC_Mac(){return ${listaTipoDocSolicitante};}
    function getListaAreaInicialISSCC_Mac(){return ${listaAreaInicial};}
    function getListaManzanasMunicipalesISSCC_Mac(){ return ${listaManzanaMunicipal};}
    function getListaCategoriaISSCC_Mac(){return ${listaCategorias};}
    function getListaMotivoRecuperoISSCC_Mac(){return ${listaMotivoRecupero};}
    $(document).ready(function() {        
        inicia_ISSCC_Mac();        
        $("#txtIdServicioISSCC_Mac").focus(); 
    });
</script>