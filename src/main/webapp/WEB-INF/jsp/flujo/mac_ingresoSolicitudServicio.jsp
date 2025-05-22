<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html> 
<div id="divIngSolServ_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <form id="formISS_Mac"><!--txtResetISS_Mac-->
                <p class="titulo1 ui-widget-header ui-corner-all">INGRESO DE SOLICITUD SERVICIO COLATERAL PARA ${provincia} - ${distrito} </p>
                <hr /><div  class="tdCent tdBot h20px mensaje" id="mensajeISS_Mac"></div><hr />
                <br/>
                <div id="tabsISS_MacDatosIniciales">
                    <div style="width: 95%;" class="tdDer h20px">
                        N&deg; SOLICITUD
                        <input type="text" id="txtNumSolISS_Mac" name="txtNumSolISS_Mac" size="10" maxlength="9" readonly class="tdCent" />
                    </div>
                    <div id="tabsISS_Mac01" style="overflow: hidden;width: 95%">                            
                        <div style="float: left;overflow: hidden;width: 45%" class="tdIzq">
                                <input type="radio" name="miRadioSolServicioISS_Mac" checked id="rbtRadioNumOficioISS_Mac"/>
                                <label for="rbtRadioNumOficioISS_Mac"> N&deg; OFICIO</label>
                                <input type="radio" name="miRadioSolServicioISS_Mac" id="rbtRadioSuministroISS_Mac"/> 
                                <label for="rbtRadioSuministroISS_Mac"> SUMINISTRO</label>
                                <input type="radio" name="miRadioSolServicioISS_Mac"  id="rbtRadioSolAnteriorISS_Mac"/> 
                                <label for="rbtRadioSolAnteriorISS_Mac"> SOLICITUD ANTERIOR</label>
                             </div>
                        <div id="div_1_BusquedaOficioISS_Mac" style="float: right;overflow: hidden;width: 55%;" class="tdDer">
                                N&deg; OFICIO&nbsp;
                                <input type="text" id="txtNumContratoISS_Mac" name="txtNumContratoISS_Mac" size="10" class="tdCent" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                <input type="text" id="txtIdCorrZonalISS_Mac" name="txtIdCorrZonalISS_Mac" size="4" class="tdCent h15px"/>
                                <input type="text" id="txtDescZonalISS_Mac" name="txtDescZonalISS_Mac" size="19" class="tdIzq h15px" disabled="" placeholder="SELECCIONE ZONAL"/>
                                <button type="button" id="btnBuscarXNumContratoISS_Mac" name="btnBuscarXNumContratoISS_Mac" >BUSCAR</button>
                            </div>                                        
                        <div id="div_2_BusquedaSuministroISS_Mac" style="float: right;overflow: hidden;width: 54%;" class="tdDer">
                                SUMINISTRO
                                <input type="text" id="txtNumInscripcionISS_Mac" name="txtNumInscripcionISS_Mac" size="15" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                <button type="button" id="btnBuscarSuministroISS_Mac" name="btnBuscarSuministroISS_Mac" >BUSCAR</button>
                            </div>   
                            <div id="div_3_BusquedaSolAnteriorSS_Mac" style="float: right;overflow: hidden;width: 54%;" class="tdDer">
                                N&deg; SOLIC.
                                <input type="text" id="txtNumSolAnteriorISS_Mac" name="txtNumSolAnteriorISS_Mac" size="15" maxlength="8"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                <button type="button" id="btnBuscarSolAnteriorISS_Mac" name="btnBuscarSolAnteriorISS_Mac" >BUSCAR</button>
                            </div>                                     
                    </div>
                    <br>
                    <div id="tabsISS_Mac" class="h380px w95" >
                        <ul>
                            <li><a id="tServISS_Mac" href="#tabsServISS_Mac">Servicios</a></li>                    
                            <li><a id="tSoliISS_Mac" href="#tabsSoliISS_Mac">Solicitante</a></li>
                            <li><a id="tReprISS_Mac" href="#tabsReprISS_Mac">Representante</a></li>
                            <li><a id="tPredISS_Mac" href="#tabsPredISS_Mac">Predio</a></li>
                            <li><a id="tCompISS_Mac" href="#tabsCompISS_Mac">Complementarios</a></li>
                            <li><a id="tDocISS_Mac" href="#tabsDocISS_Mac">Doc. adjuntos</a></li>
                        </ul>
                        <div id="tabsServISS_Mac">
                            <c:import url="mac_ingresoSolicitudServicioServicios.jsp"></c:import>                             
                        </div>                    
                        <div id="tabsSoliISS_Mac">
                            <c:import url="mac_ingresoSolicitudServicioSolicitante.jsp"></c:import>    
                        </div>
                        <div id="tabsReprISS_Mac">
                            <c:import url="mac_ingresoSolicitudServicioRepresentante.jsp"></c:import>    
                        </div>
                        <div id="tabsPredISS_Mac">
                            <c:import url="mac_ingresoSolicitudServicioPredio.jsp"></c:import>
                        </div>
                        <div id="tabsDocISS_Mac"> 
                            <c:import url="mac_ingresoSolicitudServicioDocumentosAdjuntos.jsp"></c:import>
                        </div>
                        <div id="tabsCompISS_Mac">
                            <c:import url="mac_ingresoSolicitudServicioComplementario.jsp"></c:import>
                        </div> 
                    </div>
                    <div>
                        <table class="w100"> 
                            <tr>
                                <td class="tdMid">
                                    <div class="tdCent w100">  
                                        <button type="button" id="btnNuevoISS_Mac" name="btnNuevoISS_Mac">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnAceptarISS_Mac" name="btnAceptarISS_Mac"> GUARDAR </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpSolISS_Mac" name="btnImpSolISS_Mac" >IMPRIMIR SOLICITUD </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpRcbISS_Mac" name="btnImpRcbISS_Mac" >IMPRIMIR RECIBO </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnSalirISS_Mac" name="btnSalirISS_Mac" >REGRESAR</button>
                                    </div>
                                </td> 
                            </tr>
                        </table>
                    </div>
                </div>
            </form>
            <div>
                <input type="hidden" id="idFlujoISS_Mac" name="idFlujoISS_Mac" value="${flowExecutionUrl}"/>  
                <input type="hidden" id="txtHIProvinciaISS_Mac" name="txtHIProvinciaISS_Mac" value="${idProvincia}"/>  
                <input type="hidden" id="txtHIDistritoISS_Mac" name="txtHIDistritoISS_Mac" value="${idDistrito}"/>  
                <input type="hidden" id="txtHProvinciaISS_Mac" name="txtHProvinciaISS_Mac" value="${provincia}"/>  
                <input type="hidden" id="txtHDistritoISS_Mac" name="txtHDistritoISS_Mac" value="${distrito}"/>  
                <input type="hidden" id="txtHIGVISS_Mac" name="txtHIGVISS_Mac" value="${igv}"/>   
                <input type="hidden" id="txtHFechaActualISS_Mac" name="txtHFechaActualISS_Mac" value="${fechaActual.getFecha()}"/>
                <input type="hidden" id="txtHNumeroOficioISS_Mac" name="txtHNumeroOficioISS_Mac"/>
                <input type="hidden" id="txtHDivPadreISS_Mac" name="txtHDivPadreISSF_Mac" value="#ingresarSolicitudServicioPadre${sufijo}"/>
            </div>            
        </div>
    </div>    
    <div id="dialog-NuevoISS_Mac"></div>
    <div id="dialog-NuevoReprISS_Mac"></div>
    <div id="dialog-BuscarOficioISS_Mac"></div>
    <div id="dialog-BuscarSuministroISS_Mac"></div>
    <div id="dialog-BuscarSolAnteriorISS_Mac"></div>
    <div id="dialog-CancelarISS_Mac"></div>
    <div id="dialog-GuardarISS_Mac"></div>
    <div id="dialog-OficioServicioSolicitadosISS_Mac"></div>
    <datalist id="datalistManzanasMuniISS_Mac" >
        
    </datalist>
</div>
<input type="hidden" id="indicadorNumOficioSolicitudServicio" name="indicadorNumOficioSolicitudServicio" value="0" />
<script>
    obtenerDatosFaltantesSolicitud();
    inicia_mac_ingresoSolicitudServicio();
    function getProvinciasISS_Mac(){return ${listaProvinciaSF};}
    function getListaTipoDocISS_Mac(){return ${listaTipoDocSolicitante};}
    function getListaAreaInicialISS_Mac(){return ${listaAreaInicial};}
    function getListaTipoCategoriaISS_Mac(){ return ${listaTipoUso};}
    function getListaTipoEdificacionISS_Mac(){ return ${listaTipoEdificacion};}
    function getListaDiametroConDesaISS_Mac(){ return ${listaDiametroConDesa};}
    function getListaDiametroConAguaISS_Mac(){ return ${listaDiametroConAgua};}    
    function getListaManzanasMunicipalesISS_Mac(){ return ${listaManzanaMunicipal};}    
    function getListaZonalesISS_Mac(){ return ${listaZonales};}    
    crearComponentesISS_Mac('${fechaActual.getFecha()}');
    iniciarISS_Mac();        
    $(document).ready(function() {$("#txtIdServicioISS_Mac").focus(); });
</script>