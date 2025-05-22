<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html> 
<div id="divIngSolServ_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <form id="formISSF_Mac"><!--txtResetISSF_Mac-->
                <p id="tituloSolFactISSF_Mac" class="titulo1 ui-widget-header ui-corner-all">INGRESO DE SOLICITUD DE FACTIBILIDAD PARA ${provincia} - ${distrito}</p>
                <hr /><div  class="tdCent tdBot h20px mensaje" id="mensajeISSF_Mac"></div><hr />
                <br/>
                <div id="tabsISSF_MacDatosIniciales">
                    <div class="h25px">
                        <table class="w100">
                            <tr>
                                <td class="w60"><label id="lblMensajDistritoISSF_Mac" class="mensaje"></label></td>
                                <td class="w40" style="float: right;overflow: hidden;width: 55%;">
                                    <label class="tdDer">N&deg; SOLICITUD</label>
                                    <input type="text" id="txtNumSolISSF_Mac" name="txtNumSolISSF_Mac" size="10" maxlength="9" readonly class="tdDer" />
                                </td>
                            </tr>
                        </table>
                    </div>
                    <div id="tabsISSF_Mac01" style="overflow: hidden;width: 95%">                            
                        <div style="float: left;overflow: hidden;width: 45%" class="tdIzq">
                                <input type="radio" name="miRadioSolServicioISSF_Mac" checked id="rbtRadioNumOficioISSF_Mac"/>
                                <label for="rbtRadioNumOficioISSF_Mac"> N&deg; OFICIO</label>
                                <input type="radio" name="miRadioSolServicioISSF_Mac" id="rbtRadioSuministroISSF_Mac"/> 
                                <label for="rbtRadioSuministroISSF_Mac"> SUMINISTRO</label>
                                <input type="radio" name="miRadioSolServicioISSF_Mac"  id="rbtRadioSolAnteriorISSF_Mac"/> 
                                <label for="rbtRadioSolAnteriorISSF_Mac"> SOL. ANTERIOR</label>
                             </div>
                        <div id="div_1_BusquedaOficioISSF_Mac" style="float: right;overflow: hidden;width: 55%;" class="tdDer">
                                N&deg; OFICIO&nbsp;
                                <input type="text" id="txtNumContratoISSF_Mac" name="txtNumContratoISSF_Mac" size="10" class="tdCent" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                <input type="text" id="txtIdCorrZonalISSF_Mac" name="txtIdCorrZonalISSF_Mac" size="4" class="tdCent h15px"/>
                                <input type="text" id="txtDescZonalISSF_Mac" name="txtDescZonalISSF_Mac" size="19" class="tdIzq h15px" disabled="" placeholder="SELECCIONE ZONAL"/>
                                <button type="button" id="btnBuscarXNumContratoISSF_Mac" name="btnBuscarXNumContratoISSF_Mac" >BUSCAR</button>
                            </div>                                        
                        <div id="div_2_BusquedaSuministroISSF_Mac" style="float: right;overflow: hidden;width: 54%;" class="tdDer">
                                SUMINISTRO
                                <input type="text" id="txtNumInscripcionISSF_Mac" name="txtNumInscripcionISSF_Mac" size="15" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                <input type="checkbox" id="chkIndependizacionISSF_mac" name="chkIndependizacionISSF_mac"/><label>IND.</label>
                                <input type="checkbox" id="chkReuAmpISSF_mac" name="chkReuAmpISSF_mac" style="display: none"/><label>R/A</label>
                                <button type="button" id="btnBuscarSuministroISSF_Mac" name="btnBuscarSuministroISSF_Mac" >BUSCAR</button>                                
                            </div> 
                            <div id="div_3_BusquedaSolAnteriorISSF_Mac" style="float: right;overflow: hidden;width: 54%;" class="tdDer">
                                N&deg; SOLIC.
                                <input type="text" id="txtNumSolAnteriorISSF_Mac" name="txtNumSolAnteriorISSF_Mac" size="15" maxlength="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                <button type="button" id="btnBuscarSolAnteriorISSF_Mac" name="btnBuscarSolAnteriorISSF_Mac" >BUSCAR</button>
                            </div>                                     
                    </div>
                    <br>
                    <div id="tabsISSF_Mac" class="h380px w95" >
                        <ul>
                            <li><a id="tServISSF_Mac" href="#tabsServISSF_Mac">Servicios</a></li>                    
                            <li><a id="tSoliISSF_Mac" href="#tabsSoliISSF_Mac">Solicitante</a></li>
                            <li><a id="tReprISSF_Mac" href="#tabsReprISSF_Mac">Representante</a></li>
                            <li><a id="tPredISSF_Mac" href="#tabsPredISSF_Mac">Predio y Conexión</a></li>
                            <li><a id="tCompISSF_Mac" href="#tabsCompISSF_Mac">Complementarios</a></li>
                            <li><a id="tDocISSF_Mac" href="#tabsDocISSF_Mac">Doc. adjuntos</a></li>
                        </ul>
                        <div id="tabsServISSF_Mac">
                            <c:import url="mac_ingresoSolicitudServicioServiciosFact.jsp"></c:import>                             
                        </div>                    
                        <div id="tabsSoliISSF_Mac">
                            <c:import url="mac_ingresoSolicitudServicioSolicitanteFact.jsp"></c:import>    
                        </div>
                        <div id="tabsReprISSF_Mac">
                            <c:import url="mac_ingresoSolicitudServicioRepresentanteFact.jsp"></c:import>    
                        </div>
                        <div id="tabsPredISSF_Mac">
                            <c:import url="mac_ingresoSolicitudServicioPredioFact.jsp"></c:import>
                        </div>
                        <div id="tabsDocISSF_Mac"> 
                            <c:import url="mac_ingresoSolicitudServicioDocumentosAdjuntosFact.jsp"></c:import>
                        </div>
                        <div id="tabsCompISSF_Mac">
                            <c:import url="mac_ingresoSolicitudServicioComplementarioFact.jsp"></c:import>
                        </div> 
                        </div> 
                    <div>
                        <table class="w100"> 
                            <tr>
                                <td class="tdMid">
                                    <div class="tdCent w100">  
                                        <button type="button" id="btnNuevoISSF_Mac" name="btnNuevoISSF_Mac">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnAceptarISSF_Mac" name="btnAceptarISSF_Mac"> GUARDAR </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpSolISSF_Mac" name="btnImpSolISSF_Mac" >IMPRIMIR SOLICITUD </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpRcbISSF_Mac" name="btnImpRcbISSF_Mac" >IMPRIMIR RECIBO </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnSalirISSF_Mac" name="btnSalirISSF_Mac" >REGRESAR</button>
                                    </div>
                                </td> 
                            </tr>
                        </table>
                    </div>
                </div>
            </form>
            <div>
                <input type="hidden" id="idFlujoISSF_Mac" name="idFlujoISSF_Mac" value="${flowExecutionUrl}"/>  
                <input type="hidden" id="txtHIProvinciaISSF_Mac" name="txtHIProvinciaISSF_Mac" value="${idProvincia}"/>  
                <input type="hidden" id="txtHIDistritoISSF_Mac" name="txtHIDistritoISSF_Mac" value="${idDistrito}"/>  
                <input type="hidden" id="txtHProvinciaISSF_Mac" name="txtHProvinciaISSF_Mac" value="${provincia}"/>  
                <input type="hidden" id="txtHDistritoISSF_Mac" name="txtHDistritoISSF_Mac" value="${distrito}"/>  
                <input type="hidden" id="txtHIGVISSF_Mac" name="txtHIGVISSF_Mac" value="${igv}"/>   
                <input type="hidden" id="txtHFechaActualISSF_Mac" name="txtHFechaActualISSF_Mac" value="${fechaActual.getFecha()}"/>
                <input type="hidden" id="txtHNumeroOficioISSF_Mac" name="txtHNumeroOficioISSF_Mac"/>
                <input type="hidden" id="txtHDivPadreISSF_Mac" name="txtHDivPadreISSF_Mac" value="#ingresarSolicitudServicioPadre${sufijo}"/>
                <input type="hidden" id="txtHIdTipoServicioPCISSF_Mac" name="txtHIdTipoServicioPCISSF_Mac" value="-1"/>
                <input type="hidden" id="txtHIdNumPredioISSF_Mac" name="txtHIdNumPredioISSF_Mac"/>
                <input type="hidden" id="txtHflagFacturaISSF_Mac" name="txtHflagFacturaISSF_Mac"/>
            </div>            
        </div>
    </div>    
    <div id="dialog-NuevoISSF_Mac"></div>
    <div id="dialog-NuevoReprISSF_Mac"></div>
    <div id="dialog-BuscarOficioISSF_Mac"></div>
    <div id="dialog-BuscarSuministroISSF_Mac"></div>
    <div id="dialog-BuscarSolAnteriorISSF_Mac"></div>
    <div id="dialog-CancelarISSF_Mac"></div>
    <div id="dialog-GuardarISSF_Mac"></div>
    <div id="dialog-GuardarPreguntarFacturaISSF_Mac"></div>
    <div id="dialog-OficioServicioSolicitadosISSF_Mac"></div>
    <div id="dialog-informativo"></div>
    <datalist id="datalistManzanasMuniISSF_Mac" >
        
    </datalist>
    <div id="dialog-ListaProyectoConexionesISSF_Mac" class="tdCent">
        <br/><div id="mensajeDialogPCISSF_Mac"></div><br/>
        <table id="listProyectoConexionesISSF_Mac" class="centro">            
        </table>
        <div id="pListProyectoConexionesISSF_Mac"></div>
    </div>
