<%-- 
    Document   : mac_registrarReclamo
    Created on : 16/11/2012, 12:10:05 PM
    Author     : jacosta
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRR_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR RECLAMO</p>
            <div>
                SUMINISTRO
                <input type="text" id="txtNumInscripcionRR_Mac" name="txtNumInscripcionRR_Mac" size="15" maxlength="12" onkeydown=" return permiteOnkeyDown(event, 'num')" class="tdCent" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                SOLICITANTE 
                <input type="text" id="txtIdTipoSolicitanteRR_Mac" name="txtIdTipoSolicitanteRR_Mac" size="3" maxlength="5" class="tdCent" />
                <input type="text" id="txtDescTipoSolicitanteRR_Mac" name="txtDescTipoSolicitanteRR_Mac" size="20" readonly />
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarRR_Mac">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeRR_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO, TIPO DE CONVENIO Y SOLICITANTE</span>
            </div>
            <hr/>
            <br/>
            <div class="w100">
                <table class="w95 tdCent" >
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                            <th class="w12"></th>
                            <th class="w10"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td class="tdIzq"><label id="txtHNumInscripcionRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">Tipo servicio</td>
                            <td class="tdIzq"><label id="txtHDescTiposervicioRR_Mac" class="txtLabel clDatosCabeceraRR_Mac" /></td>
                            <!--<td class="tdIzq">Solicitante</td>
                            <td class="tdIzq"><label id="txtHDescTipoSolicitanteRR_Mac" class="txtLabel" /></td>-->
                            <!--<td class="tdIzq">Ciclo</td>
                            <td class="tdIzq"><label id="txtHCicloRR_Mac" class="txtLabel" /></td>-->
                            <td class="tdIzq">Est. Sum.</td>
                            <td class="tdIzq"><label id="txtHEstadoSuministroRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">N&uacute;mero reclamo</td>
                            <td class="tdIzq"><label id="txtHNumReclamoRR_Mac" class="txtLabel clDatosCabeceraRR_Mac">POR GENERAR</label></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Titular suministro</td>
                            <td class="tdIzq" colspan="5"><label  id="txtHNombreRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">C&oacute;digo catastral</td>
                            <td class="tdIzq"><label id="txtHCodCatRR_Mac" class="txtLabel clDatosCabeceraRR_Mac" /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Medidor</td>
                            <td class="tdIzq"><label  id="txtHNumMedidorRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">Categoria</td>
                            <td class="tdIzq"><label id="txtHCategoriaRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">Tipo Sum.</td>
                            <td class="tdIzq"><label id="txtHTipoSuministroRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">Saldo</td>
                            <td class="tdIzq"><label id="txtHSaldoRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="5" class="tdIzq"><label  id="txtHDirRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">Estado predio</td>
                            <td class="tdIzq"><label id="txtHDesEstadoPredioTRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Est. Con. Agua</td>
                            <td class="tdIzq"><label  id="txtHSituacionConeAguaRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">Est. Con. Des.</td>
                            <td class="tdIzq"><label id="txtHSituacionConeDesagueRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">Fec. Con. Agua</td>
                            <td class="tdIzq"><label id="txtHFechaConeAguaRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                            <td class="tdIzq">Fec. Con. Desague</td>
                            <td class="tdIzq"><label id="txtHFechaConeDesagueRR_Mac" class="txtLabel clDatosCabeceraRR_Mac"/></td>
                        </tr> 
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsRegistrarReclamoRR_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tInfoPrimariaReclamoRR_Mac" href="#tabsdivInfoPrimarioReclamoRR_Mac">Reclamo</a></li>
                    <li><a id="tSolicitanteRR_Mac" href="#tabsdivSoliInquilinoRR_Mac">Solicitante</a></li>
                    <li><a id="tPredioSuministroRR_Mac" href="#tabsdivPredioSuministroRR_Mac">Predio Suministro</a></li>
                    <li><a id="tDomicilioProcesalRR_Mac" href="#tabsdivDomicilioProcesalRR_Mac">Domicilio Procesal</a></li>
                    <li><a id="tPruebasContrastacionRR_Mac" href="#tabsdivPruebasContrastacionRR_Mac">Pruebas</a></li>
                    <li><a id="tRecibosRR_Mac" href="#tabsdivRecibosRR_Mac">Recibos</a></li>
                    <li><a id="tDatosAbastecimientoRR_Mac" href="#tabsdivDatosAbastecimientoRR_Mac">Datos de Abastecimiento</a></li>
                </ul>
                <div id="tabsdivInfoPrimarioReclamoRR_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoInformacion.jsp"/>
                </div>
                <div id="tabsdivSoliInquilinoRR_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoSolicitante.jsp"/>
                </div>
                <div id="tabsdivPredioSuministroRR_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDireccionPredio.jsp"/>
                </div>
                <div id="tabsdivDomicilioProcesalRR_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDomicilioProcesal.jsp"/>
                </div>
                <div id="tabsdivPruebasContrastacionRR_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoPruebas.jsp"/>
                </div>                
                <div id="tabsdivRecibosRR_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoRecibos.jsp"/>
                </div>
                <div id="tabsdivDatosAbastecimientoRR_Mac" class="w95 tdIzq">
                    <c:import url="mac_registrarReclamoDatosAbastecimiento.jsp"/>
                </div>
            </div>        
            <br/>
            <button id="btnRecargarRR_Mac">NUEVO</button>
            <button id="btnRegistrarRR_Mac">REGISTRAR RECLAMO</button>
            <button id="btnDescargarRR_Mac">IMPRIMIR RECLAMO</button>
            <input type="hidden" id="idFlujoRR_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHHNumReclamoRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHIdDocumentoTitularSumiRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHIdEstadoPredioTRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHFlagTieneDedioRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHIdSituacionConeAguaTRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHIdSituacionConeDesagueTRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHFlagTieneDeudaRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHTiempoMesesConexionAguaRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHTiempoMesesConexionDesagueRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHIdTipoSolicitanteRR_Mac" value="" class="clDatosOcultosRR_Mac">
            <input type="hidden" id="txtHHFechaHoraInicioAtencionRR_Mac" value="" class="clDatosOcultosRR_Mac">
        </div>
    </div>
