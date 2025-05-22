<%-- 
    Document   : solicitudAtencionProblemaAlcanceGeneral
    Created on : 23/10/2012, 03:01:24 PM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib uri="http://java.sun.com/jstl/core" prefix="c"%>
<%@ page import="java.util.*"%>
<jsp:useBean id="now" class="java.util.Date"/>
<div id="divRegistrarProblema">
    <div class="toggler">
            <div id="effect"  class="ui-widget-content ui-corner-all">
                    <div id="titulo" class="w100">
                        <p class="titulo1 ui-widget-header ui-corner-all">Registrar Problema</p>                    
                    </div>
                    <div>
                        <hr>
                        <div id="mensaje_SAP" class="mensaje">
                            <span class="lbinfo">
                                INGRESE LOS DATOS DE LA SOLICITUD
                            </span>
                        </div>
                        <hr>
                    </div>
                    <div id="divDatosSAP_Mac">   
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
                                        <td class="etiqueta" colspan="5">
                                            <b>PROBLEMA</b><br/><hr><p></p>
                                        </td>
                                    </tr>
                                    <tr hidden="true">                                        
                                        <td>N&deg; DE SOLICITUD</td>
                                        <td colspan="3">
                                            <input type="text" id="txtnumSolicitud_SAP" name="txtnumSolicitud_SAP" size="10" class="tdCent" disabled>                                            
                                            <input type="button" id="btnVerProManObr_SAP" name="btnVerProManObr_SAP" value="Ver programas de mantenimientos y obras"></td>
                                        </td>
                                    </tr>
                                    
                                    <tr hidden="true">                                        
                                        <td class="etiqueta">(*)TIPO PROBLEMA</td>
                                        <td colspan="4">    
                                            <input type="text" id="txtIdTipoProblema_SAP" name="txtIdTipoProblema_SAP" size="3" class="clTxt_SAP tdCent"/>
                                            <input type="text" id="txtDesTipoProblema_SAP" name="txtDesTipoProblema_SAP" size="56" disabled/>                                        
                                        </td>
                                    </tr>
                                    
                                    <tr hidden="true">                                        
                                        <td class="tituloDatosCenter tdTop">(*)PROBLEMA</td>
                                        <td colspan="4">                                            
                                            <input class="tdTop clTxt_SAP tdCent" type="text" id="txtIdProblema_SAP" name="txtIdProblema_SAP" size="3"/>
                                            <!--<input class="tdTop" type="text" id="txtDesProblema_SAP" name="txtDesProblema_SAP" disabled style="width: 80%"/>-->
                                            <textarea class="tdTop" type="text" id="txtDesProblema_SAP" cols="63" rows="2" name="txtDesProblema_SAP" disabled></textarea>
                                        </td>
                                    </tr>
                                    
                                    <tr>                                        
                                        <td class="etiqueta">(*)ID PROBLEMA</td>
                                        <td colspan="4">    
                                            <input type="text" id="txtProblema_SAP" name="txtProblema_SAP" size="3" class="clTxt_SAP tdCent"/>
                                            <input type="text" id="txtDescProblema_SAP" name="txtDescProblema_SAP" size="56" disabled/>
                                        </td>
                                    </tr>
                                    
                                    <tr>                                       
                                        <td class="etiqueta" colspan="1">(*)MODALIDAD DE ATENCIÓN</td>
                                        <td colspan="4">
                                            <input type="text" id="txtIdModAtencion_SAP" name="txtIdModAtencion_SAP" size="3" class="clTxt_SAP tdCent"/>
                                            <input type="text" id="txtDesModAtencion_SAP" name="txtDesModAtencion_SAP" size="10" disabled/>
                                            &nbsp;
                                            FORMATO&nbsp; <label type="text" id="lblFormato_SAP" name="lblFormato_SAP" class="lbinfo"></label>
                                            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                            PLAZO:&nbsp; <label type="text" id="lblPlazoAtencion_SAP" name="lblPlazoAtencion_SAP" class="lbinfo"></label>
                                            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                            N° INSCRIPCIÓN:&nbsp; <label type="text" id="lblRequiereNumInscripcion_SAP" name="lblRequiereNumInscripcion_SAP" class="lbinfo"></label>
                                        </td>
                                    </tr>                                    
                                    <tr>
                                        <td class="etiqueta" colspan="5">(*)DESCRIPCI&OacuteN PROBLEMA</td>
                                    </tr>
                                    <tr>
                                        <td colspan="5">                                            
                                            <textarea class="textUpper clTxt_SAP" id="txtBreveDescripcionProblema_SAP" name="txtBreveDescripcionProblema_SAP" cols="115" maxlength="1024"></textarea>
                                        </td>
                                    </tr>
                                    <tr>                                        
                                        <td class="etiqueta">SOLICITUD NO ATENDIDA</td>
                                        <td colspan="4">    
                                            <input type="text" id="txtSolicitudNoAtendida_SAP" name="txtSolicitudNoAtendida_SAP" size="15" class="clTxt_SAP tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"/>                                            
                                        </td>
                                    </tr>
                                    <tr hidden="true">
                                        <td class="etiqueta" colspan="2">(*)PRIORIDAD DE ATENCIÓN</td>
                                        <td colspan="2">
                                            <input type="text" id="txtIdPrioridadAtencion_SAP" name="txtIdPrioridadAtencion_SAP" size="3" class="clTxt_SAP tdCent"/>
                                            <input type="text" id="txtDesPrioridadAtencion_SAP" name="txtDesPrioridadAtencion_SAP" size="18" disabled/>
                                        </td>
                                    </tr> 
                                    <tr hidden="true">
                                        <td class="etiqueta" colspan="2">(*)TIPO DE CONOCIMIENTO DEL PROBLEMA</td>
                                        <td colspan="2">
                                            <input type="text" id="txtIdTipoConocimientoProblema_SAP" name="txtIdTipoConocimientoProblema_SAP" size="3" class="clTxt_SAP"/>
                                            <input type="text" id="txtDesTipoConocimientoProblema_SAP" name="txtDesTipoConocimientoProblema_SAP" size="18" disabled/>
                                        </td>
                                    </tr>
                                    <tr id="trTipoConocimientoProblemaOtro">
                                        <td class="etiqueta" colspan="3"></td>
                                        <td colspan="2"><input type="text" class="textUpper" id="txtTipoConocimientoProblemaOtro_SAP" name="txtTipoConocimientoProblemaOtro_SAP" size="29" hidden="true"/></td>
                                    </tr>
                                    <tr>
                                        <td><br/></td>
                                    </tr>     
                                    <tr>
                                        <td class="etiqueta" colspan="5">
                                            <b>SOLICITANTE</b><br/><hr><p></p>                                            
                                        </td>
                                    </tr>                                
                                    <tr>
                                        <td class="etiqueta">SUMINISTRO</td>
                                        <td>
                                            <input type="text" id="txtNumSuministro_SAP" name="txtNumSuministro_SAP" size="15" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="10" class="tdCent clTxt_SAP" placeholder="B&Uacute;S. AVA. F3" />
                                            <input type="button" id="btnVerificarSuministro_SAP" name="btnVerificarSuministro_SAP" value="Verificar" >                                            
                                        </td>    
                                        <td colspan="3">
                                            <label id="mensajeVerificarNumSuministro_SAP" class="mensaje"></label>
                                        </td>
                                    </tr>
                                    <tr>
                                        <td class="etiqueta">(*)TIPO DE SOLICITANTE</td>
                                        <td class="etiqueta">(*)TIPO DE DOCUMENTO</td>
                                        <td class="etiqueta">(*)N° DOCUMENTO (DNI/CE)</td>                                        
                                    </tr>
                                    <tr>
                                        <td>
                                            <input type="text" id="txtIdTipoSolicitanteProblema_SAP" name="txtIdTipoSolicitanteProblema_SAP" size="5" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')" class="clTxt_SAP tdCent clDatosSuministroSinNombresYApellidos_SAP clDatosSolicitanteTipoSolicitante_SAP">
                                            <input type="text" id="txtDesTipoSolicitanteProblema_SAP" name="txtDesTipoSolicitanteProblema_SAP"  class="textUpper" size = "23"  disabled>                                            
                                        </td>
                                        <td>
                                            <input type="text" id="txtIdTipoDocumento_SAP" name="txtIdTipoDocumento_SAP" size="5" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')" class="clTxt_SAP clDocCliSol_SAP tdCent clDatosSuministroSinNombresYApellidos_SAP clDatosSolicitanteTipoDocumentoMumeroDocumento_SAP">
                                            <input type="text" id="txtDesDocumento_SAP" name="txtDesDocumento_SAP"  class="textUpper" size = "23"  disabled>                                            
                                        </td>
                                        <td>
                                            <input type="text" id="txtNumDocumento_SAP" name="txtNumDocumento_SAP" size="23" onkeydown="return permiteOnkeyDown(event, 'num')" class="clTxt_SAP clDocCliSol_SAP tdCent clDatosSuministroSinNombresYApellidos_SAP clDatosSolicitanteTipoDocumentoMumeroDocumento_SAP">                                            
                                        </td>
                                        <td>
                                            <button type="button" id="btnBuscarCliente_SAP" name="btnBuscarCliente_SAP" >BUSCAR</button>
                                        </td>                                                                                
                                    </tr>
                                    <tr class="trPersonaSol_SAP">
                                        <td  class="tituloDatosCenter">(*)NOMBRE</td>
                                        <td  class="tituloDatosCenter">(*)APELLIDO PATERNO</td>
                                        <td  class="tituloDatosCenter"  colspan="3">(*)APELLIDO MATERNO</td>                                        
                                    </tr>
                                    <tr class="trPersonaSol_SAP">
                                        <td ><input class="textUpper clTxt_SAP clDatCliSol_SAP clDatCliSinTelEmaSol_SAP clDatosSuministroSoloNombresYApellidos_SAP  clDatosSolicitanteNombresApelllidos_SAP" type="text" id="txtNombres_SAP" name="txtNombres_SAP" size="35" maxlength="50" onkeypress="return permiteOnkeyPress(event, 'car')"></td>
                                        <td><input type="text" class="textUpper clTxt_SAP clDatCliSol_SAP clDatCliSinTelEmaSol_SAP clDatosSuministroSoloNombresYApellidos_SAP  clDatosSolicitanteNombresApelllidos_SAP" id="txtApePaterno_SAP" name="txtApePaterno_SAP" size="35" maxlength="30" onkeypress="return permiteOnkeyPress(event, 'car')"></td>
                                        <td colspan="3"><input type="text" class="textUpper clTxt_SAP clDatCliSol_SAP clDatCliSinTelEmaSol_SAP clDatosSuministroSoloNombresYApellidos_SAP  clDatosSolicitanteNombresApelllidos_SAP" id="txtApeMaterno_SAP" name="txtApeMaterno_SAP" size="35" maxlength="30" onkeypress="return permiteOnkeyPress(event, 'car')"></td>                                        
                                    </tr>
                                    <tr id="tdRazonSocial_SAP" class="trInstitucionSoliRRS_Mac">
                                        <td class="etiqueta">RAZÓN SOCIAL</td>
                                        <td colspan="4"><input type="text" class="textUpper clTxt_SAP clDatCliSol_SAP clDatCliSinTelEmaSol_SAP" id="txtRazSocial_SAP" name="txtRazSocial_SAP" size="83" maxlength="200"></td>
                                    </tr>
                                    <tr>
                                        <td  class="tituloDatosCenter">TELÉFONO</td>
                                        <td  class="tituloDatosCenter" colspan="4">CORREO ELECTRÓNICO (OBLIGATORIO PARA SOLICITUD VIA WEB)</td>
                                    </tr>  
                                    <tr>
                                        <td><input type="text" id="txtTelefono_SAP" name="txtTelefono_SAP" size="30" maxlength="20" onkeydown="return permiteOnkeyDown(event, 'num')" class="clTxt_SAP clDatCliSol_SAP clDatosSuministroSinNombresYApellidos_SAP  clDatosSolicitanteTelefonoEmail_SAP"></td>
                                        <td colspan="3"><input type="text" id="txtEmail_SAP" name="txtEmail_SAP" size="65" maxlength="100" class="clTxt_SAP clDatCliSol_SAP clDatosSuministroSinNombresYApellidos_SAP  clDatosSolicitanteTelefonoEmail_SAP"></td>
                                        <td><label id="lblMsjeEmail_SAP" class="lbFracaso"></label></td>
                                    </tr>
                                    <tr>
                                        <td><br/></td>
                                    </tr>           
                                    <tr>
                                        <td class="etiqueta" colspan="5">
                                            <b>DIRECCIÓN</b><br/><hr><p></p>                                            
                                        </td>
                                    </tr>                                                                    
                                    <tr>                                        
                                        <td class="tituloDatosCenter">(*)PROVINCIA SUMINISTRO</td>
                                        <td class="tituloDatosCenter">(*)DISTRITO SUMINISTRO</td>
                                        <td class="tituloDatosCenter" >(*)ZONA</td>
                                 <!--       <td  class="tituloDatosCenter" colspan="2">(*)URBANIZACION, BARRIO</td>  -->
                                    </tr>
                                    <tr>                                        
                                        <td>
                                            <input type="text" id="txtIdProvincia_SAP" name="txtIdProvincia_SAP" size="3" class="tdCent clTxtId_SAP">
                                            <input type="text" id="txtDesProvincia_SAP" name="txtDesProvincia_SAP" size="22" disabled>
                                        </td>
                                        <td>
                                            <input type="text" id="txtIdDistrito_SAP" name="txtIdDistrito_SAP" size="3" class="tdCent clTxtId_SAP" onBlur="return obtenerZV();">
                                            <input type="text" id="txtDesDistrito_SAP" name="txtDesDistrito_SAP" size="22" disabled>
                                        </td>
                                        <td colspan="3" style="display: none;"><input type="text" class="textUpper clTxt_SAP clDatosSuministroSinNombresYApellidos_SAP clDatosSolicitanteDireccion_SAP" id="txtBarrio_SAP" name="txtBarrio_SAP" size="50" maxlength="200"></td> 
                                        <td colspan="3">
                                            <input type="text" id="txtNumZona_SAP" name="txtNumZona_SAP" class="w15 tdCent textUpper clDatosSolicitanteTipoSolicitante_SAP "  tabindex="16">
                                            <input type="text" id="txtTipoZona_SAP" name="txtTipoZona_SAP" class="w15 textUpper clDatosSolicitanteDireccion_SAP" readonly >
                                            <input type="text" id="txtDescZona_SAP" name="txtDescZona_SAP" class="w55 textUpper clDatosSolicitanteDireccion_SAP" readonly >

                                        </td>
                                    </tr>
                                    <tr>                                        
                                 <!--       <td  class="tituloDatosCenter" colspan="2">(*)CALLE, JIRON, AVENIDA</td> -->
                                        <td class="tdIzq">(*)V&Iacute;A</td> 
                                        <td  class="tdIzq" align="center">MANZANA</td>                                        
                                        <td  class="tdIzq" align="center">LOTE</td>
                                        <td  class="tdIzq" align="center">NUMERO</td>
                                    </tr>
                                    <tr>
                                        <td colspan="2" style="display: none;"><input type="text" class="textUpper clTxt_SAP clDatosSuministroSinNombresYApellidos_SAP clDatosSolicitanteDireccion_SAP" id="txtCalle_SAP" name="txtCalle_SAP" size="64" maxlength="200"></td>  
                                        <td class="tdIzq"><input type="text" id="txtNumVia_SAP" name="txtNumVia_SAP" class="w15 tdCent clDatosSolicitanteTipoSolicitante_SAP " tabindex="18" >
                                            <input type="text" id="txtTipoVia_SAP" name="txtTipoVia_SAP" class="w15 clDatosSolicitanteDireccion_SAP" readonly >
                                            <input type="text" id="txtDescVia_SAP" name="txtDescVia_SAP" class="w55 clDatosSolicitanteDireccion_SAP" readonly >
                                        </td>
                                        <td><input class="tdCent textUpper clDatosSolicitanteDireccion_SAP" type="text" list="datalistManzanasMuniSAP" id="txtManzana_SAP" name="txtManzana_SAP" size="32" tabindex="21" onkeydown="return permiteOnkeyDown(event, 'num_car')"></td>
                                        <td><input class="tdCent textUpper clTxt_SAP clDatosSuministroSinNombresYApellidos_SAP clDatosSolicitanteDireccion_SAP" type="text" id="txtLote_SAP" name="txtLote_SAP" size="10" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>
                                        <td><input class="tdCent textUpper clTxt_SAP clDatosSuministroSinNombresYApellidos_SAP clDatosSolicitanteDireccion_SAP" type="text" id="txtNumero_SAP" name="txtNumero_SAP" size="15" maxlength="6" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></td>                                        
                                    </tr>
                                    <tr>   
                                        <td  class="etiqueta" colspan="3">REFERENCIA</td>   
                                    </tr>
                                    <tr>
                                        <td colspan="4"><input type="text" class="textUpper clTxt_SAP" id="txtRef_SAP" name="txtRef_SAP" style="width: 98%" maxlength="100"></td>
