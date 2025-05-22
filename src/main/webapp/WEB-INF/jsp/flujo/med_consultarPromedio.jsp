<%-- 
    Document   : med_CP_Med
    Created on : 2012, 04:35:56 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div class="toggler" id="divPadreCP_Med">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">CONSULTA DE LECTURAS, CONSUMOS Y PROMEDIO DE SUMINISTRO</p>
        <hr/>        
        <div id="mensajeCP_Med" class="mensaje">
            <span class="lbinfo">Ingrese suministro</span>
        </div>
        <hr/>
        <br/>
        <div>
            SUMINISTRO
            <input type="text" id="txtNumInscripcionCP_Med" class="tdCent" name="txtNumInscripcionCP_Med" size="40" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="12" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
            <button id="btnBuscarCP_Med" type="button">CONSULTAR</button>            
        </div>
        <br/>
        <div id="divPromedioCP_Med" class="w85">
            <table class="w100">
                <thead>
                    <tr>
                        <th class="w25"></th>
                        <th class="w25"></th>
                        <th class="w50"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td></td>
                        <td>SUMINISTRO:</td>
                        <td><label id="lblNumInscripcionCP_Med" class="lbinfo" style="font-size: 12px; font-family: courier;"></label></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td>NOMBRE TITULAR: </td>
                        <td><label id="lblNombreTitularCP_Med" class="lbinfo" style="font-size: 12px;font-family: courier;"></label></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td>TIPO SUMINISTRO: </td>
                        <td><label id="lblTipoSuministroCP_Med" class="lbinfo" style="font-size: 12px;font-family: courier;"></label></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td>CATEGOR&Iacute;A </td>
                        <td><label id="lblCategoriaSuministroCP_Med" class="lbinfo" style="font-size: 12px;font-family: courier;"></label></td>
                    </tr>
                    <tr>
                        <td></td>
                        <td>PROMEDIO DE VOLUMEN: </td>
                        <td><label id="lblPromedioVolumenCP_Med" style="color: red; font-size: 18px;font-family:courier; font-weight: bold">&nbsp;</label></td>
                    </tr>                   
                </tbody>
            </table>
            <div id="divImpresionCP_Med">
                <div id="divTablaSuministrosDependientesCP_Med"></div><br/>
                <div id="divTablaHistoricoConsumoCP_Med"></div>
            </div>
            <br/>
            <div>
<!--                <button id="btnLimpiarCP_Med" type="button">Nuevo</button>-->
                <button type="button" id="btnImpresoraNavegadorCP_Med" class="noPrint">Imprimir</button>
                <button id="btnCerrarCP_Med" type="button" >Cerrar</button>
            </div>
        </div>        
    </div>
    <div>
        <input id='idFlujoCP_Med' type="hidden" value="${flowExecutionUrl}">
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_med_consultarPromedio();
    });
</script>