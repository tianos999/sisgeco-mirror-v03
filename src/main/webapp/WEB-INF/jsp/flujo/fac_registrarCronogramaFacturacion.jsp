<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divGenerarProgramaFact">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR CRONOGRAMA FACTURACI&Oacute;N</p>
            <hr>
            <div class="mensaje"id="mensajeRCF_Fac">
                <span  class="lbinfo">COMPLETE DATOS PARA REGISTRAR CRONOGRAMA</span>
            </div>
            <hr>
            <div align="center" class="w95" id="divDatosConsultaRCF_Fac">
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
                                <input type="text" id="txtIdAnioRCF_Fac" name="txtIdAnioRCF_Fac" size="3" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                                <input type="hidden" id="txtDescAnioRCF_Fac" name="txtDescAnioRCF_Fac" readonly="" class="textUpper" />                                                         
                                MES
                                <input type="text" id="txtIdMesRCF_Fac" name="txtIdMesRCF_Fac" size="3" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                                <input type="hidden" id="txtDescMesRCF_Fac" name="txtDescMesRCF_Fac" readonly="" class="textUpper" />
                            </td>                            
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA
                                <input type="text" id="txtIdProvinciaRCF_Fac" name="txtIdProvinciaRCF_Fac" size="3" maxlength="4"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaRCF_Fac" name="txtDescProvinciaRCF_Fac" size="12" readonly="" class="textUpper" />
                            </td>
                            <td>(*)DISTRITO                            
                                <input type="text" id="txtIdDistritoRCF_Fac" name="txtIdDistritoRCF_Fac" size="3" maxlength="4"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoRCF_Fac" name="txtDescDistritoRCF_Fac" size="12" readonly=""  class="textUpper"/>
                            </td>                        
                            <td>(*)CICLO
                                <input type="text" id="txtIdCicloRCF_Fac" name="txtIdCicloRCF_Fac" size="3" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloRCF_Fac" name="txtDescCicloRCF_Fac" size="12" value="" readonly class="textUpper"/>
                            </td>
                            <td >
                                <button id="btnBuscarRCF_Fac">BUSCAR</button>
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
            <div align="center" class="w90" id="divDatosRCF_Fac">                
                <div class="tdIzq textUpper"><strong>Ingrese las fechas del cronograma : </strong></div>                
                <div class="tdIzq" id="divDatosCabeceraRCF_Fac">
                    PERIODO
                    <label id="lblAnioRCF_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    <label id="" class="txtLabel textUpper">/</label>
                    <label id="lblMesRCF_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;</label>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    PROVINCIA
                    <label id="lblIdProvinciaRCF_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    <label id="" class="txtLabel textUpper">-</label>
                    <label id="lblProvinciaRCF_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    DISTRITO
                    <label id="lblIdDistritoRCF_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    <label id="" class="txtLabel textUpper">-</label>
                    <label id="lblDistritoRCF_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    CICLO
                    <label id="lblIdCicloRCF_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                    <label id="" class="txtLabel textUpper">-</label>
                    <label id="lblCicloRCF_Fac" class="txtLabel textUpper">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</label>
                </div>
                <table  class="w100" cellspacing="5">
                    <thead><tr><th class="w25"/><th class="w20"/><th class="w5"/><th class="25"/><th class="w25"/></tr></thead>
                    <tbody>                        
                        <tr>
                            <td>(*)FECHA INICIO CICLO</td>
                            <td><input type="text" maxlength="10" id="txtFechaInicioCicloRCF_Fac" name="txtFechaInicioCicloRCF_Fac" class="rstCronogramaRCF_Fac " readonly  /></td>
                            <td/>
                            <td>(*)FECHA FIN CICLO</td>
                            <td><input type="text" maxlength="10" id="txtFechaFinCicloRCF_Fac" name="txtFechaFinCicloRCF_Fac" class="rstCronogramaRCF_Fac " readonly /></td>
                        </tr>
                        <tr>
                            <td>(*)FECHA INICIO TOMA LECTURA</td>
                            <td><input type="text" maxlength="10" id="txtFechaInicioTLRCF_Fac" name="txtFechaInicioTLRCF_Fac" class="rstCronogramaRCF_Fac " readonly  /></td>
                            <td/>
                            <td>(*)FECHA FIN TOMA LECTURA</td>
                            <td><input type="text" maxlength="10" id="txtFechaFinTLRCF_Fac" name="txtFechaFinTLRCF_Fac" class="rstCronogramaRCF_Fac " readonly /></td>
                        </tr>
                        <tr>
                            <td>(*)FECHA FACTURACI&Oacute;N</td>
                            <td><input type="text" maxlength="10" id="txtFechaFactRCF_Fac" name="txtFechaFactRCF_Fac" class="rstCronogramaRCF_Fac " readonly /></td><td></td>                            
                        </tr>
                        <tr>
                            <td>(*)FEC. INIC. EMISI&Oacute;N RECIBOS</td>
                            <td><input type="text" maxlength="10" id="txtFechaInicioEmiRecibosRCF_Fac" name="txtFechaInicioEmiRecibosRCF_Fac" class="rstCronogramaRCF_Fac "  readonly /></td>
                            <td/>
                            <td>(*)FEC. FIN EMISI&Oacute;N RECIBOS</td>
                            <td><input type="text" maxlength="10" id="txtFechaFinEmiRecibosRCF_Fac" name="txtFechaFinEmiRecibosRCF_Fac" class="rstCronogramaRCF_Fac " readonly /></td>
                        </tr>
                        <tr>
                            <td>(*)FEC. VENC. RECIBOS 2 MESES</td>
                            <td><input type="text" maxlength="10" id="txtFechaVencRecConvenioRCF_Fac" name="txtFechaVencRecConvenioRCF_Fac" class="rstCronogramaRCF_Fac " readonly /></td>
                            <td/>
                            <td>(*)FECHA VENC. RECIBOS</td>
                            <td><input type="text" maxlength="10" id="txtFechaVencRecRCF_Fac" name="txtFechaVencRecRCF_Fac" class="rstCronogramaRCF_Fac " readonly /></td>                                                        
                        </tr>
                        <tr>
                            <td>(*)FECHA INICIO CORTES</td>
                            <td><input type="text" maxlength="10" id="txtFechaInicioCortesRCF_Fac" name="txtFechaInicioCortesRCF_Fac" class="rstCronogramaRCF_Fac "  readonly /></td>
                            <td/>
                            <td>(*)FECHA FIN CORTES</td>
                            <td><input type="text" maxlength="10" id="txtFechaFinCortesRCF_Fac" name="txtFechaFinCortesRCF_Fac" class="rstCronogramaRCF_Fac " readonly /></td>
                        </tr>

                    </tbody>
                </table>                                
            </div>
            <br/>
            <br/>
            <div>
                <input type="hidden" name="txtHPeriodoRCF_Fact" id="txtHPeriodoRCF_Fact"/>
                <button type="button" id="btnNuevoRCF_Fac" name="btnNuevoRCF_Fac"  >NUEVO</button>
                <button type="button" id="btnGuardarRCF_Fac" name="btnGuardarRCF_Fac"  >GUARDAR</button>
                <button type="button" id="btnImprimirRCF_Fac" name="btnImprimirRCF_Fac"  >IMPRIMIR</button>
                <button type="button" id="btnCerrarRCF_Fac" name="btnCerrarRCF_Fac"  >CERRAR</button>
            </div>
            <input type="hidden" name="idFlujoRCF_Fac" id="idFlujoRCF_Fac" value="${flowExecutionUrl}" />
        </div>
    </div>
</div>
<div id="dialog-guardarRCF_Fac"></div>
<div id="dialog-cerrarRCF_Fac"></div>
<div id="dialog-ingresoDatosCargadosRCF_Fac"></div>
<div id="dialog-nuevoRCF_Fac"></div>
<script type="text/javascript">
    $(document).ready(function(){  
        var periodo = null;
    <c:if test="${periodoActual!=null}">
            //            periodo = {}
            //            periodo.anio = ${periodoActual.tbPeriodoPK.idPeriodoAnio};
            //            periodo.mes = ${periodoActual.tbPeriodoPK.idPeriodoMes};            
            var objPeriodo = {
                periodo:{ 
                    mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                    anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
                },
                listaMes : JSON.parse('${listaMes}'),
                listaAnio: JSON.parse('${listaAnio}')
            }; 
    </c:if>        
            inicializar_fac_registrarCronogramaFacturacion(objPeriodo,"${fechaActual.getFecha()}",${listaProvincias},${usuarioProvincia},${usuarioDistrito} );        
        });
        
        
</script>