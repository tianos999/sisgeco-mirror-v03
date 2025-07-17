<%-- 
    Document   : ope_programaMantenimientoObrasDetalle
    Created on : 25/11/2013, 03:12:48 PM
    Author     : lgba
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<style type="text/css">
    #divProgramaMantenimientoObrasDetalleOPE textarea{
        width: 250px;
        height: 30px;
    }
</style>
<div id="divProgramaMantenimientoObrasDetalleOPE">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DETALLES DE PROGRAMA DE MANTENIMIENTO Y OBRAS</p>        
            <div id="divContainerProgramaMantenimientoObrasDetalleOPE">
                <div>
                    <hr/>
                    <div id="mensajePMYOD_OPE" class="mensaje">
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
                                    <input type="text" size="20" id="txtIdPrograma_PMYOD_OPE" name="txtIdPrograma_PMYOD_OPE" class="tdIzq" disabled readonly/>
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) PROVINCIA</td>
                                <td>
                                    <input type="text" id="txtIdProvincia_PMYOD_OPE" name="txtIdProvincia_PMYOD_OPE" class="textUpper w15" size="5" class="tdCent" />
                                    <input type="text" id="txtDescProvincia_PMYOD_OPE" name="txtDescProvincia_PMYOD_OPE" class="textUpper w50" readonly  maxlength="100" />
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) DISTRITO</td>
                                <td>
                                    <input type="text" id="txtIdDistrito_PMYOD_OPE" name="txtIdDistrito_PMYOD_OPE" class="textUpper w15" size="5" class="tdCent" />
                                    <input type="text" id="txtDescDistrito_PMYOD_OPE" name="txtDescDistrito_PMYOD_OPE" class="textUpper w50" readonly  maxlength="100" />
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) TIPO DE PROGRAMA</td>
                                <td>
                                    <input type="text" id="txtIdTipoPrograma_PMYOD_OPE" name="txtIdTipoPrograma_PMYOD_OPE" class="textUpper w15" size="5" class="tdCent" />
                                    <input type="text" id="txtDescTipoPrograma_PMYOD_OPE" name="txtDescTipoPrograma_PMYOD_OPE" class="textUpper w50" readonly  maxlength="100" />
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) ESTADO DE PROGRAMA</td>
                                <td>
                                    <input type="text" id="txtIdEstadoPrograma_PMYOD_OPE" name="txtIdEstadoPrograma_PMYOD_OPE" class="textUpper w15" size="5" class="tdCent" />
                                    <input type="text" id="txtDescEstadoPrograma_PMYOD_OPE" name="txtDescEstadoPrograma_PMYOD_OPE" class="textUpper w50" readonly  maxlength="100" />
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) NOMBRE O DESCRIPCI&Oacute;N</td>
                                <td>
                                    <textarea id="txtNombrePrograma_PMYOD_OPE" name="txtNombrePrograma_PMYOD_OPE" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) LOCALIZACI&Oacute;N</td>
                                <td>
                                    <textarea id="txtLocalizacionPrograma_PMYOD_OPE" name="txtLocalizacionPrograma_PMYOD_OPE"class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                </td>
                            </tr>
                            <!--                            <tr class="tdIzq">
                                                            <td>(*) DESCRIPCI&Oacute;N DEL ESTADO</td>
                                                            <td>
                                                                <textarea id="txtDescripcionEstadoPrograma_PMYOD_OPE" name="txtDescripcionEstadoPrograma_PMYOD_OPE" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                                            </td>
                                                        </tr>
                                                        <tr class="tdIzq">
                                                            <td>(*) SITUACI&Oacute;N INICIAL</td>
                                                            <td>
                                                                <textarea id="txtDescripcionEstadoPrograma_PMYOD_OPE" name="txtDescripcionEstadoPrograma_PMYOD_OPE" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                                            </td>
                                                        </tr>-->
                            <tr class="tdIzq">
                                <td>(*) FECHA INICIO</td>
                                <td>
                                    <input type="text" size="20" id="txtFechaInicial_PMYOD_OPE" name="txtFechaInicial_PMYOD_OPE" class="tdIzq" disabled readonly/>
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>(*) FECHA FINAL PREVISTA</td>
                                <td>
                                    <input type="text" size="20" id="txtFechaFinalPrevista_PMYOD_OPE" name="txtFechaFinalPrevista_PMYOD_OPE" class="tdIzq" disabled readonly/>
                                </td>
                            </tr>
                            <tr class="tdIzq">
                                <td>CONSECUENCIAS</td>
                                <td>
                                    <textarea id="txtConsecuencias_PMYOD_OPE" name="txtConsecuencias_PMYOD_OPE" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                </td>
                            </tr>
