<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divChequeDevolucion_Tes">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">BUSCAR SOLICITUD DE DEVOLUCION POR CHEQUE</p>
            
            <hr/>
            <div id="mensajeChDev_Tes" class="mensaje">
                <span class="lbinfo">INDIQUE LOS PAR&Aacute;METROS DE B&Uacute;SQUEDA PARA BUSCAR CHEQUES DE DEVOLUCION</span>
            </div>
            <hr/>
            <br>
            <div class="tdCent h25px">
                Buscar por: &ensp;&ensp;&ensp;
                <input type="radio" id="radNumSolicitudChDev_Tes" name="radOpcBusquedaChDev_Tes" value="1"/><label for="radNumSolicitudChDev_Tes">N&uacute;mero solicitud</label>&ensp;&ensp;&ensp;
                <input type="radio" id="radCodigoGeneradoChDev_Tes" name="radOpcBusquedaChDev_Tes" value="2"/><label for="radCodigoGeneradoChDev_Tes">C&oacute;digo Generado</label>&ensp;&ensp;&ensp;
                <input type="radio" id="radOtrosParametrosChDev_Tes" name="radOpcBusquedaChDev_Tes" value="3"/><label for="radOtrosParametrosChDev_Tes">Otros Par&aacute;metros</label>
            </div>
            <div>
                <table>
                    <tr>
                        <td class="tdCent">
                            <div id="divCompNumSolicitudChDev_Tes" class="divComponentesChDev_Tes tdCent">
                                <label for="txtNumSolicitudChDev_Tes">N&uacute;mero solicitud: </label>&ensp;
                                <input type="text" id="txtNumSolicitudChDev_Tes" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" class="tdCent textUpper" name="txtNumSolicitudChDev_Tes" size="25"/>
                            </div>
                            <div id="divCompCodGeneradoChDev_Tes" class="divComponentesChDev_Tes tdCent">
                                <label for="txtCodigoGeneradoChDev_Tes">C&oacute;digo: </label>&ensp;
                                <input type="text" id="txtCodigoGeneradoChDev_Tes" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" class="tdCent textUpper" name="txtCodigoGeneradoChDev_Tes" size="25"/>
                            </div>
                            <div id="divCompOtrosParametrosChDev_Tes" class="divComponentesChDev_Tes">
                                <table>
                                    <tr>
                                        <td class="tdIzq">&ensp;&ensp;&ensp;&ensp;<label for="txtIdBancoChDev_Tes">Banco</label></td>
                                        <td class="tdIzq">&ensp;&ensp;&ensp;&ensp;<label for="txtFechaRegistroChDev_Tes">(*) Fecha Registro</label></td>
                                        <td class="tdIzq">&ensp;&ensp;&ensp;&ensp;<label for="txtFechaRegistroChDev_Tes">Dni Recaudador</label></td>
                                    </tr>
                                    <tr>
                                        <td class="tdCent">
                                            &ensp;&ensp;<input type="text" name="txtIdBancoChDev_Tes" id="txtIdBancoChDev_Tes" size="3" maxlength="10" class="tdCent"/>
                                            <input type="text" name="txtDescBancoChDev_Tes" id="txtDescBancoChDev_Tes" size="20" readonly="true"/>
                                        </td>
                                        <td class="tdCent">
                                            &ensp;&ensp;<input id="txtFechaRegistroChDev_Tes" class="tdCent" type="text" name="txtFechaRegistroChDev_Tes" size="17" placeholder="dd/mm/yyyy"/>
                                        </td>
                                        <td class="tdCent">
                                            &ensp;&ensp;<input id="txtDniRecaudadorChDev_Tes" class="tdCent" type="text" name="txtDniRecaudadorChDev_Tes" size="17" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8"/>
                                        </td>
                                    </tr>
                                </table>                                    
                            </div>
                        </td>
                        <td rowspan="2" class="tdBot">&ensp;&ensp;<button type="button" id="btnBuscarChequeChDev_Tes" name="btnBuscarChequeChDev_Tes">BUSCAR</button></td>
                    </tr>
                </table>
            </div>
            
            <br/>
            <div >
                <table id="tbChequesTransfChDev_Tes">
                </table>
                <div id="pTbChequesTransfChDev_Tes"></div>
            </div>
            <br/>
            <security:authorize access="hasAuthority('PERFIL_TES_REGISTRAR_CHEQUE_PARA DEVOLUCION')">
                <div>
                    <button type="button" id="btnNuevoChDev_Tes" name="btnNuevoChDev_Tes">NUEVO</button>
                </div>
            </security:authorize>
            
            <div id="divCompRegistroChequeChDev_Tes">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR CHEQUE DE DEVOLUCION</p>
                <hr/>
                <div id="mensajeRegChDev_Tes" class="mensaje">
                    <span class="lbinfo">INGRESE EL NUMERO DE SOLICITUD DE DEVOLUCION</span>
                </div>                            
                <hr/>
                <br/>
                <label for="txtNumSolicitudRegChDev_Tes">N&uacute;mero solicitud: </label>&ensp;
                <input type="text" id="txtNumSolicitudRegChDev_Tes" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent textUpper" name="txtNumSolicitudRegChDev_Tes" size="25"/>
                &ensp;&ensp;
                <button type="button" id="btnBuscarNumSolicitudChDev_Tes" name="btnBuscarNumSolicitudChDev_Tes">BUSCAR</button>
                <br/><br/>
                <div id="divDatosSolicitudDevolucionChDev_Tes">
                    <table class="w95">
                        <thead>
                            <tr>
                                <th class="w15"></th>
                                <th class="w15"></th>
                                <th class="w15"></th>
                                <th class="w15"></th>
                                <th class="w15"></th>
                                <th class="w15"></th> 
                            </tr>
                        </thead>
                        <tbody> 
                            <tr>
                                <td  class="tdIzq">N° Solicitud</td>
                                <td>
                                    <label id="lblNumInscripcion2CC_Mac" class="txtLabel"></label>                                 
                                </td>
                                <td  class="tdIzq">Fecha Solicitud</td>
                                <td>
                                    <label id="lblNumInscripcion2CC_Mac" class="txtLabel"></label>                                 
                                </td>
                                <td  class="tdIzq">Suministro</td>
                                <td>
                                    <label id="lblNumInscripcion2CC_Mac" class="txtLabel"></label>                                 
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <br/>
                <hr>
                <br/>
                <table>
                    <tr>
                        <td class="tdIzq">                            
                            Banco
                            <input type="text" name="txtIdBancoRegChDev_Tes" id="txtIdBancoRegChDev_Tes" size="3" maxlength="10" class="tdCent"/>
                            <input type="text" name="txtDescBancoRegChDev_Tes" id="txtDescBancoRegChDev_Tes" size="20" readonly="true"/>                            
                        </td>                        
                    </tr>
                    <tr>                        
                        <td class="tdCent">
                            Fecha Emision
                            <input id="txtFechaEmisionChDev_Tes" class="tdCent" type="text" name="txtFechaEmisionChDev_Tes" size="17" placeholder="dd/mm/yyyy"/>
                        </td>                        
                    </tr>
                    <tr>
                        <td>
                            Observaciones
                            <textarea id="txtObsevacionesChDev_Tes" name="txtObsevacionesChDev_Tes"></textarea>
                        </td>
                    </tr>
                    <tr><td><br/></td></tr>
                    <tr>
                        <td>
                            <button type="button" id="btnRegistrarChequeChDev_Tes" name="btnRegistrarChequeChDev_Tes">REGISTRAR</button>
                        </td>
                    </tr>
                </table>
                
            </div>
        </div>
    </div>    
