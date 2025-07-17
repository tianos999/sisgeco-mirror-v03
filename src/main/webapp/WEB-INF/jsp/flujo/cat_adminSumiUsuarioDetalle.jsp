<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="ActualiSumiUsuarioadmin">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR RESPONSABLE DE SUMINISTRO</p>
            <hr><div id="mensa_BuscaResAcSU_Cat" class="mensaje"><span class="lbinfo"></span></div> <hr>
            <div id="divDatosAcSU_Cat">
                <table width="100%" cellspacing="5">
                    <thead>
                        <tr>
                            <th width="15%"></th><th width="20%"></th>
                            <th width="15%"></th><th width="20%"></th>
                        </tr>
                    </thead>

                    <tr><td><label>N&ordm; SUMINISTRO USUARIO</label></td>
                        <td><input type="text" id="txtNumSumiUsuarioAcSU_Cat" class="txtLabel" align="left" disabled></td>
                        <td> <label>SUMINISTRO</label></td>
                        <td><input type="text"  id="txtdivNumInscripAcSU_Cat" class="txtLabel" align="left" disabled > </td>
                    </tr>
                    <tr>
                        <td >PROPIETARIO DEL SUMINISTRO</td>
                        <td colspan="3" class="left"><input type="text" id="txtnomClienteUltAcSU_Cat" align="left" class="txtLabel" disabled></td>
                    </tr>
                    <tr><td><p></p></td></tr>
                    <tr><td colspan="4"> <div align="left"> <b>DATOS DEL RESPONSABLE</b></div><hr ></td></tr>
                    <tr>
                        <td align="center" colspan="4">
                            <table width="100%" cellspacing="5">
                                <thead>
                                    <tr>
                                    <tr><th class="w20"></th><th class="w25"></th><th class="w10"></th><th class="w25"></th><th class="w20"></th></tr>               
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr> <td  >(*)TIPO .DOC</td>
                                        <td><input type="text"  id="txtIdTipoDocuActuSumiUsuario" name="txtIdTipoDocuActuSumiUsuario"  maxlength="3"  class="w25 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                            <input type="text"  id="txtDescTipoDocuActuSumiUsuario" name="txtDescTipoDocuActuSumiUsuario"  readonly  class="w65"/>                 
                                        </td>
                                        <td>(*)NUM. DOC.  </td>
                                        <td><input type="text" id="txtBuscaClienteAcSU_Cat" name="txtBuscaClienteAcSU_Cat" size="25" maxlength="15" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"/></td>
                                        <td><button type="button" id="btnBuscarClienteAcSU_Cat" name="btnBuscarClienteAcSU_Cat">Buscar cliente</button>
                                            <button type="button" id="btnNuevoClienteAcSU_Cat" name="btnNuevoClienteAcSU_Cat">Nuevo cliente</button></td>
                                    </tr>
                                    <tr>
                                        <td><label for="txtNombreRegRespAcSU_Cat">(*)NOMBRE COMPLETO</label></td>
                                        <td colspan="4"><input type="text" id="txtNombreRegRespAcSU_Cat" name="txtNombreRegRespAcSU_Cat"  class="w95 textUpper toEditAcSU_Cat"  maxlength="50" readonly onkeypress="return permite(event,'num_car')" /></td>                                    
                                    </tr>
                                    <tr>
                                        <td > <label for="txtDirCorrRegRespAcSU_Cat">(*)DIRECCI&Oacute;N</label></td>
                                        <td colspan="4"><input type="text" id="txtDirCorrRegRespAcSU_Cat" name="txtDirCorrRegRespAcSU_Cat"  class="w95 textUpper toEditAcSU_Cat" readonly /></td>
                                    </tr>   
                                    <tr>
                                        <td>FECHA DE ALTA</td>
                                        <td  colspan="4" ><input type="text" id="txtFecha_AltaAcSU_Cat" class="txtLabel" align="left" disabled>
                                    </tr>
                                    <tr>
                                        <td ><label for="txtIdTipoResponsableAcSU_Cat">(*)TIPO DE RESPONSABLE</label></td>
                                        <td colspan="4" >
                                            <input type="text" id="txtIdTipoResponsableAcSU_Cat" name="txtIdTipoResponsableAcSU_Cat"  size="5" maxlength="3" class="textUpper tdCent" />
                                            <input type="text" id="txtDescTipoResponsableAcSU_Cat" name="txtDescTipoResponsableAcSU_Cat" readonly readonly class="w40 textUpper"/>
                                        </td>
                                    </tr>                                    
                                    <tr>                                        
                                        <td colspan="4"><br/><span class="lbinfo">(*) CAMPOS OBLIGATORIOS</span></td>
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                    </tr>
                    <tr><td><input type="hidden" name="id_flujo_UpdateSumiTitular" id="id_flujo_UpdateSumiTitular" value="${flowExecutionUrl}" /></td></tr>
                    </tbody>
                </table>

                <br/>
                <div align="center">
                    <security:authorize access="hasAuthority('PERFIL_CAT_REGRESSUM')">
                        <button  type="button" id="btnActuSumiUsuario" name="btnActuSumiUsuario">GUARDAR</button> &nbsp;&nbsp;
                        <button  type="button" id="btnDeshabiSumiUsu" name="btnDeshabiSumiUsu">DAR BAJA</button> &nbsp;&nbsp;
                    </security:authorize>
                    <button  type="button" id="btnCancelActuSuministroUsuario" name="btnCancelActuSuministroUsuario">REGRESAR</button>
                </div>
                <br/>
            </div>
            <input id="txtHIdTipoRespon_ASUD_Cat" name="txtHIdTipoRespon_ASUD_Cat" type="hidden">
        </div>        
    </div>    
</div>

<div id="dialog-darBajaSumiUsuario" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<div id="dialog-guardarSumiUsuario" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>

<script type="text/javascript" >
    inicializar_cat_adminSumiUsuarioDetalle('${numInscripcion}');
    
    $(document).ready(function(){
        after_ready_cat_adminSumiUsuarioDetalle(${listaTipoDocu},${listaTipoResponsableDatSum},
        '${numSumiUsuario}','${numInscripcion}','${nombreCliente}','${fec_alt}',
        '${nombreResp}','${idTipoRespon}','${idCliente}',
        '${dirResp}','${tipoDocu}','${provincia}','${distrito}');
    });
</script>
