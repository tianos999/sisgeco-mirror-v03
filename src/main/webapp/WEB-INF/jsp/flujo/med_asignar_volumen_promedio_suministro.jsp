<%-- 
    Document   : med_asignar_volumen_promedio_suministro
    Created on : 28/05/2013, 12:41:09 PM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divAsignarVolumenSuministroAVPS_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ASIGNAR VOLUMEN PROMEDIO A SUMINISTRO</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionAVPS_Med" name="txtNumInscripcionAVPS_Med" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarAVPS_Med" name="btnBuscarAVPS_Med" title="BUSQUE SUMINISTRO ">BUSCAR</button>
            </div>
            <hr/><div id="mensajeAVPS_Med" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr/>
            <div id="divDatosAVPS_Med">
                <table class="w90 tdCent">
                    <thead>
                        <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w15"></th> </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVPS_Med" id="txtnum_inscripcionAVPS_Med" name="txtnum_inscripcionAVPS_Med" disabled/></td>
                            <td class="tdIzq">Cod. catastral</td>
                            <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVPS_Med" id="txtCodCatAVPS_Med" name="txtCodCatAVPS_Med" disabled /></td>
                            <td class="tdIzq">Tipo servicio</td>
                            <td ><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVPS_Med" id="txtTipoServicioAVPS_Med" name="txtTipoServicioAVPS_Med" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Tipo Suministro</td>
                            <td colspan="3"><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVPS_Med" id="txtTipoSuministroAVPS_Med" name="txtTipoSuministroAVPS_Med" disabled/></td>
                            <td class="tdIzq">Estado Suministro</td>
                            <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVPS_Med" id="txtEstadoSuministroAVPS_Med" name="txtEstadoSuministroAVPS_Med" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente</td>
                            <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVPS_Med" id="txtNombreAVPS_Med" name="txtNombreAVPS_Med" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVPS_Med" id="txtDirAVPS_Med" name="txtDirAVPS_Med" disabled /></td>
                        </tr>
                        <tr>
                            <td>
                                <input type="hidden"  id="idFlujo_AVPS_Med" name="idFlujo_AVPS_Med" value="${flowExecutionUrl}"  />
                                <input type="hidden"  id="txtNumInscripAVPS_Med" name="txtNumInscripAVPS_Med" />
                                <input type="hidden"  id="txtVolumenPromedioUltimoSuministroAVPS_Med" name="txtIdProvAVPS_Med" />
                                <input type="hidden"  id="txtIdProvAVPS_Med" name="txtIdProvAVPS_Med" />
                                <input type="hidden"  id="txtIdDistAVPS_Med" name="txtIdDistAVPS_Med" />
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <div id="tabs_AsignarVolumenSuministroAVPS_Med" style="display: none;">
                <ul>
                    <li><a id="t_adAVPS_tabs_1" href="#t_AVPS_tabs1">Volumen Promedio</a></li>
                </ul> 
                <div id="t_AVPS_tabs1">
                    <form id="formAAVPS_Med" action="#">
                        <table align="center" class="w70">
                            <tr>
                                <td class="w10 tdIzq">(*)TIPO VOLUMEN PROMEDIO</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdTipoVolumenPromedioAAVPS_Med" maxlength="2"  name="txtIdTipoVolumenPromedioAAVPS_Med" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescTipoVolumenPromedioAAVPS_Med"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w10 tdIzq">(*)VOLUMEN ASIGNAR</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtVolumenAsignarAAVPS_Med" maxlength="5"  name="txtVolumenAsignarAAVPS_Med" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                </td>
                            </tr>
                            <!--
                            <tr>
                                <td class="w10 tdIzq">(*)DURACI&Oacute;N</td>
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtDuracionAsignacionAAVPS_Med" maxlength="3"  name="txtDuracionAsignacionAAVPS_Med" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                    &nbsp;&nbsp;<i class="lbinfoCursivo">(Expresado en Meses)</i>
                                </td>
                            </tr>
                            -->
                            <tr>
                                <td class="w10 tdIzq">(*)MOTIVO</td>
                                <td class="w35" colspan="2">
                                    <textarea id="txtMotivoAAVPS_Med" name="txtMotivoAAVPS_Med" class="textUpper" cols="60" rows="1" maxlength="200" title="INDIQUE EL MOTIVO DE ASIGNAR VOLUMEN PROMEDIO A SUMINISTRO" ></textarea>
                                </td>
                            </tr>
                        </table>
                    </form>
                    <table width="100%" align="center" cellspacing="5">
                        <thead></thead>
                        <tbody>
                            <tr><td colspan="3" class="lbinfo">(*) Datos obligatorios.</td></tr>
                        </tbody>
                    </table>
                </div>
            </div>
            <br />
            <div >
                <security:authorize access="hasAuthority('PERFIL_MED_REG_ASIG_VOLUMEN_SUMINISTRO')">
                    <button type="button" id="btnAceptarAVPS_Med" name="btnAceptarAVPS_Med" title="GUARDAR VOLUMEN ASIGNAR">GUARDAR</button>
                </security:authorize>
                <input type="hidden" id="txtIdFlujoAVPS_Med" name="txtIdFlujoAVPS_Med" value="${flowExecutionUrl}"/>
                <button id="btnCerrarAVPS_Med" type="button" >CERRAR</button>
            </div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarAVPS_Med" ></div>
<script type="text/javascript">
    $(document).ready(function(){
        var listas = {
            listaTipoVolumenPromedio :${listaTipoVolumenPromedio}
        };
        inicializar_med_asignar_volumen_promedio_suministro(listas);
    });
</script>