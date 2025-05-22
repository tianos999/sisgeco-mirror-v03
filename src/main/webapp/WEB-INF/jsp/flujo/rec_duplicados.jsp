<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div id="ofin_duplicados_rec">
<div class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">DOCUMENTOS DUPLICADOS</p>                        
        <hr><div id="msjDuplicados_Rec" class="mensaje "><span class="lbinfo">SELECCIONE EL DOCUMENTO DE PAGO A DUPLICAR</span></div><hr>
        <br/>               
        <div class="w100 tdCent">
            <table class="w100 tdCent" >
                <thead>
                <th class="w50"></th>
                <th class="w50"></th>
                </thead>
                <tbody>
                    <tr>
                        <td align="center" style="vertical-align: top;">
                            <table id="listDuplicados_Rec">
                                <thead>
                                    <tr>
                                        <th>id</th>
                                        <th>duplicado</th>                                            
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr><td>1</td>                                            
                                        <td>
                                            <input type='radio' id='radTicketDUP_Rec' name='radDuplicados_Rec' value="1" /><label class="w95">TICKET</label>
                                        </td>                                            
                                    </tr>
                                    <tr><td>2</td>                                            
                                        <td>
                                            <input type='radio' id='radCierreCajeroDUP_Rec' name='radDuplicados_Rec' value="2" /><label class="w95">CIERRE DIARIO CAJERO</label>
                                        </td>                                            
                                    </tr>
                                    <tr><td>3</td>                                            
                                        <td>
                                            <input type='radio' id='radCierreOficinaDUP_Rec' name='radDuplicados_Rec' value="3" /><label class="w95">CIERRE DIARIO OFICINA</label>
                                        </td>                                            
                                    </tr>
                                    <tr><td>4</td>                                            
                                        <td>
                                            <input type='radio' id='radPlanillaDepositoDUP_Rec' name='radDuplicados_Rec' value="4" /><label class="w95">PLANILLA DEP&Oacute;SITO CAJERO</label>
                                        </td>                                            
                                    </tr>
                                    <tr><td>5</td>                                            
                                        <td>
                                            <input type='radio' id='radPlanillaRemitoDUP_Rec' name='radDuplicados_Rec' value="5" /><label class="w95">PLANILLA REMITO SUPERVISOR</label>
                                        </td>                                            
                                    <tr><td>6</td>                                            
                                        <td>
                                            <input type='radio' id='radComprobanteVoucherDUP_Rec' name='radDuplicados_Rec' value="6" /><label class="w95">COMPROBANTE VOUCHER DEP&Oacute;SITO</label>
                                        </td>                                            
                                    </tr>
                                </tbody>
                            </table>
                        </td>
                        <td class="tdTop">
                            <div id="divTicket" class="divReporteRecDuplicados tdCent"> 
                                <strong> N&Uacute;MERO DE TICKET</strong> &nbsp;
                                <input type="text" id="txtNumTicketDUP_Rec" name="txtNumTicketDUP_Rec" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="15"/>
                                <input type="checkbox" id="chkPorTicketeraDUP_Rec" checked="true"/><label for="chkPorTicketeraDUP_Rec">POR TICKETERA</label>
                            </div>
                            <div id="div_RepRecDuplicados" class="divReporteRecDuplicados w100" >
                                <table class="tdCent w100">
                                    <tr>
                                        <td class="tdIzq"><label for="txt_fechaInicioDUP_Rec" class="lblBold">(*)FECHA</label></td>
                                        <td class="tdIzq">
                                                <input type="text" id="txt_fechaInicioDUP_Rec"  name="txt_fechaInicioDUP_Rec" class="tdCent" placeholder="dd/mm/yyyy"/>
                                            
                                        </td>
                                    </tr>
                                    <tr>
                                        <td class="tdIzq"><label for="txt_DniRecaudadorDUP_Rec" class="lblBold">(*)DNI RECAUDADOR</label></td>
                                        <td class="tdIzq">
                                            <input type="text" id="txt_DniRecaudadorDUP_Rec"  name="txt_DniRecaudadorDUP_Rec" class="tdCent" maxlength="8" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                        </td>
                                    </tr>

                                </table>
                            </div>
                            <div id="divCierreOficinaDUP_Rec" class="divReporteRecDuplicados">
                                <table class="w100">
                                    <tr>
                                        <td class="w40 tdIzq"><label for="txtFechaDUP_CORec" class="lblBold">(*) FECHA</label></td>
                                        <td class="w60 tdIzq"><input type="text" id="txtFechaDUP_CORec" name="txtFechaDUP_CORec" class="tdCent" placeholder="dd/mm/yyyy"/></td>
                                    </tr>                                    
                                    <tr>
                                        <td class="w40 tdIzq"><label for="txtIdOficinaDUP_CORec" class="lblBold">(*) OFICINA RECAUDACI&Oacute;N</label></td>
                                        <td class="w60 tdIzq">
                                            <input type="text"  id="txtIdOficinaDUP_CORec" name="txtIdOficinaDUP_CORec" size="5" class="tdCent"/>
                                            <input type="text"  id="txtDescOficinaDUP_CORec" name="txtDescOficinaDUP_CORec" size="22" readonly />
                                        </td>
                                    </tr>                                    
                                </table>
                            </div>
                            <div id="divPlanillaDepositoDUP_Rec" class="divReporteRecDuplicados">
                                <table class="w100">
                                    <tr>
                                        <td class="w40 tdIzq"><label for="txtTicketDepositoDUP_PDRec" class="lblBold">(*) TICKET DEP&Oacute;SITO</label></td>
                                        <td class="w60 tdIzq"><input type="text" id="txtTicketDepositoDUP_PDRec" name="txtTicketDepositoDUP_PDRec" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                                    </tr>                                    
                                    <tr>
                                        <td class="w40 tdIzq"><label for="txtDniRecaudadorDUP_PDRec" class="lblBold">(*) DNI RECAUDADOR</label></td>
                                        <td class="w60 tdIzq"><input type="text" id="txtDniRecaudadorDUP_PDRec" name="txtDniRecaudadorDUP_PDRec" class="tdCent" maxlength="8" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                                    </tr>                                    
                                </table>
                            </div>
                            <div id="divPlanillaRemitoDUP_Rec" class="divReporteRecDuplicados">
                                <table class="w100">
                                    <tr>
                                        <td class="w40 tdIzq"><label for="txtTicketDepositoDUP_PRRec" class="lblBold">(*) TICKET DEP&Oacute;SITO</label></td>
                                        <td class="w60 tdIzq"><input type="text" id="txtTicketDepositoDUP_PRRec" name="txtTicketDepositoDUP_PRRec" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');"/></td>
                                    </tr>                                    
                                    <tr>
                                        <td class="w40 tdIzq"><label for="txtIdOficinaDUP_PRRec" class="lblBold">(*) OFICINA RECAUDACI&Oacute;N</label></td>
                                        <td class="w60 tdIzq">
                                            <input type="text"  id="txtIdOficinaDUP_PRRec" name="txtIdOficinaDUP_PRRec" size="5" class="tdCent"/>
                                            <input type="text"  id="txtDescOficinaDUP_PRRec" name="txtDescOficinaDUP_PRRec" size="22" readonly />
                                        </td>
                                    </tr>                                    
                                </table>
                            </div>
                            <br>
                            <div class="tdCent">
                                <button type="button" id="btnImprimirDUP_Rec" name="btnImprimirDUP_Rec" >IMPRIMIR DUPLICADO</button> 
                                <input type="hidden" id="hddOpcionDUP_Rec" name="hddOpcionDUP_Rec" />
                            </div>
                        </td>    
                    </tr>                    
                </tbody>
            </table>

        </div>
        </br>                
    </div>
</div>
</div>
<script type="text/javascript">   
    var listasTO = {
        oficinasRecaudacion: ${listaOficinasRecaudacion}
    };
    inicializar_rec_duplicados();            
    $(document).ready(function () {
        after_ready_rec_duplicados('${fechaActual.getFecha()}');
    });
            
</script>