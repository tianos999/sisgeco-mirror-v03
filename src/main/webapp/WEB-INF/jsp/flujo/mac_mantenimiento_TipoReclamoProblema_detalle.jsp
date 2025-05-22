<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divMTRPD_Mac">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${idCorrTipoReclamoProblema == -1}">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR TIPO RECLAMO PROBLEMA</p>
            </c:if>
            <c:if test="${idCorrTipoReclamoProblema != -1}">
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR TIPO RECLAMO PROBLEMA</p>
            </c:if>
            <hr /><div class="mensaje" id="mensajeMTRPD_Mac"><span class="lbinfo"></span></div><hr />
            <div class="w100 center">
                <table>
                    <thead>
                        <tr><th class="w25"></th><th class="w25"></th><th class="w25"></th><th class="w25"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>Id </td>
                            <td colspan="3">                              
                                <input class="txtLabel w25 tdIzq" type="text" class="tdCent"  name="idMTRP_Mac" id="idMTRP_Mac" value="" />
                            </td>
                        </tr>                        
                        <tr>
                            <td>Reclamo/Problema </td>
                            <td colspan="3">                              
                                <!--<div id="div_reclamoProblemaMTRP_Mac"><input class="txtLabel w25 tdIzq" type="text" class="tdCent cl_MTRP_Mac"  name="reclamoProblemaMTRP_Mac" id="reclamoProblemaMTRP_Mac" value="" /></div>-->
                                <div id="div_rdoReclamoProblemaMTRP_Mac">
                                <input type="radio"  id="rdoReclamoMTRP_Mac"  name="rdoReclamoProblemaMTRP_Mac"/><label for="rdoReclamoMTRP_Mac" class="etiqueta">RECLAMO</label>&nbsp;&nbsp;                                    
                                <input type="radio"  id="rdoProblemaMTRP_Mac"  name="rdoReclamoProblemaMTRP_Mac"/><label for="rdoProblemaMTRP_Mac" class="etiqueta">PROBLEMA</label>
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Descripci&oacute;n</td>
                            <td colspan="3"><input type="text" class="w95 cl_MTRP_Mac"  name="descripcion_MTRP_Mac" id="descripcion_MTRP_Mac" maxlength="500" value="" /> </td>

                        </tr>
                        <tr>
                            <td>(*)Clase</td>
                            <td colspan="3">                              
                                <input type="text" class="tdCent cl_MTRP_Mac" size="5" name="idClaseMTRP_Mac" id="idClaseMTRP_Mac" value="" />
                                <input type="text"  class="w85 cl_MTRP_Mac"  readonly name="descClaseMTRP_Mac" id="descClaseMTRP_Mac" value="" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Tipo</td>
                            <td colspan="3">
                                <input type="text" class="tdCent cl_MTRP_Mac" size="5" name="idTipoMTRP_Mac" id="idTipoMTRP_Mac" value=""/>
                                <input type="text" class="w85 cl_MTRP_Mac" readonly name="descTipoMTRP_Mac" id="descTipoMTRP_Mac" value=""/>                                
                            </td>

                            <td></td>
                        </tr>                       
                        <tr>
                            <td>(*)Abreviatura</td>
                            <td colspan="2"><input type="text" class="tdCent cl_MTRP_Mac"  name="abreviatura_MTRP_Mac" id="abreviatura_MTRP_Mac" class="w40" value="" /> </td>
                            <td></td>
                        </tr>                        
                        <tr>
                            <td>(*)&Aacute;rea a derivar</td>
                            <td colspan="2">
                                <input type="text" class="tdCent cl_MTRP_Mac" size="5" name="idAreaSiguienteMTRP_Mac" id="idAreaSiguienteMTRP_Mac" value=""/>
                                <input type="text" readonly name="descAreaSiguienteMTRP_Mac" id="descAreaSiguienteMTRP_Mac" value="" class="w70 cl_MTRP_Mac"/>                                
                            </td>
                            <td></td>
                        </tr>
                        <tr>
                            <td>Sub Tipo Facturaci&oacute;n</td>
                            <td colspan="2">
                                <input type="text" class="tdCent cl_MTRP_Mac" size="5" name="idSubTipoFacturacionMTRP_Mac" id="idSubTipoFacturacionMTRP_Mac" value=""/>
                                <input type="text" readonly name="descSubTipoFacturacionMTRP_Mac" id="descSubTipoFacturacionMTRP_Mac" value="" class="w70 cl_MTRP_Mac"/>                                
                            </td>
                            <td></td>
                        </tr>                        
                        <tr>
                            <td>Requiere Inspecci&oacute;n</td>
                            <td colspan="2">
                                <input type="checkbox" class="tdCent cl_MTRP_Mac"  name="cb_is_requiere_inspeccion_MTRP_Mac" id="cb_is_requiere_inspeccion_MTRP_Mac" value="" />                                 
                                Opcional
                                <input type="checkbox" class="tdCent cl_MTRP_Mac"  name="cb_is_requiere_inspeccion_opcional_MTRP_Mac" id="cb_is_requiere_inspeccion_opcional_MTRP_Mac" value=""/>
                            </td>
                            <td></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td>Requiere Suministro</td>
                            <td colspan="2"><input type="checkbox" class="tdCent cl_MTRP_Mac"  name="cb_is_requiere_num_inscripcion_MTRP_Mac" id="cb_is_requiere_num_inscripcion_MTRP_Mac" class="w40 cl_MTRP_Mac" value="" /> </td>
                            <td></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td>Habilitado</td>
                            <td colspan="2"><input type="checkbox" class="tdCent cl_MTRP_Mac"  name="cb_habilitado_MTRP_Mac" id="cb_habilitado_MTRP_Mac" class="w40 cl_MTRP_Mac" value="" /> </td>
                            <td></td>
                            <td></td>
                        </tr>
                        <tr><td colspan="4"><br/></td></tr>
                        <tr><td colspan="4"><b>PLAZO</b><hr/></td></tr>


                        <tr>
                            <td>Es Considerado Un Reclamo</td>
                            <td><input type="checkbox" class="tdCent cl_MTRP_Mac"  name="cb_is_reclamo_MTRP_Mac" id="cb_is_reclamo_MTRP_Mac" class="w40" value="" /> </td>
                            <td>Es Considerado Un Problema</td>
                            <td><input type="checkbox" class="tdCent cl_MTRP_Mac"  name="cb_is_problema_MTRP_Mac" id="cb_is_problema_MTRP_Mac" class="w40" value="" /> </td>                            
                        </tr>
                        <tr>
                            <td>(*)Tipo de Dias a Plazo por Reclamo</td>
                            <td>
                                <input type="text" class="tdCent cl_MTRP_Mac" size="3" name="idTipo_dias_Plazo2MTRP_Mac" id="idTipo_dias_Plazo2MTRP_Mac" value=""/>
                                <input type="text" class="w65 cl_MTRP_Mac" readonly name="descTipo_dias_Plazo2MTRP_Mac" id="descTipo_dias_Plazo2MTRP_Mac" value=""/>                                
                            </td>
                            <td>(*)Tipo de Dias a Plazo por Problema</td>
                            <td>
                                <input type="text" class="tdCent cl_MTRP_Mac" size="3" name="idTipo_dias_PlazoMTRP_Mac" id="idTipo_dias_PlazoMTRP_Mac" value=""/>
                                <input type="text" class="w65 cl_MTRP_Mac" readonly name="descTipo_dias_PlazoMTRP_Mac" id="descTipo_dias_PlazoMTRP_Mac" value=""/>                                
                            </td>
                        </tr>
                        <tr>
                            <td>(*)Plazo Atenci&oacute;n por Reclamo</td>
                            <td><input type="text" class="tdCent cl_MTRP_Mac"  name="plazo_atencion_reclamo_MTRP_Mac" id="plazo_atencion_reclamo_MTRP_Mac" class="w50" onkeydown="return permiteOnkeyDown(event, 'num')" value="" /> </td>
                            <td>(*)Plazo Atenci&oacute;n por Problema</td>
                            <td ><input type="text" class="tdCent cl_MTRP_Mac"  name="plazo_atencion_problema_MTRP_Mac" id="plazo_atencion_problema_MTRP_Mac" class="w50" onkeydown="return permiteOnkeyDown(event, 'num')" value="" /> </td>
                        </tr>
                        <tr><td colspan="4"><br/></td></tr>
                        <tr><td colspan="4"><b>MEDIOS PROBATORIOS</b><hr/></td></tr>
                        <tr>
                            <td>Medio Probatorio</td>
                            <td colspan="3">                              
                                <input type="text" class="tdCent cl_MTRP_Mac cl_MP_MTRP_Mac" size="5" name="idMedioProbatorioMTRP_Mac" id="idMedioProbatorioMTRP_Mac" value="" />
                                <input type="text"  class="cl_MTRP_Mac cl_MP_MTRP_Mac"  readonly name="desMedioProbatorioMTRP_Mac" id="desMedioProbatorioMTRP_Mac" value="" size="62"/>
                                <button type="button" class="tdCent" id="btnAddMedioProbatorioMTRPD_Mac" name="btnAddMedioProbatorioMTRPD_Mac" >Agregar</button>
                            </td>
                        </tr>
