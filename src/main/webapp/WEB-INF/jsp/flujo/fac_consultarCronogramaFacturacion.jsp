<%-- 
    Document   : fac_consultarCronogramaFacturacion
    Created on : 10/12/2024, 04:21:11 PM
    Author     : jacos
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divConsultarCronogramaFact">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR CRONOGRAMA FACTURACI&Oacute;N</p>
            <hr>
            <div class="mensaje"id="mensajeConsuCronoFactu_Fac">
                <span  class="lbinfo">COMPLETE DATOS PARA REGISTRAR CRONOGRAMA</span>
            </div>
            <hr>
            <div align="center" class="w95" id="divDatosConsultaConsuCronoFactu_Fac">
                <table cellspacing="5" class="w100">
                    <thead>
                        <tr>
                            <th class="w30"/><th class="w30"/><th class="w30"/><th class="w10"/>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td colspan="4">(*)PERIODO:                           
                                A&Ntilde;O
                                <input type="text" id="txtIdAnioConsuCronoFactu_Fac" name="txtIdAnioConsuCronoFactu_Fac" size="3" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                                <input type="hidden" id="txtDescAnioConsuCronoFactu_Fac" name="txtDescAnioConsuCronoFactu_Fac" readonly="" class="textUpper" />                                                         
                                MES
                                <input type="text" id="txtIdMesConsuCronoFactu_Fac" name="txtIdMesConsuCronoFactu_Fac" size="3" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                                <input type="hidden" id="txtDescMesConsuCronoFactu_Fac" name="txtDescMesConsuCronoFactu_Fac" readonly="" class="textUpper" />
                            </td>                            
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA
                                <input type="text" id="txtIdProvinciaConsuCronoFactu_Fac" name="txtIdProvinciaConsuCronoFactu_Fac" size="3" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaConsuCronoFactu_Fac" name="txtDescProvinciaConsuCronoFactu_Fac" size="12" readonly="" class="textUpper" />
                            </td>
                            <td>(*)DISTRITO                            
                                <input type="text" id="txtIdDistritoConsuCronoFactu_Fac" name="txtIdDistritoConsuCronoFactu_Fac" size="3" maxlength="4"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoConsuCronoFactu_Fac" name="txtDescDistritoConsuCronoFactu_Fac" size="12" readonly=""  class="textUpper"/>
                            </td>                        
                            <td>(*)CICLO
                                <input type="text" id="txtIdCicloConsuCronoFactu_Fac" name="txtIdCicloConsuCronoFactu_Fac" size="3" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloConsuCronoFactu_Fac" name="txtDescCicloConsuCronoFactu_Fac" size="12" value="" readonly class="textUpper"/>
                            </td>
                            <td >
                                <button id="btnBuscarConsuCronoFactu_Fac">BUSCAR</button>
                            </td>
                        </tr>
                    </tbody>
                </table>                
            </div>
            <div align="center" class="w95">
                <br/>
                <hr>
                <br/>            
            </div>
            <div align="center" class="w90" id="divDatosConsuCronoFactu_Fac">                
                <div class="tdIzq textUpper"><strong>Fechas del cronograma : </strong></div>                
                <div class="tdIzq" id="divDatosCabeceraConsuCronoFactu_Fac">
                    PERIODO
                    <label id="lblAnioConsuCronoFactu_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    <label id="" class="txtLabel textUpper">/</label>
                    <label id="lblMesConsuCronoFactu_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;</label>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    PROVINCIA
                    <label id="lblIdProvinciaConsuCronoFactu_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    <label id="" class="txtLabel textUpper">-</label>
                    <label id="lblProvinciaConsuCronoFactu_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    DISTRITO
                    <label id="lblIdDistritoConsuCronoFactu_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    <label id="" class="txtLabel textUpper">-</label>
                    <label id="lblDistritoConsuCronoFactu_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    CICLO
                    <label id="lblIdCicloConsuCronoFactu_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    <label id="" class="txtLabel textUpper">-</label>
                    <label id="lblCicloConsuCronoFactu_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                </div>
                <table  class="w100" cellspacing="5">
                    <thead><tr><th class="w25"/><th class="w20"/><th class="w5"/><th class="25"/><th class="w25"/></tr></thead>
                    <tbody>                        
                        <tr>
                            <td>(*)FECHA INICIO CICLO</td>
                            <td><input type="text" maxlength="10" id="txtFechaInicioCicloConsuCronoFactu_Fac" name="txtFechaInicioCicloConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly  /></td>
                            <td/>
                            <td>(*)FECHA FIN CICLO</td>
                            <td><input type="text" maxlength="10" id="txtFechaFinCicloConsuCronoFactu_Fac" name="txtFechaFinCicloConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly /></td>
                        </tr>
                        <tr>
                            <td>(*)FECHA INICIO TOMA LECTURA</td>
                            <td><input type="text" maxlength="10" id="txtFechaInicioTLConsuCronoFactu_Fac" name="txtFechaInicioTLConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly  /></td>
                            <td/>
                            <td>(*)FECHA FIN TOMA LECTURA</td>
                            <td><input type="text" maxlength="10" id="txtFechaFinTLConsuCronoFactu_Fac" name="txtFechaFinTLConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly /></td>
                        </tr>
                        <tr>
                            <td>(*)FECHA FACTURACI&Oacute;N</td>
                            <td><input type="text" maxlength="10" id="txtFechaFactConsuCronoFactu_Fac" name="txtFechaFactConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly /></td><td></td>                            
                        </tr>
                        <tr>
                            <td>(*)FEC. INIC. EMISI&Oacute;N RECIBOS</td>
                            <td><input type="text" maxlength="10" id="txtFechaInicioEmiRecibosConsuCronoFactu_Fac" name="txtFechaInicioEmiRecibosConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac "  readonly /></td>
                            <td/>
                            <td>(*)FEC. FIN EMISI&Oacute;N RECIBOS</td>
                            <td><input type="text" maxlength="10" id="txtFechaFinEmiRecibosConsuCronoFactu_Fac" name="txtFechaFinEmiRecibosConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly /></td>
                        </tr>
                        <tr>
                            <td>(*)FEC. VENC. RECIBOS 2 MESES</td>
                            <td><input type="text" maxlength="10" id="txtFechaVencRecConvenioConsuCronoFactu_Fac" name="txtFechaVencRecConvenioConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly /></td>
                            <td/>
                            <td>(*)FECHA VENC. RECIBOS</td>
                            <td><input type="text" maxlength="10" id="txtFechaVencRecConsuCronoFactu_Fac" name="txtFechaVencRecConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly /></td>                                                        
                        </tr>
                        <tr>
                            <td>(*)FECHA INICIO CORTES</td>
                            <td><input type="text" maxlength="10" id="txtFechaInicioCortesConsuCronoFactu_Fac" name="txtFechaInicioCortesConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac "  readonly /></td>
                            <td/>
                            <td>(*)FECHA FIN CORTES</td>
                            <td><input type="text" maxlength="10" id="txtFechaFinCortesConsuCronoFactu_Fac" name="txtFechaFinCortesConsuCronoFactu_Fac" class="rstCronogramaConsuCronoFactu_Fac " readonly /></td>
                        </tr>

                    </tbody>
                </table>                                
            </div>
            <br/>
            <br/>
            <div>
                <input type="hidden" name="txtHPeriodoConsuCronoFactu_Fact" id="txtHPeriodoConsuCronoFactu_Fact"/>
                <button type="button" id="btnNuevoConsuCronoFactu_Fac" name="btnNuevoConsuCronoFactu_Fac"  >NUEVO</button>
                <button type="button" id="btnImprimirConsuCronoFactu_Fac" name="btnImprimirConsuCronoFactu_Fac"  >IMPRIMIR</button>
                <button type="button" id="btnCerrarConsuCronoFactu_Fac" name="btnCerrarConsuCronoFactu_Fac"  >CERRAR</button>
            </div>
            <input type="hidden" name="idFlujoConsuCronoFactu_Fac" id="idFlujoConsuCronoFactu_Fac" value="${flowExecutionUrl}" />
        </div>
    </div>
</div>
<div id="dialog-cerrarConsuCronoFactu_Fac"></div>
<div id="dialog-nuevoConsuCronoFactu_Fac"></div>
<script type="text/javascript">
    $(document).ready(function(){  
        var periodo = null;
    <c:if test="${periodoActual!=null}">
            var objPeriodo = {
                periodo:{ 
                    mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                    anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
                },
                listaMes : JSON.parse('${listaMes}'),
                listaAnio: JSON.parse('${listaAnio}')
            }; 
    </c:if>        
            inicializar_fac_consultarCronogramaFacturacion(objPeriodo,"${fechaActual.getFecha()}",${listaProvincias},${usuarioProvincia},${usuarioDistrito} );        
        });
        
        
</script>