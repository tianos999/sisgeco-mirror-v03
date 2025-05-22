<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="divPadreAnu_Accion_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ANULAR ACCI&Oacute;N</p>            
            <form name="formRegOcu" id="formRegOcu" >
            <table class="w100" >
                <tr>
                    <td align="center">                 
                        <input type="radio" name="miRadioAnu_Accion_CAS" value="0"  checked id="rbtNumInscripAnu_Accion_CAS" ><label for="rbtNumInscripAnu_Accion_CAS"> BUSCAR POR SUMINISTRO</label>
                        <input type="radio" name="miRadioAnu_Accion_CAS" value="1"  id="rbtCodAccionAnu_Accion_CAS" ><label for="rbtCodAccionAnu_Accion_CAS"> BUSCAR POR C&Oacute;DIGO ACCI&Oacute;N</label>
                        
                    </td>
                </tr>
                <tr><td><br/></td></tr>                
            </table>
            <hr><div id="msjGuardaRegAnu_Accion_CAS" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div> <hr>
                <table border="0" width="100%" cellspacing="5" align="center">
                    <thead>
                        <tr>
                            <th width="100%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>
                                <table border="0" width="75%" align="center">                                    
                                    <thead>
                                        <tr>
                                            <th width="20%"></th>
                                            <th width="80%"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr class="opcion2_anular_accion">
                                            <td> <label for="txtIdAreaRegAnu_Accion_CAS">&Aacute;REA</label></td>
                                            <td> 
                                                <input type="text" name="txtIdAreaRegAnu_Accion_CAS" value="" id="txtIdAreaRegAnu_Accion_CAS" size="5" maxlength="5" class="textUpper cajas_opcion2_AnuAccion_CAS"/>
                                                <input type="text" name="txtDescAreaRegAnu_Accion_CAS" value="" id="txtDescAreaRegAnu_Accion_CAS" size="20" readonly="true" class="cajas_opcion2_AnuAccion_CAS"/>
                                            </td>
                                        </tr>
                                        <tr class="opcion2_anular_accion">
                                            <td> <label for="txtIdAccionRegAnu_Accion_CAS">ACCI&Oacute;N</label></td>
                                            <td> 
                                                <input type="text" name="txtIdAccionRegAnu_Accion_CAS" id="txtIdAccionRegAnu_Accion_CAS" value="" size="5" maxlength="5" class="textUpper cajas_opcion2_AnuAccion_CAS"/>
                                                <input type="text" name="txtDescAccionRegAnu_Accion_CAS" id="txtDescAccionRegAnu_Accion_CAS" value="" size="60" readonly="true" class="cajas_opcion2_AnuAccion_CAS"/>
                                            </td>                                      
                                        </tr>
                                        <tr class="opcion2_anular_accion">
                                            <td> <label for="txtFechaRegAnu_Accion_CAS">FECHA</label></td>
                                            <td>
                                                <input type="text" name="txtFechaRegAnu_Accion_CAS"  id="txtFechaRegAnu_Accion_CAS"   maxlength="10" size="15" class="cajas_opcion2_AnuAccion_CAS"/>
                                            </td>
                                        </tr>
                                        <tr class="opcion1_anular_accion td tdCent tdBot" >
                                            <td colspan="2"> <label for="txtNumInsAnu_Accion_CAS">SUMINISTRO</label>&nbsp;&nbsp;&nbsp;
                                                <input type="text" class="tdCent" name="txtNumInsAnu_Accion_CAS" id="txtNumInsAnu_Accion_CAS" value="" size="40" maxlength="8" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                                            </td>                                            
                                        </tr>
                                        <tr class="opcion1_anular_accion">
                                            <td></td>
                                            <td></td>
                                        </tr>
                                        <tr>
                                            <td id="tdBotonBuscarAccionAnu_Accion_CAS" class="tdCent tdBot"colspan="2">
                                                <button type="button" id="btn_buscarAccionesAnular_Anu_Accion_CAS" name="btn_buscarAccionesAnular_Anu_Accion_CAS">BUSCAR</button>
                                            </td>
                                        </tr>                                        
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div style="height: 10px"></div>
                            </td> 
                        </tr>
                        <tr>
                            <td>
                                <div id="id_tabla_AccionesAnular_Anu_Accion_CAS" >
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td></td>
                        </tr>
                        <tr>
                            <td></td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txtMotivoRegAnu_Accion_CAS" class="tdTop">MOTIVO ANULACI&Oacute;N</label>
                                <textarea name="txtMotivoRegAnu_Accion_CAS" id="txtMotivoRegAnu_Accion_CAS" rows="2" cols="65" class="textUpper" ></textarea>
                            </td>
                            
                        </tr>
                        <tr>
                            <td>
                                <div style="height: 10px"></div>
                            </td> 
                        </tr>
                        <tr>
                            <td align="center">
                                <button type="button" value="LIMPIAR" id="btnLimpiarRegAnu_Accion_CAS" name="btnLimpiarRegAnu_Accion_CAS" >NUEVO</button>
                                <button type="button" value="GUARDAR" id="btnGuardarRegAnu_Accion_CAS" name="btnGuardarRegAnu_Accion_CAS" >GUARDAR</button>
                                <input type="reset" value="LIMPIAR" id="btnLimpiarResetRegAnu_Accion_CAS" name="btnLimpiarResetRegAnu_Accion_CAS" />
                                <button type="button" value="CANCELAR" id="btnCancelarRegAnu_Accion_CAS" name="btnCancelarRegAnu_Accion_CAS" >CANCELAR</button>
                                <input type="hidden" id="idFlujoAnu_Accion_CAS" value="${flowExecutionUrl}"/>
                            </td> 
                        </tr>  
                    </tbody>
                </table>
            </form>
        </div>
    </div>
</div>

<div id="dialog-ConfirmaCancelarAnularOcu" title="MENSAJE DE CONFIRMACI&Oacute;N">    
</div>
<div id="dialog-ConfirmaGuardarAnularOcu" title="MENSAJE DE CONFIRMACI&Oacute;N">
</div>

<script type="text/javascript">    
    $(document).ready(function() {
        var listaSistemas = JSON.parse('${listaSistemasCAS}');
        inicializar_cas_anularAcciones(listaSistemas,'${fechaActual.getFecha()}','${listaAccionesOcurrenciasCAS}');
        after_ready_cas_anularAcciones();
    });    
</script>