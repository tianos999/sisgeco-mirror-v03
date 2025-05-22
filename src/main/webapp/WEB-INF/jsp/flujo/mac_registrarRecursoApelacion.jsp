<%-- 
    Document   : mac_registrarRecursoApelacion
    Created on : 2012, 12:23:35 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRRA_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO RECURSO DE APELACI&Oacute;N</p>        
            <div>
<!--                PROVINCIA
                <input type="text" id="txtIdProvinciaRRA_Mac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                <input type="text" id="txtDescProvinciaRRA_Mac" size="12" maxlength="8" readonly class="textUpper" />
                DISTRITO
                <input type="text" id="txtIdDistritoRRA_Mac" size="5" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                <input type="text" id="txtDescDistritoRRA_Mac" size="12" maxlength="8" readonly class="textUpper " />-->

                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;                
                N&Uacute;MERO DE RECLAMO&nbsp;&nbsp;<input type="text" id="txtNumReclamoRRA_Mac" size="16" class="tdCent" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;<button id="btnBuscarReclamoRRA_Mac">BUSCAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeRRA_Mac" class="mensaje">
                <span class="lbinfo">INGRESE DATOS DE SOLICITANTE, RECURSO Y PRUEBAS PARA REGISTRAR APELACI&Oacute;N</span>
            </div>
            <hr/>        
            <br/>            
            <table class="w95" cellspacing="3" id="tablaDatosRRA_Mac">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w10"></th>
                        <th class="w15"></th>
                        <th class="w30"></th>
                        <th class="w15"></th>
                        <th class="w15"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>                        
                        <td>N&uacute;m Reclamo</td>
                        <td><label id="lblNumReclamoRRA_Mac" class="txtLabel"></label></td>
                        <td>Estado Reclamo</td>
                        <td><label id="lblEstadoReclamoRRA_Mac" class="txtLabel"></label></td>                        
                        <td>Recurso Apelaci&oacute;n</td>
                        <td><label id="lblRecApelacionRRA_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Suministro</td>
                        <td><label id="lblNumInscripcionRRA_Mac" class="txtLabel"></label></td>                        
                        <td>Recurso Reconsideración</td>
                        <td><label id="lblRecReconsideracionRRA_Mac" class="txtLabel"></label></td> 
                        <td>Fecha Reclamo</td>
                        <td><label id="lblFechaReclamoRRA_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>N&uacute;m Negociación</td>
                        <td><label id="lblNumNegociacionRRA_Mac" class="txtLabel"></label></td>
                        <td>Resol. Impugnac.</td>
                        <td><label id="lblResImpugRRA_Mac" class="txtLabel"></label></td>
                        <td>Fec. Notificaci&oacute;n</td>
                        <td><label id="lblFechaNotificaRRA_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Solicitante</td>
                        <td colspan="3">
                            <label id="lblSolicitanteRRA_Mac" class="txtLabel textUpper"></label>
                        </td>
                        <td>Fec. M&aacute;x. Notifica</td>
                        <td><label id="lblFechaMaxNotificaRRA_Mac" class="txtLabel"></label></td>
                    </tr>
                    <tr>
                        <td>Tipo Problema</td>
                        <td colspan="5">
                            <label id="lblTipoProblemaRRA_Mac" class="txtLabel  textUpper"></label>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdOculto">N&deg; D&iacute;as Para Apelaci&oacute;n.</td>
                        <td class="tdOculto">
                            <label id="lblNumDiasTranscToApelacionRRA_Mac" class="txtLabel  textUpper"></label>
                        </td>
                        <td class="tdOculto">N&deg; D&iacute;as Extemp.</td>
                        <td class="tdOculto">
                            <label id="lblNumDiasExtemporaneidadRRA_Mac" class="txtLabel  textUpper lbFracaso"></label>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br/>
            <div id="tabsRRA_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tSolRRA_Mac" href="#tabsSolRRA_Mac">SOLICITANTE</a></li>
                    <li><a id="tRecRRA_Mac" href="#tabsRecRRA_Mac">RECURSO APELACI&Oacute;N</a></li>
                    <li><a id="tPruRRA_Mac" href="#tabsPruRRA_Mac">PRUEBAS</a></li>
                    <li><a id="tRecibosRRA_Mac" href="#tabsRecibosRRA_Mac">RECIBOS</a></li>
                    <li><a id="tOficioRemisionRRA_Mac" href="#tabsOficioRemisionRRA_Mac">OFICIO REMISI&Oacute;N</a></li>
                </ul>
                <div id="tabsSolRRA_Mac" align="center" >
                    <c:import url="mac_registrarRecursoApelacionSolicitante.jsp"/>
                </div>                    
                <div id="tabsRecRRA_Mac">
                    <c:import url="mac_registrarRecursoApelacionRecurso.jsp"/>
                </div>
                <div id="tabsPruRRA_Mac">
                    <c:import url="mac_registrarRecursoApelacionPruebas.jsp"/>
                </div>
                <div id="tabsRecibosRRA_Mac">
                    <c:import url="mac_registrarRecursoApelacionRecibos.jsp"/>
                </div>
                <div id="tabsOficioRemisionRRA_Mac">
                    <c:import url="mac_registrarRecursoApelacionOficioRemision.jsp"/>
                </div>
            </div>
            <br>
            <button id="btnRecargarRRA_Mac">NUEVO</button>
            <button id="btnRegistrarRRA_Mac">REGISTRAR RECURSO</button>
            <button id="btnImprimirFormato9RRA_Mac">IMPRIMIR FORMATO</button>
            <button id="btnResolucionExtemporaneoRRA_Mac">IMPRIMIR FORMATO</button>
            <button id="btnRegistrarActaExtRRA_Mac">REGISTRAR ACTA EXTRAJUDICIAL</button>            
            <br>
