<%-- 
    Document   : cas_impedimentosSuministro
    Created on : 29/04/2016, 09:09:19 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreIS_Cas">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">IMPEDIMENTOS DE SUMINISTRO</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionIS_Cas" name="txtNumInscripcionIS_Cas" title="SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="10" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarIS_Cas">BUSCAR</button>
            </div>
            <hr/>
            <div id="mensajeIS_Cas" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr/>            
            <br>
            <div id="divDatosIS_Cas">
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
                                <label class="txtLabel" id="lblNumInscripcionIS_Cas"></label>
                            </td>
                            <td class="tdIzq">Estado Suministro</td>
                            <td>
                                <label class="txtLabel" id="lblestadoSumiIS_Cas"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Nombre del Cliente</td>
                            <td colspan="3">
                                <label class="txtLabel" id="lblNombreIS_Cas"></label>                                
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n del predio</td>
                            <td colspan="5">
                                <label class="txtLabel" id="lblDireccionIS_Cas"></label>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>            
            <div>
                <table id="listIS_Cas"></table>
                <div id="pListIS_Cas"></div>
            </div>
            <br/>            
            <div>
                <button id="btnCancelarIS_Cas">CERRAR</button>            
            </div>
        </div>
        <input type="hidden" name="idHiddenNumSuministroIS_Cas" id="idHiddenNumSuministroIS_Cas"/>
        <input type="hidden" id="idFlujoIS_Cas" value="${flowExecutionUrl}">
        <input type='hidden' id="autobuscarIS_Cas" value="${numInscripcionPreBuscar}"/>
    </div>
</div>
<div id="dialog-NuevoIS_Cas"></div>
<div id="dialog-CancelarIS_Cas"></div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_cas_impedimentosSuministro();
    });
</script>