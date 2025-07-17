<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreRegistrarOcurrencia_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR OCURRENCIA</p>
            <div style="height: 10px"><label id="msjGuardaRegOcu_CAS"></label></div>
            <form name="formRegOcu" id="formRegOcu" >
                <table border="0" width="100%" cellspacing="5" align="center">
                    <thead>
                        <tr>
                            <th width="100%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>
                                <table border="0" width="75%" align="center">
                                    <caption style="width:75%;"> <div align="left"> <B>DATOS DE ACCI&Oacute;N</B></div><hr></caption>
                                    <thead>
                                        <tr>
                                            <th width="20%"></th>
                                            <th width="80%"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td> <label for="txtIdTipoServiceRegOcu_CAS">SERVICE</label></td>
                                            <td> 
                                                <input type="text" name="txtIdTipoServiceRegOcu_CAS" value="" id="txtIdTipoServiceRegOcu_CAS" size="5" maxlength="5" class="textUpper"/>
                                                <input type="text" name="txtDescTipoServiceRegOcu_CAS" value="" id="txtDescTipoServiceRegOcu_CAS" size="35" readonly="true"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtIdAreaRegOcu_CAS">&Aacute;REA</label></td>
                                            <td> 
                                                <input type="text" name="txtIdAreaRegOcu_CAS" value="" id="txtIdAreaRegOcu_CAS" size="5" maxlength="5" class="textUpper"/>
                                                <input type="text" name="txtDescAreaRegOcu_CAS" value="" id="txtDescAreaRegOcu_CAS" size="35" readonly="true"/>
                                                <input type="checkbox" id="chkOnlyNotificacionRegOcu_CAS" name="chkOnlyNotificacionRegOcu_CAS"  ><label for="chkOnlyNotificacionRegOcu_CAS">NOTIFICACIONES</label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtIdAccionRegOcu_CAS">ACCI&Oacute;N</label></td>
                                            <td> 
                                                <input type="text" name="txtIdAccionRegOcu_CAS" id="txtIdAccionRegOcu_CAS" value="" size="5" maxlength="5" class="textUpper"/>
                                                <input type="text" name="txtDescAccionRegOcu_CAS" id="txtDescAccionRegOcu_CAS" value="" size="35" readonly="true"/>
                                                <input type="checkbox" id="chkConCargo_CAS" name="chkConCargo_CAS" class="clChkConCargo_CAS" hidden="true"  checked="true"><label for="clChkConCargo_CAS" class="clChkConCargo_CAS" hidden="true">CON CARGO</label>
                                            </td>                                      
                                        </tr>
                                        <tr>
                                            <td> <label for="txtFechaRegOcu_CAS">FECHA</label></td>
                                            <td>
                                                <input type="text" name="txtFechaRegOcu_CAS"  id="txtFechaRegOcu_CAS" value="" size="12" maxlength="10" readonly="true"/>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtObsRegOcu_CAS">OBSERVACI&Oacute;N</label></td>
                                            <td>
                                                <textarea name="txtObsRegOcu_CAS" id="txtObsRegOcu_CAS" rows="3" cols="70" class="textUpper"></textarea>                                            
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div style="height: 10px"></div>
                            </td> 
                        </tr>
                        <tr>
                            <td>
                                <table border="0" width="75%" align="center">
                                    <caption style="width:75%;"> <div align="left"> <B>INDIVIDUAL-DATOS DEL CLIENTE</B></div><hr></caption>
                                    <thead>
                                        <tr>
                                            <th width="20%"></th>
                                            <th width="80%"></th>
                                        </tr>
                                    </thead>
                                    <tbody>                                   
                                        <tr >
                                            <td> <label for="txtNumInsRegOcu_CAS">SUMINISTRO</label></td>
                                            <td style="height: 30px">
                                                <input type="text" name="txtNumInsRegOcu_CAS" id="txtNumInsRegOcu_CAS" value="" size="15" maxlength="8" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                                                <label for="txtNumInsRegOcu_CAS" id="msjBuscaRegOcu_CAS"></label>
                                                <button type="button" id="btnReloadNumInsRegOcu_CAS" >BUSCAR OTRO</button>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtNumSolRegOcu_CAS">N&deg; SOLICITUD</label></td>
                                            <td style="height: 30px">
                                                <input type="text" name="txtNumSolRegOcu_CAS" id="txtNumSolRegOcu_CAS" value="" size="15" maxlength="10" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                                <label for="txtNumSolRegOcu_CAS" id="msjBuscaSolicitudRegOcu_CAS"></label>
                                                <button type="button" id="btnReloadBuscaSolicitudRegOcu_CAS" >BUSCAR OTRA</button>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtNombreRegOcu_CAS">NOMBRE</label></td>
                                            <td><input type="text" class="cls_ClienteRegOcu_CAS textUpper" name="txtNombreRegOcu_CAS" id="txtNombreRegOcu_CAS" value="" size="67" readonly="true"/></td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtDirRegOcu_CAS">DIRECCI&Oacute;N</label></td>
                                            <td><input type="text" class="cls_ClienteRegOcu_CAS textUpper" name="txtDirRegOcu_CAS" id="txtDirRegOcu_CAS" value="" size="67" readonly="true" /></td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtCodCatRegOcu_CAS">COD. CATASTRAL</label></td>
                                            <td><input type="text" name="txtCodCatRegOcu_CAS" id="txtCodCatRegOcu_CAS" value="" size="15" readonly="true"/></td>
                                        </tr>
                                        <tr>
                                            <td> <label for="txtIdMedidorRegOcu_CAS">COD. MEDIDOR</label></td>
                                            <td style="height: 30px">
                                                <input type="text" name="txtIdMedidorRegOcu_CAS" id="txtIdMedidorRegOcu_CAS" value="" size="15" maxlength="15" onkeydown="return permiteOnkeyDown(event,'num_car');"/>
                                                <label for="txtIdMedidorRegOcu_CAS" id="msjBuscaMedidorRegOcu_CAS"></label>
                                                <button type="button" id="btnReloadBuscaMedidorRegOcu_CAS" >BUSCAR OTRO</button>
                                            </td>
                                        </tr>                                        
                                    </tbody>
                                </table>                            
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div style="height: 10px"></div>
                            </td> 
                        </tr>
                        <tr>
                            <td align="center">
                                <button type="button" id="btnLimpiarRegOcu_CAS" name="btnLimpiarRegOcu_CAS" >NUEVO</button>
                                <button type="button" id="btnGuardarRegOcu_CAS" name="btnGuardarRegOcu_CAS" >GUARDAR</button>                                
                                <input type="reset" id="btnLimpiarResetRegOcu" name="btnLimpiarResetRegOcu" />
                                <button type="button" id="btnCancelarRegOcu_CAS" name="btnCancelarRegOcu_CAS" >CANCELAR</button>
                                <input type="hidden" id="idMedidorEncontradoRegOcu_CAS" />
                                <input type="hidden" id="numSolicitudEncontradoRegOcu_CAS" />
                                <input type="hidden" name="id_flujo_RegistrarOcurrencia_CAS" id="id_flujo_RegistrarOcurrencia_CAS" value="${flowExecutionUrl}" />
                            </td> 
                        </tr>  
                    </tbody>
                </table>
            </form>
        </div>
    </div>
</div>

<div id="dialog-ConfirmaCancelarRegOcu" title="MENSAJE DE CONFIRMACI&Oacute;N">
</div>
<div id="dialog-ConfirmaGuardarRegOcu" title="MENSAJE DE CONFIRMACI&Oacute;N">
</div>

<script type="text/javascript">
    inicializar_cas_registrarOcurrencia(${listaSistemasCAS},'${fechaActual.getFecha()}','${listaAccionesOcurrenciasCAS}',${listaTipoServiceCAS});
    $(document).ready(function() {
        $("#chkConCargo_CAS").attr("disabled",true);
        <security:authorize access="hasAuthority('PERFIL_CAS_NO_GENERAR_CARGO_POR_CORTE')">
            $("#chkConCargo_CAS").attr("disabled",false);
        </security:authorize>
        after_ready_cas_registrarOcurrencia('${fechaActual.getFecha()}');
    });    
</script>