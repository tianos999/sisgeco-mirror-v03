<%-- 
    Document   : mac_refinanciamientoConvenio
    Created on : 11/01/2017, 09:00:11 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRCS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REFINANCIAMIENTO DE CONVENIO</p> 
            <div>
                SUMINISTRO
                <input type="text" id="txtNumInscripcionRCS_Mac" class="claseCajasConsultaRCS_Mac tdCent" name="txtNumInscripcionRCS_Mac" size="15" maxlength="12" onkeydown=" return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                SOLICITANTE 
                <input type="text" id="txtIdTipoSolicitanteRCS_Mac" name="txtIdTipoSolicitanteRCS_Mac" size="3" class="tdCent claseCajasConsultaRCS_Mac" maxlength="5">                
                <input type="text" id="txtDescTipoSolicitanteRCS_Mac" name="txtDescTipoSolicitanteRCS_Mac" class="claseCajasConsultaRCS_Mac" size="20" readonly>
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarRCS_Mac">CONSULTAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeRCS_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO Y SOLICITANTE</span>
            </div>
            <hr/>        
            <br/>
            <div class="w100">
                <table class="w95 tdCent" >
                    <thead>
                        <tr>
                            <th class="w15"></th><th class="w15"></th>
                            <th class="w10"></th><th class="w15"></th>                                
                            <th class="w10"></th><th class="w10"></th>
                            <th class="w10"></th><th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td class="tdIzq"><label id="txtHNumInscripcionRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac"/></td>
                            <td class="tdIzq">Tip Conv</td>
                            <td class="tdIzq"><label id="txtHDescTipoConvenioRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac" /></td>
                            <td class="tdIzq">Solicitante</td>
                            <td class="tdIzq"><label id="txtHDescTipoSolicitanteRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac" /></td>
                            <td class="tdIzq">Nro Convenio</td>
                            <td class="tdIzq"><label id="txtHNumConvenioRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac">POR GENERAR</label></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Titular Suministro</td>
                            <td class="tdIzq" colspan="5"><label  id="txtHNombreRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac"/></td>  
                            <td class="tdIzq">Cod. catastral</td>
                            <td class="tdIzq"><label id="txtHCodCatRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac" /></td>                            
                        </tr>
                        <tr>                       
                            <td class="tdIzq">Direcci&oacute;n. predio</td>
                            <td colspan="7" class="tdIzq"><label  id="txtHDirRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac"/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq" colspan="8">
                                <table class="w100">
                                    <tr>
                                        <td class="tdIzq">Corte Programado&ensp;&ensp;<label id="txtCorteProgramadoRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac"/></td>
                                        <td class="tdIzq">Corte Dr&aacute;stico&ensp;&ensp;<label id="txtCorteDrasticoRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac" /></td>
                                        <td class="tdIzq">Ejecutado&ensp;&ensp;<label id="txtCorteEjecutadoRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac" /></td>
                                        <td class="tdIzq">Fecha ejec.&ensp;&ensp;<label id="txtCorteFechaRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac"></label></td>
                                        <td class="tdIzq">Regularizado&ensp;&ensp;<label id="txtCorteSolicitaRCS_Mac" class="txtLabel clDatCabecera_RCS_Mac" /></td>                                        
                                    </tr>
                                </table>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsGeneConveRCS_Mac" class="h380px w95" >
                <ul>                    
                    <li><a id="tSolicitanteRCS_Mac" href="#tabsdivSoliInquilinoRCS_Mac">Solicitante</a></li>
                    <li><a id="tSolicitanteRCS_Mac" href="#tabsdivRecibosRCS_Mac">Recibos</a></li>
                </ul>                
                <div id="tabsdivSoliInquilinoRCS_Mac" class="w95 tdIzq">
                    <c:import url="mac_refinanciamientoConvenioSolicitante.jsp"/>
                </div>
                <div id="tabsdivRecibosRCS_Mac" class="w95 tdIzq">
                    <c:import url="mac_refinanciamientoConvenioRecibos.jsp"/>
                </div>
            </div>
            
            <br/>  
            <div class="w95">
             
            </div>                
            <br>
            <button id="btnRegistrarRCS_Mac">REGISTRAR CONVENIO</button>
            <button id="btnDescargarRCS_Mac">IMPRIMIR CONVENIO</button>
            <button id="btnImprimirNotaRCS_Mac">IMPRIMIR NOTA</button>
            <input type="hidden" id="idFlujoRCS_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHIdTipoConvenioRCS_Mac" value="" />
            <input type="hidden" id="txtHIdTipoSolicitanteRCS_Mac" value="" />
            <input type="hidden" id="txtHHNumConvenioRCS_Mac" value="" />            
            <input type="hidden" id="txtHHNumCorrNotaRCS_Mac" value="" />
            <input type="hidden" id="txtHHFlagAutorizaCuotaInicialRCS_Mac" value="" />
            <input type="hidden" id="txtHHFlagAutorizaNumeroCuotasRCS_Mac" value="" />
            <input type="hidden" id="txtHHFlagPermiteUnReciboRCS_Mac" value="" />
        </div>
    </div>
</div>
<div id="dialog-registrarConvenioRCS_Mac"></div>
<div id="dialog-facturarServiciosRCS_Mac"></div>
<div id="dialog-alertaDiferenciaRCS_Mac" style="margin: 12px; text-align: justify;"></div>
<script type="text/javascript">    
    $(document).ready(function(){
        var listas = {
            tipoConvenio : JSON.parse('${listaTipoConvenio}'),
            tipoSolicitante:JSON.parse('${listaTipoSolicitanteConvenio}'),
            tipoFiliacion:JSON.parse('${listaTipoFiliacion}')
        };
        inicializar_mac_refinanciamientoConvenio(listas,${TAM},'${numInscripcion}','${tipoSolicitante}');
    });
</script>
