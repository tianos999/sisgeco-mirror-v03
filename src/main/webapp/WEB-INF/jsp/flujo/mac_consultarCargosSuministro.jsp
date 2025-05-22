<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divConsultarCargosSuministroCCPS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR CARGOS POR SUMINISTRO</p>
            <div>
                <table class="w85">
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w25"></th>
                            <th class="w35"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtNumInscripcionCCPS_Mac">(*) Suministro</label></td>                            
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdEstadoCargoCCPS_Mac">(*) Estado Cargo</label></td>
                            <td>&ensp;&ensp;&ensp;&ensp;<label for="txtIdConceptoCCPS_Mac">Concepto</label></td>
                            <td>&ensp;<label for="chkAnuladosCCPS_Mac">Anulados</label></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td class="tdCent">
                                <input type="text" id="txtNumInscripcionCCPS_Mac" name="txtNumInscripcionCCPS_Mac" size="18" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. [F3]" maxlength="9" />
                            </td>
                            <td class="tdCent">
                                <input type="text" id="txtIdEstadoCargoCCPS_Mac" name="txtIdEstadoCargoCCPS_Mac" size="3" class="tdCent"/>
                                <input type="text" id="txtDescCargoCCPS_Mac" name="txtDescCargoCCPS_Mac" size="12" readonly disabled/>
                            </td>
                            <td class="tdCent">
                                <input type="text" id="txtIdConceptoCCPS_Mac" name="txtIdConceptoCCPS_Mac" size="3" class="tdCent"/>
                                <input type="text" id="txtDescConceptoCCPS_Mac" name="txtDescConceptoCCPS_Mac" size="20" readonly disabled/>
                            </td>                            
                            <td class="tdCent">
                                <input type="checkbox" id="chkAnuladosCCPS_Mac" name="chkAnuladosCCPS_Mac"/>
                            </td>                            
                            <td><button type="button" id="btnBuscarCCPS_Mac" name="btnBuscarCCPS_Mac">BUSCAR</button></td>
                        </tr>
                </table>
            </div>
            <hr/>
            <div id="mensajeCCPS_Mac" class="mensaje">
                <span class="lbinfo">INDIQUE LOS PAR&Aacute;METROS DE B&Uacute;SQUEDA PARA CONSULTAR CARGOS POR SUMINISTRO</span>
            </div>
            <hr/>
            <br/>
            <div >
                <table id="tbCargosSuministroCCPS_Mac">
                </table>
                <div id="pTbCargosSuministroCCPS_Mac"></div>
            </div>
        </div>
    </div>    
</div>
<script type="text/javascript">
    var listasTO = {
        listaEstados: ${listaEstadosCargo},
        listaConceptos: ${listaConceptos}
    };
    $().ready(function () {
        inicializar_mac_consultarCargosSuministro();        
    });
</script>