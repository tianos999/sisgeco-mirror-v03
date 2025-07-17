<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divGenerarOficioRespuesta_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">GENERAR OFICIO DE RESPUESTA</p>
            <div class="tdCent h30px">
                <label for="txtNumFactibilidadBuscarGOR_Mac">N° FACTIBILIDAD &nbsp;</label>
                <input  type="text" id="txtNumFactibilidadBuscarGOR_Mac" name="txtNumFactibilidadBuscarGOR_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="40" class="tdCent" maxlength="15" />
                <button  type="button" id="btnBuscarFactibilidadGOR_Mac" name="btnBuscarFactibilidadGOR_Mac" >BUSCAR</button>
            </div>
            <hr><div id="mensajeGOR_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE FACTIBILIDAD</span></div>
            <div id="mensajeReporte_AS" ></div><hr>
            <table class="w90" align="center">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th> <th class="w20"></th><th class="w30"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td align="left">N° Factibilidad </td>
                        <td ><input type="text"  id="txtNumFactibilidadGOR_Mac" class="txtLabel rstGOR_Mac" disabled /></td>
                        <td align="left">N° Solicitud </td>
                        <td ><input type="text" id="txtNumSolicitudGOR_Mac" class="txtLabel rstGOR_Mac" disabled /></td>
                    </tr>
                    <tr>
                        <td align="left">Servicio solicitado </td>
                        <td ><input type="text" id="txtTipoServicioGOR_Mac" class="txtLabel rstGOR_Mac"  disabled /></td>
                        <td align="left">Servicios factibles </td>
                        <td ><input type="text" id="txtTipoServFactGOR_Mac" class="txtLabel rstGOR_Mac"  disabled /></td>
                    </tr>
                    <tr>
                        <td align="left">Cliente </td>
                        <td colspan="3"><input type="text" id="txtNombreClienteGOR_Mac" align="left" class="txtLabel rstGOR_Mac" disabled /></td>
                    </tr>
                    <tr>
                        <td align="left">Direcci&oacute;n del predio </td>
                        <td colspan="3"><input type="text" id="txtDireccionPredioGOR_Mac" align="left" class="txtLabel rstGOR_Mac" disabled /></td>
                    </tr>
                    <tr id="rowEstablecimientGOR_Mac">
                        <td align="left">Establecimiento </td>
                        <td colspan="3"><input type="text" id="txtEstablecimientoGOR_Mac" align="left" class="txtLabel rstGOR_Mac" disabled /></td>
                    </tr>
                    <tr><td></td></tr>
                    <tr><td><input type="hidden" id="hddTipoServicioGOR_Mac" name="hddTipoServicioGOR_Mac" align="left" >
                            <input type="hidden" id="hddGeneraPresupuestoGOR_Mac" name="hddGeneraPresupuestoGOR_Mac" align="left" ></td>
                        <td><input type="hidden" id="hddNum_oficio_GOR_Mac" name="hddNum_oficio_GOR_Mac" align="left" ></td>
                    </tr>

                </tbody>
            </table>

            <div id="tabs_Gen_OficioResp_Mac" class="w90" style="min-height: 250px">
                <ul>
                    <li><a id="t_tabs_1_GOR_Mac" href="#tabs-1_GOR_Mac">Presupuesto Conex. AGUA</a></li>
                    <li><a id="t_tabs_2_GOR_Mac" href="#tabs-2_GOR_Mac">Presupuesto Conex. DESAG&Uuml;E</a></li>
                    <!--<li><a id="t_tabs_2_GOR_Mac" href="#tabs-2_GOR_Mac"><div id="">Materiales</div></a></li>-->
                </ul>
                <div id="tabs-1_GOR_Mac">
                    <table cellspacing="5" width="95%" align="center">
                        <tbody>
                            <tr>
                                <td  align="center">
                                    <table cellspacing="5" id="divPresupuestoSiFactGOR_Cat">
                                        <tr><td colspan="6">
                                                <span  class="textUpper lbFracaso" id="mensajePresupuestoGOR_Cat"></span>
                                            </td></tr>
                                        <tr>
                                            <td class="tdIzq w50 tdBot"><label for="txtIdServicioGOR_Mac">ELIJA SERVICIO</label></td>
                                            <td class="tdIzq w8"><label for="txtUnidadGOR_Mac">UNIDAD MEDIDA</label></td>
                                            <td class="tdIzq w10"><label for="txtPrecioUnitGOR_Mac">PRECIO UNIT.</label></td>
                                            <td class="tdIzq w8 cientoUno"><label for="txtVolumenGOR_Mac">VOLUMEN TOTAL</label></td>
                                            <td class="tdIzq w10 tdBot"><label for="txtCantidadGOR_Mac">CANTIDAD</label></td>
                                            <td class="tdIzq w15"></label></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">
                                                <input id="txtIdServicioGOR_Mac" name="txtIdServicioGOR_Mac" class="w15 textUpper rstGOR_Mac tdCent" maxlength="20" tabindex="1" />
                                                <input id="txtDescServicioGOR_Mac" name="txtDescServicioGOR_Mac" class="w80 textUpper rstGOR_Mac" readonly/>
                                            </td>
                                            <td class="tdIzq">
                                                <input id="txtUnidadGOR_Mac" name="txtUnidadGOR_Mac" class="w95 textUpper rstGOR_Mac tdCent" maxlength="5" readonly  />
                                            </td>
                                            <td class="tdIzq" >
                                                <input id="txtPrecioUnitGOR_Mac" name="txtPrecioUnitGOR_Mac" class="w95 textUpper rstGOR_Mac" maxlength="10"  readonly />
                                            </td>
                                            <td class="tdIzq cientoUno">
                                                <input id="txtVolumenGOR_Mac" name="txtVolumenGOR_Mac" class="w95 textUpper rstGOR_Mac" maxlength="7"   onkeydown="return permiteOnkeyDown(event, 'num')"  />
                                                <input id="hddVolumenGOR_Mac" name="hddVolumenGOR_Mac" type="hidden" />
                                            </td>
                                            <td class="tdIzq">
                                                <input id="txtCantidadGOR_Mac" name="txtCantidadGOR_Mac" class="w85 textUpper rstGOR_Mac" maxlength="5"   onkeydown="return permiteOnkeyDown(event, 'num')"  />
                                            </td>
                                            <td class="tdIzq">
                                                <button type="button" id="btnAddServicioGOR_Mac" name="btnAddServicioGOR_Mac" tabindex="2">AGREGAR</button>
                                            </td>
                                        </tr>
                                        <tr>

                                        </tr>
                                        <tr><td colspan="6" align="center"><div id="tablaServiciosGOR_Mac"></div></td></tr>
                                        <tr><td align="right" colspan="6" >
                                                <label for="txtTotalGOR_Mac"><b>TOTAL SIN IGV(S/)</b></label>
                                                <input  type="text" id="txtTotalGOR_Mac" name="txtTotalGOR_Mac" class="tdDer rstGOR_Mac" size="8" readonly>
                                            </td></tr>
                                    </table>
                                    <!--                                    <table cellspacing="5" id="divPresupuestoNoFactGOR_Cat" align="center">
                                                                            <tr><td colspan="2">
                                                                                    <p></p><span  class="textUpper" id="mensajePresupuestoGOR_Cat"></span>
                                                                                </td></tr>
                                                                        </table>-->
                                    <!--                            <tr><td class="tdIzq" ><label for="txtObservacionesGOR_Mac">OBSERVACIONES &nbsp;</label></td>
                                                                    <td ><textarea id="txtObservacionesGOR_Mac" name="txtObservacionesGOR_Mac" rows="2" cols="65" title="Esta Observaci&oacute;n se incluirá en el Oficio" class="rstGOR_Mac textUpper"></textarea></td>
                                                                </tr>-->
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <div id="tabs-2_GOR_Mac">
                    <table cellspacing="5" width="95%" align="center">
                        <tbody>
                            <tr>
                                <td  align="center">
                                    <table cellspacing="5" id="divPresupuestoFactCDGOR_Cat">
                                        <tr><td colspan="5">
                                                <span  class="textUpper" id="mensajePresupuestoCDGOR_Cat"></span>
                                            </td></tr>
                                        <tr>
                                            <td class="tdIzq w55 tdBot"><label for="txtIdServicioCDGOR_Mac">ELIJA SERVICIO</label></td>
                                            <td class="tdIzq w10"><label for="txtUnidadCDGOR_Mac">UNIDAD MEDIDA</label></td>
                                            <td class="tdIzq w10"><label for="txtPrecioUnitCDGOR_Mac">PRECIO UNIT.</label></td>
                                            <td class="tdIzq w10 tdBot"><label for="txtCantidadCDGOR_Mac">CANTIDAD</label></td>
                                            <td class="tdIzq w15"></label></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">
                                                <input id="txtIdServicioCDGOR_Mac" name="txtIdServicioCDGOR_Mac" class="w15 textUpper rstGOR_Mac tdCent" maxlength="20" tabindex="1" />
                                                <input id="txtDescServicioCDGOR_Mac" name="txtDescServicioCDGOR_Mac" class="w80 textUpper rstGOR_Mac" readonly/>
                                            </td>
                                            <td class="tdIzq">
                                                <input id="txtUnidadCDGOR_Mac" name="txtUnidadCDGOR_Mac" class="w95 textUpper rstGOR_Mac tdCent" maxlength="10" readonly  />
                                            </td>
                                            <td class="tdIzq">
                                                <input id="txtPrecioUnitCDGOR_Mac" name="txtPrecioUnitCDGOR_Mac" class="w95 textUpper rstGOR_Mac" maxlength="20"  readonly />
                                            </td>
                                            <td class="tdIzq">
                                                <input id="txtCantidadCDGOR_Mac" name="txtCantidadCDGOR_Mac" class="w85 textUpper rstGOR_Mac" maxlength="5"   onkeydown="return permiteOnkeyDown(event, 'num')"  />
                                            </td>
                                            <td class="tdIzq">
                                                <button type="button" id="btnAddServicioCDGOR_Mac" name="btnAddServicioCDGOR_Mac" tabindex="2">AGREGAR</button>
                                            </td>
                                        </tr>
                                        <tr><td colspan="5" align="center"><div id="tablaServiciosCDGOR_Mac"></div></td></tr>
                                        <tr><td align="right" colspan="5" >
                                                <label for="txtTotalCDGOR_Mac"><b>TOTAL SIN IGV (S/)</b></label>
                                                <input  type="text" id="txtTotalCDGOR_Mac" name="txtTotalCDGOR_Mac" class="tdDer rstGOR_Mac" size="8" readonly />
                                            </td></tr>
                                    </table>
                                </td></tr>
                        </tbody>
                    </table>
                </div>
                <!--<div id ="tabs-2_GOR_Mac">
                    <table>
                        <tr><td><p></p></td></tr>
                        <tr><td colspan="4">
                                <table>
                                    <tr>
                                        <td  align="center" valign="top"><div id="tabla_MatAguaGOR_Mac"></div></td>
                                        <td  align="center"  valign="top"><div id="tabla_MatDesagueGOR_Mac"></div> </td>
                                    </tr>
                                </table>
                            </td></tr>

                        <tr><td align="center" colspan="4">

                            </td></tr>
                    </table>
                </div>-->
            </div>
            <br/>
            <div class="tdCent">
                <label for="txtTotalPresupuestoGOR_Mac"><b>TOTAL PRESUPUESTO SIN IGV(S/)</b></label>
                <input  type="text" id="txtTotalPresupuestoGOR_Mac" name="txtTotalPresupuestoGOR_Mac" class="tdDer rstGOR_Mac" size="8" readonly />
            </div>
            <br/>
            <br>
            <div class="w90 tdIzq">
                <label><b>CONDICIONES PARA LA FACTIBILIDAD</b></label>
                <hr>
                <br>
            </div>
            <div class='tdIzq w90'>
                <input type="checkbox" disabled="disabled" id="chkServidumbre_GOR_Mac" name="chkServidumbre_GOR_Mac" value="1"/><label>Se necesita documento de autorización para el paso de la cañería (Servidumbre) </label>
            </div>
