<%-- 
    Document   : mac_liquidarDespachoAgua
    Created on : Feb 19, 2014, 11:40:24 AM
    Author     : christian
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divPadreLDA_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LIQUIDAR DESPACHO DE AGUA</p>
            <div class="tdCent h30px">
                <label for="txtIdPozoDespachoLDA_Mac">ESTACI&Oacute;N DESPACHO</label>
                <input  type="text" id="txtIdPozoDespachoLDA_Mac" name="txtIdPozoDespachoLDA_Mac" size="5" class="tdCent" />
                <input  type="text" id="txtDescPozoDespachoLDA_Mac" name="txtDescPozoDespachoLDA_Mac" size="35" class="tdCent" disabled/>
                <button  type="button" id="btnBuscarLDA_Mac" name="btnBuscarLDA_Mac" >SELECCIONAR</button>
            </div>
            <hr/>
            <div id="mensajeLDA_Mac" class="mensaje">
                <span class="lbinfo">REVISE LOS DATOS DEL POZO SI SON CORRECTOS PARA LIQUIDAR</span>
            </div>
            <hr/> 
             <div>
                <table class="w80 tdCent" cellspacing="3">
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w50"></th>
                            <th class="w20"></th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">ESTACI&Oacute;N DESPACHO</td>
                            <td class="tdIzq"><input type="text" id="txtPozoDespachoLDA_Mac" name="txtPozoDespachoLDA_Mac" class="tdIzq txtLabel" disabled/></td>
                            <td class="tdIzq">LECTURA INICIAL</td>
                            <td class="tdIzq"><input type="text" id="txtLecturaInicialLDA_Mac" name="txtLecturaInicialLDA_Mac" class="tdIzq txtLabel" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">DESPACHADOR</td>
                            <td class="tdIzq"><input type="text" id="txtDespachadorLDA_Mac" name="txtDespachadorLDA_Mac" class="tdIzq txtLabel" disabled/></td>
                            <td class="tdIzq">LECTURA FINAL</td>
                            <td class="tdIzq"><input type="text" id="txtLecturaFinalLDA_Mac" name="txtLecturaFinalLDA_Mac" class="tdIzq txtLabel" disabled/></td>
                        </tr>
                    </tbody>
                </table>
             </div>
            <br/>
            <div>
                <button id="btnLiquidarLDA_Mac">LIQUIDAR</button>           
                <button id="btnCerrarLDA_Mac">CERRAR</button>           
            </div>
        </div>
        <input type="hidden" id="txtHNumDespachadosLDA_Mac"/>
        <div id="dialog-confirmaLDA_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
        <div id="dialog-CancelarLDA_Mac"></div>
    </div>
</div>
<script type="text/javascript">
     $().ready(function(){            
        inicializar_mac_liquidarDespachoAgua(${listaPozosAgua});
    });
</script>