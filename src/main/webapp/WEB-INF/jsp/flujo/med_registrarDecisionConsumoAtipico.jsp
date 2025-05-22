<%-- 
    Document   : med_registrarInspeccionConsumoAtipico.jsp
    Created on : 13/02/2019, 03:12:05 PM
    Author     : LuisGabriel
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreRDCA_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR  DECISI&Oacute;N DE CONSUMO AT&Iacute;PICO</p>
            <div>
                SUMINISTRO
                <input type="text" id="txtNumInscripcionRDCA_Med" name="txtNumInscripcionRDCA_Med" size="15" maxlength="12" onkeydown=" return permiteOnkeyDown(event, 'num')" class="tdCent" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;&nbsp;&nbsp;
                PER&Iacute;ODO 
                <input type="text" id="txtIdMesRDCA_Med" name="txtIdMesRDCA_Med" size="3" maxlength="5" class="tdCent" />
                <input type="hidden" id="hddDescMesRDCA_Med" name="hddDescMesRDCA_Med" size="3" maxlength="5" class="tdCent" />
                <input type="text" id="txtIdAnioRDCA_Med" name="txtIdAnioRDCA_Med" size="8" class="tdCent" />
                <input type="hidden" id="hddDescAnioRDCA_Med" name="hddDescAnioRDCA_Med" size="8" class="tdCent" />
                &nbsp;&nbsp;&nbsp;
                <button id="btnConsultarRDCA_Med">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="mensajeRDCA_Med" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO Y PER&Iacute;ODO</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosAtipicoRDCA_Med" >
                <table class="w95" cellspacing="3" id="tablaDatosConsumoAtipicoRDCA_Med">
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
                            <td><label id="lblSuministroRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>
                            <td>Mes/A&ntilde;o</td>
                            <td colspan="3"><label id="lblMesAnioRDCA_Med" class="txtLabel textUpper clDecCA_RDCAMed"></label>
                                <label type="hidden" id="hddIdMesConsumoAtipicoRDCA_Med" class="clDecCA_RDCAMed fgoculto"></label>
                                <label type="hidden" id="hddIdAnioConsumoAtipicoRDCA_Med" class="clDecCA_RDCAMed fgoculto"></label>
                                <input type="hidden" id="hddFlagTieneDecisionPromedioRDCA_Med" />
                                <input type="hidden" id="hddIdTipoDecisionCalculadaRDCA_Med" /><!--TDCRDCA_Med-->
                            </td> 
                        </tr>
                        <tr>                       
                            <td>DNI/CE</td>
                            <td><label id="lblDniCeRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label>
                                <label id="hddIdTipoDocumentoRDCA_Med" class="clDecCA_RDCAMed fgoculto"></label>
                                <label id="hddDescTipoDocumentoRDCA_Med" class="clDecCA_RDCAMed fgoculto"></label>
                            </td>
                            <td>Nombre Usuario</td>
                            <td colspan="3"><label id="lblNombreUsuarioRDCA_Med" class="txtLabel textUpper clDecCA_RDCAMed"></label></td>  
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n</td>
                            <td colspan="5"><label id="lblDireccionRDCA_Med" class="txtLabel textUpper clDecCA_RDCAMed"></label></td>
                        </tr>
                        <tr>
                            <td>Fecha Determinaci&oacute;n</td>
                            <td><label id="lblFechaDeterminacionRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>
                            <td>Fecha Verificaci&oacute;n</td>
                            <td><label id="lblFechaVerificacionRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>     
                        </tr>
                        <tr>
                            <td>Fecha Notificaci&oacute;n Insp.</td>
                            <td><label id="lblFechaNotificacionRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>
                            <td>Fecha Insp. Interna</td>
                            <td><label id="lblFechaInspInternaRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>
                            <td>Fecha Insp. Externa</td>
                            <td><label id="lblFechaInspExternaRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>
                        </tr>
                        <tr>
                            <td>Fecha Notif. Reparaci&oacute;n Fugas</td>
                            <td><label id="lblFechaNotificacionReparacionRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>
                            <td>Fecha Insp. Int. Rep. Fugas</td>
                            <td><label id="lblFechaInspInternaReparacionRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>
                            <td>Fecha Insp. Ext. Rep. Fugas</td>
                            <td><label id="lblFechaInspExternaReparacionRDCA_Med" class="txtLabel clDecCA_RDCAMed"></label></td>
                        </tr>
                    </tbody>
                </table>                
            </div>
            <br/>
            <div class="tdIzq w92 ui-widget-content ui-corner-all" style="padding: 15px;">
                <table>
                    <caption style="width: 98%;"><div align="left" id="lblTituloIRDCA_Med"> <b>DECISI&Oacute;N</b></div><hr></caption>
                    <thead class="w95">
                    <th class="w40"></th>
                    <th class="w20"></th>
                    <th class="w40"></th>
                    </thead>
                    <tbody>
                        <tr>
                            <td>MODALIDAD FACTURACI&Oacute;N :</td>
                            <td colspan="2">
                                <!--<input type="hidden" id="hddIdModalidadFacturacionRDCA_Med" name="hddIdModalidadFacturacionRDCA_Med" class="w80 tdCent clDecCA_RDCAMed" />-->
                                <input type="hidden" id="txtIdModalidadFacturacionCalculadaRDCA_Med" name="txtIdModalidadFacturacionCalculadaRDCA_Med" disabled class="w5 tdCent clDecCA_RDCAMed" />
                                <input type="text" id="txtIdModalidadFacturacionRDCA_Med" name="txtIdModalidadFacturacionRDCA_Med" disabled class="w5 tdCent clDecCA_RDCAMed" />
                                <input type="text" id="txtDescModalidadFacturacionRDCA_Med" name="txtDescModalidadFacturacionRDCA_Med" disabled class="w20 tdCent clDecCA_RDCAMed" />
                                <input type="checkbox" id="chkModificarOrigenRDCA_Med" name="chkModificarOrigenRDCA_Med" value="0" class="tdMid" /><label for="chkModificarOrigenRDCA_Med" class="tdMid">MODIFICAR MODALIDAD</label>
                            </td>
                        </tr>
                        <tr>
                            <td>VOLUMEN A FACTURAR (m3):</td>
                            <td colspan="2">
                                <input type="hidden" id="txtVolumenCalculadoRDCA_Med" name="txtVolumenCalculadoRDCA_Med" disabled class="w30 tdCent clDecCA_RDCAMed" onkeydown=" return permiteOnkeyDown(event, 'num')" />
                                <input type="hidden" id="txtVolumenDifLecturasRDCA_Med" name="txtVolumenDifLecturasRDCA_Med" disabled class="w30 tdCent clDecCA_RDCAMed" onkeydown=" return permiteOnkeyDown(event, 'num')" />
                                <input type="hidden" id="txtVolumenPromConsumosRDCA_Med" name="txtVolumenPromConsumosRDCA_Med" disabled class="w30 tdCent clDecCA_RDCAMed" onkeydown=" return permiteOnkeyDown(event, 'num')" />
                                <input type="text" id="txtVolumenFacturadoRDCA_Med" name="txtVolumenFacturadoRDCA_Med" disabled class="w30 tdCent clDecCA_RDCAMed" onkeydown=" return permiteOnkeyDown(event, 'num')" />
                            </td>
                        </tr>
                        <tr>
                            <td>OBSERVACIONES: </td>
                            <td colspan="2"><textarea cols="92" rows="1" id="txtObservacionesRDCA_Med" class="textUpper clDecCA_RDCAMed" ></textarea></td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                <input type="checkbox" id="chkProcedimientoValidoRDCA_Med" name="chkProcedimientoValidoRDCA_Med" value="0" class="tdMid" /><label for="chkProcedimientoValidoRDCA_Med" class="tdMid"> ¿SE REALIZ&Oacute; V&Aacute;LIDAMENTE PROCEDIMIENTO DE CONTROL DE CONSUMO AT&Iacute;PICO?</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3">
                               ANEXOS
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                <input type="checkbox" id="chkVerificacionLecturaRDCA_Med" name="chkVerificacionLecturaRDCA_Med" value="0" class="tdMid" /><label for="chkVerificacionLecturaRDCA_Med" class="tdMid"> VERIFICACI&Oacute;N DE LECTURA</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                <input type="checkbox" id="chkNotificacionInspeccionInternaExterna_Med" name="chkNotificacionInspeccionInternaExterna_Med" value="0" class="tdMid" /><label for="chkNotificacionInspeccionInternaExterna_Med" class="tdMid"> NOTIFICACI&Oacute;N DE INSPECCI&Oacute;N INTERNA Y EXTERNA POR CONSUMO AT&Iacute;PICO</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                <input type="checkbox" id="chkAvisoNotificacionSegundaVisitaRDCA_Med" name="chkAvisoNotificacionSegundaVisitaRDCA_Med" value="0" class="tdMid" /><label for="chkAvisoNotificacionSegundaVisitaRDCA_Med" class="tdMid"> AVISO NOTIFICACI&Oacute;N SEGUNDA VISITA - C&Eacute;DULA DE NOTIFICACI&Oacute;N</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                <input type="checkbox" id="chkActaInspeccionInternaExternaRDCA_Med" name="chkActaInspeccionInternaExternaRDCA_Med" value="0" class="tdMid" /><label for="chkActaInspeccionInternaExternaRDCA_Med" class="tdMid"> ACTA DE INSPECCI&Oacute;N INTERNA Y EXTERNA POR CONSUMO AT&Iacute;PICO</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                <input type="checkbox" id="chkNotificacionReparacionFugasNoVisiblesRDCA_Med" name="chkNotificacionReparacionFugasNoVisiblesRDCA_Med" value="0" class="tdMid" /><label for="chkNotificacionReparacionFugasNoVisiblesRDCA_Med" class="tdMid"> NOTIFICACI&Oacute;N DE REQUERIMIENTO DE REPARACI&Oacute;N DE FUGAS NO VISIBLES</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                <input type="checkbox" id="chkActaInspeccionFugasNoVisiblesRDCA_Med" name="chkActaInspeccionFugasNoVisiblesRDCA_Med" value="0" class="tdMid" /><label for="chkActaInspeccionFugasNoVisiblesRDCA_Med" class="tdMid"> ACTA DE INSPECCI&Oacute;N DE VERIFICACI&Oacute;N DE FUGAS NO VISIBLES</label>
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br />
            </div>
            <br />
            <br/>
            <button id="btnRecargarRDCA_Med">NUEVO</button>
            <button id="btnRegistrarRDCA_Med">GUARDAR</button>
            <button id="btnImprimirRDCA_Med">IMPRIMIR INFORME</button>
            <input type="hidden" id="idFlujoRDCA_Med" value="${flowExecutionUrl}">
            <input type="hidden" id="hddIdAreaRDCA_Med" name="hddIdAreaRDCA_Med" value="${idArea}" />
            <input type="hidden" id="txtHIdCorrInformeRDCA_Med" name="txtHIdCorrInformeRDCA_Med" />
            <br />
            <br />
        </div>
    </div>
</div>
<div id="dialog-registrarRDCA_Med">
</div>
<div id="dialog-nuevoRDCA_Med">
</div>
<script type="text/javascript">
    var fechaActualRDCA_Med;
    $(document).ready(function () {
        fechaActualRDCA_Med = '${fechaActual.getFecha()}';
        var listas = {
            listaMes: JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}'),
            listaTipoConsumo:  [{id: 1, descripcion:'DIF. LECTURAS'}, {id:2, descripcion:'PROM. CONSUMOS'}]
        };
        inicializar_med_registrarDecisionConsumoAtipico(listas);
    });
</script>
