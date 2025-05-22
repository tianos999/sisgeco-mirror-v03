<meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div id="divCAFB_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CARGAR ARCHIVO DE RECIBOS DE FACTURACI&Oacute;N COBRADOS POR BANCOS</p>
            <div align="center" class="w100" >
                <form:form modelAttribute="subirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras" method="post" enctype="multipart/form-data"> 
                    <hr>
                    <div id="mensajeInfoCAFB_Fac" class="mensaje"></div>
                    <hr/>
                    <div id="mensArchiSaveCAFB_Fac" class="mensaje"></div>
                    <table border="0" class="w80" align="center">
                        <thead>
                            <tr>
                                <th class="w45"></th>
                                <th class="w25"></th>
                                <th class="w30"></th>
                            </tr>
                        </thead>
                        <tbody> 
                            <tr>
                                <td class="tdIzq">
                                    &nbsp;&nbsp;&nbsp;&nbsp;ENTIDAD FINANCIERA
                                </td>
                                <td>
                                    &nbsp;&nbsp;&nbsp;&nbsp;ARCHIVO
                                </td>
                            </tr>
                            <tr>                                
                                <td class="tdIzq">
                                    <input type="text" id="txtIdEntFinancieraCAFB_Fac" name="txtIdEntFinancieraCAFB_Fac"  maxlength="4"  class="textUpper tdCent" size="5" />
                                    <input type="text" id="txtDescEntFinancieraCAFB_Fac" name="txtDescEntFinancieraCAFB_Fac" readonly class="textUpper" disabled size="30"/>
                                </td>
                                <td >
                                    <input type="file" id="archivoSubirFicheroRecibosFacturacionCanceladosEnEntidadesFinancieras"/>
                                </td>
                                <td class="tdCent">
                                    <progress id="progressUploadCAFB_Fac" max="100" value="0" style="width: 100%" ></progress>
                                    <label id="lblpuCAFB_Fac" class="lbinfo"></label>
                                </td>
                            </tr>
                        </tbody>
                    </table>                
                </form:form>
            </div>
            <div class="tdCent"><button id="btnImprimirPlanillaCAFB_Fac" name="btnImprimirPlanillaCAFB_Fac">IMPRIMIR PLANILLA</button></div>
            <br/>
            <div id="tabsCAFB_Fac" style="display: none">
                <ul>
                    <li><a id="tPorPagarCAFB_Fac" href="#tabsPorPagarCAFB_Fac">Por Pagar</a></li>
                    <li><a id="tPagoDobleCAFB_Fac" href="#tabsPagoDobleCAFB_Fac">Pagos Dobles</a></li>
                    <li><a id="tObservadosCAFB_Fac" href="#tabsObservadosCAFB_Fac">Observados</a></li>
                </ul>
                
                <div id="tabsPorPagarCAFB_Fac">
                    <div class="w90 tdIzq">
                        <div id="mensajeRecibosPorPagarCAFB_Fac" class="mensaje" style="padding-left: 15px"></div>
                        <div class="tdCent">
                            <table id="tablaRecibosPorPagarCAFB_Fac"></table>
                            <div id="ptablaRecibosPorPagarCAFB_Fac"></div>
                        </div>                        
                        <br/>
                        <div class="tdDer">
                            <span id="infoTablaRecibosPorPagarCAFB_Fac" hidden class="floatleft" style="color: blue">** Los recibos seleccionados no se pagaron.</span>
                            <button id="btnPagarRecibosPorPagarCAFB_Fac" name="btnPagarRecibosPorPagarCAFB_Fac" type="button" >PAGAR</button>
                            &nbsp;&nbsp;<button id="btnImprimirRecibosPorPagarCAFB_Fac" name="btnImprimirRecibosPorPagarCAFB_Fac" type="button" >IMPRIMIR</button>
                        </div>                       
                    </div>                    
                </div>
                <div id="tabsPagoDobleCAFB_Fac">
                    <div class="w100 tdIzq">
                        <div id="mensajeRecibosPagoDobleCAFB_Fac" class="mensaje" style="padding-left: 15px"></div>
                        <div class="tdCent">
                            <table id="tablaRecibosPagoDobleCAFB_Fac"></table>
                            <div id="ptablaRecibosPagoDobleCAFB_Fac"></div>
                        </div>                        
                        <br/>
                        <div class="tdDer">
                            <span id="infoTablaRecibosPagoDobleCAFB_Fac" hidden class="floatleft" style="color: blue">** No se registr&oacute; pago doble de los recibos seleccionados.</span>
                            <button id="btnPagarRecibosPagoDobleCAFB_Fac" name="btnPagarRecibosPagoDobleCAFB_Fac" type="button" >REGISTAR PAGOS DOBLES</button>
                            &nbsp;&nbsp;<button id="btnImprimirRecibosPagoDobleCAFB_Fac" name="btnImprimirRecibosPagoDobleCAFB_Fac" type="button" >IMPRIMIR</button>
                        </div>          
                    </div>                    
                </div>
                <div id="tabsObservadosCAFB_Fac">
                    <div id="tabsResultadoObservadosCAFB_Fac">
                        <ul>
                            <li><a id="tYaProcesadosCAFB_Fac" href="#tabsYaProcesadosCAFB_Fac">Ya Procesados</a></li>
                            <li><a id="tNoEncontradosCAFB_Fac" href="#tabsNoEncontradosCAFB_Fac">No Encontrados</a></li>
                        </ul>
                        
                        <div id="tabsYaProcesadosCAFB_Fac">
                            <div class="w90 tdIzq">
                                <div id="mensajeRecibosYaProcesadosCAFB_Fac" class="mensaje" style="padding-left: 15px"></div>
                                <div class="tdCent">
                                    <table id="tablaRecibosYaProcesadosCAFB_Fac"></table>
                                    <div id="ptablaRecibosYaProcesadosCAFB_Fac"></div>
                                </div>                        
                            </div>                    
                        </div>
                        <div id="tabsNoEncontradosCAFB_Fac">
                            <div class="w90 tdIzq">
                                <div id="mensajeRecibosNoEncontradosCAFB_Fac" class="mensaje" style="padding-left: 15px"></div>
                                <div class="tdCent">
                                    <table id="tablaRecibosNoEncontradosCAFB_Fac"></table>
                                    <div id="ptablaRecibosNoEncontradosCAFB_Fac"></div>
                                </div>
                                <br/>
                                <div class="tdDer">
                                    <span id="infoTablaRecibosPagosNoEncontradosCAFB_Fac" hidden class="floatleft" style="color: blue">** Los recibos seleccionados no se pagaron.</span>
                                    <button id="btnPagarRecibosNoEncontradosCAFB_Fac" name="btnPagarRecibosNoEncontradosCAFB_Fac" type="button" >PAGAR NO ENCONTRADOS</button>
                                    &nbsp;&nbsp;<button id="btnImprimirRecibosNoEncontradosCAFB_Fac" name="btnImprimirRecibosNoEncontradosCAFB_Fac" type="button" >IMPRIMIR</button>
                                </div>          
                            </div>                    
                        </div>
                    </div>                    
                </div>
            </div>             
            <br/>
            <div >
                <table id="tablaResumenCAFB_Fac" class="w40">
                    <thead>
                        <tr>
                            <th colspan="3" class="fontTxtImportePagar">RESUMEN DE LA PLANILLA</th>
                        </tr>
                        <tr>
                            <th class="w70">&ensp;</th>
                            <th class="w20 fontTxtImportePagar">TOTAL</th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="fontTxtImportePagar">POR PAGAR</td>
                            <td class="tdDer"><label id="lblMontoPorPagarCAFB_Fac" class="fontTxtImportePagar">0.00</label></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td class="fontTxtImportePagar">PAGOS DOBLES</td>
                            <td class="tdDer"><label id="lblMontoPagosDoblesCAFB_Fac" class="fontTxtImportePagar">0.00</label></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td class="fontTxtImportePagar">YA PROCESADOS</td>
                            <td class="tdDer"><label id="lblMontoYaProcesadosCAFB_Fac" class="fontTxtImportePagar">0.00</label></td>
                            <td></td>
                        </tr>
                        <tr>
                            <td class="fontTxtImportePagar">NO ENCONTRADOS</td>
                            <td class="tdDer"><label id="lblMontoNoEncontradosCAFB_Fac" class="fontTxtImportePagar">0.00</label></td>
                            <td></td>
                        </tr>