</div>
<!--<div id="dialogNuevoChDev_Tes">
    <center>
        <div id="divFormInicioChDev_Tes">
            <div class="mensaje"><span id="mensajeFIChDev_Tes" class="lbinfo">SELECCIONE EL TIPO DE PAGO A REGISTRAR</span></div><br/>
            <label for="txtIdTipoChequeNChDev_Tes">TIPO</label>&ensp;
            <input type="text" name="txtIdTipoChequeNChDev_Tes" id="txtIdTipoChequeNChDev_Tes" size="3" maxlength="5" class="tdCent"/>
            <input type="text" name="txtDescTipoChequeNChDev_Tes" id="txtDescTipoChequeNChDev_Tes" size="25" readonly="true"/>
        </div>
    </center>
</div>-->
<input type="hidden" id="idFlujoChDev_Tes" name="idFlujoChDev_Tes" value="${flowExecutionUrl}">
<input type="hidden" name="txtHtipoBusqChDev_Tes" id="txtHtipoBusqChDev_Tes" value="${tipoBusq}"/>
<input type="hidden" name="txtHcodigoBusqChDev_Tes" id="txtHcodigoBusqChDev_Tes" value="${codigoBusq}"/>
<input type="hidden" name="txtHIdTipoDocBusqChDev_Tes" id="txtHIdTipoDocBusqChDev_Tes" value="${idTipoDocBusq}"/>
<input type="hidden" name="txtHIdBancoBusqChDev_Tes" id="txtHIdBancoBusqChDev_Tes" value="${idBancoBusq}"/>
<input type="hidden" name="txtHfechaBusqChDev_Tes" id="txtHfechaBusqChDev_Tes" value="${fechaBusq}"/>
<input type="hidden" name="txtHdniRecaudadorBusqChDev_Tes" id="txtHdniRecaudadorBusqChDev_Tes" value="${dniRecaudadorBusq}"/>                                        
<script type="text/javascript">
    
        
    var listaBancosEmpresa = ${listaBancosEmpresa};
    var fechaActual = '${fechaActual.getFecha()}';
    $().ready(function () {
        inicializar_tes_devolucionCheque();        
    });
</script>