<!--            <div class='tdIzq w90'>
                <input type="checkbox" disabled="disabled" id="chkAmpliacionInfraestructura_GOR_Mac"  name="chkAmpliacionInfraestructura_GOR_Mac" value="2"/><label>Se necesita ampliación de la red debido a la inexistencia de los mismos en la zona</label>                          
            </div>
            <div class='tdIzq w90'>
                <input type="checkbox" disabled="disabled" id="chkSupervisionObras_GOR_Mac"  name="chkSupervisionObras_GOR_Mac" value="2"/><label>Supervisión de obras</label>  
            </div>
            <div class='tdIzq w90'>
                <input type="checkbox" disabled="disabled" id="chkRevisionProyecto_GOR_Mac"  name="chkRevisionProyecto_GOR_Mac" value="2"/><label>Revisión de proyectos</label>                          
            </div>-->
            <br/>
            <div class='tdIzq w90'>
                <label class="tdTop" for="txtObservacionesGOR_Mac">OBSERVACIONES &nbsp;</label>
            </div>
            <div class="tdCent">
                <textarea id="txtObservacionesGOR_Mac" name="txtObservacionesGOR_Mac" rows="2" cols="115" title="Esta Observaci&oacute;n se incluirá en el Oficio" class="rstGOR_Mac textUpper"></textarea>
            </div>
            <div >
                <p></p>
                <button type="button" id="btnNuevoOficioGOR_Mac" name="btnNuevoOficioGOR_Mac">NUEVO</button>
                <button type="button" id="btnGuardarOficioGOR_Mac" name="btnGuardarOficioGOR_Mac">GUARDAR</button>
                <security:authorize access="hasAuthority('PERFIL_MAC_ATESOL')">
                    <button type="button" id="btnAtenderSolicitudGOR_Cat" name="btnAtenderSolicitudGOR_Cat" >DERIVAR SOLICITUD</button>
                </security:authorize>
                <button type="button" id="btnImprimirOficioGOR_Mac" name="btnImprimirOficioGOR_Mac">IMPRIMIR OFICIO</button>
                <input type="hidden" id="hddIdFlujoGOR_Mac" value="${flowExecutionUrl}" />
                <input type="hidden" id="hddSiGeneraPresupuestoAguaGOR_Mac" />
                <input type="hidden" id="hddSiGeneraPresupuestoDesagueGOR_Mac" />
                <input type="hidden" id="hddIdClaseActividadServicioTGOR_Mac" />
                <p></p>
            </div>

        </div>
    </div>
    <div id="dialog-ConfirmaNuevoOficioGOR_Mac" >
        <p class="tdCent" id="msjConfirmaNuevoGOR_Mac"></p>
    </div>
    <div id="dialog-ConfirmaGuardarOficioGOR_Mac" >
        <p class="tdCent" id="msjConfirmaNuevoGOR_Mac"></p>
    </div>
</div>
<script  type="text/javascript">
    var esConexionMasiva = false;
    inicializar_mac_generarOficioRpta(${listaServicios},${listaTipoServicio}, '${fechaActual.getFecha()}');
    $(document).ready(function () {
        after_ready_mac_generarOficioRpta();
    });
</script>

