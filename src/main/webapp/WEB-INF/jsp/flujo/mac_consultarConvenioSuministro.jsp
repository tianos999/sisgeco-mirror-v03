<%-- 
    Document   : mac_consultarConvenioSuministro
    Created on : 2012, 08:04:20 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreCCSS_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR CONVENIOS DE SUMINISTRO</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionCCSS_Mac" name="txtNumInscripcionCCSS_Mac" title="SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="10" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarCCSS_Mac">BUSCAR CONVENIOS</button>
            </div>
            <hr/>        
            <div id="mensajeCCSS_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr/>            
            <br>
            <div id="divDatosCCSS_Mac">
                <table class="w95">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th> 
                        </tr>
                    </thead>
                    <tbody>                                                  
                        <tr>                            
                            <td class="tdIzq">Suministro</td>
                            <td>
                                <label class="txtLabel" id="lblNumInscripcionCCSS_Mac"></label>
                            </td>
                            <td class="tdIzq">Estado Suministro</td>
                            <td>
                                <label class="txtLabel" id="lblestadoSumiCCSS_Mac"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Nombre del Cliente</td>
                            <td colspan="3">
                                <label class="txtLabel" id="lblNombreCCSS_Mac"></label>                                
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n del predio</td>
                            <td colspan="5">
                                <label class="txtLabel" id="lblDireccionCCSS_Mac"></label>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>            
            <div>
                <table id="listCCSS_Mac"></table>
                <div id="pListCCSS_Mac"></div>
            </div>
            <br/>            
            <div>
<!--                <button id="btnRecargarCCSS_Mac">RECARGAR</button>            -->
<!--                <button id="btnNuevoCCSS_Mac">NUEVO</button>&nbsp;&nbsp;-->
                <button id="btnCancelarCCSS_Mac">CERRAR</button>            
            </div>
        </div>
        <input type="hidden" id="idFlujoCCSS_Mac" value="${flowExecutionUrl}">
    </div>
</div>
<div id="dialog-NuevoCCSS_Mac"></div>
<div id="dialog-CancelarCCSS_Mac"></div>
<script type="text/javascript">
    $(document).ready(function(){
//        $("#btnRecargarCCSS_Mac").click(function(){
//            cargaDinamicoComercial($("#idFlujoCCSS_Mac").val(),"recargar","#divPadreCCSS_Mac"); 
//        });
        inicializar_mac_consultarConvenioSuministro();
    });
</script>