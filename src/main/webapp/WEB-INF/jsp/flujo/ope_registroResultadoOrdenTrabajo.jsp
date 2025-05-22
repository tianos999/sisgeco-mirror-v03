<%-- 
    Document   : ope_registroResultadoOrdenTrabajo
    Created on : 30/05/2014, 12:43:55 PM
    Author     : root
--%>

<!DOCTYPE html>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"  %>
<!DOCTYPE html>
<div id="divPadreRROT_Ope">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR RESULTADO DE ORDEN DE TRABAJO</p>
            <div>
                <input type="radio" id="txtTipoDocSoliRROT_Ope" name="txtTipoDocRROT_Ope" value="1" checked/>
                <label for="txtTipoDocSoliRROT_Ope">POR SOLICITUD DE PROBLEMA</label>
                &nbsp;&nbsp;&nbsp;
                <input type="radio" id="txtTipoDocOrdenRROT_Ope" name="txtTipoDocRROT_Ope" value="2"/>
                <label for="txtTipoDocOrdenRROT_Ope">POR ORDEN DE TRABAJO</label>
                &nbsp;&nbsp;&nbsp;
                <input type="text" id="txtNumDocRROT_Ope" size="15" maxlength="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                &nbsp;&nbsp;&nbsp;
                <button type="button" id="btnBuscarRROT_Ope" name="btnBuscarRROT_Ope" >BUSCAR</button>  

            </div>
            <br/>
            <hr/>
            <div id="mensajeRROT_Ope" class="mensaje">
                <span class="lbinfo">ELIJA DOCUMENTO E INGRESE EL N&Uacute;MERO CORRESPONDIENTE</span>
            </div>
            <hr/>
            <br/>
            <div id="divDatosRROT_Ope" style="width: 97%">
                <table class="w100" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w10"></th>
                            <th class="w5"></th>
                            <th class="w15"></th>
                            <th class="w10"></th>
                            <th class="w5"></th>
                            <th class="w20"></th>
                            <th class="w10"></th>
                            <th class="w5"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>Solicitante:</td>
                            <td colspan="7">
                                <label class="txtLabel" id="lblDniRROT_Ope"></label >&nbsp;-&nbsp;
                                <label class="txtLabel textUpper" id="lblNombreRROT_Ope"></label>
                            </td>
                            <td>Suministro:</td>
                            <td>
                                <label class="txtLabel textUpper" id="lblNumSuministroRROT_Ope"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n:</td>
                            <td colspan="7">
                                <label class="txtLabel textUpper" id="lblDireccionRROT_Ope"></label>
                            </td>
                            <td>Problema:</td>
                            <td>
                                <label class="txtLabel textUpper" id="lblNumProblemaRROT_Ope"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Pendiente:</td>
                            <td>
                                <label class="txtLabel textUpper" id="lblPendienteRROT_Ope"></label>
                            </td>
                            <td class="tdDer">Modo reclamo:&nbsp;</td>
                            <td>
                                <label class="txtLabel textUpper" id="lblModoReclamoRROT_Ope"></label>
                            </td>
                            <td class="tdDer">Fecha:&nbsp;</td>
                            <td>                        
                                <label class="txtLabel textUpper" id="lblFechaRROT_Ope"></label>                         
                            </td>
                            <td >D&iacute;as plazo:&nbsp;</td>
                            <td>
                                <label class="txtLabel textUpper" id="lblPlazoRROT_Ope"></label>
                            </td>
                            <td >N&uacute;m. Orden:</td>
                            <td>
                                <label class="txtLabel textUpper" id="lblOrdenRROT_Ope"></label>
                            </td>
                        </tr>
                        <tr>
                            <td>Descripci&oacute;n:</td>
                            <td colspan="9">
                                <div class="txtLabel textUpper" id="lblDescripcionRROT_Ope" style="word-wrap: break-word; width: 600px"></div>
                            </td>
                        </tr>
                        <tr>
                            <td>Reclamo:</td>
                            <td colspan="9">
                                <label class="txtLabel textUpper" id="lblTipoReclamoRROT_Ope"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>

            <br/>
            <br/>
            <div class="tdCent">
                <label class='tdTop'> Resultado </label>
                <textarea id="txtResultadoRROT_Ope" name="txtResultadoRROT_Ope" rows="2" cols="80" maxlength ="512" class="textUpper" ></textarea>
            </div>
            <br/>
            <div class="tdCent">
                <button type="button" id="btnNuevoRROT_Ope" name="btnNuevoRROT_Ope" >NUEVO</button>
                <button type="button" id="btnGuardarRROT_Ope" name="btnGuardarRROT_Ope" >GUARDAR</button>                
            </div>    
        </div>

    </div>
    <div id="dialog-ConfirmaRROT_Ope"></div>
    <div id="dialog-NuevoRROT_Ope"></div>
</div>
<script type="text/javascript">        
    $(document).ready(function() {        
        inicializar_ope_registroResultadoOrdenTrabajo();              
    });    
</script>
