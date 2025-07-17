<%-- 
    Document   : mac_programaMantenimientoObrasDetalle
    Created on : 25/11/2013, 03:12:48 PM
    Author     : lgba
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<style type="text/css">
    #divProgramaMantenimientoObrasDetalleMAC textarea{
        width: 250px;
        height: 30px;
    }
</style>
<div id="divProgramaMantenimientoObrasDetalleMAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DETALLES DE PROGRAMA DE MANTENIMIENTO Y OBRAS</p>        
            <div id="divContainerProgramaMantenimientoObrasDetalleMAC">
                <div>
                    <hr/>
                    <div id="mensajeMPMYOD_MAC" class="mensaje">
                        <span class="lbinfo">PROGRAMA DE MANTENIMIENTO Y OBRAS</span>
                    </div>
                    <hr/>
                    <br/>
                    <!--inicio de div de datos generales-->
                    <div class="w100" align="center">
                        <table class="w75 tdCent">
                            <tr class="tdIzq">
                                <td>(*) ID PROGRAMA</td>
                                <td>
                                    <input type="text" size="20" id="txtIdPrograma_MPMYOD_MAC" name="txtIdPrograma_MPMYOD_MAC" class="tdIzq" disabled readonly/>
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) PROVINCIA</td>
                                <td>
                                    <input type="text" id="txtIdProvincia_MPMYOD_MAC" name="txtIdProvincia_MPMYOD_MAC" class="textUpper w15" size="5" class="tdCent" />
                                    <input type="text" id="txtDescProvincia_MPMYOD_MAC" name="txtDescProvincia_MPMYOD_MAC" class="textUpper w50" readonly  maxlength="100" />
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) DISTRITO</td>
                                <td>
                                    <input type="text" id="txtIdDistrito_MPMYOD_MAC" name="txtIdDistrito_MPMYOD_MAC" class="textUpper w15" size="5" class="tdCent" />
                                    <input type="text" id="txtDescDistrito_MPMYD_MAC" name="txtDescDistrito_MPMYOD_MAC" class="textUpper w50" readonly  maxlength="100" />
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) TIPO DE PROGRAMA</td>
                                <td>
                                    <input type="text" id="txtIdTipoPrograma_MPMYOD_MAC" name="txtIdTipoPrograma_MPMYOD_MAC" class="textUpper w15" size="5" class="tdCent" />
                                    <input type="text" id="txtDescTipoPrograma_MPMYOD_MAC" name="txtDescTipoPrograma_MPMYOD_MAC" class="textUpper w50" readonly  maxlength="100" />
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) ESTADO DE PROGRAMA</td>
                                <td>
                                    <input type="text" id="txtIdEstadoPrograma_MPMYOD_MAC" name="txtIdEstadoPrograma_MPMYOD_MAC" class="textUpper w15" size="5" class="tdCent" />
                                    <input type="text" id="txtDescEstadoPrograma_MPMYOD_MAC" name="txtDescEstadoPrograma_MPMYOD_MAC" class="textUpper w50" readonly  maxlength="100" />
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) NOMBRE O DESCRIPCI&Oacute;N</td>
                                <td>
                                    <textarea id="txtNombrePrograma_MPMYOD_MAC" name="txtNombrePrograma_MPMYOD_MAC" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) LOCALIZACI&Oacute;N</td>
                                <td>
                                    <textarea id="txtLocalizacionPrograma_MPMYOD_MAC" name="txtLocalizacionPrograma_MPMYOD_MAC"class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                </td>
                            </tr>
                            <!--                            <tr class="tdIzq">
                                                            <td>(*) DESCRIPCI&Oacute;N DEL ESTADO</td>
                                                            <td>
                                                                <textarea id="txtDescripcionEstadoPrograma_MPMYOD_MAC" name="txtDescripcionEstadoPrograma_MPMYOD_MAC" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                                            </td>
                                                        </tr>
                                                        <tr class="tdIzq">
                                                            <td>(*) SITUACI&Oacute;N INICIAL</td>
                                                            <td>
                                                                <textarea id="txtDescripcionEstadoPrograma_MPMYOD_MAC" name="txtDescripcionEstadoPrograma_MPMYOD_MAC" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                                            </td>
                                                        </tr>-->
                            <tr class="tdIzq">
                                <td>(*) FECHA INICIO</td>
                                <td>
                                    <input type="text" size="20" id="txtFechaInicial_MPMYOD_MAC" name="txtFechaInicial_MPMYOD_MAC" class="tdIzq" disabled readonly/>
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) FECHA FINAL PREVISTA</td>
                                <td>
                                    <input type="text" size="20" id="txtFechaFinalPrevista_MPMYOD_MAC" name="txtFechaFinalPrevista_MPMYOD_MAC" class="tdIzq" disabled readonly/>
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>CONSECUENCIAS</td>
                                <td>
                                    <textarea id="txtConsecuencias_MPMYOD_MAC" name="txtConsecuencias_MPMYOD_MAC" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                </td>
                            </tr>
