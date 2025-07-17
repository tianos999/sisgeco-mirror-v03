<%-- 
    Document   : med_asignar_volumen_desague_fuente_propia
    Created on : 14/01/2016, 08:50:09 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divAsignarVolumenSuministroAVDFP_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ASIGNAR VOLUMEN DESAG&Uuml;E A SUMINISTRO CON FUENTE PROPIA</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionAVDFP_Med" name="txtNumInscripcionAVDFP_Med" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarAVDFP_Med" name="btnBuscarAVDFP_Med" title="BUSQUE SUMINISTRO ">BUSCAR</button>
            </div>
            <hr/><div id="mensajeAVDFP_Med" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr/>
            <div id="divDatosAVDFP_Med">
                <table class="w90 tdCent">
                    <thead>
                        <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w15"></th> </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVDFP_Med" id="txtnum_inscripcionAVDFP_Med" name="txtnum_inscripcionAVDFP_Med" disabled/></td>
                            <td class="tdIzq">Cod. catastral</td>
                            <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVDFP_Med" id="txtCodCatAVDFP_Med" name="txtCodCatAVDFP_Med" disabled /></td>
                            <td class="tdIzq">Tipo servicio</td>
                            <td ><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVDFP_Med" id="txtTipoServicioAVDFP_Med" name="txtTipoServicioAVDFP_Med" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Tipo Suministro</td>
                            <td colspan="3"><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVDFP_Med" id="txtTipoSuministroAVDFP_Med" name="txtTipoSuministroAVDFP_Med" disabled/></td>
                            <td class="tdIzq">Estado Suministro</td>
                            <td><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVDFP_Med" id="txtEstadoSuministroAVDFP_Med" name="txtEstadoSuministroAVDFP_Med" disabled /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente</td>
                            <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVDFP_Med" id="txtNombreAVDFP_Med" name="txtNombreAVDFP_Med" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="5"><input type="text" class="txtLabel cajasAsignarVolumenSuministroAVDFP_Med" id="txtDirAVDFP_Med" name="txtDirAVDFP_Med" disabled /></td>
                        </tr>
                        <tr>
                            <td>
                                <input type="hidden"  id="idFlujo_AVDFP_Med" name="idFlujo_AVDFP_Med" value="${flowExecutionUrl}"  />
                                <input type="hidden"  id="txtNumInscripAVDFP_Med" name="txtNumInscripAVDFP_Med" />
                                <input type="hidden"  id="txtVolumenPromedioUltimoSuministroAVDFP_Med" name="txtIdProvAVDFP_Med" />
                                <input type="hidden"  id="txtIdProvAVDFP_Med" name="txtIdProvAVDFP_Med" />
                                <input type="hidden"  id="txtIdDistAVDFP_Med" name="txtIdDistAVDFP_Med" />
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <div id="tabs_AsignarVolumenSuministroAVDFP_Med" style="display: none;">
                <ul>
                    <li><a id="t_adAVPS_tabs_1" href="#t_AVPS_tabs1">Volumen Promedio Desag&uuml;e</a></li>
                </ul> 
                <div id="t_AVPS_tabs1">
                    <form id="formAAVDFP_Med" action="#">
                        <table align="center" class="w70">
                            <tr>
                                <td class="w10 tdIzq">(*)TIPO VOLUMEN PROMEDIO</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtIdTipoVolumenPromedioAAVDFP_Med" maxlength="2"  name="txtIdTipoVolumenPromedioAAVDFP_Med" class="w20 tdCent textUpper"/> 
                                    <input type="text" id="txtDescTipoVolumenPromedioAAVDFP_Med"  readonly="" class="w50"/>
                                </td>
                            </tr>
                            <tr>
                                <td class="w10 tdIzq">(*)VOLUMEN ASIGNAR</td> 
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtVolumenAsignarAAVDFP_Med" maxlength="5"  name="txtVolumenAsignarAAVDFP_Med" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                </td>
                            </tr>
                            <!--
                            <tr>
                                <td class="w10 tdIzq">(*)DURACI&Oacute;N</td>
                                <td class="w35" colspan="2">
                                    <input type="text"  id="txtDuracionAsignacionAAVDFP_Med" maxlength="3"  name="txtDuracionAsignacionAAVDFP_Med" class="w20 tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num');"/>
                                    &nbsp;&nbsp;<i class="lbinfoCursivo">(Expresado en Meses)</i>
                                </td>
                            </tr>
                            -->
                            <tr>
                                <td>(*)MOTIVO</td>
                                <td>
                                    <textarea id="txtMotivoAAVDFP_Med" name="txtMotivoAAVDFP_Med" class="textUpper" cols="55" rows="3" maxlength="200" title="INDIQUE EL MOTIVO DE ASIGNAR VOLUMEN PROMEDIO A SUMINISTRO"></textarea>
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
                <security:authorize access="hasAuthority('PERFIL_MED_REG_ASIG_VOLUMEN_DESAGUESUMINISTROFUENTEPROPIA')">
                    <button type="button" id="btnAceptarAVDFP_Med" name="btnAceptarAVDFP_Med" title="GUARDAR VOLUMEN ASIGNAR">GUARDAR</button>
                </security:authorize>
                <input type="hidden" id="txtIdFlujoAVDFP_Med" name="txtIdFlujoAVDFP_Med" value="${flowExecutionUrl}"/>
                <button id="btnCerrarAVDFP_Med" type="button" >CERRAR</button>
            </div>
        </div>
    </div>
</div>
<div id="dialog-ConfirmaGuardarAVDFP_Med" ></div>
<script type="text/javascript">
    $(document).ready(function(){
        var listas = {
            listaTipoVolumenPromedio :${listaTipoVolumenPromedio}
        };
        inicializar_med_asignar_volumen_desague_fuente_propia(listas);
    });
</script>