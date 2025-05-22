<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<!DOCTYPE html>
<div id="divDerivarProblemas">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR PROBLEMA - ${area.descripcion}</p>
            <div class="tdCent h30px">
                <label for="txtNumProblemaBuscarDP_Mac"> N&Uacute;MERO DE PROBLEMA &nbsp;</label>
                <input type="text" id="txtNumProblemaBuscarDP_Mac" name="txtNumProblemaBuscarDP_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" tabindex="2" id="btnBuscarProblemaDP_Mac" name="btnBuscarProblemaDP_Mac">Buscar</button>                    
            </div>
            <hr><div id="mensajeDP_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE PROBLEMA</span></div><hr>
            <table class="w90" align="center"  id="divDataDP_Mac">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tbody>
                    <tr><td align="left">N&ordm; problema</td>
                        <td><input tabindex="1" type="text" id="txtNumProblemaDP_Mac" name="txtNumProblemaDP_Mac"  style="font-weight: bold" class="txtLabel"  /></td>  
                        <td align="left"> Cod. catastral</td>
                        <td ><input type="text"  id="codCatastralDP_Mac" name="codCatastralDP_Mac"  class="txtLabel" /></td>                            
                    </tr>
                    <tr>
                        <td align="left">Descripcion problema</td>
                        <td colspan="3"><input type="text" id="desProblemaDP_Mac" name="desProblemaDP_Mac" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Cliente</td>
                        <td colspan="3"><input type="text" id="nomClienteDP_Mac" name="nomClienteDP_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Direcci&oacute;n del predio</td>
                        <td colspan="3"><input type="text" id="direccionDP_Mac" name="direccionDP_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr id="rowEstablecimientoDP_Mac">
                        <td align="left">Establecimiento</td>
                        <td colspan="3"><input type="text" id="establecimientoDP_Mac" name="establecimientoDP_Mac" align="left" class="txtLabel"  /></td>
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
                        <td  class="tdIzq tdMid" >(*)TAREA REALIZADA: </td>
                        <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualDP_Mac" rows="5" cols="50" name="txtTareaAreaActualDP_Mac" class="textUpper" onkeypress="return permite(event,'num_car');" ></textarea>
                        </td>
                    </tr>
                    <tr><td align="left" >(*)FECHA DE TAREA REALIZADA: </td>
                        <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaDP_Mac" style="width:98%" name="txtfechaTareaRealizadaDP_Mac" style="font-weight: bold" readonly  /></td>  
                    </tr>                    
                    <tr>
                        <td class="tdIzq">(*)DERIVAR A: </td>
                        <td align="left"><input tabindex="5" type="text" id="txtIdAreaSiguienteDP_Mac" name="txtIdAreaSiguienteDP_Mac" class="w90 tdCent" maxlength="3" /></td>
                        <td><input type="text" id="txtDescAreaSiguienteDP_Mac" name="txtDescAreaSiguienteDP_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                    </tr>

                    <tr>
                        <td  align="left" class="tdMid" >(*)TAREA A REALIZAR: </td>
                        <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteDP_Mac" rows="5" name="txtTareaAreaSiguienteDP_Mac" cols="50"  class="textUpper" onkeypress="return permite(event,'num_car');"  ></textarea></td>
                    </tr>
                    <tr>
                        <td ><input id="txtmsg1CartaDP_Mac" name="txtmsg1CartaDP_Mac" type="hidden" /></td>
                        <td ><input id="txtmsg2CartaDP_Mac" name="txtmsg2CartaDP_Mac" type="hidden" /></td>
                    </tr>

                    <tr><td><p></p></td></tr>
                    <tr>
                        <td align="center" colspan="3">
                            <button type="button" id="btnNuevoProblemaDP_Mac" name="btnNuevoProblemaDP_Mac" tabindex="8">NUEVO</button>
                            <button type="button" id="btnAtenderProblemaDP_Mac" name="btnAtenderProblemaDP_Mac" tabindex="7">Derivar Problema</button></td>
                        <td align="center" colspan="3">
                            <input type="hidden" id="hddIdAreaDP_Mac" name="hddIdAreaDP_Mac" value="${idArea}" />
                            <input type="hidden" id="idFlujoDP_Mac" name="idFlujoDP_Mac" value="${flowExecutionUrl}" />      
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <div id="dialog-ImprimirCartaDP_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-AtenderProblemaDP_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-NuevoProblemaDP_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>   
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_Mac_derivarProblemas(${listaTipoAreaSolicitud},'${fechaActual.getFecha()}');  
    });
</script>