<!--                            <tr class="tdIzq">
                                <td></td>
                                <td>
                                    <button id="btnGuardarPrograma_MPMYOD_MAC">GUARDAR PROGRAMA</button>
                                </td>
                            </tr>-->
                        </table>
                    </div>
                    <!--fin de div de datos generales-->
                    <br/>
                    <div style="width: 750px;">
                        <p class="titulo1 ui-widget-header ui-corner-all">ACTIVIDADES DE PROGRAMA DE MANTENIMIENTO Y OBRAS</p>  
                        <hr/>
                        <div id="mensajeActividadesMPMYOD_MAC" class="mensaje">
                            <span class="lbinfo">ACTIVIDADES DE PROGRAMA DE MANTENIMIENTO Y OBRAS</span>
                        </div>
                        <hr/>
                        <!--aqui va el formulario-->
                        <!--inicio de div actividades-->
                        <div class="w100" align="center" >
                            <table class="w75 tdCent">
<!--                           <tr class="tdIzq">
                                    <td>(*) ID ACTIVIDAD</td>
                                    <td>-->
                                        <input type="text" size="20" id="txtIdCorrActividad_MPMYOD_MAC" name="txtIdCorrActividad_MPMYOD_MAC" class="tdIzq" disabled readonly hidden="true"/>
                                        <!--<input type="text" size="20" id="txtIdCorrVistaActividad_MPMYOD_MAC" name="txtIdCorrVistaActividad_MPMYOD_MAC" class="tdIzq" disabled hidden="true" readonly />
                                    </td>
                                </tr>-->
                                <tr class="tdIzq">
                                    <td>(*) FECHA INICIO</td>
                                    <td>
                                        <input type="text" size="20" id="txtFechaActividad_MPMYOD_MAC" name="txtFechaActividad_MPMYOD_MAC" class="tdIzq"  />
                                    </td>
                                </tr>
                                <tr class="tdIzq">
                                    <td>(*) DESCRIPCI&Oacute;N</td>
                                    <td>
                                        <textarea id="txtDescripcionActividad_MPMYOD_MAC" name="txtDescripcionActividad_MPMYOD_MAC" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                    </td>
                                </tr>
                                <tr class="tdIzq">
                                    <td>(*) FECHA PREVISTA T&Eacute;RMINO</td>
                                    <td>
                                        <input type="text" size="20" id="txtFechaFinPrevistoActividad_MPMYOD_MAC" name="txtFechaFinPrevistoActividad_MPMYOD_MAC" class="tdIzq"  />
                                    </td>
                                </tr>
                                <tr class="tdIzq">
                                    <td>FECHA FIN</td>
                                    <td>
                                        <input type="text" size="20" id="txtFechaFinalizadoActividad_MPMYOD_MAC" name="txtFechaFinalizadoActividad_MPMYOD_MAC" class="tdIzq"  />
                                    </td>
                                </tr>
                                <tr class="tdIzq">
                                    <td>(*) OBSERVACIONES</td>
                                    <td>
                                        <textarea id="txtObservacionesActividad_MPMYOD_MAC" name="txtObservacionesActividad_MPMYOD_MAC" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                    </td>
                                </tr>

                                <tr class="tdIzq">
                                    <td><br/><br/></td>
                                    <td>
                                        <button id="btnAgregarActividadMPNYOP_MAC">AGREGAR ACTIVIDAD</button>
                                    </td>
                                    <td><br/><br/></td>
                                </tr>

                            </table>
                            <table id="tablaActividadesMPMYOPD_MAC">
                            </table>
                            <table id="pTablaActividadesMPMYOPD_MAC">
                            </table>
                        </div>
                        <!--fin de div actividades-->
                    </div>

                </div>
            </div>

            <br/>
            <table>
                <tr>
                    <td colspan="2">
                        <security:authorize access="hasAuthority('PERFIL_OPER_PRO_MAN_OBR_EDITAR')">
                        <button id="btnNuevoPrograma_MPMYOD_MAC" name="btnNuevoPrograma_MPMYOD_MAC" type="button">NUEVO PROGRAMA</button>
                        <button id="btnGuardarPrograma_MPMYOD_MAC" name="btnGuardarPrograma_MPMYOD_MAC" type="button">GUARDAR PROGRAMA</button>
                        </security:authorize>                         
                        <button id="btnRegresarMPMYOD_MAC" name="btnRegresarMPMYOD_MAC" type="button">REGRESAR</button>
                    </td>
                </tr>
            </table>
        </div>
    </div>
    <input type="hidden" name="id_flujo_mantenimientoPMYOD_MAC" id="id_flujo_mantenimientoPMYOD_MAC" value="${flowExecutionUrl}" />
</div>
<div id="dialog-ConfirmaGuardar_PMYOD_MAC"></div>
<div id="dialog-ConfirmaGuardarActividad_PMYOD_MAC"></div>
<div id="dialog-ConfirmaNuevo_PMYOD_MAC"></div>
<input type="hidden" id="hidNumArtSAS_Mac" />
<input type="hidden" id="hidResolucionApelada"/>
<script type="text/javascript">
    var idCorrPrograma =${idCorrPrograma};
    var listaTipoPrograma =${listaTipoPrograma};
    var listaEstadosSituacionalesPrograma =${listaEstadosSituacionalesPrograma};
    //inicializa_mac_registrarRecursoApelacionResolucionSunass();
    inicializa_MAC_porgramaMantenimientoObrasDetalle();
    $(document).ready(function () {
        cargarDatosPrograma_MPMYOD_MAC(idCorrPrograma);
      //  after_mac_registrarRecursoApelacionResolucionSunass();
    });
</script>