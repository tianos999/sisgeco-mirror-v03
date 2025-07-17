<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div class="demo">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Datos del mantenimiento</p>
            <table border="0" width="100%" align="center" >
                <tbody>
                    <tr><td ><hr /></td></tr>
                    <tr><td align="center"  ><div id="mensajeAMM_Cmed" class="mensajeAMM_Cmed lbinfo"  >Los campos con asterisco(*) son obligatorios</div></td></tr>
                    <tr><td ><hr /></td></tr>
                    <tr><td> 
                            <table  align="center" width="70%" cellspacing="3" >
                                <tr>
                                    <td width="150">Cod medidor:</td>
                                    <td width="200"><div >
                                            <label class="txtLabel" id='lblCodMedi'>${idMe}</label>
                                        </div>
                                    </td>
                                </tr>
                                <tr>
                                    <td>Num movimiento:</td>
                                    <td><div id="idNumMovi" class="txtLabel">
                                            <label  class="txtLabel" id='lblNumMovi'>${numMov}</label>
                                        </div></td>
                                </tr>
                                <tr>
                                    <td>Num mantenimiento:</td>
                                    <td><div id="idMante" class="txtLabel">
                                            <label id='lblMante' class="txtLabel">${nro_mantenimiento}</label>
                                        </div></td>
                                </tr>
                            </table>
                        </td></tr>
                </tbody>
            </table>
            <br>
            <table border="0" width="95%" align="center">
                <tbody>
                    <tr>
                    <tr><td colspan="2"><div align="left"><b> DATOS DEL MANTENIMIENTO</b></div><hr><br></td></tr>
                    <tr><td align="center"><table width="60%" cellspacing="3" align="center">
                                <tr>
                                    <td>(*)TIPO </td>
                                    <td>
                                        <input type="text" id="txtIdMotivoMante" name="txtIdMotivoMante" size="5" class="tdCent" maxlength="3" />
                                        <input type="text" id="txtDescMotivoMante" name="txtDescMotivoMante" size="30"  readonly>
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)FECHA </td>
                                    <td><input type="text" id="txtFechaMante" name="txtObserMante" value="${fech_mante}" class="txtNADM" size="35"></td>
                                </tr>
                                <tr>
                                    <td>(*)OPERACION </td>
                                    <td>
                                        <input type="text" id="txtIdOperacionMante" name="txtIdOperacionMante" size="5" class="tdCent" maxlength="3" />
                                        <input type="text" id="txtDescOperacionMante" name="txtDescOperacionMante" size="30"  readonly>
                                    </td>
                                </tr>
                                <tr>
                                    <td>OBSERVACIONES </td>
                                    <td><textarea  id="txtObserMante" name="txtObserMante" rows="4" cols="35" value="${observa}" style="text-transform: uppercase"></textarea></td>
                                </tr>
                            </table>
                        </td></tr>
                    <tr>
                        <td>
                            <input type="hidden" name="idFlujo_AdminMante" id="idFlujo_AdminMante"  value="${flowExecutionUrl}"/>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br>
            <div align="center">
                <security:authorize access="hasAuthority('PERFIL_CM_MODMED')">
                    <button type="button" id="btnGuardarMante" name="btnGuardarMante"  title="GUARDAR">GUARDAR</button>
                    <button type="button" id="btnEliminarMante" name="btnEliminarMante"  title="ELIMINAR">ELIMINAR</button>
                </security:authorize>
                <button type="button" id="btnRegresarMante" name="btnRegresarMante"  title="REGRESAR">REGRESAR</button>
            </div>
            <br><br><br>
        </div>
    </div>
</div> 
<div id="dialog-confirmaGuardarMantenimientoAM_Cmed"></div>
<div id="dialog-confirmaEliminarMantenimientoAM_Cmed"></div>
<div><label id ="op" ></label></div>
<script type="text/javascript">
    iniciar_cmed_adminMantenimientos(${listaMantOperacion},${listaTipoMantenimiento},'${MiMantenimiento}',"${clMe}","${diMe}","${numInscri}","${estMed}",'${fechaActual.getFecha()}');
    $(document).ready(function() {            
        $("#txtIdMotivoMante").focus();        
    });
</script>
