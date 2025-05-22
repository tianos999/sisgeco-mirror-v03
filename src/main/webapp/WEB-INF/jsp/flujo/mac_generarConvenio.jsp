<%-- 
    Document   : mac_generarConvenio
    Created on : 2012, 12:52:30 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreGCS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">NEGOCIACI&Oacute;N DE CONVENIO</p> 
            <div>
                SUMINISTRO
                <input type="text" id="txtNumInscripcionGCS_Mac" class="claseCajasConsultaGCS_Mac tdCent" name="txtNumInscripcionGCS_Mac" size="15" maxlength="12" onkeydown=" return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                SOLICITANTE 
                <input type="text" id="txtIdTipoSolicitanteGCS_Mac" name="txtIdTipoSolicitanteGCS_Mac" size="3" class="tdCent claseCajasConsultaGCS_Mac" maxlength="5">                
                <input type="text" id="txtDescTipoSolicitanteGCS_Mac" name="txtDescTipoSolicitanteGCS_Mac" class="claseCajasConsultaGCS_Mac" size="20" readonly>
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarGCS_Mac">CONSULTAR</button>
            </div>
            <br/>
            <hr/>        
            <div id="mensajeGCS_Mac" class="mensaje">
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
                            <td class="tdIzq"><label id="txtHNumInscripcionGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac"/></td>
                            <td class="tdIzq">Tipo Convenio</td>
                            <td class="tdIzq"><label id="txtHDescTipoConvenioGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac" /></td>
                            <td class="tdIzq">Solicitante</td>
                            <td class="tdIzq"><label id="txtHDescTipoSolicitanteGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac" /></td>
                            <td class="tdIzq">Nro Convenio</td>
                            <td class="tdIzq"><label id="txtHNumConvenioGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac">POR GENERAR</label></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Titular Suministro</td>
                            <td class="tdIzq" colspan="5"><label  id="txtHNombreGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac"/></td>  
                            <td class="tdIzq">Cod. catastral</td>
                            <td class="tdIzq"><label id="txtHCodCatGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac" /></td>                            
                        </tr>
                        <tr>                       
                            <td class="tdIzq">Direcci&oacute;n. predio</td>
                            <td colspan="7" class="tdIzq"><label  id="txtHDirGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac"/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Corte Programado</td>
                            <td class="tdIzq"><label id="txtCorteProgramadoGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac"/></td>
                            <td class="tdIzq">Ejecutado</td>
                            <td class="tdIzq"><label id="txtCorteEjecutadoGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac" /></td>                            
                            <td class="tdIzq">Fecha ejec.</td>
                            <td class="tdIzq"><label id="txtCorteFechaGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac"></label></td>
                            <td class="tdIzq">Regularizado</td>
                            <td class="tdIzq"><label id="txtCorteSolicitaGCS_Mac" class="txtLabel clDatCabecera_GCS_Mac" /></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsGeneConveGCS_Mac" class="h380px w95" >
                <ul>                    
                    <li><a id="tSolicitanteGCS_Mac" href="#tabsdivSoliInquilinoGCS_Mac">Solicitante</a></li>
                    <li><a id="tSolicitanteGCS_Mac" href="#tabsdivRecibosGCS_Mac">Recibos</a></li>
                    <!-- <li><a id="tDatosExtrasSolicitanteGCS_Mac" href="#tabsdivDatosExtrasSolicitanteGCS_Mac">Datos Adicionales</a></li> -->
                </ul>                
                <div id="tabsdivSoliInquilinoGCS_Mac" class="w95 tdIzq">
                    <c:import url="mac_generarConvenioSolicitante.jsp"/>
                </div>
                <div id="tabsdivRecibosGCS_Mac" class="w95 tdIzq">
                    <c:import url="mac_generarConvenioRecibos.jsp"/>
                </div>
                <div id="tabsdivDatosExtrasSolicitanteGCS_Mac" class="w95 tdIzq">
                    <c:import url="mac_generarConvenioDatosAdicionales.jsp"/>
                </div>
            </div>
            
            <br/>  
            <div class="w95">
             
            </div>                
            <br>
            <!-- <button id="btnRecargarGCS_Mac">NUEVO</button> -->
            <button id="btnRegistrarGCS_Mac">REGISTRAR CONVENIO</button>
            <button id="btnDescargarGCS_Mac">IMPRIMIR CONVENIO</button>
            <button id="btnImprimirNotaGCS_Mac">IMPRIMIR NOTA</button>
            <input type="hidden" id="idFlujoGCS_Mac" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHIdTipoConvenioGCS_Mac" value="" />
            <input type="hidden" id="txtHIdTipoSolicitanteGCS_Mac" value="" />
            <input type="hidden" id="txtHHNumConvenioGCS_Mac" value="" />            
            <input type="hidden" id="txtHHNumCorrNotaGCS_Mac" value="" />
            <input type="hidden" id="txtHHFlagAutorizaCuotaInicialGCS_Mac" value="" />
            <input type="hidden" id="txtHHFlagAutorizaNumeroCuotasGCS_Mac" value="" />
            <input type="hidden" id="txtHHFlagPermiteUnReciboGCS_Mac" value="" />
        </div>
    </div>
</div>
<div id="dialog-registrarConvenioGCS_Mac"></div>
<div id="dialog-facturarServiciosGCS_Mac"></div>
<script type="text/javascript">    
    $(document).ready(function(){
        var listas = {
            tipoConvenio : JSON.parse('${listaTipoConvenio}'),
            tipoSolicitante:JSON.parse('${listaTipoSolicitanteConvenio}'),
            tipoFiliacion:JSON.parse('${listaTipoFiliacion}'),
            tipoCalidadSolicitante :JSON.parse('${listaTipoCalidadSolicitante}')
        };
        inicializar_mac_generarConvenio(listas,${TAM},'${numInscripcion}','${tipoSolicitante}');
    });
</script>