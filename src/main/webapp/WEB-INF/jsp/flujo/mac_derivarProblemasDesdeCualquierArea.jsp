<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<div id="divDerivarProblemasDesdeCualquierArea">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR PROBLEMA DESDE CUALQUIER &Aacute;REA</p>
            <div class="tdCent h30px">
                <label for="txtNumProblemaBuscarDPDCA_Mac"> N&Uacute;MERO DE PROBLEMA &nbsp;</label>
                <input type="text" id="txtNumProblemaBuscarDPDCA_Mac" name="txtNumProblemaBuscarDPDCA_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" tabindex="2" id="btnBuscarProblemaDPDCA_Mac" name="btnBuscarProblemaDPDCA_Mac">Buscar</button>                    
            </div>
            <hr><div id="mensajeDPDCA_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE PROBLEMA</span></div><hr>
            <table class="w90" align="center"  id="divDataDPDCA_Mac">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tbody>
                    <tr>
                        <td align="left">N&ordm; problema</td>
                        <td><input tabindex="1" type="text" id="txtNumProblemaDPDCA_Mac" name="txtNumProblemaDPDCA_Mac"  style="font-weight: bold" class="txtLabel"  /></td>  
                        <td align="left"> Cod. catastral</td>
                        <td ><input type="text"  id="codCatastralDPDCA_Mac" name="codCatastralDPDCA_Mac"  class="txtLabel" /></td>                            
                    </tr>
                    <tr>
                        <td align="left">Descripcion problema</td>
                        <td colspan="3"><input type="text" id="desProblemaDPDCA_Mac" name="desProblemaDPDCA_Mac" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Cliente</td>
                        <td colspan="3"><input type="text" id="nomClienteDPDCA_Mac" name="nomClienteDPDCA_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Direcci&oacute;n del predio</td>
                        <td colspan="3"><input type="text" id="direccionDPDCA_Mac" name="direccionDPDCA_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr id="rowEstablecimientoDPDCA_Mac">
                        <td align="left">Establecimiento</td>
                        <td colspan="3"><input type="text" id="establecimientoDPDCA_Mac" name="establecimientoDPDCA_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                </tbody>
            </table>
            <table class="w75 tdCent" style="padding-top: 20px">
                <thead>
                    <tr>
                        <th class="w40"></th><th class="w10"></th><th class="w30"></th><th class="w20"></th>
                    </tr>	 
                </thead>
                <tbody>
                    <tr>
                        <td class="tdIzq">(*)&Aacute;REA ACTUAL: </td>
                        <td class="tdIzq"><input tabindex="5" type="text" id="txtIdAreaActualDPDCA_Mac" name="txtIdAreaActualDPDCA_Mac" class="w90 tdCent" maxlength="3" disabled="true"/></td>
                        <td><input type="text" id="txtDescAreaActualDPDCA_Mac" name="txtDescAreaActualDPDCA_Mac"  style="width: 98%;"  readonly/></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td class="tdIzq tdMid" >(*)TAREA REALIZADA: </td>
                        <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualDPDCA_Mac" rows="5" cols="50" name="txtTareaAreaActualDPDCA_Mac" class="textUpper" onkeypress="return permite(event,'num_car');" ></textarea>
                        </td>
                    </tr>
                    <tr><td class="tdIzq" >(*)FECHA DE TAREA REALIZADA: </td>
                        <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaDPDCA_Mac" style="width:98%" name="txtfechaTareaRealizadaDPDCA_Mac" style="font-weight: bold" readonly  /></td>  
                    </tr>                    
                    <tr>
                        <td class="tdIzq">(*)DERIVAR A: </td>
                        <td align="left"><input tabindex="5" type="text" id="txtIdAreaSiguienteDPDCA_Mac" name="txtIdAreaSiguienteDPDCA_Mac" class="w90 tdCent" maxlength="3" /></td>
                        <td><input type="text" id="txtDescAreaSiguienteDPDCA_Mac" name="txtDescAreaSiguienteDPDCA_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                    </tr>
                    <tr>
                        <td  class="tdIzq tdMid" >(*)TAREA A REALIZAR: </td>
                        <td colspan="2" class="tdIzq"><textarea tabindex="6"  id="txtTareaAreaSiguienteDPDCA_Mac" rows="5" name="txtTareaAreaSiguienteDPDCA_Mac" cols="50"  class="textUpper" onkeypress="return permite(event,'num_car');"  ></textarea></td>
                    </tr>                    
                    <tr><td colspan="4"><p></p></td></tr>
                    <tr>
                        <td class="tdCent" colspan="4">
                            <button type="button" id="btnNuevoProblemaDPDCA_Mac" name="btnNuevoProblemaDPDCA_Mac" tabindex="8">NUEVO</button>
                            <button type="button" id="btnAtenderProblemaDPDCA_Mac" name="btnAtenderProblemaDPDCA_Mac" tabindex="7">Derivar Problema</button>
                        </td>
                    </tr>
                    <tr>
                        <td class="tdCent" colspan="4">
                            <input type="hidden" id="hddIdAreaDPDCA_Mac" name="hddIdAreaDPDCA_Mac" value="${idArea}" />
                            <input type="hidden" id="idFlujoDPDCA_Mac" name="idFlujoDPDCA_Mac" value="${flowExecutionUrl}" />      
                            <input type="hidden" id="derivarDesdeOtrasAreasDPDCA_Mac" name="derivarDesdeOtrasAreasDPDCA_Mac" value=""/>
                            <input type="hidden" id="derivarDesdeClienteDPDCA_Mac" name="derivarDesdeClienteDPDCA_Mac" value="" />
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
<div id="dialog-DerivarProblemaDPDCA_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
<div id="dialog-NuevoProblemaDPDCA_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>   
</div>
<script type="text/javascript">
    <%--<security:authorize access="hasAuthority('PERFIL_MAC_DERPRODESCLI')">--%> 
        $("#derivarDesdeClienteDPDCA_Mac").val("false");
    <%--</security:authorize>--%>
    <security:authorize access="hasAuthority('PERFIL_MAC_DERPRODESOTRARE')"> 
        $("#derivarDesdeOtrasAreasDPDCA_Mac").val("true");
    </security:authorize>
    $(document).ready(function(){
        inicializar_Mac_atenderProblemasDesdeCualquierArea(${listaTipoAreaSolicitud},'${fechaActual.getFecha()}');  
    });
</script>
