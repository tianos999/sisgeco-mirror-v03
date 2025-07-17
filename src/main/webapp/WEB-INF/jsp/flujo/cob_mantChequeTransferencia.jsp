<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divMantChequeTransferenciaMChT_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CHEQUES Y TRANSFERENCIAS</p>
            <div class="tdCent h25px">
                Por: &ensp;&ensp;&ensp;
                <input type="radio" id="radCodigoGeneradoMChT_Cob" name="radOpcBusquedaMChT_Cob" value="1"/><label for="radCodigoGeneradoMChT_Cob">C&oacute;digo Generado</label>&ensp;&ensp;&ensp;
                <input type="radio" id="radOtrosParametrosMChT_Cob" name="radOpcBusquedaMChT_Cob" value="2"/><label for="radOtrosParametrosMChT_Cob">Otros Par&aacute;metros</label>
            </div>
            <div>
                <table>
                    <tr>
                        <td class="tdCent">
                            <div id="divCompCodGeneradoMChT_Cob" class="divComponentesMChT_Cob tdCent">
                                <label for="txtCodigoGeneradoMChT_Cob">C&oacute;digo: </label>&ensp;
                                <input type="text" id="txtCodigoGeneradoMChT_Cob" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" class="tdCent textUpper" name="txtCodigoGeneradoMChT_Cob" size="25"/>
                            </div>
                            <div id="divCompOtrosParametrosMChT_Cob" class="divComponentesMChT_Cob">
                                <table>
                                    <tr>
                                        <td class="tdIzq">&ensp;&ensp;&ensp;&ensp;<label for="txtIdTipoChequeMChT_Cob">(*) Tipo</label></td>                            
                                        <td class="tdIzq">&ensp;&ensp;&ensp;&ensp;<label for="txtIdBancoMChT_Cob">Banco</label></td>
                                        <td class="tdIzq">&ensp;&ensp;&ensp;&ensp;<label for="txtFechaRegistroMChT_Cob">(*) Fecha Registro</label></td>
                                        <td class="tdIzq">&ensp;&ensp;&ensp;&ensp;<label for="txtFechaRegistroMChT_Cob">Dni Recaudador</label></td>
                                    </tr>
                                    <tr>
                                        <td class="tdCent">
                                            <input type="text" name="txtIdTipoChequeMChT_Cob" id="txtIdTipoChequeMChT_Cob" size="3" maxlength="5" class="tdCent"/>
                                            <input type="text" name="txtDescTipoChequeMChT_Cob" id="txtDescTipoChequeMChT_Cob" size="20" readonly="true"/>
                                        </td>
                                        <td class="tdCent">
                                            &ensp;&ensp;<input type="text" name="txtIdBancoMChT_Cob" id="txtIdBancoMChT_Cob" size="3" maxlength="10" class="tdCent"/>
                                            <input type="text" name="txtDescBancoMChT_Cob" id="txtDescBancoMChT_Cob" size="20" readonly="true"/>
                                        </td>
                                        <td class="tdCent">
                                            &ensp;&ensp;<input id="txtFechaRegistroMChT_Cob" class="tdCent" type="text" name="txtFechaRegistroMChT_Cob" size="17" placeholder="dd/mm/yyyy"/>
                                        </td>
                                        <td class="tdCent">
                                            &ensp;&ensp;<input id="txtDniRecaudadorMChT_Cob" class="tdCent" type="text" name="txtDniRecaudadorMChT_Cob" size="17" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8"/>
                                        </td>
                                    </tr>
                                </table>                                    
                            </div>
                        </td>
                        <td rowspan="2" class="tdBot">&ensp;&ensp;<button type="button" id="btnBuscarMChT_Cob" name="btnBuscarMChT_Cob">BUSCAR</button></td>
                    </tr>
                </table>
            </div>
            <hr/>
            <div id="mensajeMChT_Cob" class="mensaje">
                <span class="lbinfo">INDIQUE LOS PAR&Aacute;METROS DE B&Uacute;SQUEDA PARA BUSCAR CHEQUES Y/O TRANSFERENCIAS</span>
            </div>
            <hr/>
            <br/>
            <div >
                <table id="tbChequesTransfMChT_Cob">
                </table>
                <div id="pTbChequesTransfMChT_Cob"></div>
            </div>
            <br/>
            <security:authorize access="hasAuthority('PERFIL_COB_REGISTRO_CHEQUES_TRANSFERENCIAS')">
                <div>
                    <button type="button" id="btnNuevoMChT_Cob" name="btnNuevoMChT_Cob">NUEVO</button>
                </div>
            </security:authorize>
        </div>
    </div>    
</div>
<div id="dialogNuevoMChT_Cob">
    <center>
        <div id="divFormInicioMChT_Cob">
            <div class="mensaje"><span id="mensajeFIMChT_Cob" class="lbinfo">SELECCIONE EL TIPO DE PAGO A REGISTRAR</span></div><br/>
            <label for="txtIdTipoChequeNMChT_Cob">TIPO</label>&ensp;
            <input type="text" name="txtIdTipoChequeNMChT_Cob" id="txtIdTipoChequeNMChT_Cob" size="3" maxlength="5" class="tdCent"/>
            <input type="text" name="txtDescTipoChequeNMChT_Cob" id="txtDescTipoChequeNMChT_Cob" size="25" readonly="true"/>
        </div>
    </center>
</div>
<input type="hidden" id="idFlujoMChT_Cob" name="idFlujoMChT_Cob" value="${flowExecutionUrl}">
<input type="hidden" name="txtHtipoBusqMChT_Cob" id="txtHtipoBusqMChT_Cob" value="${tipoBusq}"/>
<input type="hidden" name="txtHcodigoBusqMChT_Cob" id="txtHcodigoBusqMChT_Cob" value="${codigoBusq}"/>
<input type="hidden" name="txtHIdTipoDocBusqMChT_Cob" id="txtHIdTipoDocBusqMChT_Cob" value="${idTipoDocBusq}"/>
<input type="hidden" name="txtHIdBancoBusqMChT_Cob" id="txtHIdBancoBusqMChT_Cob" value="${idBancoBusq}"/>
<input type="hidden" name="txtHfechaBusqMChT_Cob" id="txtHfechaBusqMChT_Cob" value="${fechaBusq}"/>
<input type="hidden" name="txtHdniRecaudadorBusqMChT_Cob" id="txtHdniRecaudadorBusqMChT_Cob" value="${dniRecaudadorBusq}"/>                                        
<script type="text/javascript">
    var listasTOMChT = {
        listaTipoChequeTransferencia: ${listaTipoChequeTransferencia},
        listaBancosEmpresa: ${listaBancosEmpresa}
    };
    var fechaActual = '${fechaActual.getFecha()}';
    $().ready(function () {
        inicializar_cob_mantChequesTransferencias();        
    });
</script>