<!--                                        <td colspan="2">ENTRE: <input type="text" class="textUpper clTxt_SAP" id="txtEntreCalle01_SAP" name="txtEntreCalle01_SAP" size="50" maxlength="100"></td>
                                        <td colspan="3">Y: <input type="text" class="textUpper clTxt_SAP" id="txtEntreCalle02_SAP" name="txtEntreCalle02_SAP" size="48" maxlength="100"></td>-->
                                    </tr>
                                    <tr>
                                        <td colspan="2"><input class="tdCent textUpper autocomp clTxt_SAP clDatosSuministroSinNombresYApellidos_SAP clDatosSolicitanteDireccion_SAP" type="text"  id="txtDireccionCompleta_SAP" name="txtDireccionCompleta_SAP" size="70" onkeydown="return permiteOnkeyDown(event, 'num_car')"></td>
                                        <td colspan="2"><button type="button" id="btnAceptarDireccion_SAP" name="btnAceptarDireccion_SAP" class="clDatosSolicitanteTipoSolicitante_SAP" style="width:100%">DIRECCION DEL PROBLEMA</button></td>
                                    </tr>                                    
<!--                                    <tr>   
                                            <td class="etiqueta" colspan="5">
                                            <br/>
                                            <b>INFORMACIÓN DE LA SOLICITUD</b>
                                            <br/>
                                            <hr><p/>                                        
                                        </td>
                                    </tr>                                                                         -->
                                    <tr>
                                        <td colspan="5"></td>
                                    <tr/>
                                    <tr>
                                        <td colspan="5"></td>
                                    <tr/>
                                    <tr>
                                        <td colspan="5" align="center">
                                            <!--<button type="button" id="btnEnviarSolicitud_SAP" name="btnEnviarSolicitud_SAP" >Enviar Solicitud</button>-->
                                            <button type="button" id="btnGuardarSolicitud_SAP" name="btnGuardarSolicitud_SAP" >REGISTRAR PROBLEMA</button>
                                            <button type="button" id="btnImprimir_SAP" name="btnImprimir_SAP">Imprimir</button>
                                            <button type="button" id="btnNuevo_SAP" name="btnNuevo_SAP">Nuevo</button>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>
                        </div>  
                    <br>
                <input class="tdCent" type="hidden" id="txtFecha_SAP" name="txtFecha_SAP" size="15" readonly value="<fmt:formatDate value="${now}" pattern="dd/MM/yyyy"></fmt:formatDate>">
                <input class="tdCent" type="hidden" id="txtHora_SAP" name="txtHora_SAP" size="10" readonly value="<fmt:formatDate type="time" value="${now}" pattern="h:mm:ss a"></fmt:formatDate>">
                <input type="hidden" id="txtIdFlujoSAP_reclamos" name="txtIdFlujoSAP_reclamos" value="${flowExecutionUrl}"/>
                <input type="hidden" id="txtHHNumeroSuministro_SAP" name="txtHHNumeroSuministro_SAP"/>                
            </div>
    </div>
    <div id="dialog-ConfirmarRegistrarProblema"></div>
    <datalist id="datalistManzanasMuniSAP"></datalist>
