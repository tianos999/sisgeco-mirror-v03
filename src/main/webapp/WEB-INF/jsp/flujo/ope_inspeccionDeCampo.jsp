<%-- 
    Document   : mac_inspeccionDeCampo
    Created on : 22/10/2016, 10:02:55 AM
    Author     : LG
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreIDC_MAC">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">INSPECCI&Oacute;N DE CAMPO DE PROBLEMA OPERACIONAL DE ALCANCE GENERAL</p>
            <div class="tdCent h30px">
                <label for="txtNumProblemaIDC_MAC">N&Uacute;MERO DE PROBLEMA</label>
                <input id="txtNumProblemaIDC_MAC" name="txtNumProblemaIDC_MAC" class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="8" size="40" placeholder="INGRESE N&Uacute;MERO DE PROBLEMA"/>                        
                <button type="button" id="btnBuscarProblemaIDC_MAC" name="btnBuscarProblemaIDC_MAC" >BUSCAR</button>
            </div>
            <hr><div class="mensaje" id="mensajeIDC_MAC"><span class="lbinfo">INGRESE N&Uacute;MERO DE PROBLEMA</span></div><hr>
            <br>
            <div class="w100">
                <table class="w95 tdCent" >
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w35"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq">Problema</td>
                            <td class="tdIzq"><label id="lbl_codigoProblemaIDC_MAC" class="txtLabel"/></td>
                            <td class="tdIzq">Suministro</td>
                            <td class="tdIzq"><label id="lbl_suministroIDC_MAC" class="txtLabel"/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Fecha Registro Problema</td>
                            <td class="tdIzq" colspan="3"><label id="lbl_fechaRegistroProblemaIDC_MAC" class="txtLabel"</label></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Solicitante</td>
                            <td class="tdIzq" colspan="3"><label id="lbl_solicitanteIDC_MAC" class="txtLabel"></label></td>

                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n</td>
                            <td class="tdIzq" colspan="3"><label  id="lbl_direccionIDC_MAC" class="txtLabel"/></td>

                        </tr>
                        <tr>
                            <td class="tdIzq">Titular Suministro</td>
                            <td class="tdIzq" colspan="3"><label id="lbl_titularSuministroIDC_MAC" class="txtLabel" /></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Tipo Problema</td>
                            <td colspan="3" class="tdIzq"><label  id="lbl_tipoProblemaIDC_MAC" class="txtLabel"/></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div id="tabsIDC_MAC" class="h380px w95" >
                <ul>
                    <li><a id="tDatosDeInspeccionIDC_MAC" href="#tabsdivDatosDeInspeccionIDC_MAC">DATOS DE INSPECCI&Oacute;N</a></li>
                    <li><a id="tDatosDeProblemaIDC_MAC" href="#tabsdivDatosDeProblemaIDC_MAC">DATOS DEL PROBLEMA</a></li>
                    <li><a id="tActividadesEstimadasIDC_MAC" href="#tabsdivActividadesEstimadasIDC_MAC">ACTIVIDADES ESTIMADAS</a></li>
                    <li><a id="tDiscontinuidadServicioIDC_MAC" href="#tabsdivDiscontinuidadServicioIDC_MAC">DISCONTINUIDAD</a></li>
                    <li><a id="tAccionesTomadasIDC_MAC" href="#tabsdivAccionesTomadasIDC_MAC">ACCIONES TOMADAS</a></li>
                    <li><a id="tInspectorIDC_MAC" href="#tabsdivInspectorIDC_MAC">INSPECTOR</a></li>
                </ul>
                <div id="tabsdivDatosDeInspeccionIDC_MAC" class="w95 tdIzq">
                    <!--inicio-->
                    <table>
                        <thead class="w95">
                            <tr>
                                <th class="w25"></th>
                                <th class="w15"></th>
                                <th class="w15"></th>
                                <th class="w15"></th>
                                <th class="w25"></th>
                            </tr>
                        </thead>
                        <tbody>                
                            <tr>
                                <td >(*)FECHA DE INSPECCI&Oacute;N</td>
                                <td align="left">
                                    <input class="tdTop" type="text" id="txt_fechaInspeccionIDC_MAC" name="txt_fechaInspeccionIDC_MAC" size="24" >
                                </td>
                                <td class="tdIzq">(*)HORA</td>
                                <td align="left" colspan="2">
                                    <input type="text" id="txt_horaInspeccionIDC_MAC" name="txt_horaInspeccionIDC_MAC" size="20" >
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">(*)ZONAL</td>
                                <td colspan="4" align="left">
                                    <input type="text" id="txt_zonalInspeccionIDC_MAC" name="txt_zonalInspeccionIDC_MAC" size="50" readonly>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">(*)PROVINCIA</td>
                                <td colspan="4" align="left">
                                    <input type="text" id="txt_provinciaInspeccionIDC_MAC" name="txt_provinciaInspeccionIDC_MAC" size="20" readonly>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">(*)DISTRITO</td>
                                <td colspan="4" align="left">
                                    <input type="text" id="txt_distritoInspeccionIDC_MAC" name="txt_distritoInspeccionIDC_MAC" size="20" readonly>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <!--fin-->
                </div>
                <div id="tabsdivDatosDeProblemaIDC_MAC" class="w95 tdIzq">
                    <!--inicio-->
                    <table>
                        <thead class="w95">
                            <tr>
                                <th class="w50"></th>
                                <th class="w5"></th>
                                <th class="w15"></th>
                                <th class="w20"></th>
                                <th class="w15"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td class="tdIzq">(*)URBANIZACIONES/A.H./BARRIOS AFECTADOS</td>
                                <td colspan="4" align="left">
                                    <textarea class="tdTop" type="text" id="txt_urbanizacionesAfectadosProblema_IDC_MAC" cols="90" rows="2" name="txt_urbanizacionesAfectadosProblema_IDC_MAC"></textarea>
                                </td>
                            </tr>
                            <tr>
                                <td >(*)SISTEMA AFECTADO</td>
                                <td align="left" class="tdMid">
                                    <input type="checkbox" class="tdMid" id="chk_agua_IDC_MAC" name="chk_agua_IDC_MAC" value="1" /><label for="chk_agua_IDC_MAC">AGUA</label>
                                </td>
                                <td align="left" class="tdMid">
                                    <input type="checkbox" class="tdMid" id="chk_desague_IDC_MAC" name="chk_desague_IDC_MAC" value="2" /><label for="chk_desague_IDC_MAC">DESAG&Uuml;E</label>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">(*)DESCRIPCIÓN PROBLEMA</td>
                                <td colspan="4" align="left">
                                    <textarea class="tdTop" type="text" id="txt_descripcionProblema_IDC_MAC" cols="90" rows="2" name="txt_descripcionProblema_IDC_MAC"></textarea>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">(*)USUARIOS AFECTADOS</td>
                                <td colspan="4" align="left">
                                    <textarea class="tdTop" placeholder="Indicar número usuarios afectados, manzanas, calles, block, etc." type="text" id="txt_usuariosAfectadosProblema_IDC_MAC" cols="90" rows="2" name="txt_usuariosAfectadosProblema_IDC_MAC"></textarea>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">(*)CAUSAS DEL PROBLEMA</td>
                                <td colspan="4" align="left">
                                    <textarea class="tdTop" type="text" id="txt_causasProblema_IDC_MAC" cols="90" rows="2" name="txt_causasProblema_IDC_MAC"></textarea>
                                </td>
                            </tr>
                            <tr>
                                <td class="tdIzq">(*)SITUACI&Oacute;N DEL PROBLEMA</td>
                                <td align="left">
                                    <input type="text" id="txt_idEstadoProblema_IDC_MAC" name="txt_idEstadoProblema_IDC_MAC" size="5"/>
                                </td>
                                <td align="left">
                                    <input type="text" id="txt_descEstadoProblema_IDC_MAC" name="txt_descEstadoProblema_IDC_MAC" disabled="" size="25"/>
                                </td>
                            </tr>

                        </tbody>
                    </table>
                    <!--fin-->
                </div>
                <div id="tabsdivActividadesEstimadasIDC_MAC" class="w95 tdIzq">
                    <!--inicio-->
                    <table>
                        <thead class="w95">
                            <tr>
                                <th class="w25"></th>
                                <th class="w10"></th>
                                <th class="w10"></th>
                                <th class="w10"></th>
                                <th class="w10"></th>
                                <th class="w20"></th>
                                <th class="w10"></th>
                            </tr>
                        </thead>
                        <tbody>                
                            <tr>
                                <td >(*)TIEMPO PREVISTO INICIO</td>
                                <td align="left" colspan="2">
                                    <input class="tdTop" type="text" id="txt_fechaPrevistoInicioIDC_MAC" name="txt_fechaPrevistoInicioIDC_MAC" size="20" readonly>
                                </td>
                                <td colspan="2">(*)TIEMPO PREVISTO FINAL</td>
                                <td colspan="2" align="left">
                                    <input class="tdTop" type="text" id="txt_fechaPrevistoFinalIDC_MAC" name="txt_fechaPrevistoFinalIDC_MAC" size="20" readonly>
                                </td>
                            </tr>
                            <tr>
                                <td colspan="7"><br>DATOS DE ACTIVIDADES ESTIMADAS<hr></td>
                            </tr>
                        <input type="text" id="txt_idActividadEstimada" name="txt_idActividadEstimada" disabled readonly hidden="true" />
                        <tr>
                            <td>
                                Materiales/Equipo
                            </td>
                            <td colspan="6">
                                <input type="text" id="txt_materialesActividadesEstimadasIDC_MAC" name="txt_materialesActividadesEstimadasIDC_MAC" size="37" />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                Tipo
                            </td>
                            <td colspan="6">
                                <input type="text" id="txt_idTipoActividadesEstimadasIDC_MAC" name="txt_idTipoActividadesEstimadasIDC_MAC" size="5" />

                                <input type="text" id="txt_descTipoActividadesEstimadasIDC_MAC" name="txt_descTipoActividadesEstimadasIDC_MAC" size="20" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                Indicar: Reposici&oacute;n/Reparaci&oacute;n
                            </td>
                            <td colspan="6">
                                <input type="text" id="txt_reposicionReparacionActividadesEstimadasIDC_MAC" name="txt_reposicionReparacionActividadesEstimadasIDC_MAC" size="37" />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                Cantidad
                            </td>
                            <td colspan="6">
                                <input type="text" id="txt_cantidadActividadesEstimadasIDC_MAC" name="txt_cantidadActividadesEstimadasIDC_MAC" size="37" />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                Unidad
                            </td>
                            <td colspan="4">
                                <input type="text" id="txt_unidadActividadesEstimadasIDC_MAC" name="txt_unidadActividadesEstimadasIDC_MAC" size="37" />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                Profundidad
                            </td>
                            <td colspan="6">
                                <input type="text" id="txt_profundidadActividadesEstimadasIDC_MAC" name="txt_profundidadActividadesEstimadasIDC_MAC" size="37" />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                Di&aacute;metro
                            </td>
                            <td colspan="6">
                                <input type="text" id="txt_diametroActividadesEstimadasIDC_MAC" name="txt_diametroActividadesEstimadasIDC_MAC" size="37" />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                Georreferenciado
                            </td>
                            <td colspan="6">
                                <input type="text" id="txt_georreferenciadoActividadesEstimadasIDC_MAC" name="txt_georreferenciadoActividadesEstimadasIDC_MAC" size="37" />
                            </td>
                        </tr>
                        <tr>
                            <td>

                            </td>
                            <td colspan="6">
                                <button id="btnAgregarActividadIDC_MAC">AGREGAR ACTIVIDAD</button>
                            </td>
                        </tr>

                        </tbody>
                    </table>
                    <div id="divActividadesEstimadasIDC_MAC">
                        <table id="tbActividadesEstimadasIDC_MAC">
                        </table>
                        <div id="p_tbActividadesEstimadasIDC_MAC"></div>
                    </div> 
                    <tr>

                    <table>
                        <thead class="w95">
                            <tr>
                                <th class="w20"></th>
                                <th class="w75"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td >(*)OBSERVACIONES</td>
                                <td align="left">
                                    <textarea class="tdTop" type="text" id="txt_observacionesActividadesEstimadasIDC_MAC" name="txt_observacionesActividadesEstimadasIDC_MAC" cols="90" rows="2"></textarea>
                                </td> 
                            </tr>
                        </tbody>
                    </table>
                    <!--fin-->
                </div>
                <div id="tabsdivDiscontinuidadServicioIDC_MAC" class="w95 tdIzq">
                    <!--inicio-->
                    <table>
                        <tr>
                            <td colspan="9" class="tdMid">
                                <input type="checkbox" class="tdMid" id="chk_interrupcionServicioAgua_IDC_MAC" name="chk_interrupcionServicioAgua_IDC_MAC" value="1" /><label for="chk_interrupcionServicioAgua_IDC_MAC">INTERRUPCI&Oacute;N DE SERVICIO DE AGUA</label>
                            </td>
                        </tr>
                    </table>
                    <div id="formularioDiscontinuidad_IDC_MAC">
                        <table>
                            <thead class="w95">
                                <tr>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                    <th></th>
                                </tr>
                            </thead>
                            <tbody> 
                                <!--                            <tr>
                                                                <td colspan="9">
                                                                    <input type="checkbox" id="chk_interrupcionServicioAgua_IDC_MAC" name="chk_interrupcionServicioAgua_IDC_MAC" value="1" /><label for="chk_interrupcionServicioAgua_IDC_MAC">INTERRUPCI&Oacute;N DE SERVICIO DE AGUA</label>
                                                                </td>
                                                            </tr>-->
                                <!--crear tabs-->
                                <tr>
                                    <td colspan="9">
                                        <br>
                                        <strong>(*)AFECTADOS</strong><hr>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="9" align="left">
                                        <input type="checkbox" class="tdMid" id="chk_afectadosUrbanizaciones_IDC_MAC" name="chk_afectadosUrbanizaciones_IDC_MAC" value="1" /><label for="chk_afectadosUrbanizaciones_IDC_MAC">(a) Urbanizaciones / Asentamientos Humanos / Barrios afectados u otros</label>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="9" align="left">
                                        <input type="checkbox" class="tdMid" id="chk_afectadosEstablecimientos_IDC_MAC" name="chk_afectadosEstablecimientos_IDC_MAC" value="2" /><label for="chk_afectadosEstablecimientos_IDC_MAC">(b) Establecimientos de salud / Cuarteles generales de bomberos / C&aacute;rceles afectadas</label>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="9" align="left">
                                        <textarea class="tdTop" type="text" id="txt_descripcionAfectadosIDC_MAC" name="txt_descripcionAfectadosIDC_MAC" placeholder="Especifique las urbanizaciones, AA.HH, Barrios afectados y otros, indicando establecimientos de salud, cuarteles de bomberos, c&aacute;rceles, si hubiesen, causas que lo originaron, tiempo de atenci&oacute;n de inicio y t&eacute;rmino, y otros aspectos relacionados al desabastecimiento, etc." cols="150" rows="2"></textarea>
                                    </td> 
                                </tr>
                                <tr>
                                    <td>Presion(PSI)</td>
                                    <td><input class="tdTop" type="text" id="txt_presionPsiIDC_MAC" name="txt_presionPsiIDC_MAC" size="3"></td>
                                    <td>m.c.a.</td>
                                    <td><input class="tdTop" type="text" id="txt_mcaIDC_MAC" name="txt_mcaIDC_MAC" size="3"></td>
                                    <td>Horas abastec. antes (h/d&iacute;a.)</td>
                                    <td colspan="2"><input class="tdTop" type="text" id="txt_horasAntesIDC_MAC" name="txt_horasAntesIDC_MAC" size="3"></td>
                                    <td>Horas Abastec. actual (h/d&iacute;a.)</td>
                                    <td><input class="tdTop" type="text" id="txt_horasActualIDC_MAC" name="txt_horasActualIDC_MAC" size="3"></td>
                                </tr>
                                <tr>
                                    <td colspan="9">
                                        <br>
                                        <strong>(*)TIPO DE INTERRUPCI&Oacute;N</strong><hr>
                                    </td>
                                </tr>
                                <tr>

                                    <td colspan="2" align="left">
                                        <input type="radio" id="rd_interrupcionImprevistaIDC_MAC" name="rd_tipoIterrupcionProblemaIDC_MAC" value="1" /><label for="rd_interrupcionImprevistaIDC_MAC">Imprevista</label>
                                    </td>
                                    <td colspan="7" align="left">
                                        <input type="radio" id="rd_interrupcionProgramadaIDC_MAC" name="rd_tipoIterrupcionProblemaIDC_MAC" value="2" /><label for="rd_interrupcionProgramadaIDC_MAC">Programada</label>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="1">Fecha Inicio</td>
                                    <td colspan="2"><input class="tdTop" type="text" id="txt_fechaInicioIDC_MAC" name="txt_fechaInicioIDC_MAC" size="15"></td>
                                    <td colspan="1">Fecha Fin</td>
                                    <td colspan="5"><input class="tdTop" type="text" id="txt_fechaFinIDC_MAC" name="txt_fechaFinIDC_MAC" size="15"></td>
                                </tr>
                                <tr>
                                    <td colspan="1">Hora Inicio</td>
                                    <td colspan="2"><input class="tdTop" type="text" id="txt_horaInicioIDC_MAC" name="txt_horaInicioIDC_MAC" size="15"></td>
                                    <td colspan="1">Hora Fin</td>
                                    <td colspan="2"><input class="tdTop" type="text" id="txt_horaFinIDC_MAC" name="txt_horaFinIDC_MAC" size="15"></td>
                                    <td colspan="1">Periodo (Horas)</td>
                                    <td colspan="2"><input class="tdTop" type="text" id="txt_periodoIDC_MAC" name="txt_periodoIDC_MAC" size="15"></td>
                                </tr>
                                <tr>
                                    <td colspan="9">
                                        <br>
                                        <strong>(*)PER&Iacute;ODO DE INTERRUPCI&Oacute;N</strong><hr>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="2" align="left">
                                        <input type="radio" id="rd_interrupcionMasSeisHorasIDC_MAC" name="rd_periodoDeInterrupcionIDC_MAC" value="1" /><label for="rd_interrupcionMasSeisHorasIDC_MAC">Mayor a seis(6) Horas</label>
                                    </td>
                                    <td colspan="7" align="left">
                                        <input type="radio" id="rd_interrupcionMasDieciochoHorasIDC_MAC" name="rd_periodoDeInterrupcionIDC_MAC" value="2" /><label for="rd_interrupcionMasDieciochoHorasIDC_MAC">Mayor a Dieciocho (18) Horas</label>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="9">
                                        <br>
                                        <strong>(*)NECESIDAD DE M3 PARA ATENDER POR EMERGENCIA/D&Iacute;A</strong><hr>
                                    </td>
                                </tr>
                                <tr>
                                    <td colspan="1">m3/d&iacute;a</td>
                                    <td colspan="2"><input class="tdTop" type="text" id="txt_m3diaIDC_MAC" name="txt_m3diaIDC_MAC" size="15"></td>
                                    <td colspan="1">Numero Cisternas</td>
                                    <td colspan="2"><input class="tdTop" type="text" id="txt_numeroCisternasIDC_MAC" name="txt_numeroCisternasIDC_MAC" size="15"></td>
                                    <td colspan="1">Capac. Cist.</td>
                                    <td colspan="2"><input class="tdTop" type="text" id="txt_capacidadCisternasIDC_MAC" name="txt_capacidadCisternasIDC_MAC" size="15"></td>
                                </tr>
                            </tbody>
                        </table>
                        <!--fin-->
                    </div>
                </div>
                <div id="tabsdivAccionesTomadasIDC_MAC" class="w95 tdIzq">
                    <table>
                        <thead class="w95">
                            <tr>
                                <th class="w95"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td >(*)ACCIONES INMEDIATAS TOMADAS PARA MITIGAR PROBLEMA (DISPUESTAS POR INSPECTOR A SERVICE)</td>
                            </tr>
                            <tr>
                                <td align="left">
                                    <textarea class="tdTop" type="text" id="txt_accionesInmediatasProblemaIDC_MAC" name="txt_accionesInmediatasProblemaIDC_MAC" cols="150" rows="2"></textarea>
                                </td> 
                            </tr>
                        </tbody>
                    </table>
                </div>
                <div id="tabsdivInspectorIDC_MAC" class="w95 tdIzq">
                    <!--inicio-->
                    <table>
                        <thead class="w95">
                            <tr>
                                <th class="w20"></th>
                                <th class="w20"></th>
                                <th class="w20"></th>
                                <th class="w25"></th>
                            </tr>
                        </thead>
                        <tbody>                
                            <tr>
                                <td >NOMBRE DE INSPECTOR</td>
                                <td colspan="3" align="left">
                                    <input class="tdTop" type="text" id="txt_nombreInspectorProblemaIDC_MAC" name="txt_nombreInspectorProblemaIDC_MAC" size="100" readonly>
                                </td>
                            </tr>
                            <tr>
                                <td >ZONAL Y EQUIPO AL QUE PERTENECE</td>
                                <td colspan="3" align="left">
                                    <input class="tdTop" type="text" id="txt_zonalEquipoProblemaIDC_MAC" name="txt_zonalEquipoProblemaIDC_MAC" size="100" readonly>
                                </td>
                            </tr>
                            <tr>
                                <td >DNI:</td>
                                <td align="left">
                                    <input class="tdTop" type="text" id="txt_dniInspectorProblemaIDC_MAC" name="txt_dniInspectorProblemaIDC_MAC" size="20" readonly>
                                </td>
                                <td >CELULAR</td>
                                <td align="left">
                                    <input class="tdTop" type="text" id="txt_celularInspectorProblemaIDC_MAC" name="txt_celularInspectorProblemaIDC_MAC" size="20" readonly>
                                </td>
                            </tr>
                            <tr>
                                <td >C&Oacute;DIGO:</td>
                                <td align="left">
                                    <input class="tdTop" type="text" id="txt_codigoInspectorProblemaIDC_MAC" name="txt_codigoInspectorProblemaIDC_MAC" size="20" readonly>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <!--fin-->
                </div>
            </div>
            <br/>
            <button id="btnNuevoIDC_MAC">NUEVO</button>
            <button id="btnGuardarIDC_MAC">GUARDAR INSPECCI&Oacute;N</button>
            <button id="btnImprimirIDC_MAC">IMPRIMIR INSPECCI&Oacute;N</button>

            <div id="dialog-ConfirmaAgregarActividadEstimada_IDC_MAC"></div>
            <div id="dialog-ConfirmaGuardarInspeccionDeCampo_IDC_MAC"></div>
            <div id="dialog-ConfirmaNuevoIspeccionDeCampo_IDC_MAC"></div>

            <input type="hidden" id="idFlujoIDC_MAC" value="${flowExecutionUrl}">
            <input type="hidden" id="txtHHNumReclamoIDC_MAC" value="">
            <input type="hidden" id="txtHHIdDocumentoTitularSumiIDC_MAC" value="">
            <input type="hidden" id="txtHHNumProblemaIDC_MAC" value=""/>
            <datalist id="datalistManzanasMuniIDC_MAC"></datalist>
            <input type="hidden" id="txtHHFlagRequiereInspeccion" value=""/>            
        </div>
    </div>