</div>
<input type="hidden" id="indicadorNumOficioSolicitudServicio" name="indicadorNumOficioSolicitudServicio" value="0" />
<script>
   // obtenerDatosFaltantesSolicitudISSF_Mac();
   // inicia_mac_ingresoSolicitudServicioFact();
    function getProvinciasISSF_Mac(){return ${listaProvinciaSF};}
    function getListaTipoDocISSF_Mac(){return ${listaTipoDocSolicitante};}
    function getListaAreaInicialISSF_Mac(){return ${listaAreaInicial};}
    function getListaTipoCategoriaISSF_Mac(){ return ${listaTipoUso};}
    function getListaTipoEdificacionISSF_Mac(){ return ${listaTipoEdificacion};}
    function getListaDiametroConDesaISSF_Mac(){ return ${listaDiametroConDesa};}
    function getListaDiametroConAguaISSF_Mac(){ return ${listaDiametroConAgua};}    
    function getListaManzanasMunicipalesISSF_Mac(){ return ${listaManzanaMunicipal};}    
    function getListaZonalesISSF_Mac(){ return ${listaZonales};}    
    function getListaTipoEstadoPredioSolISSF_Mac(){return ${listaTipoEstadoPredioSol};}
    function getListaConexionEspecialISSF_Mac(){return ${listaConexionEspecial};}
    function getListaDocumentosAdjuntosISSF_Mac(){ return ${listaDocumentosAdjuntosOriginal};}
    function getListaSituacionPredioMacISSF_Mac(){return ${listaSituacionPredioMac};}
    function getListaServicioSolPredISSF_Mac(){return ${listaServicioSolPred};}
    crearComponentesISSF_Mac('${fechaActual.getFecha()}');
    //iniciarISSF_Mac();        
    $(document).ready(function() {
      //  $("#txtIdServicioISSF_Mac").focus(); 
      after_ready_mac_ingresSoliciudServicioFact('${fechaActual.getFecha()}', ${listaDocumentosAdjuntosOriginal});
    });
</script>