<!--                        <tr>
                            <td class="fontTxtImportePagar">REDONDEO EN COBRANZA</td>
                            <td class="tdDer"><label id="lblMontoRedondeoNoPagadoCAFB_Fac" class="fontTxtImportePagar">0.00</label></td>
                            <td></td>
                        </tr>-->
                        <tr>
                            <td class="tdCent fontTxtImportePagar lblBold">TOTAL PLANILLA</td>
                            <td class="tdDer" style="border-top: 1px solid;"><label id="lblTotalPlanillaCAFB_Fac" class="lblBold fontTxtImportePagar">0.00</label></td>
                            <td></td>
                        </tr>
                    </tbody>
                </table>    
            </div>
            <br/>
        </div>        
        <input type="hidden" id="idEntidadFinancieraCAFB_Fac"/>
        <input type="hidden" id="descEntidadFinancieraCAFB_Fac"/>
        <input type="hidden" id="planillaEntidadFinancieraCAFB_Fac"/>
        <input type="hidden" id="txtHFechaPlanillaCAFB_Fac"/>
        <input type="hidden" id="flujoCAFB_Fac" value="${flowExecutionUrl}"/>
        
        <div id="dialog-confirmaRecibosPorPagarCAFB_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class="textUpper"></div>
        <div id="dialog-confirmaRecibosPagoDobleCAFB_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class="textUpper"></div>
        <div id="dialog-confirmaRecibosPagoNoEncontradoCAFB_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class="textUpper"></div>
    </div>
</div>
<script type="text/javascript">         
    var listas = {
        entidadesFinancieras : ${listaEntidadesFinancieras}
    };
    var ajaxPool = new Array();
    var ajaxEjecutando = false;
    $().ready(function(){
        var isSave = ${isSave};
        var isProcesado = ${isArchivoProcesado};
        var mensajeGuardado= '${mensajeGuardado}';
        var mensajeArchivoProcesado= '${mensajeArchivoProcesado}';
        var cajeroCerrado = ${isCajeroCerrado};
        var isUsuarioRecaudador = "${isUsuarioEsRecaudador}";
        var isUsuarioSupervisor = "${isUsuarioEsSupervisor}";
        var isCajaDiaAnteriorCerrada = "${isCajaDiaAnteriorCerrada}"; 
        var idEntidadFinanciera = "${idEntidadFinanciera}"; 
        var planillaEntidadFinanciera = "${planillaEntidadFinanciera}"; 
        inicializar_fac_cargarArchivoFacturacionBancos(cajeroCerrado,isUsuarioRecaudador, isUsuarioSupervisor, isCajaDiaAnteriorCerrada, isSave,
            isProcesado,mensajeGuardado,mensajeArchivoProcesado, idEntidadFinanciera, planillaEntidadFinanciera);
        setInterval(function () {
        if (ajaxPool.length < 1) {
            return;
        } else if (ajaxEjecutando == false) {
            ajaxEjecutando = true;
            ejecutarAjax(ajaxPool.shift());
        }
    }, 10);
    });
</script>