</div>
<div id="dialog-registrarIDC_MAC"></div>
<script type="text/javascript">
//    function getListaManzanasMunicipalesIDC_MAC(){ return ${listaManzanaMunicipal};}
//    var listas={
    //            tipoSolicitante:JSON.parse('${listaTipoSolicitanteReclamo}'),
//            tipoDocSolicitante:JSON.parse('${listaTipoDocSolicitante}'),
//            <%--CLASIFICACION ANTIGUA
            tipoReclamoComercialRF : JSON.parse('${listaTipoReclamoComercialRelativoFacturacion}'),
            tipoReclamoComercialNRF : JSON.parse('${listaTipoReclamoComercialNoRelativoFacturacion}'),--%>//            
//            listaTipoProblema : JSON.parse('${listaTipoProblema}')            
//    };
    inicializar_mac_inspeccionDeCampo();
    $("#chk_interrupcionServicioAgua_IDC_MAC").click(function () {
        if (valch("#chk_interrupcionServicioAgua_IDC_MAC")) {
            discontinuidad(true);
        } else {
            discontinuidad(false);
            limpiarFormularioDiscontinuidad_IDC_MAC();
        }
    });
    function discontinuidad(valor) {
        if (valor) {
            $("#formularioDiscontinuidad_IDC_MAC").show("slow");
        } else {
            $("#formularioDiscontinuidad_IDC_MAC").hide("slow");
        }
        adco("#chk_afectadosUrbanizaciones_IDC_MAC", valor);
        adco("#chk_afectadosEstablecimientos_IDC_MAC", valor);
        adco("#txt_descripcionAfectadosIDC_MAC", valor);
        adco("#txt_presionPsiIDC_MAC", valor);
        adco("#txt_mcaIDC_MAC", valor);
        adco("#txt_horasAntesIDC_MAC", valor);
        adco("#txt_horasActualIDC_MAC", valor);
        adco("#rd_interrupcionImprevistaIDC_MAC", valor);
        adco("#rd_interrupcionProgramadaIDC_MAC", valor);
        adco("#txt_fechaInicioIDC_MAC", valor);
        adco("#txt_fechaFinIDC_MAC", valor);
        adco("#txt_horaInicioIDC_MAC", valor);
        adco("#txt_horaFinIDC_MAC", valor);
        adco("#txt_periodoIDC_MAC", valor);
        adco("#rd_interrupcionMasSeisHorasIDC_MAC", valor);
        adco("#rd_interrupcionMasDieciochoHorasIDC_MAC", valor);
        adco("#txt_m3diaIDC_MAC", valor);
        adco("#txt_numeroCisternasIDC_MAC", valor);
        adco("#txt_capacidadCisternasIDC_MAC", valor);

    }

</script>
