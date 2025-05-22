<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divRegistrarFactibilidadRI_VMA">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR INSPECCION UND</p>
            <div>
                <div class="tdCent h30px">N&ordm; UND
                    <input type="text" id="txtIdCorrUsuarioPotencialRI_Vma" name="txtIdCorrUsuarioPotencialRI_Vma" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="10" size="20" class="tdCent"/>
                    <button type="button" id="btnBuscarRI_VMA" name="btnBuscarRI_VMA">BUSCAR</button>
                    <input type="checkbox" id="chkSinNotificarRI_VMA" name="chkSinNotificarRI_VMA" value="1"> 
                    <label>Sin notificar</label>
                </div>
                <hr/><div id="mensaRI_VMA" class="mensaje "><span class="lbinfo">Ingrese n&uacute;mero de UND</span></div>
                <div id="mensajeReporteRI_VMA" ></div><hr/>

                <div id="divTiponNotificarSuministroRI_VMA">                 
                    <table style="width: 90%">
                        <thead>
                        <th style="width: 15%"></th>
                        <th style="width: 10%"></th>
                        <th style="width: 3%"></th>
                        <th style="width: 5%"></th>
                        <th style="width: 10%"></th>
                        <th style="width: 3%"></th>
                        <th style="width: 15%"></th>
                        <th style="width: 30%"></th>
                        </thead>
                        <tr>
                            <td colspan="8">
                                <b>DATOS DEL SUMINISTRO</b>
                                <hr>
                                <p></p>
                            </td>
                        </tr>
                        <tr>
                            <td>Suministro :</td>
                            <td colspan=4"><input type="text" id="lblSuministroRI_VMA" class="w100 txtLabel txtRegistrarInspeccion" name="lblSuministroRI_VMA" ></td>
                            <td></td>
                            <td>Categoria:</td>
                            <td colspan=4"><input type="text" id="lblCategoriaRI_VMA" class="w100 txtLabel txtRegistrarInspeccion" name="lblCategoriaRI_VMA" ></td>
                        </tr>
                        <tr>
                            <td>Titular:</td>
                            <td colspan=4"><input type="text" id="lblTitularRI_VMA" class="w100 txtLabel txtRegistrarInspeccion" name="lblTitularRI_VMA" ></td>
                            <td></td>
                            <td>Direccion:</td>
                            <td colspan="2"><input type="text" id="lblDireccionRI_VMA" class="w100 txtLabel txtRegistrarInspeccion" name="lblDireccionRI_VMA" ></td>
                        </tr>
                        <tr>
                            <td colspan="8">
                                <br>
                                <b>INFORMACIÓN GENERAL</b>
                                <hr>
                                <p></p>
                            </td>
                        </tr>
                        <tr>
                            <td>Fecha(*) </td>
                            <td ><input type="text" id="txtFechaInspeccionRI_VMA" class="w100 tdCent txtRegistrarInspeccion" name="txtFechaInspeccionRI_VMA" readonly="" ></td>
                            <td></td>
                            <td>Hora(*) </td>
                            <td><input type="text" id="txtHoraInspeccionRIO_CAS" name="txtHoraInspeccionRIO_CAS" class="w100 tdCent txtRegistrarInspeccion"></td>
                        </tr>
                        <tr>
                            <td>Inspeccionado por(*)</td>
                            <td colspan=4"><input type="text" id="txtInspeccionadorRI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtInspeccionadoPorRI_VMA" ></td>
                            <td></td>
                            <td>Recepcionado por(*)</td>
                            <td colspan="2"><input type="text" id="txtRecepcionadorRI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtRecepcionadorRI_VMA" ></td>

                        </tr>
                        <tr >
                            <td>Nombre de la actividad(*)</td>
                            <td colspan="4"><input type="text" id="txtNombreComercialRI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtNombreComercialRI_VMA" ></td>
                            <td></td>
                            <td>Correo electrónico</td>
                            <td colspan="2"><input type="text" id="txtCorreoRI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtCorreoRI_VMA" ></td>

                        </tr>
                        <tr >
                            <td>RUC o DNI(*)</td>
                            <td colspan="4"><input type="text" id="txtRucRI_VMA" maxlength="11" class="w100 txtRegistrarInspeccion" name="txtRucRI_VMA" ></td>
                            <td></td>
                            <td>CIIU(*)</td>
                            <td colspan="2">
                                <input type="text" name="txtIdCIIURI_VMA" id="txtIdCIIURI_VMA" maxlength="5"  class="tdCent w15 txtRegistrarInspeccion" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                                <input type="text" name="txtDescCIIURI_VMA" id="txtDescCIIURI_VMA" maxlength="15"  class="textUpper w70 txtRegistrarInspeccion" readonly/>
                            </td>

                        </tr>
                        <tr>
                            <td colspan="8">
                                <br>
                                <b>PUNTO DE TOMA DE MUESTRA</b>
                                <hr>
                                <p></p>
                            </td>
                        </tr>
                        <tr>
                            <td>COORDENADAS:</td>
                        <p></p>
                        </tr>
                        <tr>
                            <td>Punto 1</td>
                            <td colspan="4"><input type="text" id="txtPunto1RI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtPunto1RI_VMA" onkeydown="return permiteOnkeyDown(event, 'num');" ></td>
                            <td></td>
                            <td>Punto 2</td>
                            <td colspan="2"><input type="text" id="txtPunto2RI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtPunto2RI_VMA" onkeydown="return permiteOnkeyDown(event, 'num');"></td>
                        </tr>
                        <tr>
                            <td>Punto 3</td>
                            <td colspan="4"><input type="text" id="txtPunto3RI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtPunto3RI_VMA" onkeydown="return permiteOnkeyDown(event, 'num');"></td>
                            <td></td>
                            <td>Punto 4</td>
                            <td colspan="2"><input type="text" id="txtPunto4RI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtPunto4RI_VMA" onkeydown="return permiteOnkeyDown(event, 'num');"></td>
                        </tr>
                        <tr>
                            <td>Estado del punto de muestra</td>
                            <td colspan="4">
                                <input type="text" name="txtIdPuntoMuestra_VMA" id="txtIdPuntoMuestra_VMA" maxlength="5"  class="tdCent w15 txtRegistrarInspeccion" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                                <input type="text" name="txtDescPuntoMuestraRI_VMA" id="txtDescPuntoMuestraRI_VMA" maxlength="15"  class="textUpper w70 txtRegistrarInspeccion" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="8">
                                <br>
                                <b>ZONA DRENAJE</b>
                                <hr>
                                <p></p>
                            </td>
                        </tr>
                        <tr>

                            <td>CBR de descarga</td>
                            <td colspan="4"><input type="text" id="txtCbrDescargaRI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtCbrDescargaRI_VMA" ></td>
                            <td></td>
                            <td>PTAR de descarga</td>
                            <td colspan="2"><input type="text" id="txtPtarDescargaRI_VMA" class="w100 txtRegistrarInspeccion textUpper " name="txtPtarDescargaRI_VMA" ></td>
                        </tr>
                        <tr>
                            <td colspan="8">
                                <br>
                                <b>ADICIONAL</b>
                                <hr>
                                <p></p>
                            </td>
                        </tr>
                        <tr>
                            <td class="etiqueta" colspan="5">OBSERVACIÓN</td>
                        </tr>
                        <tr>
                            <td colspan="8">                                            
                                <textarea class="textUpper clTxt_SAP" id="txtObservacionRI_VMA" class="txtRegistrarInspeccion" name="txtObservacionRI_VMA" cols="115" maxlength="1024"></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td class="etiqueta">ACTA DE INSPECCIÓN</td>
                            <td colspan="8"> <input type="file" id="actaInspeccionRI_VMA" namae="actaInspeccionRI_VMA" accept=".pdf, .img" onchange="transformFileToBase64RegistrarInspeccion(this.id)" />
                                <input type="text" class="fieldAP" id="nombreActaInspeccionRI_VMA" hidden="true" disabled="true">
                            </td>
                        </tr>

                    </table>
                    <br/>
                    <div>
                        <button type="button" id="btnNuevoRI_VMA" name="btnCancelarPotencialesRI_VMA">NUEVO</button>           
                        <button type="button" id="btnGuardarRI_VMA" name="btnGuardarRI_VMA">GUARDAR</button>
                        <button type="button" id="btnImprimirRI_VMA" name="btnImprimirRI_VMA">IMPRIMIR</button>           
                    </div>

                </div>

                <div id="dialog-ConfirmaGuardarInspeccionRI_VMA">
                </div>

                <div><p></p>
                    <input type="hidden" name="txtHidIdInspeccion" id="txtHidIdInspeccion"/>
                    <input type="hidden" id="txtIdFlujoRI_VMA" name="txtIdFlujoRI_VMA" value="${flowExecutionUrl}"/>
                    <input type="hidden" id="txtIdCorrUsuarioPotencialUndRI_VMA" class="tdCent txtRegistrarInspeccion" name="txtIdCorrUsuarioPotencialUndRI_VMA" hidden="true">

                </div>
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_vma_registrarInspeccionUND(${listaCIIU},${listaEstadoPuntoMuestraVma});
</script>
