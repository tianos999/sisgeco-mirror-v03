<%-- 
    Document   : mac_registrarRecursoReconsideracionRecurso
    Created on : 26/11/2012, 08:45:03 AM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%> 

<table class="w100" cellspacing="5">
    <thead>
        <tr>
            <th class="W20"></th>
            <th class="w80"></th>
        </tr>
    </thead>
    <tbody>
        <tr>
            <td class="etiqueta tdIzq">(*) RECLAMO COMERCIAL</td>
            <td>                              
                <input type="radio" id="rdoRelativoFactuRRR_Mac"  name="rdoReclamoComercialRRR_Mac" disabled="true"><label for="rdoRelativoFactuRRR_Mac">RELATIVO A LA FACTURACION</label>                                                  
                <input type="radio" id="rdoRelativoVMARRR_Mac" name="rdoReclamoComercialRRR_Mac" disabled="true"><label for="rdoRelativoVMARRR_Mac" >RELATIVO AL VMA</label>
                <!--<input type="radio" id="rdoNoRelativoFactuRRR_Mac" name="rdoReclamoComercialRRR_Mac" ><label for="rdoNoRelativoFactuRRR_Mac" >NO RELATIVO A LA FACTURACION</label>-->                        
                <input type="radio" id="rdoOtraTipologiaRRR_Mac" name="rdoReclamoComercialRRR_Mac" disabled="true"><label for="rdoOtraTipologiaRRR_Mac" >OTRO</label>
            </td>
        </tr>
        <tr>
            <td class="tdTop">
                (*) TIPO RECLAMO
            </td>
            <td>
                <input  class="tdTop" style="width: 10%" type="text" id="txtIdTipoReclamoProblemaRRR_Mac" maxlength="5" disabled/>
                <textarea id="txtDescTipoReclamoProblemaRRR_Mac_Mac" style="width: 87%" class="tdTop textUpper" disabled rows="2"  type="text"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop">(*) FUNDAMENTO</td>
            <td>
                <textarea id="txtFundamentoRRR_Mac" style="width: 99%" class="textUpper" rows="3" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
            </td>
        </tr>                

        <tr>
            <td>                
            </td>
        </tr>
        <tr>
            <td colspan="2" style="text-align: justify">
                RECLAMANTE SOLICITA CONTRASTACI&Oacute;N DEL MEDIDOR 
                (aplicable a los medidores por consumo medido, y solamente para aquellos que no solicitaron contrastaci&oacute;n al inicio del reclamo);
                Reclamante acepta la realizaci&oacute;n de la prueba de contrastaci&oacute;n y asumir su costo, si el resultado de la prueba indica que el medidor no sobreregistra.                
                <br/>             
                <div  class="tdCent">
                    <label for="">SI</label>
                    <input type="radio" id="rdSISolContrtRRR_Mac" name="rdSolContrtRRR_Mac">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <label for="">NO</label><input type="radio" id="rdNOSolContrtRRR_Mac" name="rdSolContrtRRR_Mac">
                </div>
            </td>
        </tr>
        <tr id="trSolInspIntExtRRR_Mac" >
            <td colspan="2"  style="text-align: justify">
                RECLAMANTE SOLICITA INSPECCION INTERNA Y/O EXTERNA
                (aplicable a los reclamos con problemas que sugieren la inspección interna y/o externa);
                Reclamante acepta la realizaci&oacute;n de las inspecciones necesarias.            
                <br/>
                <div class="tdCent">
                    <label for="">SI</label>
                    <input type="radio" id="rdSISolInspRRR_Mac" name="rdSolInspRRR_Mac" />&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    <label for="">NO</label>
                    <input type="radio" id="rdNOSolInspRRR_Mac" name="rdSolInspRRR_Mac"/>
                </div>
                <input type="hidden" id="hSolInsRRR_Mac"/>
            </td>
        </tr>
    </tbody>
</table>
