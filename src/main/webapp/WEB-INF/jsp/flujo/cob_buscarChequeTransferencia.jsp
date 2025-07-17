<%-- 
    Document   : cob_buscarChequeTransferencia
    Created on : 4/09/2015, 12:19:39 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreBCHTR_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">BUSCAR CHEQUE Y TRANSFERENCIA</p>
            <div>
                <input type="radio" name="miRadiotipoBCHTR_Cob" value="1" checked  id="rbtCodGeneradoBCHTR_Cob" ><label for="rbtCodGeneradoBCHTR_Cob"> BUSCAR POR C&Oacute;DIGO GENERADO</label>
            </div>
            <table class="tdIzq w80" cellspacing="3">
                <tr>
                    <td class="busqBCHTR_Cob_1">BANCO</td>
                    <td class="busqBCHTR_Cob_1">
                        <input type="text" name="txtIdBancoBCHTR_Cob" value="" id="txtIdBancoBCHTR_Cob" size="5" maxlength="5" class="textUpper datBusquedaBCHTR_Cob"/>
                        <!--<input type="text" name="txtDescBancoEdicionBCHTR_Cob" value="" id="txtDescBancoEdicionBCHTR_Cob" size="30" readonly="true"/>-->
                    </td>
                    <td class="busqBCHTR_Cob_1">CHEQUE</td>
                    <td class="busqBCHTR_Cob_1">
                        <input type="text" id="txtNumeroChequeBCHTR_Cob" maxlength="50" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" class="tdIzq w70 textUpper datBusquedaBCHTR_Cob" name="txtNumeroChequeBCHTR_Cob" />
                    </td>
                    <td class="busqBCHTR_Cob_2 tdDer w60">C&Oacute;DIGO
                        <!--</td>-->
                        <!--<td class="busqBCHTR_Cob_2">-->
                        <input type="text" id="txtNumeroCodigoGeneradoBCHTR_Cob" maxlength="50" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" class="tdCent w40 textUpper datBusquedaBCHTR_Cob" name="txtNumeroCodigoGeneradoBCHTR_Cob" value="${codigoGenerado}"/>
                    </td>
                    <td class="w40 tdIzq">
                        <button type="button" id="btnBuscarBCHTR_Cob" name="btnBuscarBCHTR_Cob" title="BUSCAR CHEQUE">BUSCAR</button>
                    </td>
                </tr>
                <tr class="busqBCHTR_Cob_1">
                    <td>TIPO</td>
                    <td>
                        <input type="text" name="txtIdTipoChequeBCHTR_Cob" value="" id="txtIdTipoChequeBCHTR_Cob" size="5" maxlength="5" class="textUpper datBusquedaBCHTR_Cob"/>
                        <input type="text" name="txtDescTipoChequeBCHTR_Cob" value="" id="txtDescTipoChequeBCHTR_Cob" size="30" readonly="true"/>
                    </td>
                </tr>
            </table>
            <br/>
            <hr/>
            <div class="mensaje"><span id="mensajeBCHTR_Cob" class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div>
            <hr/>            
            <br/>
            <div id="tabsBCHTR_Cob" align="center" class=" h380px w97">
                <ul>
                    <li><a href="#tabs-1_BCHTR_Cob">Datos Generales</a></li>
                </ul>
                <div id="tabs-1_BCHTR_Cob">
                    <table width="90%" align="center" id="tablaDatosGeneralesBCHTR_Cob">
                        <tr>
                            <td width="15%">C&Oacute;DIGO GENERADO</td>
                            <td width="30%">
                                <input id="txtCodigoGeneradoBCHTR_Cob" class="datGeneBCHTR_Cob txtLabel lblBold" type="text" name="txtCodigoGeneradoBCHTR_Cob" size="12">
                            </td>   
                            <td width="15%">TIPO</td>
                            <td width="25%">
                                <input id="txtIdTipoChTrBCHTR_Cob"type="hidden" name="txtIdTipoChTrBCHTR_Cob">
                                <input id="txtDescTipoChTrBCHTR_Cob" class="datGeneBCHTR_Cob txtLabel" type="text" name="txtDescTipoChTrBCHTR_Cob">
                            </td>
                        </tr>
                        <tr>
                            <td width="15%">BANCO</td>
                            <td width="30%">                                
                                <input type="text" id="txtIdBancoEdicionBCHTR_Cob" name="txtIdBancoEdicionBCHTR_Cob" size="2" maxlength="2" class="textUpper edicionBCHTR_Cob" >
                                <input type="text" id="txtDescBancoEdicionBCHTR_Cob" class="datGeneBCHTR_Cob" name="txtDescBancoEdicionBCHTR_Cob" size="25">
                            </td>
                            <td width="15%">
                                <label for="txtCodigoChequeBCHTR_Cob" class="datosChequeBCHTR_Cob">C&Oacute;DIGO CHEQUE</label>
                                <label for="txtNumOperacionBCHTR_Cob" class="datosTransferenciaBCHTR_Cob">N&deg; OPERACI&Oacute;N</label>
                            </td>
                            <td width="25%">
                                <input id="txtCodigoChequeBCHTR_Cob" class="datGeneBCHTR_Cob datosChequeBCHTR_Cob permiteEdicionBCHTR_Cob" type="text" name="txtCodigoChequeBCHTR_Cob" size="12">
                                <input id="txtNumOperacionBCHTR_Cob" class="datGeneBCHTR_Cob datosTransferenciaBCHTR_Cob permiteEdicionBCHTR_Cob" type="text" name="txtNumOperacionBCHTR_Cob" size="12">
                            </td>
                        </tr>
                        <tr>
                            <td width="15%">MONTO</td>
                            <td width="30%">
                                <input id="txtMontoBCHTR_Cob" class="datGeneBCHTR_Cob permiteEdicionBCHTR_Cob" type="text"  name="txtMontoBCHTR_Cob" size="12" onkeydown="return permiteOnkeyDown(event, 'num');">
                            </td>
                            <td width="15%"><label for="txtBancoEmpresaCtaCteBCHTR_Cob" class="datosTransferenciaBCHTR_Cob">CUENTA</label></td>
                            <td width="25%">
                                <input id="txtIdBancoEmpresaCtaCteBCHTR_Cob" size="2" type="text" name="txtIdBancoEmpresaCtaCteBCHTR_Cob">
                                <input id="txtBancoEmpresaCtaCteBCHTR_Cob" size="20" class="datGeneBCHTR_Cob datosTransferenciaBCHTR_Cob" type="text"  name="txtBancoEmpresaCtaCteBCHTR_Cob">
                            </td>                            
                        </tr>
                        <tr>
                            <td width="15%">MONTO UTILIZADO</td>
                            <td width="30%">
                                <input id="txtMontoUtilizadoBCHTR_Cob" class="datGeneBCHTR_Cob txtLabel" type="text"  name="txtMontoUtilizadoBCHTR_Cob" size="12">
                            </td>
                            <td width="15%">MONTO DISPONIBLE</td>
                            <td width="25%">
                                <input id="txtMontoDisponibleBCHTR_Cob" class="datGeneBCHTR_Cob txtLabel" type="text"  name="txtMontoDisponibleBCHTR_Cob" size="12">
                            </td>                            
                        </tr>
                        <tr>
                            <td width="15%">FECHA EMISI&Oacute;N</td>
                            <td width="30%">
                                <input id="txtFechaEmisionBCHTR_Cob" class="datGeneBCHTR_Cob permiteEdicionBCHTR_Cob" type="text" name="txtFechaEmisionBCHTR_Cob" size="12">
                            </td>
                            <td width="15%">FECHA REGISTRO</td>
                            <td width="25%">
                                <input id="txtFechaRegistroBCHTR_Cob" class="datGeneBCHTR_Cob txtLabel" type="text"  name="txtFechaRegistroBCHTR_Cob" size="12">
                            </td>                            
                        </tr>
                        <tr>
                            <td width="15%">REGISTRADO POR</td>
                            <td width="30%">
                                <input id="txtUsuarioRegistroBCHTR_Cob" class="datGeneBCHTR_Cob txtLabel" type="text" name="txtUsuarioRegistroBCHTR_Cob" size="50">
                            </td>
                            <td width="15%">ESTADO</td>
                            <td width="25%">
                                <input id="txtEstadoChequeBCHTR_Cob" class="datGeneBCHTR_Cob txtLabel" type="text"  name="txtEstadoChequeBCHTR_Cob" size="12">
                            </td> 
                        </tr>
                    </table>
                </div>
            </div>
            <br/>
            <table class="w80 tdCent" cellspacing="3" class="tdDer">
                <tr>
                    <td colspan="4">
                        <button type="button" id="btnRecargarBCHTR_Cob">RECARGAR</button>
                        <security:authorize access="hasAuthority('PERFIL_COB_EDITAR_CHEQUES_TRANSFERENCIAS')">
                             <button type="button" id="btnEditarBCHTR_Cob" name="btnEditarBCHTR_Cob">EDITAR</button>
                             <button type="button" id="btnCancelarBCHTR_Cob" name="btnCancelarBCHTR_Cob">CANCELAR</button>
                             <button type="button" id="btnGuardarBCHTR_Cob" name="btnGuardarBCHTR_Cob">GUARDAR</button>
                             <button type="button" id="btnAnularBCHTR_Cob" name="btnAnularBCHTR_Cob">ANULAR</button>
                        </security:authorize>
                        <button type="button" id="btnRegresarBCHTR_Cob" name="btnRegresarBCHTR_Cob">REGRESAR</button>
                        <input type="hidden" id="idFlujoBCHTR_Cob" value="${flowExecutionUrl}">
                        <input type="hidden" name="txtHidCorrChequeBCHTR_Cob" id="txtHidCorrChequeBCHTR_Cob" />
                        <input type="hidden" name="txtHtipoBusqBCHTR_Cob" id="txtHtipoBusqBCHTR_Cob" value="${tipoBusq}"/>
                        <input type="hidden" name="txtHcodigoBusqBCHTR_Cob" id="txtHcodigoBusqBCHTR_Cob" value="${codigoBusq}"/>
                        <input type="hidden" name="txtHIdTipoDocBusqBCHTR_Cob" id="txtHIdTipoDocBusqBCHTR_Cob" value="${idTipoDocBusq}"/>
                        <input type="hidden" name="txtHIdBancoBusqBCHTR_Cob" id="txtHIdBancoBusqBCHTR_Cob" value="${idBancoBusq}"/>
                        <input type="hidden" name="txtHfechaBusqBCHTR_Cob" id="txtHfechaBusqBCHTR_Cob" value="${fechaBusq}"/>
                        <input type="hidden" name="txtHdniRecaudadorBusqBCHTR_Cob" id="txtHdniRecaudadorBusqBCHTR_Cob" value="${dniRecaudadorBusq}"/>                                        
                        </td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-nuevoBCHTR_Cob"></div>
<div id="dialog-guardarEdicionBCHTR_Cob"></div>
<div id="dialog-anularBCHTR_Cob"></div>
<script type="text/javascript">
    var listasBCHTR = {
        listaBancosEmpresa : ${listaBancosEmpresa},
        listaBancosEmpresaCtaCte:  ${listaBancosEmpresaCtaCte}
    };
    $(document).ready(function () {
        inicializar_cob_buscarChequeTransferencia(${listaBancosEmpresa},${listaTipoChequeTransferencia},${listaBancosEmpresaCtaCte});
        after_ready_cob_buscarChequeTransferencia();
    });
</script>
