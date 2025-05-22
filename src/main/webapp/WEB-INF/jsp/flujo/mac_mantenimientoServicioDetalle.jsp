<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="cat_MantServicioDetalle" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">ADMINISTRAR SERVICIOS</p>
            <hr>
            <div id="mensajeMSD_Mac" class="mensaje"></div>
            <hr>
            <div class="w80">
                <table class="w100" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w85"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>N&deg; SERVICIO: </td>
                            <td>
                                <input type="text" id="txtNumServicioMSD_Mac" name="txtNumServicioMSD_Mac" class="txtLabel" disabled="true" value="<c:out default="Por Generar" value="${servicio.numServicio}"></c:out>"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)SERVICIO: </td>
                            <td>
                                <input type="text" id="txtDescripcionMSD_Mac" name="txtDescripcionMSD_Mac"  maxlength="75" class="w95 textUpper" value="${servicio.descripcion}"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)CONCEPTO: </td>
                            <td>
                                <input type="text" id="txtIdConceptoMSD_Mac" name="txtIdConceptoMSD_Mac" class="w10 tdCent"/>
                                <input type="text" id="txtDescConceptoMSD_Mac" name="txtDescConceptoMSD_Mac" class="w50 textUpper" readonly />
                            </td>
                        </tr>

                    </tbody>
                </table>
            </div>
            <br>
            <hr>
            <div class="w85">
                <table cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w20"><th class="w25"><th class="w5"><th class="w15"><th class="w25">
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td align="left">(*)&Aacute;REA RESPONSABLE</td>
                            <td>
                                <input type="text" id="txtIdAreaResponsableMSD_Mac" name="txtIdAreaResponsableMSD_Mac" maxlength="4" class="w20 tdCent"/> 
                                <input type="text" id="txtDescAreaResponsableMSD_Mac" name="txtDescAreaResponsableMSD_Mac" class="w70  textUpper" readonly   />
                            </td>
                            <td ></td>
                            <td align="left">(*)TIPO CLIENTE</td>
                            <td >
                                <input type="text" id="txtIdTipoClienteMSD_Mac" name="txtIdTipoClienteMSD_Mac" maxlength="3" class="w20 tdCent"/> 
                                <input type="text" id="txtDescTipoClienteMSD_Mac" name="txtDescTipoClienteMSD_Mac" class="w70 textUpper" readonly  />
                            </td>
                        </tr>
                        <tr>
                            <td align="left">(*)CLASE - ACTIVIDAD </td>
                            <td >
                                <input type="text" id="txtIdClaseActividadMSD_Mac" name="txtIdClaseActividadMSD_Mac" maxlength="3" class="w20 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/> 
                                <input type="text" id="txtDescClaseActividadMSD_Mac" name="txtDescClaseActividadMSD_Mac" class="w70 textUpper" readonly  />
                            </td>
                            <td ></td>
                            <td align="left">(*)TIPO SERVICIO</td>
                            <td >
                                <input type="text" id="txtIdTipoServicioMSD_Mac" name="txtIdTipoServicioMSD_Mac" size="4" maxlength="3" class="w20 tdCent"/> 
                                <input type="text" id="txtDescTipoServicioMSD_Mac" name="txtDescTipoServicioMSD_Mac" class="w70 textUpper" readonly  />
                            </td>
                        </tr>
                        <tr>
                            <td align="left">(*)TIEMPO DE ATENCI&Oacute;N</td>
                            <td >
                                <input type="text" id="txtTiempoMSD_Mac" name="txtTiempoMSD_Mac" class="w65 tdCent" maxlength="9" onkeydown="return permiteOnkeyDown(event, 'num')" value="${servicio.tiempoAtencion}" /> 
                                DIAS
                            </td>
                            <td ></td>
                            <td align="left">UNIDAD MEDIDA </td>
                            <td >
                                <input type="text" id="txtIdUnidMedidaMSD_Mac" name="txtIdUnidMedidaMSD_Mac" maxlength="3" class="w20 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/> 
                                <input type="text" id="txtDescUnidMedidaMSD_Mac" name="txtDescUnidMedidaMSD_Mac" class="w70 textUpper" readonly  />
                            </td>
                        </tr>
                        <tr>
                            <td align="left">(*)PRECIO</td>
                            <td ><input type="text" id="txtPrecioMSD_Mac" name="txtPrecioMSD_Mac" class="w65 tdCent" maxlength="9" value="${servicio.precio}"/></td>                            
                        </tr>
                    </tbody>
                </table>                
            </div>
            <div class="w85 tdIzq" >
                <br>
                <input type="checkbox" id="chkPagoMSD_Mac"  name="chkPagoMSD_Mac" <c:if test="${servicio.flagPago}">checked</c:if>/>
                <label for="chkPagoMSD_Mac">GENERA PAGO</label>
                <br>   
                <input type="checkbox" id="chkInscripcionMSD_Mac"  name="chkInscripcionMSD_Mac" <c:if test="${servicio.flagInscripcion}">checked</c:if>/> 
                <label for="chkInscripcionMSD_Mac">SERVICIO ESTA RELACIONADO CON EL REGISTRO DE SUMINISTRO</label>
                <br>
                <input type="checkbox" id="chkSolicitudMSD_Mac"  name="chkSolicitudMSD_Mac" <c:if test="${servicio.flagSolicitud}">checked</c:if>/>
                <label for="chkSolicitudMSD_Mac">SERVICIO GENERA SOLICITUD</label>
                <br>
                <input type="checkbox" id="chkFactibilidadMSD_Mac"  name="chkFactibilidadMSD_Mac" <c:if test="${servicio.generaFactibilidad}">checked</c:if>/>
                <label for="chkFactibilidadMSD_Mac">SERVICIO GENERA LA FACTIBILIDAD DE UN NUEVO SUMINISTRO</label>
                <br>
                <input type="checkbox" id="chkPresupuestoMSD_Mac"  name="chkPresupuestoMSD_Mac" <c:if test="${servicio.generaPpto}">checked</c:if>/>
                <label for="chkPresupuestoMSD_Mac">SERVICIO GENERA PRESUPUESTO</label>
                <br>
                <input type="checkbox" id="chkCantidadMSD_Mac"  name="chkCantidadMSD_Mac" <c:if test="${servicio.flagEspecificarCantidad}">checked</c:if>/>
                <label for="chkCantidadMSD_Mac">SERVICIO REQUIERE CANTIDAD</label>
                <br>
                <input type="checkbox" id="chkSolicitudSimpleMSD_Mac"  name="chkSolicitudSimpleMSD_Mac" <c:if test="${servicio.flagSolicitudSimple}">checked</c:if>/>
                <label for="chkSolicitudSimpleMSD_Mac">SERVICIO GESTIONADO POR MAC</label>
            </div>
            <br><br>
            <div>
                <button type="button" id="btnGuardarMSD_Mac" name="btnGuardarMSD_Mac"  >GUARDAR</button>
                <!--<button type="button" id="btnEliminarMSD_Mac" name="btnEliminarMSD_Mac">ELIMINAR</button>-->
                <button type="button" id="btnRegresarMSD_Mac" name="btnRegresarMSD_Mac">REGRESAR</button>
            </div>
        </div>
        <input type="hidden" id="idFlujoMSD_Mac" name="idFlujoMSD_Mac" value="${flowExecutionUrl}" />
        <input type="hidden" id="txtHNumServicioMSD_Mac" name="txtHNumServicioMSD_Mac" value="<c:out value="${servicio.numServicio}" default=""></c:out>" />
    </div>
</div>

<div id="dialog-ConfirmaGuardarServicioMSD_Mac">
</div>
<div id="dialog-ConfirmaEliminarServicioMSD_Mac">
</div>

<script type="text/javascript">
     inicializar_mac_mantenimientoServicioDetalle();    
        $(document).ready(function(){        
            var lista={
                listaTipoAreaSolicitud:${listaTipoAreaSolicitud}, 
                listaTipoCliente:${listaTipoCliente},
                listaTipoServicio:${listaTipoServicio},
                listaTipoUnidadMedida:${listaTipoUnidadMedida},
                listaConceptos:${listaConceptos},
                listaTipoClaseActividadServicio:${listaTipoClaseActividadServicio}
            };
            var servicio={
                idAreaReponsableT:'${servicio.idAreaReponsableT}', 
                idTipoClienteT:'${servicio.idTipoClienteT}',
                idTipoServicioT:'${servicio.idTipoServicioT}',
                idUnidadMedidaT:'${servicio.idUnidadMedidaT}',
                idClaseActividadT:'${servicio.idClaseActividadT}',
                idConcepto:'${servicio.tbConceptos.idConcepto}'
            };
            after_ready_mac_mantenimientoServicioDetalle("${servicio}",lista,servicio);
        });
</script>