<!--            <button id="btnRecargarRRRA_Mac" >RECARGAR</button>-->
            <input type="hidden" id="idFlujoRRA_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="hidNumDiasExtemporaneoRRA_Mac"/>
            <input type="hidden" id="hidIdTipoProblemaRRA_Mac"/>
            <input type="hidden" id="hidFechaHoraInicioAtencionRRA_Mac">
        </div>
    </div>
</div>
<div id="dialog-registrarRRA_Mac">
</div>
<div id="dialog-nuevoRRA_Mac">
</div>
<script type="text/javascript">
    $(document).ready(function(){
//        $("#btnRecargarRRRA_Mac").click(function(){
//            cargaDinamicoComercial($("#idFlujoRRA_Mac").val(),"recargar","#divPadreRRA_Mac"); 
//        }); 
        
        var listas = {
            <%--
            tipoReclamoComercialRF : JSON.parse('${listaTipoReclamoComercialRelativoFacturacion}'),            
            tipoReclamoComercialNRF:JSON.parse('${listaTipoReclamoComercialNoRelativoFacturacion}'),
            tipoReclamoRelativoVMA: JSON.parse('${listaTipoReclamoRelativoVMA}'),--%>
            listaTipoReclamoParticularComercialRF : JSON.parse('${listaTipoReclamoParticularComercialRF}'),
            listaTipoReclamoParticularComercialNRF : JSON.parse('${listaTipoReclamoParticularComercialNRF}'),
            listaTipoReclamoParticularRelativoVMA: JSON.parse('${listaTipoReclamoParticularRelativoVMA}'),
            listaTipoDoc : ${listaTipoDocSolicitante},
            listaProvinciasGenCarg:${listaProvinciasGenCarg},
            usuarioProvincia:  ${usuarioProvincia},
            usuarioDistrito:${usuarioDistrito}
        };
        inicializar_mac_registrarRecursoApelacion(listas);
    });
</script>