<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divConsTicketDepositoRecCTDR_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR TICKET DEP&Oacute;SITO RECAUDADOR</p>
            <div>
                <table class="w95">
                    <thead>
                        <tr>
                            <th class="w35 tdCent"></th>
                            <th class="w35 tdCent"></th>
                            <th class="w20 tdCent"></th>
                            <th class="w10 tdDer"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdOficinaCTDR_Rec">(*)OFICINA</label></td>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdCarsCTDR_Rec">CARS</label></td>
                            <td>&ensp;&ensp;<label for="txtFechaRecaudacionCTDR_Rec">(*)FECHA RECAUDACI&Oacute;N</label></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td class="tdCent">
                                <input type="text" id="txtIdOficinaCTDR_Rec" name="txtIdOficinaCTDR_Rec" size="5" class="tdCent"/>
                                <input type="text" id="txtDescOficinaCTDR_Rec" name="txtDescOficinaCTDR_Rec" size="22" readonly />
                            </td>
                            <td class="tdCent">
                                <input type="text" id="txtIdCarsCTDR_Rec" name="txtIdCarsCTDR_Rec" class="tdCent" size="5">
                                <input type="text" id="txtDescCarsCTDR_Rec" name="txtDescCarsCTDR_Rec" readonly size="22">
                            </td>
                            <td class="tdCent">
                                <input type="text" id="txtFechaRecaudacionCTDR_Rec" name="txtFechaRecaudacionCTDR_Rec" class="tdCent" maxlength="10" placeholder="dd/mm/yyyy"/>
                            </td>
                            <td class="tdIzq">
                                <button type="button" id="btnBuscarCTDR_Rec" class="btnBuscarCTDR_Rec">BUSCAR</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <hr/>
            <div id="mensajeCTDR_Rec" class="mensaje">
                <span class="lbinfo">INDIQUE LOS PAR&Aacute;METROS DE B&Uacute;SQUEDA PARA CONSULTAR TICKET</span>
            </div>
            <hr/>
            <br/>
            <div >
                <table id="listDepositosCTDR_Rec"></table>
                <div id="pListDepositosCTDR_Rec"></div>
            </div>
        </div>
    </div>    
</div>
<script>
    var fechaActual = '${fechaActual.getFecha()}';
    var listasTO = {
        oficinas: ${listaOficinasRecaudacion}
    };
    $().ready(function () {
        inicializar_rec_consTicketDepositoRecaudador();        
    });
</script>