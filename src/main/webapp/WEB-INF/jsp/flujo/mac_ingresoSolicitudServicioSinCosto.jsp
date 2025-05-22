<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divIngSolServSC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <form id="formISSSC_Mac">
                <p class="titulo1 ui-widget-header ui-corner-all">INGRESO DE SOLICITUD DE SERVICIO SIN COSTO</p>
                <hr /><div  class="tdCent tdBot h20px mensaje" id="mensajeISSSC_Mac"></div><hr />
                <br/>
                <div id="tabsISSSC_MacDatosIniciales">                    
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
                                        <input type="text" id="txtNumSolISSSC_Mac" name="txtNumSolISSSC_Mac" size="10" maxlength="9" readonly class="tdCent" />
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">
                                        <span class="lblInfo" id="txtLugarSolISSSC_Mac" >SOLICITUD SE REGISTRAR&Aacute; EN ${provincia} - ${distrito}</span>
                                    </td>
                                    <td class="tdDer">
                                        SUMINISTRO
                                        <input type="text" id="txtNumInscripcionISSSC_Mac" name="txtNumInscripcionISSSC_Mac" size="15" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                        <button type="button" id="btnBuscarSuministroISSSC_Mac" name="btnBuscarSuministroISSSC_Mac" >BUSCAR</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                    
                    <br>
                    <div id="tabsISSSC_Mac" class="h380px w95" >
                        <ul>
                            <li><a id="tServISSSC_Mac" href="#tabsServISSSC_Mac">Servicio</a></li>                    
                            <li><a id="tSoliISSSC_Mac" href="#tabsSoliISSSC_Mac">Solicitante</a></li>
                            <li><a id="tReprISSSC_Mac" href="#tabsReprISSSC_Mac">Representante</a></li>
                            <li><a id="tPredISSSC_Mac" href="#tabsPredISSSC_Mac">Predio</a></li>
                            <li><a id="tCompISSSC_Mac" href="#tabsCompISSSC_Mac">Complementarios</a></li>
                        </ul>
                        <div id="tabsServISSSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioServiciosSinCosto.jsp"></c:import>                             
                            </div>                    
                            <div id="tabsSoliISSSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioSolicitanteSinCosto.jsp"></c:import>    
                            </div>
                            <div id="tabsReprISSSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioRepresentanteSinCosto.jsp"></c:import>    
                            </div>
                            <div id="tabsPredISSSC_Mac">
                            <c:import url="mac_ingresoSolicitudServicioPredioSinCosto.jsp"></c:import>    
                            </div>
                            <div id="tabsCompISSSC_Mac">
                            </div>
                        </div>
                        <div>
                            <table class="w100"> 
                                <tr>
                                    <td class="tdMid">
                                        <div class="tdCent w100">  
                                            <button type="button" id="btnNuevoISSSC_Mac" name="btnNuevoISSSC_Mac">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                            <button type="button" id="btnAceptarISSSC_Mac" name="btnAceptarISSSC_Mac"> GUARDAR </button>&nbsp;&nbsp;&nbsp;
                                            <button type="button" id="btnImpSolISSSC_Mac" name="btnImpSolISSSC_Mac" >IMPRIMIR SOLICITUD </button>&nbsp;&nbsp;&nbsp;                                        
                                            <button type="button" id="btnSalirISSSC_Mac" name="btnSalirISSSC_Mac" >REGRESAR</button>
                                        </div>
                                    </td> 
                                </tr>
                            </table>
                        </div>
                    </div>
                </form>
                <div>                
                    <input type="hidden" id="txtHFechaActualISSSC_Mac" name="txtHFechaActualISSSC_Mac" value="${fechaActual.getFecha()}"/>
                <input type="hidden" id="txtHIdProvinciaSolicitudISSSC_Mac" name="txtHIdProvinciaSolicitudISSSC_Mac" value="${idProvincia}"/>
                <input type="hidden" id="txtHIdDistritoSolicitudISSSC_Mac" name="txtHIdDistritoSolicitudISSSC_Mac" value="${idDistrito}"/>
                <input type="hidden" id="txtHDescProvinciaSolicitudISSSC_Mac" name="txtHDescProvinciaSolicitudISSSC_Mac" value="${provincia}"/>
                <input type="hidden" id="txtHDescDistritoSolicitudISSSC_Mac" name="txtHDescDistritoSolicitudISSSC_Mac" value="${distrito}"/>
                <input type="hidden" id="txtHIdServicioISSSC_Mac" name="txtHIdServicioISSSC_Mac" value=""/>
                <input type="hidden" id="txtHIdAreaResISSSC_Mac" name="txtHIdAreaResISSSC_Mac" value=""/>
                <input type="hidden" id="txtHNumInscripcionISSSC_Mac" name="txtHNumInscripcionISSSC_Mac" value=""/>
                <input type="hidden" id="txtHCodMedidorISSSC_Mac" name="txtHCodMedidorISSSC_Mac" value=""/>
                <input type="hidden" id="idFlujoISSSC_Mac" name="idFlujoISSSC_Mac" value="${flowExecutionUrl}"/>
            </div>   
        </div>
    </div>
    <div id="dialog-BuscarSuministroISSSC_Mac"></div>        
    <div id="dialog-NuevoISSSC_Mac"></div>
    <div id="dialog-NuevoReprISSSC_Mac"></div>    
    <div id="dialog-CancelarISSSC_Mac"></div>
    <div id="dialog-GuardarISSSC_Mac"></div> 
    <datalist id="datalistManzanasMuniISSSC_Mac">        
    </datalist>
</div>
<script>    
    function getProvinciasISSSC_Mac(){return ${listaProvinciaSF};}
    function getListaTipoDocISSSC_Mac(){return ${listaTipoDocSolicitante};}
    function getListaAreaInicialISSSC_Mac(){return ${listaAreaInicial};}
    function getListaManzanasMunicipalesISSSC_Mac(){ return ${listaManzanaMunicipal};}               
    function getFechaActualISSSC_Mac(){ return '${fechaActual.getFecha()}';}
    function getListaUVMMac(){return ${listaUVM};}
    $(document).ready(function() {        
        inicia_ISSSC_Mac();
        $("#txtIdServicioISSSC_Mac").focus(); 
    });
</script>