</div>
<script type="text/javascript">
    function getProvinciasSAP(){return ${listaProvinciaSF};}
    function getListaManzanasMunicipalesSAP(){ return ${listaManzanaMunicipal};}     
    //inicializar_cat_mantenimientoCicloDetalle();
    $(document).ready(function() {
    <%--
    after_ready_mac_solicitudAtencionProblema(${listaTipoModalidadProblemaReclamo},${listaTipoPrioridadAtencionProblema},${listaTipoReclamoProblemaOperacionalGeneral},${listaTipoReclamoProblemaParticularOperacional},${listaTipoReclamoProblemaParticularComercialNRF},
    ${listaTipoReclamoProblemaGeneralComercialNRF},${listaProvincias}, '${usuarioProvincia}', '${usuarioDistrito}');
    --%>
    var modalidadPresentacion = ${listaTipoModalidadProblemaReclamo}.filter(function(modalidadPresentacion) {
        return modalidadPresentacion.id !== '4' && modalidadPresentacion.id !== '5'; 
    });    
    var listaTipoDoc = JSON.parse('${listaTipoDocSolicitante}');
    var listaTipoDocSoloDNICarnetExtranjeria=[listaTipoDoc[0],listaTipoDoc[2]];
    var listaTipoSolicitanteProblema = JSON.parse('${listaTipoSolicitanteProblema}');
    var listaProblema = JSON.parse('${listaProblema}');
    after_ready_mac_registrarProblema(modalidadPresentacion,${listaTipoPrioridadAtencionProblema},${listaProvincias}, '${usuarioProvincia}', '${usuarioDistrito}', ${listaTipoProblema}, ${listaTipoConocimientoProblema}, listaTipoDocSoloDNICarnetExtranjeria, listaTipoSolicitanteProblema, listaProblema);
    });
</script>
<!--</html>-->

