<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<!DOCTYPE html>
<div id="divDerivarIncidencias">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR INCIDENCIA - ${area.descripcion}</p>
            <div class="tdCent h30px">
                <label for="txtNumIncidenciaBuscarDI_Mac"> N&Uacute;MERO DE INCIDENCIA &nbsp;</label>
                <input type="text" id="txtNumIncidenciaBuscarDI_Mac" name="txtNumIncidenciaBuscarDI_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" tabindex="2" id="btnBuscarIncidenciaDI_Mac" name="btnBuscarIncidenciaDI_Mac">Buscar</button>                    
            </div>
            <hr><div id="mensajeDI_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE INCIDENCIA</span></div><hr>
            <table class="w90" align="center"  id="divDataDI_Mac">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tbody>
                    <tr><td align="left">N&ordm; incidencia</td>
                        <td><input tabindex="1" type="text" id="txtNumIncidenciaDI_Mac" name="txtNumIncidenciaDI_Mac"  style="font-weight: bold" class="txtLabel"  /></td>  
                        <td align="left"> Cod. catastral</td>
                        <td ><input type="text"  id="codCatastralDI_Mac" name="codCatastralDI_Mac"  class="txtLabel" /></td>                            
                    </tr>
                    <tr>
                        <td align="left">Descripcion incidencia</td>
                        <td colspan="3"><input type="text" id="desIncidenciaDI_Mac" name="desIncidenciaDI_Mac" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Cliente</td>
                        <td colspan="3"><input type="text" id="nomClienteDI_Mac" name="nomClienteDI_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Direcci&oacute;n del predio</td>
                        <td colspan="3"><input type="text" id="direccionDI_Mac" name="direccionDI_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr id="rowEstablecimientoDI_Mac">
                        <td align="left">Establecimiento</td>
                        <td colspan="3"><input type="text" id="establecimientoDI_Mac" name="establecimientoDI_Mac" align="left" class="txtLabel"  /></td>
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
                        <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualDI_Mac" rows="5" cols="50" name="txtTareaAreaActualDI_Mac" class="textUpper" onkeypress="return permite(event,'num_car');" ></textarea>
                        </td>
                    </tr>
                    <tr><td align="left" >(*)FECHA DE TAREA REALIZADA: </td>
                        <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaDI_Mac" style="width:98%" name="txtfechaTareaRealizadaDI_Mac" style="font-weight: bold" readonly  /></td>  
                    </tr>                    
                    <tr>
                        <td class="tdIzq">(*)DERIVAR A: </td>
                        <td align="left"><input tabindex="5" type="text" id="txtIdAreaSiguienteDI_Mac" name="txtIdAreaSiguienteDI_Mac" class="w90 tdCent" maxlength="3" /></td>
                        <td><input type="text" id="txtDescAreaSiguienteDI_Mac" name="txtDescAreaSiguienteDI_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                    </tr>

                    <tr>
                        <td  align="left" class="tdMid" >(*)TAREA A REALIZAR: </td>
                        <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteDI_Mac" rows="5" name="txtTareaAreaSiguienteDI_Mac" cols="50"  class="textUpper" onkeypress="return permite(event,'num_car');"  ></textarea></td>
                    </tr>
                    <tr>
                        <td ><input id="txtmsg1CartaDI_Mac" name="txtmsg1CartaDI_Mac" type="hidden" /></td>
                        <td ><input id="txtmsg2CartaDI_Mac" name="txtmsg2CartaDI_Mac" type="hidden" /></td>
                    </tr>

                    <tr><td><p></p></td></tr>
                    <tr>
                        <td align="center" colspan="3">
                            <button type="button" id="btnNuevoIncidenciaDI_Mac" name="btnNuevoIncidenciaDI_Mac" tabindex="8">NUEVO</button>
                            <button type="button" id="btnAtenderIncidenciaDI_Mac" name="btnAtenderIncidenciaDI_Mac" tabindex="7">Derivar Incidencia</button></td>
                        <td align="center" colspan="3">
                            <input type="hidden" id="hddIdAreaDI_Mac" name="hddIdAreaDI_Mac" value="${idArea}" />
                            <input type="hidden" id="idFlujoDI_Mac" name="idFlujoDI_Mac" value="${flowExecutionUrl}" />      
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <div id="dialog-ImprimirCartaDI_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-AtenderIncidenciaDI_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-NuevoIncidenciaDI_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>   
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_Mac_derivarIncidencias(${listaTipoAreaSolicitud},'${fechaActual.getFecha()}');  
    });
</script>
