<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c"%>
<%@ page import="java.util.*"%>
<jsp:useBean id="now" class="java.util.Date"/>
<div id="divRegistrarIncidencia">
    <div class="toggler">
        <div id="effect"  class="ui-widget-content ui-corner-all">
            <div id="titulo" class="w100">
                <p class="titulo1 ui-widget-header ui-corner-all">Registrar Incidencia</p>                    
            </div>
            <div>
                <hr>
                <div id="mensajeRI_Mac" class="mensaje">
                    <span class="lbinfo">
                        INGRESE LOS DATOS DE LA INCIDENCIA
                    </span>
                </div>
                <hr>
            </div> 
            <div id="divDatosRI_Mac">   
                <table class="w80">
                    <thead>
                        <tr>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>          
                        <tr>
                            <td>N&deg; DE INCIDENCIA</td>
                            <td colspan="3">
                                <input type="text" id="txtNumIncidenciaRI_Mac" name="txtNumIncidenciaRI_Mac" size="10" class="tdCent" readonly>                                            
                            </td>
                        </tr>
                        <tr>
                            <td class="etiqueta">(*)TIPO DE INCIDENCIA</td>
                            <td colspan="4">    
                                <input type="text" id="txtIdTipoIncidenciaTRI_Mac" name="txtIdTipoIncidenciaTRI_Mac" size="3" class="clTxtRI_Mac tdCent"/>
                                <input type="text" id="txtDesTipoIncidenciaTRI_Mac" name="txtDesTipoIncidenciaTRI_Mac" size="55" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td class="tituloDatosCenter tdTop">(*)INCIDENCIA</td>
                            <td colspan="4">
                                <input class="tdTop clTxtRI_Mac tdCent" type="text" id="txtIdCorrTipoIncidenciaRI_Mac" name="txtIdCorrTipoIncidenciaRI_Mac" size="3"/>
                                <textarea class="" type="text" id="txtDesCorrTipoIncidenciaRI_Mac" cols="62" rows="2" name="txtDesCorrTipoIncidenciaRI_Mac" disabled></textarea>       
                            </td>
                        </tr>
                        <tr>
                            <td class="etiqueta">SUMINISTRO</td>
                            <td colspan="2"><input type="text" id="txtNumSuministroRI_Mac" name="txtNumSuministroRI_Mac" size="15" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="10" class="tdCent clTxtRI_Mac" placeholder="B&Uacute;S. AVA. F3" />
                                <input type="button" id="btnVerificarSuministroRI_Mac" name="btnVerificarSuministroRI_Mac" value="Verificar" ></td>
                            <td colspan="2"><label id="mensajeVerificarNumSuministroRI_Mac" class="mensaje"></label></td>
                        </tr>    
                        <tr>
                            <td class="etiqueta">(*)PRIORIDAD DE ATENCI&Oacute;N DE LA INCIDENCIA</td>
                            <td colspan="4">
                                <input type="text" id="txtIdIncidenciaPrioridadTRI_Mac" name="txtIdIncidenciaPrioridadTRI_Mac" size="3" class="clTxtRI_Mac tdCent"/>
                                <input type="text" id="txtDesIncidenciaPrioridadTRI_Mac" name="txtDesIncidenciaPrioridadTRI_Mac" size="55" readonly/>
                            </td>
                        </tr> 
                        <tr>
                            <td class="etiqueta">TIEMPO ESTIMADO DE SOLUCI&Oacute;N</td>
                            <td colspan="4">
                                <input type="text" id="txtDiasEstimadoSolucionRI_Mac" name="txtDiasEstimadoSolucionRI_Mac" size="20" class="clTxtRI_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                                 D&iacuteas
                            </td>
                        </tr> 
                        <tr>
                            <td><br/></td>
                        </tr>               
                        <tr>
                            <td class="etiqueta" colspan="5">
                                <b>DIRECCI&Oacute;N DE LA INCIDENCIA</b>
                                <br/>
                                <hr><p/>
                            </td>
                        </tr>                                
                        <tr>
                            <td colspan="2"><input type="text" class="textUpper clTxtRI_Mac" id="txtViaRI_Mac" name="txtViaRI_Mac" size="64" maxlength="200"></td>
                            <td><input class="tdCent textUpper clTxtRI_Mac" type="text" id="txtNumeroRI_Mac" name="txtNumeroRI_Mac" size="15" maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>
                            <td><input class="tdCent textUpper clTxtRI_Mac" type="text" id="txtManzanaRI_Mac" name="txtManzanaRI_Mac" size="15" maxlength="5" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>
                            <td><input class="tdCent textUpper clTxtRI_Mac" type="text" id="txtLoteRI_Mac" name="txtLoteRI_Mac" size="9" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>
                        </tr>
                        <tr>
                            <td  class="tituloDatosCenter" colspan="2">(*)Calle, Jiron, Avenida</td>
                            <td  class="tituloDatosCenter" align="center">N&deg;</td>
                            <td  class="tituloDatosCenter" align="center">MZ</td>
                            <td  class="tituloDatosCenter" align="center">LOTE</td>
                        </tr>
                        <tr>
                            <td><input type="text" class="textUpper clTxtRI_Mac" id="txtZonaRI_Mac" name="txtZonaRI_Mac" size="28" maxlength="200"></td>
                            <td colspan="2"> 
                                <input type="text" id="txtIdProvinciaRI_Mac" name="txtIdProvinciaRI_Mac" size="3" class="tdCent clTxtId_SAP">
                                <input type="text" id="txtDesProvinciaRI_Mac" name="txtDesProvinciaRI_Mac" size="20" readonly>
                            </td>
                            <td colspan="2">
                                <input type="text" id="txtIdDistritoRI_Mac" name="txtIdDistritoRI_Mac" size="3" class="tdCent clTxtId_SAP">
                                <input type="text" id="txtDesDistritoRI_Mac" name="txtDesDistritoRI_Mac" size="18" readonly>
                            </td>                                    
                        </tr>
                        <tr>
                            <td  class="tituloDatosCenter">(*)Urbanizaci&oacute;n, barrio</td>
                            <td colspan="2" class="tituloDatosCenter">(*)Provincia de incidencia</td>
                            <td  class="tituloDatosCenter">(*)Distrito de incidencia</td>                                    
                        </tr>                              
                        <tr>                                    
                            <td class="etiqueta" colspan="5">
                                <br/>
                                <b>INFORMACI&Oacute;N DE LA INCIDENCIA</b>
                                <br/>
                                <hr><p/>                                        
                            </td>
                        </tr> 
                        <tr>
                            <td class="etiqueta" colspan="5">(*)REFERENCIA</td>
                        </tr>
                        <tr>
                            <td colspan="5">
                                <textarea class="textUpper clTxtRI_Mac" id="txtReferenciaRI_Mac" name="txtReferenciaRI_Mac" cols="115" maxlength="1024"></textarea>
                            </td>
                        </tr>
                        <tr>
                            <td class="etiqueta" colspan="5">(*)DESCRIPCI&OacuteN DE LA INCIDENCIA</td>
                        </tr>
                        <tr>
                            <td colspan="5"><textarea class="textUpper clTxtRI_Mac" id="txtBreveDescripcionIncidenciaRI_Mac" name="txtBreveDescripcionIncidenciaRI_Mac" cols="115" maxlength="1024"></textarea></td>
                        </tr>
                        <tr>
                            <td colspan="5"></td>
                        <tr/>
                        <tr>
                            <td colspan="5" align="center">
                                <button type="button" id="btnGuardarIncidenciaRI_Mac" name="btnGuardarIncidenciaRI_Mac" >REGISTRAR INCIDENCIA</button>
                                <button type="button" id="btnNuevoRI_Mac" name="btnNuevoRI_Mac">Nuevo</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>  
            <br>
            <input class="tdCent" type="hidden" id="txtFecha_RINCD" name="txtFecha_RINCD" size="15" readonly value="<fmt:formatDate value="${now}" pattern="dd/MM/yyyy"></fmt:formatDate>">
            <input class="tdCent" type="hidden" id="txtHora_RINCD" name="txtHora_RINCD" size="10" readonly value="<fmt:formatDate type="time" value="${now}" pattern="h:mm:ss a"></fmt:formatDate>">
            <input type="hidden" id="txtIdFlujoINC_incidencias" name="txtIdFlujoINC_incidencias" value="${flowExecutionUrl}"/>
        </div>
    </div>
    <div id="dialog-ConfirmarRegistrarIncidencia"></div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        after_ready_mac_registrarIncidencia(${listaTipoPrioridadIncidencia},${listaProvincias}, '${usuarioProvincia}', '${usuarioDistrito}', ${listaTipoIncidencia});
    });
</script>