<!--                        <tr>
                            <td>Observación</td>
                            <td colspan="3">
                                <input type="text"  class="cl_MTRP_Mac cl_MP_MTRP_Mac"  name="obsMedioProbatorioMTRP_Mac" id="obsMedioProbatorioMTRP_Mac" value="" size="70"/>                                
                            </td>
                        </tr>-->
                        <tr><td colspan="4"><br/></td></tr>
                        <tr><td colspan="4"align="center"><table id="tbMedioProbatorioMTRP_Mac"></table><div id="pTbMediosProbatoriosMTRP_Mac"></div></td></tr>                        
                        
                        
                        <tr><td colspan="4"><br/></td></tr>
                        <tr>
                            <td colspan="4" class="tdCent">                                
                                <button type="button" class="tdCent" id="btnGuardarMTRPD_Mac" name="btnGuardarMTRPD_Mac" >GUARDAR</button>
                                <button type="button" class="tdCent" id="btnEliminarMTRPD_Mac" name="btnEliminarMTRPD_Mac" >ELIMINAR</button>
                                <button type="button" class="tdCent" id="btnRegresarMTRPD_Mac" name="btnRegresarMTRPD_Mac" >REGRESAR</button>                                
                                <button type="button" class="tdCent" id="btnCancelarMTRPD_Mac" name="btnCancelarMTRPD_Mac" >CERRAR</button>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoAT_Fac" id="idFlujoMTRPD_Mac" value="${flowExecutionUrl}" />
