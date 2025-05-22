<%-- 
    Document   : facelec_generarAchivosSunat
    Created on : 26/06/2017, 11:52:25 AM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="generarArchivosSunatPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR ARCHIVOS SUNAT</p>    
            <hr/>
            <div id="msjErrorGASUNAT_FACELEC" class="h15px"></div>
            <hr/>
            <div>
                <table class="w100" cellspacing="7">
                    <tbody>
                        <tr>
                            <td class="tdDer">FECHA INICIO&nbsp;<input style="width: 60px;" id="txt_FechaInicioGASUNAT_FACELEC" type="text" readonly="" /></td>
                            <td class="tdDer">FECHA FINAL&nbsp;<input style="width: 60px;" id="txt_FechaFinGASUNAT_FACELEC" type="text" readonly="" /></td>
                            <td class="tdDer">
                                <button id="btnConsultarGASUNAT_FACELEC">CONSULTAR</button>
                            </td>
                        </tr>
                    </tbody>                    
                </table>                
            </div>
            <div>
                <table id="tbComprobantesGASUNAT_FACELEC"></table>
                <div id="pTbComprobantesGASUNAT_FACELEC"></div>
            </div>
            <div>
                <table class="w100" cellspacing="7">
                    <tbody>
                        <tr>
                            <td class="tdDer w25">
                                
                            </td>
                            <td class="tdDer w25">
                                
                            </td>
                            <td class="tdDer w25">
                                <button id="btnGenerarGASUNAT_FACELEC">GENERAR ARCHIVOS</button>
                            </td>
                            <td class="tdDer">
                                <button id="btnDescargarGASUNAT_FACELEC">DESCARGAR ARCHIVOS</button>
                            </td>
                        </tr>
                    </tbody>                    
                </table>  
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_facelec_generarAchivosSunat();
</script>