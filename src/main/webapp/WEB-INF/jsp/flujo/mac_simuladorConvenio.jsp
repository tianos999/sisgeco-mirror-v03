<%-- 
    Document   : mac_simuladorConvenioRecibos
    Created on : 08/03/2017, 03:01:24 PM
    Author     : Luis Gabriel
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c"%>
<%@ page import="java.util.*"%>
<jsp:useBean id="now" class="java.util.Date"/>
<div id="divSimuladorConvenio">
    <div class="toggler">
        <div id="effect"  class="ui-widget-content ui-corner-all">
            <div id="titulo" class="w100">
                <p class="titulo1 ui-widget-header ui-corner-all">SIMULADOR DE CONVENIO</p>                    
            </div>
            <div>
                <hr>
                <div id="mensaje_SCR_Mac" class="mensaje">
                    <span class="lbinfo">
                        INGRESE LOS DATOS
                    </span>
                </div>
                <hr>
            </div>
            <div id="divDatosSCR_Mac">  
                <br>
                <label>SUMINISTRO </label> <input type="text" id="txtSuministro_SCR_Mac" class="tdCent" placeholder="PRESIONE F3 PARA BÚSQUEDA AVANZADA" size="20">
                <!--<label>TIPO CONVENIO </label> <input type="text" id="txtIdTipoConvenio_SC_Mac" size="2" class="tdCent">--> 
                <!--<input type="text" id="txtDescTipoConvenio_SC_Mac" size="20" disabled >--> 
                <!--<button id="btnVerificarTipoConvenioSuministro_SC_MAC">VERIFICAR</button>-->
                <br>
                <table class="w100">
                    <thead>
                        <tr>                                  
                            <th class="w50"></th>                
                            <th class="w50"></th>                

                        </tr>
                    </thead> 
                    <tbody>
                        <tr><!--primera columna-->
                            <td class="tdTop">
                                <table>
                                    <thead>
                                        <tr>
                                            <th class="w60 tdDer"></th>
                                            <th class="w40 tdIzq"></th>
                                        </tr>

                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdDer" >(*) MONTO : </td>
                                            <td class="tdDer" >
                                                <input type="text" id="txtMonto_SCR_Mac" onblur="calcularSaldoAFinanciarSCR_Mac();" class="w80 tdDer">
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdDer" >(*) CUOTA INICIAL : </td>
                                            <td class="tdDer" >
                                                <input type="text" id="txtMontoInicialSCR_Mac" class="w80 tdDer" maxlength="10" onblur="calcularSaldoAFinanciarSCR_Mac();">
                                            </td>
                                        </tr>
                                        
                                        <tr>
                                            <td class="tdDer" >N&Uacute;MERO DE CUOTAS: </td>
                                            <td class="tdDer" >
                                                <input type="text" id="txtNumCuotasSCR_Mac" class="w80 tdDer"  maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num');" onkeyup="conservarSoloUnValorSCR_Mac(1);">
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdDer" >MONTO DE CUOTA FIJA : </td>
                                            <td class="tdDer" >
                                                <input type="text" id="txtCuotaFijaSCR_Mac" class="w80 tdDer"  maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num');" onkeyup="conservarSoloUnValorSCR_Mac(2);" >
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                            <!--segunda columna-->
                            <td class="tdTop">
                                <table>
                                    <thead>
                                        <tr>
                                            <th class="w50 tdDer"></th>
                                            <th class="w50 tdIzq"></th>
                                        </tr>

                                    </thead>
                                    <tbody>
<!--                                        <tr>
                                            <td class="tdDer" >M&Iacute;NIMO INICIAL : </td>
                                            <td class="tdDer" >
                                                <label id="lblMinInicialSCR_Mac" class="lbinfo">SIN ESPECIFICAR</label> 
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdDer" >M&Aacute;XIMO CUOTAS : </td>
                                            <td class="tdDer" >
                                                <label id="lblMaxCuotasSCR_Mac" class="lbinfo">SIN ESPECIFICAR</label> 
                                            </td>
                                        </tr>-->
                                        <tr>
                                            <td class="tdDer" >SALDO A FINANCIAR : </td>
                                            <td class="tdDer" >
                                                <label id="lblSaldoAFinanciarSCR_Mac" class="lbinfo">POR CALCULAR</label> 
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdDer" >TASA : </td>
                                            <td class="tdDer" >
                                                <input type="text" id="txtTasa_SCR_Mac" class="tdDer" onkeydown="return permiteOnkeyDown(event, 'num');" />
                                                <!--<label id="lblTasaSCR_Mac" class="lbinfo">POR GENERAR</label>--> 
                                            </td>
                                        </tr>
                                        <tr><td><br></td></tr>
                                        <tr>
                                            <td class="tdDer" >N&Uacute;MERO DE CUOTAS: </td>
                                            <td class="tdDer" >
                                                <label id="lblNumCuotasSCR_Mac" class="lbinfo" style="font-size: 13px;">POR GENERAR</label> 
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdDer" >MONTO CUOTAS : </td>
                                            <td class="tdDer" >
                                                <label id="lblMontoCuotaSCR_Mac" class="lbinfo" style="font-size: 13px;">POR GENERAR</label> 
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                            <!--tercera columna-->
                        </tr>
                    </tbody>

                </table>
                <table>
                    <tr>
                        <td class="tdDer" colspan="3">
                            <button id="btnObtenerImportesSCR_Mac">CALCULAR</button>
                        </td>

                        <td class="tdDer" colspan="3">
                            <button id="btnLimpiarImportesSCR_Mac">LIMPIAR CAMPOS</button>
                        </td>
                    </tr>
                </table>
                <br>
                <div align="center">
                    <table id="tablaSimulacionConvenio"></table>
                    <div id="ptablaSimulacionConvenio"></div>
                </div>
                <br>
                <table>
                    <tr>
                        <td class="tdDer" colspan="3">
                            <button id="btnImprimirSimulacionConvenioSCR_Mac" onclick="imprimirSimulacionCuotasConvenio();">IMPRIMIR</button>
                        </td>
                    </tr>
                </table>
                <div  class="w25 tdCent" id="divInteresMoratorioSCR_Mac">
                    <table class="w100">
                        <thead>
                            <tr>
                                <th class="w50 tdIzq"></th>
                                <th class="w50 tdIzq"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td class="tdIzq">Mora calculada:</td>
                                <td class="tdIzq">
                                    <label id="lblMoraCalculadaSCR_Mac" class="lbinfo"></label>      
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Mora incluida</td>
                                <td class="tdIzq">
                                    <label id="lblMoraIncluidaSCR_Mac" class="lbinfo"></label>      
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>  

            <br>
            <input class="tdCent" type="hidden" id="txtFecha_SAP" name="txtFecha_SAP" size="15" readonly value="<fmt:formatDate value="${now}" pattern="dd/MM/yyyy"></fmt:formatDate>">
            <input class="tdCent" type="hidden" id="txtHora_SAP" name="txtHora_SAP" size="10" readonly value="<fmt:formatDate type="time" value="${now}" pattern="h:mm:ss a"></fmt:formatDate>">
            <input type="hidden" id="txtIdFlujoSAP_reclamos" name="txtIdFlujoSAP_reclamos" value="${flowExecutionUrl}"/>
        </div>
    </div>
    <div id="dialog-ConfirmarRegistrarProblema"></div>
</div>
<script type="text/javascript">
    var tam_tasaSCR_Mac =${TAM};
    $(document).ready(function () {
        after_ready_mac_simuladorCovenio(${listaCategorias},${TAM},${listaTipoConvenio});
     });
</script>
<!--</html>-->

