<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core_rt" prefix="c" %>
<!DOCTYPE html>
<div id="divPadreAR_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DERIVAR QUEJA - ${area.descripcion}</p>
            <div class="tdCent h30px">
                <label for="txtNumQuejaBuscarDQ_Mac"> N&Uacute;MERO DE QUEJA &nbsp;</label>
                <input type="text" id="txtNumQuejaBuscarDQ_Mac" name="txtNumQuejaBuscarDQ_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" tabindex="2" id="btnBuscarQuejaDQ_Mac" name="btnBuscarQuejaDQ_Mac">Buscar</button>                    
            </div>
            <hr><div id="mensajeDQ_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE QUEJA</span></div><hr>
            <table class="w90" align="center" id="divDataDQ_Mac">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tbody>
                    <tr>
                        <td align="left">N&deg; QUEJA</td>
                            <td><input tabindex="1" type="text" id="txtNumQuejaDQ_Mac" name="txtNumQuejaDQ_Mac"  class="txtLabel"  disabled /></td>  
                        <td align="left" id="txtNumRecPro">N&deg; RECLAMO</td>
                        <td><input tabindex="1" type="text" id="txtNumReclamoProblemaDQ_Mac" name="txtNumReclamoProblemaDQ_Mac"   class="txtLabel"  disabled /></td>                              
                    </tr>
                    <tr>
                        <td align="left">SUMINISTRO</td>
                        <td><input tabindex="1" type="text" id="txtNumInscripcionDQ_Mac" name="txtNumInscripcionDQ_Mac"   class="txtLabel"  disabled /></td>  
                    </tr>
                    <tr>
                        <td align="left">CLIENTE </td>
                        <td colspan="3"><input type="text" id="nomClienteDQ_Mac" name="nomClienteDQ_Mac" align="left" class="txtLabel"  disabled /></td>
                    </tr>
                    <tr>
                        <td align="left" >DIRECCI&Oacute;N DEL CLIENTE </td>
                        <td colspan="3"><input type="text" id="direccionClienteDQ_Mac" name="direccionClienteDQ_Mac" align="left" class="txtLabel"  disabled /></td>
                    </tr>
                    <tr>
                        <td align="left">ARGUMENTO QUEJA</td>
                        <td ><input type="text"  id="argumentoDQ_Mac" name="argumentoDQ_Mac"  class="txtLabel" disabled /></td>                                                        
                    </tr>
                    <tr>
                        <td align="left" id="txtDesRecPro">DESCRIPCI&Oacute;N DEL RECLAMO </td>
                        <td colspan="3"><input type="text" id="desReclamoProblemaDQ_Mac" name="desReclamoProblemaDQ_Mac" class="txtLabel"  disabled /></td>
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
                        <td colspan="2"><textarea tabindex="3" id="txtTareaAreaActualDQ_Mac" rows="3" cols="35" name="txtTareaAreaActualDQ_Mac" class="textUpper" onkeypress="return permite(event, 'num_car');" ></textarea>
                        </td>
                    </tr>
                    <tr><td align="left" >(*)FECHA DE TAREA REALIZADA: </td>
                        <td colspan="2"><input tabindex="4" type="text" id="txtfechaTareaRealizadaDQ_Mac" style="width:98%" name="txtfechaTareaRealizadaDQ_Mac" style="font-weight: bold" readonly  /></td>  
                    </tr>                    
                    <tr>
                        <td>(*)DERIVAR A: </td>
                        <td align="left"><input tabindex="5" type="text" id="txtIdAreaSiguienteDQ_Mac" name="txtIdAreaSiguienteDQ_Mac" class="w90 tdCent" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num_car');" /></td>
                        <td><input type="text" id="txtDescAreaSiguienteDQ_Mac" name="txtDescAreaSiguienteDQ_Mac"  style="width: 98%;"  maxlength="" readonly/></td>
                    </tr>

                    <tr>
                        <td  align="left" class="tdMid" >(*)TAREA A REALIZAR: </td>
                        <td colspan="2"><textarea tabindex="6"  id="txtTareaAreaSiguienteDQ_Mac" rows="3" name="txtTareaAreaSiguienteDQ_Mac" cols="35"  class="textUpper" onkeypress="return permite(event, 'num_car');"  ></textarea></td>
                    </tr>
                    <tr>
                        <td ><input id="txtmsg1CartaDQ_Mac" name="txtmsg1CartaDQ_Mac" type="hidden" /></td>
                        <td ><input id="txtmsg2CartaDQ_Mac" name="txtmsg2CartaDQ_Mac" type="hidden" /></td>
                    </tr>

                    <tr><td><p></p></td></tr>
                    <tr>
                        <td align="center" colspan="3">
                            <button type="button" id="btnNuevoQuejaDQ_Mac" name="btnNuevoQuejaDQ_Mac" tabindex="8">NUEVO</button>
                            <button type="button" id="btnDerivarQuejaDQ_Mac" name="btnDerivarQuejaDQ_Mac" tabindex="7">Derivar Queja</button></td>
                        <td align="center" colspan="3">
                            <input type="hidden" id="hddIdAreaDQ_Mac" name="hddIdAreaDQ_Mac" value="${idArea}" />
                            <input type="hidden" id="idFlujoDQ_Mac" name="idFlujoDQ_Mac" value="${flowExecutionUrl}" />      
                        </td>
                    </tr>
                </tbody>
            </table>
        </div>
    </div>
    <div id="dialog-ImprimirCartaDQ_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-DerivarQuejaDQ_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>
    <div id="dialog-NuevoQuejaDQ_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N"></div>   
</div>
<script type="text/javascript">
      
    $(document).ready(function () {
        console.log('pepe2'+${idArea});
        inicializar_Mac_derivarQuejas(${listaTipoAreaSolicitud}, '${fechaActual.getFecha()}');
    });
</script>
