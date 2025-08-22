<%-- 
    Document   : mac_registrarActaExtrajudicial
    Created on : 03/01/2014, 10:48:08 AM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divPadreRAE_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO ACTA EXTRAJUDICIAL</p> 
            <div>
                <table class="w100">

                    <tr>                        
                        <td colspan="3" class="tdCent">
                            N&deg; DE RECLAMO&nbsp;&nbsp;&nbsp;
                            <input type="text" id="txtNroReclamoRAE_Mac" maxlength="10" class="tdCent" size="32" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQUEDA AVANZADA CON F3"/>
                            &nbsp;&nbsp;&nbsp;<button type="button" id="btnBuscarRAE_Mac">BUSCAR</button>
                        </td>                        
                    </tr>
                </table>
            </div>
            <hr/>
            <div id="msjRAE_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE RECLAMO</span>
            </div>
            <hr/>
            <center>

                <table class="w90" cellspacing="3" id="tabLabelRAE_Mac">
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
                            <td>N&uacute;m Reclamo</td>
                            <td><label id="lblNumReclamoRAE_Mac" class="txtLabel textRAE_Mac"></label></td>
                            <td>N&uacute;m Negociacion</td>
                            <td><label id="lblNumNegociacionAE_Mac" class="txtLabel textRAE_Mac"></label></td>
                            <td>N&uacute;m Apelacion</td>
                            <td><label id="lblNumApelacionRAE_Mac" class="txtLabel textRAE_Mac"></label></td>                            
                            <td></td>
                        </tr>
                        <tr>
                            <td>Estado Reclamo</td>
                            <td><label id="lblEstadoReclamoRAE_Mac" class="txtLabel textRAE_Mac"></label></td>
                            <td>Suministro</td>
                            <td><label id="lblNumInscripcionRAE_Mac" class="txtLabel textRAE_Mac"></label></td>
                            <!--<td>Resol. Impugnada</td>
                            <td><label id="lblResImpugRAE_Mac" class="txtLabel textRAE_Mac"></label></td>-->
                            <td>Fec. Reclamo</td>
                            <td><label id="lblFechaReclamoRAE_Mac" class="txtLabel textRAE_Mac"></label></td>
                            <td>&nbsp;</td>
                            <td>&nbsp;</td>
                        </tr>
                        <tr>
                            <td>Solicitante</td>
                            <td colspan="3">
                                <label id="lblSolicitanteRAE_Mac" class="txtLabel textRAE_Mac"></label>
                            </td>
                            <td>Tipo Solicitante</td>
                            <td><label id="lblTitularRepresentanteSA_Mac" class="txtLabel textRAE_Mac"></label></td>
                            <td>&nbsp;</td>
                            <td>&nbsp;</td>
                        </tr>
                        <tr>
                            <td>Tipo Problema</td>
                            <td colspan="5">
                                <label id="lblTipoProblemaRAE_Mac" class="txtLabel  textUpper textRAE_Mac"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Fundamento Reclamo</td>
                            <td colspan="5">
                                <label id="lblFundamentoReclamoRAE_Mac" class="txtLabel  textUpper textRAE_Mac"></label>
                            </td>
                        </tr>                        
                    </tbody>
                </table>

            </center>
            <br/>
            <hr/>
            <br/>
            <div id="rdoAcuerdoDesistimientoRAE_Mac" style="float: center;width: 40%;border: 1px #BBB solid;border-radius: 8px;padding: 3px;text-align: center;margin:0 60px 0 30px;" class="tdIzq">
                <input type="radio" name="rdoAcuerdoDesistimientoRAE_Mac" id="rdoAcuerdoRAE_Mac" checked="true" disabled="true" class = "clRadioRAE_Mac"/>
                <label for="rdoAcuerdoRAE_Mac"> ACUERDO</label>
                <input type="radio" name="rdoAcuerdoDesistimientoRAE_Mac" id="rdoDesistimientoRAE_Mac" disabled="true" class = "clRadioRAE_Mac clRadioDesistimientoRAE_Mac"/> 
                <label for="rdoDesistimientoRAE_Mac" class="clRadioDesistimientoRAE_Mac"> DESISTIMIENTO</label>                
            </div>
            <br/>
            <div id="tabsRAE_Mac" class="h380px w95">
                <ul>
                    <li><a id="tAcuerdoRAE_Mac" href="#tabAcuerdoRAE_Mac">Acuerdo</a></li>
                    <li><a id="tDesistimientoRAE_Mac" href="#tabDesistimientoRAE_Mac">Desistimiento</a></li>
                </ul>
                <div id="tabAcuerdoRAE_Mac">
                    <table class="w70">
                        <tr>
                            <td>ACUERDAN:</td>
                        </tr>
                        <tr><td></td></tr>
                        <tr>
                            <td>PRIMERO:</td>
                        </tr>
                        <tr><td>La EPS SEDACUSCO S.A.</td></tr>                
                        <tr>                    
                            <td colspan="4">
                                <textarea id="txtArticuloPrimeroRAE_Mac" cols="120" rows="4" class="textUpper textRAE_Mac"></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td>SEGUNDO:</td>
                        </tr>
                        <tr>                    
                            <td colspan="4" >
                                <textarea id="txtArticuloSegundoRAE_Mac" cols="120" rows="3" class="textUpper textRAE_Mac" disabled></textarea>
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="tabDesistimientoRAE_Mac">
                    <div align="left">
                        <input type="checkbox" name="chkRepresentanteRAE_Mac" id="chkRepresentanteRAE_Mac" disabled="true"/>
                        <label for="chkRepresentanteRAE_Mac"> Representante</label>
                    </div>                        
                    <br/>
                    <div id="divDatosRepresentanteRAE_Mac" class="tdCent">
                        <table class="w100" cellspacing="5" >
                            <thead>
                                <tr><th class="w15"></th><th class="w25"></th><th class="w15"></th><th class="w25"></th><th class="w15"></th></tr>               
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="tdIzq">(*)TIPO DOC.</td>
                                    <td class="tdIzq">
                                        <input type="text" id="txtIdTipoDocReprRAE_Mac" name="txtIdTipoDocReprRAE_Mac" class="w25 tdCent textUpper clDocCliReprRAE_Mac tdCent" tabindex="1" >
                                        <input type="text" id="txtDescTipoDocReprRAE_Mac" name="txtDescTipoDocReprRAE_Mac"  class="w65 textUpper clDocCliReprRAE_Mac " readonly tabindex="2">
                                    </td>
                                    <td class="tdIzq">(*)N&Uacute;MERO DE DOC.</td>
                                    <td ><input type="text" id="txtDocReprRAE_Mac" name="txtDocReprRAE_Mac" class="w100 tdCent clDocCliReprRAE_Mac " onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" tabindex="3" ></td>
                                    <td class="tdCent "><button type="button" id="btnBuscarClienteReprRAE_Mac" name="btnBuscarClienteReprRAE_Mac" tabindex="4" disabled="true">BUSCAR</button></td>
                                </tr>
                                <tr class="trPersonaReprRAE_Mac">
                                    <td class="tdIzq">(*)NOMBRES</td>
                                    <td class="tdIzq" colspan="3"><input type="text" id="txtNombresReprRAE_Mac" name="txtNombresReprRAE_Mac" maxlength="80" class="w100 textUpper clDatCliReprRAE_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="5"></td>                
                                    <td></td>
                                </tr>
                                <tr class="trPersonaReprRAE_Mac">                
                                    <td class="tdIzq">(*)AP. PATERNO</td>
                                    <td class="tdIzq"><input type="text" id="txtApePatReprRAE_Mac" name="txtApePatReprRAE_Mac" maxlength="30" class="w95 textUpper clDatCliReprRAE_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="6"></td>
                                    <td class="tdIzq">(*)AP. MATERNO</td>
                                    <td class="tdIzq"><input type="text" id="txtApeMatReprRAE_Mac" name="txtApeMatReprRAE_Mac" maxlength="30" class="w100 textUpper clDatCliReprRAE_Mac" onkeypress="return permiteOnkeyPress(event, 'num_car')" tabindex="7"></td>
                                    <td></td>
                                </tr>    
                                <!--
                                <tr>
                                    <td class="tdIzq">TEL&Eacute;FONO CELULAR</td>
                                    <td class="tdIzq"><input type="text" id="txtTelCellReprRAE_Mac" name="txtTelCellReprRAE_Mac" maxlength="10" class="w95 clDatCliReprRAE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="10" ></td>
                                    <td class="tdIzq">TEL&Eacute;FONO FIJO</td>
                                    <td class="tdIzq"><input type="text" id="txtTelFijoReprRAE_Mac" name="txtTelFijoReprRAE_Mac" maxlength="10" class="w100 clDatCliReprRAE_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="11"></td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">EMAIL</td>
                                    <td class="tdIzq"><input type="text" id="txtEmailReprRAE_Mac" name="txtEmailReprRAE_Mac" maxlength="100" class="w95 clDatCliReprRAE_Mac" tabindex="12" /></td>
                                    <td class="tdIzq"><label id="lblMsjeEmailReprRAE_Mac" class="lbFracaso"></label></td>
                                </tr>
                                -->
                            </tbody>
                        </table>
                    </div>
                    <br/>
                    <div id="divCartaDesistimientoRAE_Mac" contenteditable="true" readonly="true" style="border-width: 1px; border-style: solid; line-height: 1.3; font-size: 8pt; height: auto; text-align : justify; padding: 30px 30px 30px 30px;"></div>                    
                    <br/>
                    <!--<input type="checkbox" name="chkEditarDesistimientoRAE_Mac" id="chkEditarDesistimientoRAE_Mac"/>-->
                </div>
            </div>            
            <br/>
            <table id="listReFacRAE_Mac"></table>
            <div id="plistReFacRAE_Mac"></div>                      
            <br/>

            <button type="button" id="btnGuardarRAE_Mac" disabled="">GUARDAR</button>
            <button type="button" id="btnImprimirActaExtrajudicialRAE_Mac" disabled="">IMPRIMIR ACTA</button>            
            <input type="hidden" id="hddIdCorrActaExtrajudicialRAE_Mac"/>            
            <input type="hidden" id="hddIdProvinciaRAE_Mac"/>            
            <input type="hidden" id="hddIdDistritoRAE_Mac"/>
            <input type="hidden" id="hddNombreRepresentanteRAE_Mac"/>
            <input type="hidden" id="hddIdRepresentanteRAE_Mac"/>
            <input type="hidden" id="hddIdTipoDocumentoRepresentante"/>
            <br/><br/>
        </div>        
    </div>
</div>
<div id="dialog-ConfirmaGuardarRAE_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N">       
</div>
<input type="hidden" id="hddNroReclamoRAE_Mac" />
<script type="text/javascript">
    var paramDesistimiento=${paramDesistimiento};
    inicializar_mac_registrarActaExtrajudicial(${listaTipoDocSolicitante});
</script>