</div>
<div id="dialog-registrarReclamoRR_Mac">
</div>
<div id="dialog-diaNegociacionInspeccionRR_Mac">
</div>
<div id="dialog-nuevoRR_Mac">
</div>
<script type="text/javascript">
                    $(document).ready(function() {
                        var modalidadPresentacion = ${listaTipoModalidadProblemaReclamo}.filter(function(modalidadPresentacion) {
                            return modalidadPresentacion.id !== '4'; 
                        });
                        var listas = {
                            <%--tipoReclamoComercialRF: JSON.parse('${listaTipoReclamoComercialRelativoFacturacion}'),
                            tipoReclamoComercialNRF: JSON.parse('${listaTipoReclamoComercialNoRelativoFacturacion}'),
                            tipoReclamoRelativoVMA: JSON.parse('${listaTipoReclamoRelativoVMA}'),--%> 
                            listaTipoReclamoParticularComercialNRF: JSON.parse('${listaTipoReclamoParticularComercialNRF}'),
                            listaTipoReclamoParticularComercialRF: JSON.parse('${listaTipoReclamoParticularComercialRF}'),                            
                            listaTipoReclamoParticularRelativoVMA: JSON.parse('${listaTipoReclamoParticularRelativoVMA}'),
                            listaTipoSolicitanteReclamo: JSON.parse('${listaTipoSolicitanteReclamo}'),
//            listaTipoReclamoOperacional :JSON.parse('${listaTipoReclamoOperacional}'),
                            listaTipoModalidadProblemaReclamo: modalidadPresentacion,
                            listaTipoFrecuenciaServicio: JSON.parse('${listaTipoFrecuenciaServicio}'),
                            listaTipoContinuidadServicio: JSON.parse('${listaTipoContinuidadServicio}')
                        };

                        inicializar_mac_registrarReclamo(listas);
                    });
</script>
