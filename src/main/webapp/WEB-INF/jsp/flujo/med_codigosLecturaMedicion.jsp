<%-- 
    Document   : med_codigosLecturaMedicion
    Created on : 2012, 03:27:31 PM
    Author     : pablojesus
--%>
<%@page import="java.util.ArrayList"%>
<%@page import="comercial.entity.TbMedicionCodigos"%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
    ArrayList<TbMedicionCodigos> lista = (ArrayList<TbMedicionCodigos>) request.getAttribute("listaCodigos");
    ArrayList<TbMedicionCodigos> listaObservaciones = new ArrayList<TbMedicionCodigos>(1);
    ArrayList<TbMedicionCodigos> listaNormal = new ArrayList<TbMedicionCodigos>(1);
    ArrayList<TbMedicionCodigos> listaImpedimentos = new ArrayList<TbMedicionCodigos>(1);
    for (TbMedicionCodigos tbMedicionCodigos : lista) {
        if (tbMedicionCodigos.getNormal()) {
            listaNormal.add(tbMedicionCodigos);
        } else if (tbMedicionCodigos.getObservacion()) {
            listaObservaciones.add(tbMedicionCodigos);
        } else if (tbMedicionCodigos.getImpedimento()) {
            listaImpedimentos.add(tbMedicionCodigos);
        }
    }
    request.setAttribute("listaObservaciones", listaObservaciones);
    request.setAttribute("listaNormal", listaNormal);
    request.setAttribute("listaImpedimentos", listaImpedimentos);
%>
<style>
    @media screen, print{
        .ct{font-size: 12px;}
        .ctt{font-size: 13px; color: #2E6E9E;}
    }
    @media print{
        .noPrint {display:none;}
    }
</style>
<div id="divReporteCLM_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">C&Oacute;DIGOS DE LECTURA - MEDICI&Oacute;N</p>
            <div id="divTablaCodigoLecturaImpedimentoObservacionCLM_Med">
                <table>
                    <thead>
                        <tr>
                            <th class="ctt w30">LECTURAS</th>
                            <th class="ctt w5"></th>
                            <th class="ctt w30">IMPEDIMENTOS</th>
                            <th class="ctt w5"></th>
                            <th class="ctt w30">OBSERVACIONES</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table style="border-collapse: collapse;" >
                                    <thead>
                                        <tr>
                                            <th>COD</th>
                                            <th>DESCRIPCI&Oacute;N</th>
                                            <th>HABILITADA</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="codigo" items="${listaNormal}">
                                            <tr>
                                                <td class="ct">${codigo.id}</td>
                                                <td class="ct" style="text-align: left">${codigo.descripcion}</td>
                                                <td class="ct" style="text-align: center">
                                                    <c:if test="${codigo.flagHabilitado}">
                                                        S&Iacute;
                                                    </c:if>
                                                    <c:if test="${!codigo.flagHabilitado}">
                                                        NO
                                                    </c:if>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </td>
                            <td></td>
                            <td class="tdTop">
                                <table style="border-collapse: collapse;">
                                    <thead>
                                        <tr>
                                            <th>COD</th>
                                            <th>DESCRIPCI&Oacute;N</th>
                                            <th>HABILITADO</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="codigo" items="${listaImpedimentos}">
                                            <tr>
                                                <td class="ct">${codigo.id}</td>
                                                <td class="ct" style="text-align: left">${codigo.descripcion}</td>
                                                <td class="ct" style="text-align: center">
                                                    <c:if test="${codigo.flagHabilitado}">
                                                        S&Iacute;
                                                    </c:if>
                                                    <c:if test="${!codigo.flagHabilitado}">
                                                        NO
                                                    </c:if>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </td>
                            <td></td>
                            <td class="tdTop">
                                <table style="border-collapse: collapse;">
                                    <thead>
                                        <tr>
                                            <th>COD</th>
                                            <th>DESCRIPCI&Oacute;N</th>
                                            <th>HABILITADA</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="codigo" items="${listaObservaciones}">
                                            <tr>
                                                <td class="ct">${codigo.id}</td>
                                                <td class="ct" style="text-align: left">${codigo.descripcion}</td>
                                                <td class="ct" style="text-align: center">
                                                    <c:if test="${codigo.flagHabilitado}">
                                                        S&Iacute;
                                                    </c:if>
                                                    <c:if test="${!codigo.flagHabilitado}">
                                                        NO
                                                    </c:if>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <div>
                <button type="button" id="btnPrintCLM_Med" onclick="imprimirReporte();" class="noPrint">Imprimir</button>
                <button type="button" id="btnCerrarCLM_Med" onclick="cerrarPestania();" class="noPrint">Cerrar</button>
            </div>
        </div>
    </div>
</div>
<script>
    function imprimirReporte(){
        $('#divTablaCodigoLecturaImpedimentoObservacionCLM_Med').jqprint();
    }
    $("#btnPrintCLM_Med").button();
    estilizaBoton("#btnPrintCLM_Med", BTN.IMPRIMIR);
    $("#btnCerrarCLM_Med").button();
    estilizaBoton("#btnCerrarCLM_Med", BTN.CANCELAR);
</script>