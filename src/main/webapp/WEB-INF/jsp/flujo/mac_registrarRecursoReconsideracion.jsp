<%-- 
    Document   : mac_registrarRecursoReconsideracion
    Created on : 2012, 12:23:35 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRRR_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO RECURSO DE RECONSIDERACI&Oacute;N</p>        
            <div>
                <!--
                PROVINCIA
                <input type="text" id="txtIdProvinciaRRR_Mac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                <input type="text" id="txtDescProvinciaRRR_Mac" size="12" maxlength="8" readonly class="textUpper" />
                &nbsp;
                DISTRITO
                <input type="text" id="txtIdDistritoRRR_Mac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                <input type="text" id="txtDescDistritoRRR_Mac" size="12" maxlength="8" readonly class="textUpper " />                
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                -->
                N&Uacute;MERO DE RECLAMO&nbsp;&nbsp;                
                <input type="text" id="txtNumReclamoRRR_Mac" class="tdCent" size="16" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                <br/><br/>
                &nbsp;<button id="btnBuscarReclamoRRR_Mac">BUSCAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeRRR_Mac" class="mensaje">
                <span class="lbinfo">INGRESE DATOS DE SOLICITANTE, RECURSO Y PRUEBAS PARA REGISTRAR RECONSIDERACI&Oacute;N</span>
            </div>
            <hr/>        
            <br/>            
            <table class="w95" cellspacing="3" id="tablaDatosRRR_Mac">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w20"></th>
                        <th class="w15"></th>
                        <th class="w10"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                        
                        <td>N&uacute;m Reclamo</td>
                        <td><label id="lblNumReclamoRRR_Mac" class="txtLabel"></label></td>
                        <td>Suministro</td>
                        <td><label id="lblNumInscripcionRRR_Mac" class="txtLabel"></label></td>
                        <td>Recurso Reconsi.</td>
                        <td><label id="lblRecReconRRR_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Estado Reclamo</td>
                        <td><label id="lblEstadoReclamoRRR_Mac" class="txtLabel"></label></td>
                        <td>Resol. Impugnac.</td>
                        <td><label id="lblResImpugRRR_Mac" class="txtLabel"></label></td>
                        <td>Fec. Notificaci&oacute;n</td>
                        <td><label id="lblFechaNotificaRRR_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>N&uacute; Negociacion</td>
                        <td><label id="lblNumNegociacionRRR_Mac" class="txtLabel"></label></td>
                        <td>DNI Negociador</td>
                        <td><label id="lblDNINegociadorRRR_Mac" class="txtLabel"></label></td>
                        <td>Fecha Resolucion</td>
                        <td><label id="lblFechaResolucionRRR_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Solicitante</td>
                        <td colspan="3">
                            <label id="lblSolicitanteRRR_Mac" class="txtLabel textUpper"></label>
                        </td>
                        <td>Fec. M&aacute;x. Notifica</td>
                        <td><label id="lblFechaMaxNotificaRRR_Mac" class="txtLabel"></label></td>
                    </tr>                    
                    <tr>
                        <td>Tipo Problema</td>
                        <td colspan="5">
                            <label id="lblTipoProblemaRRR_Mac" class="txtLabel  textUpper"></label>
                        </td>                        
                    </tr>
                    <tr>
                        <td class="tdOculto">N&deg; D&iacute;as Para Recons.</td>
                        <td class="tdOculto">
                            <label id="lblNumDiasTranscToReconsideracionRRR_Mac" class="txtLabel  textUpper"></label>
                        </td>
                        <td class="tdOculto">N&deg; D&iacute;as Extemp.</td>
                        <td class="tdOculto">
                            <label id="lblNumDiasExtemporaneidadRRR_Mac" class="txtLabel  textUpper lbFracaso"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <div id="tabsRRR_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tSolRRR_Mac" href="#tabsSolRRR_Mac">SOLICITANTE</a></li>
                    <li><a id="tRecRRR_Mac" href="#tabsRecRRR_Mac">RECURSO RECONSIDERACI&Oacute;N</a></li>
                    <li><a id="tPruRRR_Mac" href="#tabsPruRRR_Mac">PRUEBAS</a></li>
                    <li><a id="tRecibosRRR_Mac" href="#tabsRecibosRRR_Mac">RECIBOS</a></li>
                </ul>
                <div id="tabsSolRRR_Mac" align="center" >
                    <c:import url="mac_registrarRecursoReconsideracionSolicitante.jsp"/>
                </div>                    
                <div id="tabsRecRRR_Mac">
                    <c:import url="mac_registrarRecursoReconsideracionRecurso.jsp"/>
                </div>
                <div id="tabsPruRRR_Mac">
                    <c:import url="mac_registrarRecursoReconsideracionPruebas.jsp"/>
                </div>
                <div id="tabsRecibosRRR_Mac">
                    <c:import url="mac_registrarRecursoReconsideracionRecibos.jsp"/>
                </div>
            </div>
            <br>
            <button id="btnRecargarRRR_Mac">NUEVO</button>
            <button id="btnRegistrarRRR_Mac">REGISTRAR RECURSO</button>
            <button id="btnImprimirFormato8RRR_Mac">IMPRIMIR FORMATO</button>
            <button id="btnResolucionExtemporaneoRRR_Mac">IMPRIMIR FORMATO EXTEMPORANEO</button>
            <br>
<!--            <button id=" tnRecargarRRRR_Mac" >RECARGAR</button>-->
            <input type="hidden" id="idFlujoRRR_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="hidNumDiasExtemporaneoRRR_Mac"/>
            <input type="hidden" id="hidIdTipoProblemaRRR_Mac"/>
            <input type="hidden" id="txtHHFechaHoraInicioAtencionRRR_Mac">
        </div>
    </div>
</div>
<div id="dialog-registrarReconsideracionRRR_Mac">
</div>
<div id="dialog-nuevoReconsideracionRRR_Mac">
</div>
<script type="text/javascript">
    $(document).ready(function(){
        $("#btnRecargarRRRR_Mac").click(function(){
            cargaDinamicoComercial($("#idFlujoRRR_Mac").val(),"recargar","#divPadreRRR_Mac"); 
        }); 
        
        var listas = {
            <%--
            tipoReclamoComercialRF : JSON.parse('${listaTipoReclamoComercialRelativoFacturacion}'),
            tipoReclamoComercialNRF :JSON.parse('${listaTipoReclamoComercialNoRelativoFacturacion}'),
            tipoReclamoRelativoVMA : JSON.parse('${listaTipoReclamoRelativoVMA}'),--%>
            listaTipoReclamoParticularComercialRF : JSON.parse('${listaTipoReclamoParticularComercialRF}'),
            listaTipoReclamoParticularComercialNRF : JSON.parse('${listaTipoReclamoParticularComercialNRF}'),
            listaTipoReclamoParticularRelativoVMA: JSON.parse('${listaTipoReclamoParticularRelativoVMA}'),
            listaTipoDoc : ${listaTipoDocSolicitante},            
            listaProvinciasGenCarg:${listaProvinciasGenCarg},
            usuarioProvincia:  ${usuarioProvincia},
            usuarioDistrito:${usuarioDistrito}
        };
        inicializar_mac_registrarRecursoReconsideracion(listas);
    });
</script>