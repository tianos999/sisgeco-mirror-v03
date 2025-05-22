<%-- 
    Document   : cas_codigosResultados
    Created on : 20/06/2014, 11:12:30 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<style>
    @media screen, print{
        .ct{font-size: 12px;}
        .ctt{font-size: 13px; color: #2E6E9E;}
    }
    @media print{
        .noPrint {display:none;}
    }
</style>
<div id="divReporteCRCAS_Cas">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">C&Oacute;DIGOS DE RESULTADO</p>
            <div id="divAreaImpresionCRCAS_Cas">
                <table>
                    <thead>
                        <tr>
                            <th class="ctt w35">ACCI&Oacute;N</th>
                            <th class="ctt w30"></th> 
                            <th class="ctt w35">MUESTREO</th>  
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table style="border-collapse: collapse;">
                                    <thead>
                                        <tr>
                                            <th>COD</th>
                                            <th>DESCRIPCI&Oacute;N</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                            <tr>
                                                <td class="ct">1</td>
                                                <td class="ct" style="text-align: justify">Ejecutado</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">2</td>
                                                <td class="ct" style="text-align: justify">No Ejecutado</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">3</td>
                                                <td class="ct" style="text-align: justify">Usuario</td>
                                            </tr>
                                    </tbody>
                                </table>
                            </td>
                            <td class="tdTop">
                                
                            </td>
                            <td class="tdTop">
                                <table style="border-collapse: collapse;" >
                                    <thead>
                                        <tr>
                                            <th>COD</th>
                                            <th>DESCRIPCI&Oacute;N</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                            <tr>
                                                <td class="ct">1</td>
                                                <td class="ct" style="text-align: justify">Ok</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">2</td>
                                                <td class="ct" style="text-align: justify">Fall&oacute;</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">9</td>
                                                <td class="ct" style="text-align: justify">Sin Procesar</td>
                                            </tr>
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <button type="button" id="btnPrintCRCAS_Cas" onclick="imprimirReporte();" class="noPrint">Imprimir</button>
                <button type="button" id="btnCerrarCRCAS_Cas" onclick="cerrarPestania();" class="noPrint">Cerrar</button>
            </div>
        </div>
    </div>
</div>
<script>
    function imprimirReporte(){
        $('#divReporteCRCAS_Cas').jqprint();
    }
    $("#btnPrintCRCAS_Cas").button();
    estilizaBoton("#btnPrintCRCAS_Cas", BTN.IMPRIMIR);
    $("#btnCerrarCRCAS_Cas").button();
    estilizaBoton("#btnCerrarCRCAS_Cas", BTN.CANCELAR);
</script>