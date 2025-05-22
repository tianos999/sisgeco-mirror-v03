<%-- 
    Document   : fac_mantenimientoAsientos
    Created on : 22/02/2013, 10:02:55 AM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRRDP_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR RECLAMO DESDE PROBLEMA</p>
            <div class="tdCent h30px">
                <label for="txtNumProblemaRRDP_Mac">NUMERO DE PROBLEMA</label>
                <input id="txtNumProblemaRRDP_Mac" name="txtNumProblemaRRDP_Mac" class="tdCent"  onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarProblemaRRDP_Mac" name="btnBuscarProblemaRRDP_Mac" >BUSCAR</button>
            </div>
            <hr><div class="mensaje" id="mensajeRRDP_Mac"><span class="lbinfo">INGRESE NUMERO DE PROBLEMA</span></div><hr>
            <br>
            <div class="w100">
                <table class="w95 tdCent" >
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td class="tdIzq"><label id="txtHNumInscripcionRRDP_Mac" class="txtLabel"/></td>
                            <td class="tdIzq">Tipo servicio</td>
                            <td class="tdIzq"><label id="txtHDescTiposervicioRRDP_Mac" class="txtLabel"/></td>
                            <td class="tdIzq">Solicitante</td>
                            <td class="tdIzq"><label id="txtHDescTipoSolicitanteRRDP_Mac" class="txtLabel">POR ELEGIR</label></td>
                            <td class="tdIzq">N&uacute;mero reclamo</td>
                            <td class="tdIzq"><label id="txtHNumReclamoRRDP_Mac" class="txtLabel">POR GENERAR</label></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Titular suministro</td>
                            <td class="tdIzq" colspan="5"><label  id="txtHNombreRRDP_Mac" class="txtLabel"/></td>
                            <td class="tdIzq">C&oacute;digo catastral</td>
                            <td class="tdIzq"><label id="txtHCodCatRRDP_Mac" class="txtLabel" /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="5" class="tdIzq"><label  id="txtHDirRRDP_Mac" class="txtLabel"/></td>
                            <td class="tdIzq">Provincia - Distrito</td>
                            <td class="tdIzq" colspan="5"><label  id="txtHProvinciaDistritoRRDP_Mac" class="txtLabel"/></td>
                        </tr>                        
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsRRDP_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tInfoPrimariaReclamoRRDP_Mac" href="#tabsdivInfoPrimarioReclamoRRDP_Mac">Reclamo</a></li>
                    <li><a id="tSolicitanteRRDP_Mac" href="#tabsdivSoliInquilinoRRDP_Mac">Solicitante</a></li>
                    <li><a id="tPredioSuministroRRDP_Mac" href="#tabsdivPredioSuministroRRDP_Mac">Predio Suministro</a></li>
                    <li><a id="tDomicilioProcesalRRDP_Mac" href="#tabsdivDomicilioProcesalRRDP_Mac">Domicilio Procesal</a></li>
                    <li><a id="tPruebasContrastacionRRDP_Mac" href="#tabsdivPruebasContrastacionRRDP_Mac">Pruebas</a></li>
                    <li><a id="tRecibosRRDP_Mac" href="#tabsdivRecibosRRDP_Mac">Recibos</a></li>
                    <li><a id="tDatosAbastecimientoRRDP_Mac" href="#tabsdivDatosAbastecimientoRRDP_Mac">Datos de Abastecimiento</a></li>
                </ul>
                <div id="tabsdivInfoPrimarioReclamoRRDP_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDesdeProblemaInformacion.jsp"/>
                </div>
                <div id="tabsdivSoliInquilinoRRDP_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDesdeProblemaSolicitante.jsp"/>
                </div>
                <div id="tabsdivPredioSuministroRRDP_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDesdeProblemaDireccionPredio.jsp"/>
                </div>
                <div id="tabsdivDomicilioProcesalRRDP_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDesdeProblemaDomicilioProcesal.jsp"/>
                </div>
                <div id="tabsdivPruebasContrastacionRRDP_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDesdeProblemaPruebas.jsp"/>
                </div>                
                <div id="tabsdivRecibosRRDP_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDesdeProblemaRecibos.jsp"/>
                </div>                
                <div id="tabsdivDatosAbastecimientoRRDP_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDesdeProblemaDatosAbastecimiento.jsp"/>
                </div>                
                
            </div>
            <br/>
            <button id="btnRecargarRRDP_Mac">NUEVO</button>
            <button id="btnRegistrarRRDP_Mac">REGISTRAR RECLAMO</button>
            <button id="btnDescargarRRDP_Mac">DESCARGAR RECLAMO</button>
            <datalist id="datalistManzanasMuniRRDP_Mac"></datalist>
            <input type="hidden" id="idFlujoRRDP_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHHNumReclamoRRDP_Mac" value="" class="clDatosOcultosRRDP_Mac">
            <input type="hidden" id="txtHHIdDocumentoTitularSumiRRDP_Mac" value="" class="clDatosOcultosRRDP_Mac"> 
            <input type="hidden" id="txtHHNumProblemaRRDP_Mac" value="" class="clDatosOcultosRRDP_Mac"/>            
            <input type="hidden" id="txtHHFlagRequiereInspeccion" value="" class="clDatosOcultosRRDP_Mac"/>
            <input type="hidden" id="txtHHFlagTieneSuministro" value="" class="clDatosOcultosRRDP_Mac"/>
            <input type="hidden" id="txtHHIdProvincia" value="" class="clDatosOcultosRRDP_Mac"/>
            <input type="hidden" id="txtHHIdDistrito" value="" class="clDatosOcultosRRDP_Mac"/>
        </div>
    </div>

</div>
<div id="dialog-registrarRRDP_Mac"></div>
<script type="text/javascript">
    function getListaManzanasMunicipalesRRDP_Mac(){ return ${listaManzanaMunicipal};}
    var listas={
            listaTipoSolicitanteReclamo:JSON.parse('${listaTipoSolicitanteReclamo}'),
            listaTipoDocSolicitante:JSON.parse('${listaTipoDocSolicitante}'),
            listaTipoFrecuenciaServicio:JSON.parse('${listaTipoFrecuenciaServicio}'),
            listaTipoContinuidadServicio:JSON.parse('${listaTipoContinuidadServicio}'),
            <%--CLASIFICACION ANTIGUA tipoReclamoComercialRF : JSON.parse('${listaTipoReclamoComercialRelativoFacturacion}'), tipoReclamoComercialNRF : JSON.parse('${listaTipoReclamoComercialNoRelativoFacturacion}'),--%>            
            listaTipoProblema : JSON.parse('${listaTipoProblema}')            
    };
    inicializar_mac_registrarReclamoDesdeProblema(listas);    
</script>