<!--                            <tr class="tdIzq">
                                <td></td>
                                <td>
                                    <button id="btnGuardarPrograma_PMYOD_OPE">GUARDAR PROGRAMA</button>
                                </td>
                            </tr>-->
                        </table>
                    </div>
                    <!--fin de div de datos generales-->
                    <br/>
                    <div style="width: 750px;">
                        <p class="titulo1 ui-widget-header ui-corner-all">ACTIVIDADES DE PROGRAMA DE MANTENIMIENTO Y OBRAS</p>  
                        <hr/>
                        <div id="mensajeActividadesPMYOD_OPE" class="mensaje">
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
                                        <input type="text" size="20" id="txtIdCorrActividad_PMYOD_OPE" name="txtIdCorrActividad_PMYOD_OPE" class="tdIzq" disabled readonly hidden="true"/>
                                        <!--<input type="text" size="20" id="txtIdCorrVistaActividad_PMYOD_OPE" name="txtIdCorrVistaActividad_PMYOD_OPE" class="tdIzq" disabled hidden="true" readonly />
                                    </td>
                                </tr>-->
                                <tr class="tdIzq">
                                    <td>(*) FECHA INICIO</td>
                                    <td>
                                        <input type="text" size="20" id="txtFechaActividad_PMYOD_OPE" name="txtFechaActividad_PMYOD_OPE" class="tdIzq"  />
                                    </td>
                                </tr>
                                <tr class="tdIzq">
                                    <td>(*) DESCRIPCI&Oacute;N</td>
                                    <td>
                                        <textarea id="txtDescripcionActividad_PMYOD_OPE" name="txtDescripcionActividad_PMYOD_OPE" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                    </td>
                                </tr>
                                <tr class="tdIzq">
                                    <td>(*) FECHA PREVISTA T&Eacute;RMINO</td>
                                    <td>
                                        <input type="text" size="20" id="txtFechaFinPrevistoActividad_PMYOD_OPE" name="txtFechaFinPrevistoActividad_PMYOD_OPE" class="tdIzq"  />
                                    </td>
                                </tr>
                                <tr class="tdIzq">
                                    <td>FECHA FIN</td>
                                    <td>
                                        <input type="text" size="20" id="txtFechaFinalizadoActividad_PMYOD_OPE" name="txtFechaFinalizadoActividad_PMYOD_OPE" class="tdIzq"  />
                                    </td>
                                </tr>
                                <tr class="tdIzq">
                                    <td>(*) OBSERVACIONES</td>
                                    <td>
                                        <textarea id="txtObservacionesActividad_PMYOD_OPE" name="txtObservacionesActividad_PMYOD_OPE" class="textUpper" rows="3" cols="30"  maxlength="100" onkeydown="return permiteOnkeyDown(event, 'num_car');"></textarea>
                                    </td>
                                </tr>

                                <tr class="tdIzq">
                                    <td><br/><br/></td>
                                    <td>
                                        <button id="btnAgregarActividadPMYOD_OPE">AGREGAR ACTIVIDAD</button>
                                    </td>
                                    <td><br/><br/></td>
                                </tr>

                            </table>
                            <table id="tablaActividadesPMYOD_OPE">
                            </table>
                            <table id="pTablaActividadesPMYOD_OPE">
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
                        <button id="btnNuevoPrograma_PMYOD_OPE" name="btnNuevoPrograma_PMYOD_OPE" type="button">NUEVO PROGRAMA</button>
                        <button id="btnGuardarPrograma_PMYOD_OPE" name="btnGuardarPrograma_PMYOD_OPE" type="button">GUARDAR PROGRAMA</button>
                        </security:authorize>                         
                        <button id="btnRegresarPMYOD_OPE" name="btnRegresarPMYOD_OPE" type="button">REGRESAR</button>
                    </td>
                </tr>
            </table>
        </div>
    </div>
    <input type="hidden" name="id_flujo_mantenimientoPMYOD_OPE" id="id_flujo_mantenimientoPMYOD_OPE" value="${flowExecutionUrl}" />
</div>
<div id="dialog-ConfirmaGuardar_PMYOD_OPE"></div>
<div id="dialog-ConfirmaGuardarActividad_PMYOD_OPE"></div>
<div id="dialog-ConfirmaNuevo_PMYOD_OPE"></div>
<input type="hidden" id="hidNumArtSAS_Mac" />
<input type="hidden" id="hidResolucionApelada"/>
<script type="text/javascript">
    var idCorrPrograma =${idCorrPrograma};
    var listaTipoPrograma =${listaTipoPrograma};
    var listaEstadosSituacionalesPrograma =${listaEstadosSituacionalesPrograma};
    //inicializa_mac_registrarRecursoApelacionResolucionSunass();
    inicializa_OPE_porgramaMantenimientoObrasDetalle();
    $(document).ready(function () {
        cargarDatosPrograma_PMYOD_OPE(idCorrPrograma);
      //  after_mac_registrarRecursoApelacionResolucionSunass();
    });
</script>