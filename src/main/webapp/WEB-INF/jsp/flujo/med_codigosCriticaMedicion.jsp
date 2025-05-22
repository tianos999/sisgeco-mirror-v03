<%--
    Document   : med_codigosLecturaMedicion
    Created on : 2012, 03:27:31 PM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<style>
    @media screen, print{
        .ct{font-size: 12px; text-align: center}
        .ct2{font-size: 12px;padding-left: 20px}
        .ctt{font-size: 13px; color: #2E6E9E;}
    }
    @media print{                    
        .noPrint {display:none;}
    }
</style>
<div id="divReporteCCM_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">C&Oacute;DIGOS DE CRITICAS - MEDICI&Oacute;N</p>                        
            <div>
                <table>
                    <thead>
                        
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table style="border-collapse: collapse;" class="w100"  cellpadding="3" >
                                    <thead>
                                        <tr>
                                            <th class="w20">COD</th>
                                            <th class="w80">DESCRIPCI&Oacute;N</th>
                                        </tr>
                                    </thead>
                                    <tbody>                                        
                                            <tr>
                                                <td class="ct">0</td>
                                                <td class="ct2">Aprobada</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">1</td>
                                                <td class="ct2">Atipica</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">2</td>
                                                <td class="ct2">Mayor/Menor al Promedio</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">3</td>
                                                <td class="ct2">Impedimento</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">4</td>
                                                <td class="ct2">Diferencia Cero</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">5</td>
                                                <td class="ct2">Diferencia Negativa</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">6</td>
                                                <td class="ct2">D&iacute;as no V&aacute;lidos</td>
                                            </tr>
                                            <tr>
                                                <td class="ct">10</td>
                                                <td class="ct2">Notificaci&oacute;n</td>
                                            </tr>
                                        
                                    </tbody>
                                </table>
                            </td>                          
                        </tr>
                    </tbody>
                </table>
            </div>
            <div>
                <button type="button" id="btnPrintCCM_Med" onclick="imprimirReporte();" class="noPrint">Imprimir</button>
                <button type="button" id="btnCerrarCCM_Med" onclick="cerrarPestania();" class="noPrint">Cerrar</button>
            </div>
        </div>
    </div>
</div>
<script>
    function imprimirReporte(){
        $('#divReporteCCM_Med').jqprint();
    }
    $("#btnPrintCCM_Med").button();
    estilizaBoton("#btnPrintCCM_Med", BTN.IMPRIMIR);
    $("#btnCerrarCCM_Med").button();
    estilizaBoton("#btnCerrarCCM_Med", BTN.CANCELAR);
</script>
