<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">An&aacute;lisis de consumos-procesar estad&iacute;sticas de consumos</p>
            <div style="width:95%; padding-top: 20px">
                <!-- <div id="mensaACPEP" class="mensaje"><p id="mensajeACPEP" class="lbinfo">procesar datos por</p></div>-->
                <div align="left"  id="mensaACPEP" ><b> PROCESAR DATOS POR :</b></div><br />
                <hr />
                <div id="mensajeACPEPPinfo" class="mensaje "  ><span class="lbinfo">complete datos</span></div>
                <hr />
                <table border="0" width="90%">
                    <thead>
                        <tr>
                            <th width="15%"></th>
                            <th width="35%"></th>
                            <th width="15%"></th>
                            <th width="35%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="cmbProvinciaACP">(*)PROVINCIA</label> </td>
                            <td>
                                <input type="text" id="txtIdProvinciaACP" name="txtIdProvinciaACP" class="tdCent" size="5" maxlength="3">
                                <input type="text" id="txtDescProvinciaACP" name="txtDescProvinciaACP"  class="w70" readonly>
                            </td>
                            <td><label for="cmbDistritoACP">(*)DISTRITO</label></td>
                            <td>
                                <input type="text" id="txtIdDistritoACP" name="txtIdDistritoACP" class="tdCent" size="5" maxlength="3">
                                <input type="text" id="txtDescDistritoACP" name="txtDescDistritoACP" class="w70" readonly>
                            </td>

                        </tr>
                        <tr>
                            <td><label for="cmbCategoriaACP">(*)CATEGOR&Iacute;A</label></td>
                            <td>
                                <input type="text" id="txtIdCategoriaACP" name="txtIdCategoriaACP" class="tdCent" size="5" maxlength="3">
                                <input type="text" id="txtDescCategoriaACP" name="txtDescCategoriaACP" class="w70" readonly>
                            </td>
                            <td><label for="txtPeriodoACP">(*)PERIODO</label></td>
                            <td>
                                <input id="txtPeriodoACP" name="txtPeriodoACP" maxlength="6" size="8" value="012010" onkeypress="return permite(event, 'num')">
                                <label >(mmAAAA)</label>
                            </td>
                        </tr>
                        <tr>
                            <td colspan="5" align="center">
                                <label id="lblProcesandoAC"></label>
                            </td>
                        </tr>
                        <tr><td></td></tr>
                        <tr>                    
                            <td colspan="5" align="center">
                                <button type="button" name="btnACProcesarEstadisticas" id="btnACProcesarEstadisticas" > PROCESAR </button>
                            </td>
                        </tr>
                    </tbody>
                </table>

                <p></p>
                <br>
                <!-- <hr>
                 <div id="mensaACPEPP" class="mensaje"><p id="mensajeACPEPP" class="lbinfo">Consultar Períodos Procesados:</p></div>
                 <hr>-->
                <div align="left"  id="mensaACPEP" ><b> CONSULTAR PERIODOS PROCESADOS :</b></div><br />
                <hr />
                <div id="mensaACPEPCinfo" class="mensaje lbinfo2"><br /></div>
                <hr />
                <table width="100%" align="center">
                    <thead>
                        <tr>
                            <th width="30%"></th>
                            <th width="8%"></th>
                            <th width="20%"></th>
                            <th width="12%"></th>
                            <th width="30%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr><td></td>
                            <td>
                                <label for="txtPeriodoConsultar">(*)PERIODO</label>
                            </td>
                            <td>
                                <input id="txtPeriodoConsultar" name="txtPeriodoConsultar" value="012010" maxlength="6" size="8" onkeypress="return permite(event, 'num')">
                                <label>(mmAAAA)</label>
                            </td>
                            <td>
                                <button type="button" name="btnACConsultarPeriodos" id="btnACConsultarPeriodos" >CONSULTAR</button>
                            </td>
                            <td></td>
                        </tr>
                    </tbody>
                </table>

                <p></p>
                <br>
                <table>
                    <tr>
                        <td>
                            <div id="refreshgridACperiodosProcesados">
                                <table id="gridACperiodosProcesados" align="center"></table>
                                <div   id="pgridACperiodosProcesados"  align="center"></div>
                            </div>
                        </td>
                    </tr>
                </table>
            </div>
        </div>
    </div>
</div>
<div id ="dialog-mensajeConfirmacionPEP_Acon" >
</div>
<script type="text/javascript">
    inicializar_acon_procesarEstadisticasPeriodo(${listaProvincias},${usuarioProvincia},
    ${usuarioDistrito},'${usuarioZonal}');
</script>