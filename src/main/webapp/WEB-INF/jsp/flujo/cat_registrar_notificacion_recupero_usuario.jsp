<%-- 
    Document   : cat_registrar_notificacion_recupero_usuario
    Created on : 20/05/2015, 10:30:10 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divRegistrarNotificacionRecuperoUsuarioRNRU_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR NOTIFICACI&Oacute;N RECUPERO DE USUARIO</p>        
            
                <div>
                    <input type="radio" name="radioRNRU_Cat" value="0"  checked id="rbtNumInscripcionRNRU_Cat" /><label for="rbtNumInscripcionRNRU_Cat">BUSCAR POR SUMINISTRO</label>
                    <input type="radio" name="radioRNRU_Cat" value="1"  id="rbtCodCatastralRNRU_Cat" /><label for="rbtCodCatastralRNRU_Cat">BUSCAR POR COD. CATASTRAL</label>
                    <input type="radio" name="radioRNRU_Cat" value="2"  id="rbtNoUsuarioEmpresaRNRU_Cat" /><label for="rbtNoUsuarioEmpresaRNRU_Cat">NO ES USUARIO DE LA EMPRESA</label>
                </div>
                <br/>
                <hr/>        
                <div id="mensajeRNRU_Cat" class="mensaje"><span class="lbinfo">INGRESE SUMINISTRO</span></div>            
                <hr/>
                <br />
                <table align="center" class="w100">
                    <tr>
                        <td>
                            <div id="div_1_RNRU_Cat">
                                <table width="95%" align="center" cellspacing="5" id="tablaNumSuministroRNRU_Cat">
                                    <tr>
                                        <td  colspan="2" class="tdCent">
                                            (*)SUMINISTRO &nbsp;
                                            <input type="text" id="txtNumInscripcionRNRU_Cat" name="txtNumInscripcionRNRU_Cat" size="40" maxlength="10"  class=" tdCent" tabindex="1" onkeydown="return permiteOnkeyDown(event,'num')" placeholder="B&Uacute;SQUEDA AVANZANZADA PRESIONANDO F3"/>
                                        </td>
                                    </tr>
                                </table>
                            </div>
                            <div id="div_2_RNRU_Cat">
                                <table width="95%" align="center"  id="tablaCodCastralRNRU_Cat">
                                    <tbody> 
                                        <tr><td></td></tr>
                                        <tr>
                                            <td align="center"><label for="txt_idProvinciaRNRU_Cat">(*)PROVINCIA</label></td>
                                            <td align="center"><label for="txt_idDistritoRNRU_Cat">(*)DISTRITO</label></td>
                                            <td align="center"><label for="txt_idSectorRNRU_Cat">(*)SECTOR</label></td>
                                            <td align="center"><label for="txt_idManzanaRNRU_Cat">(*)MANZANA</label></td>
                                            <td align="center"><label for="txt_idLoteRNRU_Cat">LOTE</label></td>
                                            <td align="center"><label for="txt_idSubLoteRNRU_Cat">SUBLOTE</label></td>                            
                                        </tr>

                                        <tr>
                                            <td align="center"><input type="text" id="txt_idProvinciaRNRU_Cat" name="txt_idProvinciaRNRU_Cat" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car');"/> <input type="text" id="txt_descProvinciaRNRU_Cat" name="txt_descProvinciaRNRU_Cat" class="w65 tdCent" readonly/></td>
                                            <td align="center"><input type="text" id="txt_idDistritoRNRU_Cat" name="txt_idDistritoRNRU_Cat" size="3" maxlength="3" onkeypress="return (event, 'num_car');" class="tdCent "/>  <input type="text" id="txt_descDistritoRNRU_Cat" name="txt_descDistritoRNRU_Cat" readonly  class="w65 tdCent"  /></td>
                                            <td align="center"><input type="text" id="txt_idSectorRNRU_Cat" name="txt_idSectorRNRU_Cat" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/>  <input type="text" id="txt_descSectorRNRU_Cat" name="txt_descSectorRNRU_Cat" class="w65 tdCent" readonly /></td>
                                            <td align="center"><input type="text" id="txt_idManzanaRNRU_Cat" name="txt_idManzanaRNRU_Cat" size="3" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/> <input type="text" id="txt_descManzanaRNRU_Cat" name="txt_descManzanaRNRU_Cat" class="w65 tdCent" readonly/></td>
                                            <td align="center"><input type="text" id="txt_idLoteRNRU_Cat" name="txt_idLoteRNRU_Cat" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/>  </td>
                                            <td align="center"><input type="text" id="txt_idSubLoteRNRU_Cat" name="txt_idSubLoteRNRU_Cat" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num');" class="tdCent "/></td>                            
                                            <td></td>
                                        </tr>
                                        <tr>
                                            <td colspan="6">
                                                <span class="lbinfo">(*) Campos obligatorios.</span>
                                            </td>
                                        </tr>                        
                                    </tbody>
                                </table>
                            </div>
                            <div id="div_3_RNRU_Cat"></div>
                            <div id="div_botonBuscarRNRU_Cat" align="center">
                                <button type="button" id="btnBuscarRNRU_Cat" name="btnBuscarRNRU_Cat"  title="BUSCAR">BUSCAR</button>
                            </div>
                        </td>
                    </tr>                    
                </table>
                <br/>
            <br/>            
            <div id="id_tabla_ResultadoBusquedaRNRU_Cat" >
            </div>            
            <br/>
            <div id="divLlenaDatosNotificacionRNRU_Cat">
                <table>
                    <thead>
                        <th width="80%"></th>
                        <th width="20%"></th>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdTop">
                                <table cellspacing="5" class="tdIzq">                                
                                    <thead>
                                        <tr>
                                            <th width="15%"></th>
                                            <th width="40%"></th>
                                            <th width="45%"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td> <label for="txtNumSumiRNRU_cat">&nbsp;&nbsp;&nbsp;SUMINISTRO</label></td>
                                            <td colspan="2"><input type="text" id="txtNumSumiRNRU_cat" style="width: 100%;" class="textUpper toLimpiarRNRU_Cat" align="left" readonly> </td>
                                        </tr>
                                        <tr>
                                            <td><label for="txtNombresUsuarioRNRU_cat">(*)NOMBRES</label></td>
                                            <td colspan="2"> <input type="text" id="txtNombresUsuarioRNRU_cat" name="txtNombresUsuarioRNRU_cat" style="width: 100%;"  class="textUpper toEditRNRU_Cat toLimpiarRNRU_Cat toModificarRNRU_Cat"  maxlength="50" readonly /> </td>
                                        </tr>
                                        <tr>
                                            <td><label for="txtNombresUsuarioRNRU_cat">(*)APELLIDO &nbsp;&nbsp;&nbsp;PATERNO</label></td>
                                            <td colspan="2"> <input type="text" id="txtApPaternoUsuarioRNRU_cat" name="txtApPaternoUsuarioRNRU_cat" style="width: 100%;"  class="textUpper toEditRNRU_Cat toLimpiarRNRU_Cat toModificarRNRU_Cat"  maxlength="50" readonly /> </td>
                                        </tr>
                                        <tr>
                                            <td><label for="txtNombresUsuarioRNRU_cat">(*)APELLIDO &nbsp;&nbsp;&nbsp;MATERNO</label></td>
                                            <td colspan="2"> <input type="text" id="txtApMaternoUsuarioRNRU_cat" name="txtApMaternoUsuarioRNRU_cat" style="width: 100%;"  class="textUpper toEditRNRU_Cat toLimpiarRNRU_Cat toModificarRNRU_Cat"  maxlength="50" readonly /> </td>
                                        </tr>
                                        <tr>
                                            <td><label for="txtDireccionPredioRNRU_cat">(*)DIRECCI&Oacute;N</label></td>
                                            <td colspan="2"> <textarea id="txtDireccionPredioRNRU_cat" name="txtDireccionPredioRNRU_cat" style="width: 100%;"  class="textUpper toEditRNRU_Cat toLimpiarRNRU_Cat"  cols="" rows="" readonly ></textarea></td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <input type="hidden" id="txtLotePredioUsuarioRNRU_Cat" name="txtLotePredioUsuarioRNRU_Cat" class="toLimpiarRNRU_Cat"/>
                                                <input type="hidden" id="txtSubLotePredioUsuarioRNRU_Cat" name="txtSubLotePredioUsuarioRNRU_Cat" class="toLimpiarRNRU_Cat"/>
                                                <input type="hidden" id="txtidCorrRecuperoDirectoGeneradoRNRU_Cat" name="txtidCorrRecuperoDirectoGeneradoRNRU_Cat" class="toLimpiarRNRU_Cat"/>
                                            </td>
                                        </tr>
                                    </tbody>                                
                                </table>
                            </td>
                            <td>
                                <div id="divTablaRecuperoDirectoObservadoRNRU_Cat" class="tdCent W90"></div>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3">
                                
                            </td>
                        </tr>
                        <tr>
                            <td colspan="3" class="tdCent">
                                <div>
                                    <button type="button" id="btnGuardarRNRU_cat" name="btnGuardarRNRU_cat" title="GUARDAR NOTIFICACI&Oacute;N" disabled>GUARDAR</button>&nbsp;&nbsp;
                                    <button type="button" id="btnImprimirRNRU_cat" name="btnEliminarRNRU_cat" title ="IMPRIMIR NOTIFICAC&Oacute;N" disabled>IMPRIMIR</button>
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <input type="hidden" id="idFlujoRNRU_Cat" value="${flowExecutionUrl}">
            <input type="hidden" id="txtIdProvinciaUsuarioRNRU_Cat" name="txtIdProvinciaUsuarioRNRU_Cat" value="${usuarioProvincia}"/>
            <input type="hidden" id="txtIdDistritoUsuarioRNRU_Cat" name="txtIdDistritoUsuarioRNRU_Cat" value="${usuarioDistrito}"/>
        </div>
    </div>
    <div id="dialog_confirmaRegistroNotificacionRecuperoUsuarioRNRU_Cat">
    </div>
</div>
<script type="text/javascript">
    inicializa_cat_registrar_notificacion_recupero_usuario(${listaProvincias},'${usuarioProvincia}','${usuarioDistrito}');
    $(document).ready(function(){
        after_ready_cat_registrar_notificacion_recupero_usuario();
    });
</script>
