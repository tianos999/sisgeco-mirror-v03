<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div class="demo"  >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Administrar movimientos de cliente - medidor</p>
            <p />
            <div id="d1AHM" >
                <form id="f1AHM" action="AdminHistMedBusc.htm" method="post">
                    <table align="center" width="95%" cellspacing="3">
                        <tr>
                            <td align="center" colspan="7">(*) COD. DE MEDIDOR&nbsp;&nbsp;
                                <input type="text" id="txt_codMedidorAHM" name="txt_codMedidorAHM" value="${numMedidor}" maxlength="20" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" class="tdCent"/>
                                <input type="hidden" name="idMedAHM" id="idMedAHM" />
                                <input type="hidden" name="numDetalle" id="numDetalle" value="${numDetalle}"/>
                                <input type="hidden" name="numInscripcionAHM" id="numInscripcionAHM" value="${numInscr}"/>
                                <input type="hidden" name="miTareaAHM" id="miTareaAHM" value="${miTarea}"/>
                                <input type="hidden" name="ultimoTipoMovAHM" id="ultimoTipoMovAHM" value="${ultimoTipoMov}"/>
                                <button type="button" id="btnBuscarNumInscripcionAHM_Cmed" name="btnBuscarNumInscripcionAHM_Cmed" >BUSCAR</button></td>
                        </tr>
                    </table>
                    <hr>
                    <div id="mensajeAHM" class="mensaje tdCent">
                        <span class="lbinfo">Ingrese Suministro</span>
                    </div>
                    <hr> 
                    <p></p>
                    <table  align="center" width="95%" cellspacing="3">
                        <tr><td colspan="7"><div align="left"><b> DATOS DEL SUMINISTRO</b></div><hr><br></td></tr>
                        <tr>
                            <td>CLIENTE</td>
                            <td colspan="6"><input type="text"  class="txtLabel" value="${nombreHC}" id="txtNombreUsuarioAHM" name="txtNombreUsuarioAHM"  disabled /></td>
                        </tr>
                        <tr>
                            <td >DIRECCI&Oacute;N</td>
                            <td colspan="6"><input type="text"  class="txtLabel" value="${dirHC}" id="txtDirUsuarioAHM" name="txtDirUsuarioAHM" disabled /></td>
                        </tr>
                        <tr><td></br></td></tr>
                        <tr><td colspan="7"><div align="left"><b> DATOS DEL MEDIDOR</b></div><hr><br></td></tr>
                        <tr>
                            <td>C&Oacute;DIGO MEDIDOR </td>
                            <td colspan="6" ><input type="text" class="txtLabel w20" value="${numMedidor}" id="txtIdMedidorAHCM" name="txtIdMedidorAHCM" readonly /></td></tr>                        
                        <tr>
                            <td>MARCA</td>
                            <td><input type="text"  class="txtLabel" id="txt_marcaAHM" name="txt_marcaAHM" disabled /></td>
                            <td></td>
                            <td>FECH. FABRICACI&Oacute;N</td>
                            <td><input type="text"  class="txtLabel" id="txt_fec_frabAHM" name="txt_fec_frabAHM" disabled  /></td>
                            <td>CAPACIDAD</td>
                            <td><input type="text"  class="txtLabel" id="txt_capacidadAHM" name="txt_capacidadAHM" disabled /></td>
                        </tr>
                        <tr>
                            <td>MODELO</td>
                            <td><input type="text"  class="txtLabel" id="txt_modeloAHM" name="txt_modeloAHM" disabled /></td>
                            <td></td>
                            <td>DI&Aacute;METRO</td>
                            <td><input type="text"  class="txtLabel" id="txt_diametroAHM" name="txt_diametroAHM" disabled /></td>
                            <td>CONDICI&Oacute;N</td>
                            <td><input type="text"  class="txtLabel" id="txt_condicionAHM" name="txt_condicionAHM" disabled /></td>
                        </tr>
                        <tr>
                            <td><br/></td>
                        </tr>
                    </table>
                    <table  align="center" width="95%" cellspacing="3">
                        <thead>
                            <tr><th class="w20"></th><th class="w30"></th><th class="w10"></th><th class="w30"></th></tr>
                        </thead>
                        <tr><td colspan="4"><div align="left"><b> REGISTRAR MOVIMIENTO DE MEDIDOR</b></div><hr><br></td></tr>
                        <tr>
                            <td>(*)TIPO DE MOVIMIENTO</td>
                            <td> 
                                <input type="text" id="txtIdTipoMovimientoACP" name="txtIdTipoMovimientoACP" class="tdCent" size="4" maxlength="3">
                                <input type="text" id="txtDescTipoMovimientoACP" name="txtDescTipoMovimientoACP"  class="w70" readonly>
                            </td>
                            <td>(*)FECHA</td>
                            <td ><input type="text" id="fechaAHM" name="fechaAHM" maxlength="10"  class="w50" readonly/><label class="lbFracaso" for="fechaAHM"/></td>
                        </tr>
                        <tr>
                            <td>(*)MOTIVO DE CAMBIO</td>
                            <td>
                                <input type="text" id="txtIdMotivoCambioACP" name="txtIdMotivoCambioACP" class="tdCent" size="4" maxlength="3">
                                <input type="text" id="txtDescMotivoCambioACP" name="txtDescMotivoCambioACP"  class="w70" readonly>
                            </td> 
                            <td align="left">(*)LECTURA</td>
                            <td><input type="text" id="lecturaAHM" name="lecturaAHM"  class="w50" maxlength="9" value='${txt_lectura}' /></td>
                        </tr>
                        <tr>
                            <td align="left">
                                <input id="flag_retAHM" ${enabled_retirado} name="flag_retAHM" type="hidden" value="Retirado" title="Retirado" />

                            </td>
                        </tr>
                        <tr><td><br></td></tr>
                        <tr><td colspan="4"><div align="left"><b> REPORTE VISUAL DEL MEDIDOR</b></div><hr><br></td></tr>
                        <tr>
                            <td colspan="4" align="center">
                                &nbsp;&nbsp;<input id="flag_punterogirandoAHM" ${enabled_puntero} name="flag_punterogirandoAHM" type="checkbox" value="PunteroMedidorGirando" title="PunteroMedidorGirando" /><label for="flag_punterogirandoAHM" >  PUNTERO DEL MEDIDOR GIRANDO</label>
                                &nbsp;&nbsp;<input id="flag_precintoseguridadAHM" ${enabled_precintoseguridad} name="flag_precintoseguridadAHM" type="checkbox" value="Precinto_Seguridad" title="Precinto_Seguridad" /><label for="flag_precintoseguridadAHM">MEDIDOR CON PRECINTO DE SEGURIDAD</label>
                                &nbsp;&nbsp;<input id="flag_visorlecturaAHM" ${enabled_visor} name="flag_visorlecturaAHM" type="checkbox" value="Visor_Lectura" title="Visor_Lectura" /><label for="flag_visorlecturaAHM">VISOR CON IMPOSIBILIDAD DE LECTURA</label>
                            </td>
                        </tr>                          
                        <tr>
                            <td><br/><br/></td>
                        </tr>   
                        <tr><td colspan="4"><div align="left"><b> REPORTE VISUAL DE LA CAJA DEL MEDIDOR</b></div><hr><br></td></tr>

                        <tr>
                            <td>(*)UBICACI&Oacute;N</td>
                            <td align="left">

                                <input type="text" id="txtIdUbicacionACP" class="tdCent" size="5" maxlength="3">
                                <input type="text" id="txtDescUbicacionACP" class="w70" readonly>
                            </td>
                            <td>(*)MATERIAL DE CAJA</td>
                            <td align="left">
                                <input type="text" id="txtIdTipoCajaACP" class="tdCent" size="5" maxlength="3">
                                <input type="text" id="txtDescTipoCajaACP"  class="w70" readonly>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)MARCO / TAPA</td>
                            <td align="left">
                                <input type="text" id="txtIdEstadoCajaACP" class="tdCent" size="5" maxlength="3">
                                <input type="text" id="txtDescEstadoCajaACP" class="w70" readonly>
                            </td>
                            <td >OBSERVACIONES </td>
                            <td><textarea id="txtObsAHM" name="txtObsAHM" cols="40"  style="width: 90%;text-transform:uppercase" maxlength="200">${txtObsAHM}</textarea></td>
                        </tr>
                        <tr>
                            <td colspan="4"><div align="left" id="cargandoAHM" style="color: blue;  font-weight: bold;"><p class="lbinfo"></p></div></td>
                        </tr>
                        <tr>
                            <td><input type="hidden" id="idFlujo_AdminHistoricoMedidor" value="${flowExecutionUrl}" /></td>
                        </tr>                        
                        <tr>
                            <td align="center" colspan="4">
                                <security:authorize access="hasAuthority('PERFIL_CM_REGHISCLIMED')">
                                    <button type="button" id="btnGuardarAHM" name="btnGuardarAHM" title="GUARDAR MOVIMIENTO">GUARDAR</button>
                                </security:authorize>
                                <!--    
                                <security:authorize access="hasAuthority('PERFIL_CM_ACTHISCLIMED')">
                                    <button type="button" id="btnEliminarAHM" name="btnEliminarAHM" title =" ELIMINAR MOVIMIENTO">ELIMINAR</button>
                                </security:authorize>
                                -->
                                <button type="button" id="btnCancelarAHM" name="btnCancelarAHM" title="CANCELAR " onclick="funcion_regresar_HCM();">REGRESAR</button></td>
                        </tr>
                    </table>
                </form>
            </div>
        </div>
    </div>
</div>
<div id="dialog-elimAHM"></div>
<div id ="dialog-guardarMovimientoAHM_Cmed" ></div>
<script type="text/javascript">

    iniciar_cmed_administrarHistoricoMedidor("${numMedidor}",${listaTipoMovHM},${listaMotivoHM},${listaTipoCaja},${listaEstadoCaja},${listaTipoUbicacionMedidor},'${fechaActual.getFecha()}');
    $(document).ready(function(){
        ejecutaTareita("${miTarea}",'${detalleHistMedidor}');
    });
</script>