<input type="hidden" name="resEmisionMedioProbatorioMTRPD_Mac" id="resEmisionMedioProbatorioMTRPD_Mac"/>

<div id="dialog-ConfirmaGuardarMTRPD_Mac">
</div>
<div id="dialog-ConfirmaEliminarMTRPD_Mac">
</div>
<script type="text/javascript">
                                inicializar_mac_mantenimiento_TipoReclamoProblema_detalle();
                                $(document).ready(function() {
                                    var listas = {
                                        listaClaseReclamo : ${listaClaseReclamo},
                                        listaTipoReclamo : ${listaTipoReclamo},
                                        listaClaseProblema : ${listaClaseProblema},
                                        listaTipoProblema : ${listaTipoProblema},
                                        listaTipoDias : ${listaTipoDias},
                                        listaSubTipoFacturacion : ${listaSubTipoFacturacion},
                                        listaTipoAreaSolicitud : ${listaTipoAreaSolicitud},
                                        listaReclamoMedioProbatorio : ${listaReclamoMedioProbatorio},
                                        listaReclamoMedioProbatorioPorTipoReclamoProblema : ${listaReclamoMedioProbatorioPorTipoReclamoProblema}
                                    };
                                    <%--after_ready_mac_mantenimiento_TipoReclamoProblema_detalle(${idCorrTipoReclamoProblema},${listaClaseReclamo},${listaTipoReclamo},${listaTipoDias},${listaSubTipoFacturacion},${listaTipoAreaSolicitud});--%>
                                    after_ready_mac_mantenimiento_TipoReclamoProblema_detalle(${idCorrTipoReclamoProblema}, listas);
                                 });

                                //deberia ser historica la tabla tb_categoria_tasas_convenio 
</script>
