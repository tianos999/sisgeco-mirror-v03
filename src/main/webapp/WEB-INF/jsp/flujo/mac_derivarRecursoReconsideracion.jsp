<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<!DOCTYPE html>
<div id="divPadreAR_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR RECONSIDERACI&Oacute;N - ${area.descripcion}</p>
            <div class="tdCent h30px">
                <label for="txtNumReconsideracionBuscarARR_Mac"> N&Uacute;MERO DE RECONSIDERACI&Oacute;N &nbsp;</label>
                <input type="text" id="txtNumReconsideracionBuscarARR_Mac" name="txtNumReconsideracionBuscarARR_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" tabindex="2" id="btnBuscarReconsideracionARR_Mac" name="btnBuscarReconsideracionARR_Mac">Buscar</button>                    
            </div>
            <hr><div id="mensajeARR_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE RECONSIDERACI&Oacute;N</span></div><hr>
            <table class="w90" align="center"  id="divDataARR_Mac">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tbody>
                    <tr><td align="left">N&ordm; reconsideraci&oacute;n </td>
                        <td><input tabindex="1" type="text" id="txtNumReconsideracionARR_Mac" name="txtNumReconsideracionARR_Mac"  style="font-weight: bold" class="txtLabel"  /></td>  
                        <td align="left"> Cod. catastral </td>
                        <td ><input type="text"  id="codCatastralARR_Mac" name="codCatastralARR_Mac"  class="txtLabel" /></td>                            
                    </tr>
                    <tr>
                        <td align="left">Descripcion del reclamo </td>
                        <td colspan="3"><input type="text" id="desReconsideracionARR_Mac" name="desReconsideracionARR_Mac" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Cliente </td>
                        <td colspan="3"><input type="text" id="nomClienteARR_Mac" name="nomClienteARR_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr>
                        <td align="left">Direcci&oacute;n del predio </td>
                        <td colspan="3"><input type="text" id="direccionARR_Mac" name="direccionARR_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                    <tr id="rowEstablecimientoARR_Mac">
                        <td align="left">Establecimiento </td>
                        <td colspan="3"><input type="text" id="establecimientoARR_Mac" name="establecimientoARR_Mac" align="left" class="txtLabel"  /></td>
                    </tr>
                </tbody>
            </table>
            <table width="70%" align="center" style="padding-top: 20px">

                <thead>
                    <tr>
                        <th width="40%"></th>
                        <th width="10%"></th>
                        <th width="30%"></th>
                    </tr>	 
                </thead>
                <tbody> 
                    <tr>
                        <td  align="left" class="tdMid" >(*)TAREA REALIZADA: </td>
                        <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualARR_Mac" rows="3" cols="35" name="txtTareaAreaActualARR_Mac" class="textUpper" onkeypress="return permite(event,'num_car');" ></textarea>
                        </td>
                    </tr>
                    <tr><td align="left" >(*)FECHA DE TAREA REALIZADA: </td>
                        <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaARR_Mac" style="width:98%" name="txtfechaTareaRealizadaARR_Mac" style="font-weight: bold" readonly  /></td>  
                    </tr>                    
                    <tr>
                        <td>(*)DERIVAR A: </td>
                        <td align="left"><input tabindex="5" type="text" id="txtIdAreaSiguienteARR_Mac" name="txtIdAreaSiguienteARR_Mac" class="w90 tdCent" maxlength="3" /></td>
                        <td><input type="text" id="txtDescAreaSiguienteARR_Mac" name="txtDescAreaSiguienteARR_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                    </tr>

                    <tr>
                        <td  align="left" class="tdMid" >(*)TAREA A REALIZAR: </td>
                        <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteARR_Mac" rows="3" name="txtTareaAreaSiguienteARR_Mac" cols="35"  class="textUpper" onkeypress="return permite(event,'num_car');"  ></textarea></td>
                    </tr>
                    <tr>
                        <td ><input id="txtmsg1CartaARR_Mac" name="txtmsg1CartaARR_Mac" type="hidden" /></td>
                        <td ><input id="txtmsg2CartaARR_Mac" name="txtmsg2CartaARR_Mac" type="hidden" /></td>
                    </tr>

                    <tr><td><p></p></td></tr>
                    <tr>
                        <td align="center" colspan="3">
                            <button type="button" id="btnNuevoReconsideracionARR_Mac" name="btnNuevoReconsideracionARR_Mac" tabindex="8">NUEVO</button>
                            <button type="button" id="btnAtenderReconsideracionARR_Mac" name="btnAtenderReconsideracionARR_Mac" tabindex="7">Derivar Reconsideracion</button></td>
                        <td align="center" colspan="3">
                            <input type="hidden" id="hddIdAreaARR_Mac" name="hddIdAreaARR_Mac" value="${idArea}" />
                            <input type="hidden" id="idFlujoARR_Mac" name="idFlujoARR_Mac" value="${flowExecutionUrl}" />      
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <div id="dialog-ImprimirCartaARR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-AtenderReconsideracionARR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-NuevoReconsideracionARR_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>   
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_Mac_derivarRecursoReconsideracion(${listaTipoAreaSolicitud},'${fechaActual.getFecha()}');  
    });
</script>
