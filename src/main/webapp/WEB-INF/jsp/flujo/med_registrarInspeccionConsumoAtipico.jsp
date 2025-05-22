<%-- 
    Document   : med_registrarInspeccionConsumoAtipico.jsp
    Created on : 13/02/2019, 03:12:05 PM
    Author     : LuisGabriel
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRIIECA_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR INSPECCI&Oacute;N INTERNA Y EXTERNA DE CONSUMO AT&Iacute;PICO</p>
            <div>
                SUMINISTRO
                <input type="text" id="txtNumInscripcionRIIECA_Med" name="txtNumInscripcionRIIECA_Med" size="15" maxlength="12" onkeydown=" return permiteOnkeyDown(event, 'num')" class="tdCent" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                PER&Iacute;ODO 
                <input type="text" id="txtIdMesRIIECA_Med" name="txtIdMesRIIECA_Med" size="3" maxlength="5" class="tdCent" />
                <input type="hidden" id="hddDescMesRIIECA_Med" name="hddDescMesRIIECA_Med" size="3" maxlength="5" class="tdCent" />
                <input type="text" id="txtIdAnioRIIECA_Med" name="txtIdAnioRIIECA_Med" size="8" class="tdCent" />
                <input type="hidden" id="hddDescAnioRIIECA_Med" name="hddDescAnioRIIECA_Med" size="8" class="tdCent" />
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarRIIECA_Med">BUSCAR</button>
            </div>
            <div>
                <br />
                <input type="text" id="txtIdTipoInspeccionRIIECA_Med" name="txtIdTipoInspeccionRIIECA_Med" size="4" class="tdCent clInsCA_RICAMed"/>
                <input type="text" id="txtDescTipoInspeccionRIIECA_Med" name="txtDescTipoInspeccionRIIECA_Med" size="40" readonly class="clInsCA_RICAMed" />
            </div>
            <br/>
            <hr/>
            <div id="mensajeRIIECA_Med" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO Y PER&Iacute;ODO</span>
            </div>
            <hr/>
            <br/>
             <div id="divDatosAtipicoRIIECA_Med" >
                <table class="w95" cellspacing="3" id="tablaDatosConsumoAtipicoRIIECA_Med">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>                        
                            <td>Suministro</td>
                            <td><label id="lblSuministroRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>
                            <td>Mes/A&ntilde;o</td>
                            <td colspan="3"><label id="lblMesAnioRIIECA_Med" class="txtLabel textUpper clInsCA_RICAMed"></label>
                                <label type="hidden" id="hddIdMesConsumoAtipicoRIIECA_Med" class="clInsCA_RICAMed fgoculto"></label>
                                <label type="hidden" id="hddIdAnioConsumoAtipicoRIIECA_Med" class="clInsCA_RICAMed fgoculto"></label>
                            </td> 
                        </tr>
                        <tr>                       
                            <td>DNI/CE</td>
                            <td><label id="lblDniCeRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label>
                                <label id="hddIdTipoDocumentoRIIECA_Med" class="clInsCA_RICAMed fgoculto"></label>
                                <label id="hddDescTipoDocumentoRIIECA_Med" class="clInsCA_RICAMed fgoculto"></label>
                            </td>
                            <td>Nombre Usuario</td>
                            <td colspan="3"><label id="lblNombreUsuarioRIIECA_Med" class="txtLabel textUpper clInsCA_RICAMed"></label></td>  
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n</td>
                            <td colspan="5"><label id="lblDireccionRIIECA_Med" class="txtLabel textUpper clInsCA_RICAMed"></label></td>
                        </tr>
                        <tr>
                            <td>Fecha Determinaci&oacute;n</td>
                            <td><label id="lblFechaDeterminacionRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>
                            <td>Fecha Verificaci&oacute;n</td>
                            <td><label id="lblFechaVerificacionRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>     
                        </tr>
                        <tr>
                            <td>Fecha Notificaci&oacute;n Insp.</td>
                            <td><label id="lblFechaNotificacionRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>
                            <td>Fecha Insp. Interna</td>
                            <td><label id="lblFechaInspInternaRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>
                            <td>Fecha Insp. Externa</td>
                            <td><label id="lblFechaInspExternaRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>
                        </tr>
                        <tr>
                            <td>Fecha Notif. Reparaci&oacute;n Fugas</td>
                            <td><label id="lblFechaNotificacionReparacionRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>
                            <td>Fecha Insp. Int. Rep. Fugas</td>
                            <td><label id="lblFechaInspInternaReparacionRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>
                            <td>Fecha Insp. Ext. Rep. Fugas</td>
                            <td><label id="lblFechaInspExternaReparacionRIIECA_Med" class="txtLabel clInsCA_RICAMed"></label></td>
                        </tr>
                    </tbody>
                </table>                
            </div>
            <br/>
            <div id="tabsInspeccionConsumoRIIECA_Med" class="h380px w95" >
                <ul>
                    <li><a id="tMesFacturadoRIIECA_Med" href="#tabsdivMesFacturadoRIIECA_Med">INSPECCI&Oacute;N INTERNA</a></li>
                    <li><a id="tHistoricoConsumosRIIECA_Med" href="#tabsdivHitoricoConsumosRIIECA_Med">INSPECCI&Oacute;N EXTERNA</a></li>
                </ul>
                <div id="tabsdivMesFacturadoRIIECA_Med" class="w95 tdIzq">
                    <c:import url="med_registrarInspeccionConsumoAtipicoInterna.jsp"/>
                </div>
                <div id="tabsdivHitoricoConsumosRIIECA_Med" class="w95 tdIzq">
                    <c:import url="med_registrarInspeccionConsumoAtipicoExterna.jsp"/>
                </div>
                <hr class="w95"/>
                <br />             
            </div>
            <br />
            <br/>
            <button id="btnRecargarRIIECA_Med">NUEVO</button>
            <button id="btnRegistrarRIIECA_Med">GUARDAR</button>
            <button id="btnImprimirRIIECA_Med">IMPRIMIR INFORME</button>
            <input type="hidden" id="idFlujoRIIECA_Med" value="${flowExecutionUrl}">
            <input type="hidden" id="hddIdAreaRIIECA_Med" name="hddIdAreaRIIECA_Med" value="${idArea}" />
            <input type="hidden" id="txtHIdCorrInformeRIIECA_Med" name="txtHIdCorrInformeRIIECA_Med" />
            <br />
            <br />
        </div>
    </div>
</div>
<div id="dialog-registrarRIIECA_Med">
</div>
<div id="dialog-nuevoRIIECA_Med">
</div>
<script type="text/javascript">
    var fechaActualRIIECA_Med;
    $(document).ready(function () {
        fechaActualRIIECA_Med = '${fechaActual.getFecha()}';
        var listas = {
            listaMes: JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}'),
            listaTipoInspeccion : ${listaTipoInspeccion}
        };
        inicializar_med_registrarInspeccionConsumoAtipico(listas);
    });
</script>
