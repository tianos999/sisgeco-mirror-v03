<%-- 
    Document   : mac_ingresoSolicitudServicioCambioTitular
    Created on : 2012, 10:07:30 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divpadreISSCT_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">INGRESO DE SOLICITUDES - CAMBIO DE NOMBRE Y RAZON SOCIAL</p>                
            <hr />
            <div id="mensajeISSCT_Mac" class="mensaje">
                <span class="lbinfo"></span>
            </div>
            <hr/>            
            <div class="marg5">
                SUMINISTRO
                <input type="text" id="txtNumInscripcionISSCT_Mac" name="txtNumInscripcionISSCT_Mac" size="15" maxlength="9"  class="tdCent h15px"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                &nbsp;<button type="button" id="btnBuscarSuministroISSCT_Mac" name="btnBuscarSuministroISSCT_Mac" >BUSCAR</button>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                N&deg; OFICIO
                <input type="text" id="txtNumOficioISSCT_Mac" name="txtNumOficioISSCT_Mac" size="15" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                <input type="text" id="txtIdCorrZonalISSCT_Mac" name="txtIdCorrZonalISSCT_Mac" size="4" class="tdCent h15px"/>
                <input type="text" id="txtDescZonalISSCT_Mac" name="txtDescZonalISSCT_Mac" size="20" class="tdIzq h15px" disabled="" placeholder="SELECCIONE ZONAL"/>
                &nbsp;<button type="button" id="btnBuscarOficioISSCT_Mac" name="btnBuscarOficioISSCT_Mac" >BUSCAR</button>                                
            </div>
            <br>
            <div id="tabsISSCT_Mac" class="h380px w95" >
                <ul>
                    <li><a id="tSumiISSCT_Mac" href="#tabsSumiISSCT_Mac">Suministro</a></li>
                    <li><a id="tSoliISSCT_Mac" href="#tabsSoliISSCT_Mac">Solicitante</a></li>
                    <li><a id="tReprISSCT_Mac" href="#tabsReprISSCT_Mac">Representante</a></li>
                    <li><a id="tPredISSCT_Mac" href="#tabsPredISSCT_Mac">Predio</a></li>
                    <li><a id="tCompISSCT_Mac" href="#tabsCompISSCT_Mac">Complementarios</a></li>
                    <li><a id="tDocISSCT_Mac" href="#tabsDocISSCT_Mac">Doc. adjuntos</a></li>
                </ul>            
                <div id="tabsSumiISSCT_Mac">
                    <br/>
                    <table  class="w90 tdCent">
                        <thead>
                            <tr><th class="w15"><th class="w30"></th><th class="w15"></th><th class="w35"></th></tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td class="tdIzq">Suministro</td>
                                <td><input type="text" class="txtLabel dsISSCT_Mac" id="txtNumInscripISSCT_Mac" name="txtNumInscripISSCT_Mac" disabled/></td>
                                <td class="tdIzq">Cod. catastral</td>
                                <td><input type="text" class="txtLabel dsISSCT_Mac" id="txtCodCatISSCT_Mac" name="txtCodCatISSCT_Mac" disabled /></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Cliente</td>
                                <td colspan="3"><input type="text" class="txtLabel dsISSCT_Mac" id="txtNombreISSCT_Mac" name="txtNombreISSCT_Mac" disabled/></td>
                            </tr>
                            <tr>
                                <td class="tdIzq">Direcci&oacute;n del predio</td>
                                <td colspan="3"><input type="text" class="txtLabel dsISSCT_Mac" id="txtDirISSCT_Mac" name="txtDirISSCT_Mac" disabled /></td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                </div>
                <div id="tabsSoliISSCT_Mac">
                    <c:import url="mac_ingresoSolicitudServicioCTSolicitante.jsp"></c:import>    
                    </div>
                    <div id="tabsReprISSCT_Mac">
                    <c:import url="mac_ingresoSolicitudServicioCTRepresentante.jsp"></c:import>    
                    </div>
                    <div id="tabsPredISSCT_Mac">
                    <c:import url="mac_ingresoSolicitudServicioCTPredio.jsp"></c:import>    
                    </div>
                    <div id="tabsCompISSCT_Mac">
                    <c:import url="mac_ingresoSolicitudServicioCTComplementario.jsp"></c:import>
                    </div>
                    <div id="tabsDocISSCT_Mac"> 
                    <c:import url="mac_ingresoSolicitudServicioCTDocumentosAdjuntos.jsp"></c:import>
                    </div>             
                </div>
                <br/>
                <div class="tdCent w100">                 
                    <button type="button" id="btnNuevoISSCT_Mac" name="btnNuevoISSCT_Mac">NUEVO</button>&nbsp;&nbsp;&nbsp;
                    <button type="button" id="btnAceptarISSCT_Mac" name="btnAceptarISSCT_Mac"> GUARDAR </button>&nbsp;&nbsp;&nbsp;
                    <button type="button" id="btnImpSolISSCT_Mac" name="btnImpSolISSCT_Mac" >IMPRIMIR SOLICITUD </button>&nbsp;&nbsp;&nbsp;
                    <button type="button" id="btnSalirISSCT_Mac" name="btnSalirISSCT_Mac" >SALIR</button>
                </div>

            </div>
            <input type="hidden" id="idFlujoISSCT_Mac" name="idFlujoISSCT_Mac" value="${flowExecutionUrl}"> 
        <input type="hidden" id="txtHFechaActualISSCT_Mac" name="txtHFechaActualISSCT_Mac" value="${fechaActual.getFecha()}">
        <input type="hidden" id="txtHNumSolicitudISSCT_Mac" name="txtHNumSolicitudISSCT_Mac" value="">        
    </div>
    <div id="tabsHSoliISSCT_Mac">
        <br/>
        <table  class="w90 tdCent">
            <thead>
                <tr><th class="w15"><th class="w30"></th><th class="w15"></th><th class="w35"></th></tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq">Documento</td>
                    <td>
                        <input type="text" class="txtLabel" id="txtDocumentoSoli2ISSCT_Mac" name="txtDocumentoSoli2ISSCT_Mac" disabled/>
                        <input type="hidden" id="txtHTipoDocSoli2ISSCT_Mac" name="txtHTipoDocSoli2ISSCT_Mac" disabled/>
                    </td>                    
                </tr>
                <tr>
                    <td class="tdIzq">Nombre Solicitante</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtNombreSoli2ISSCT_Mac" name="txtNombreSoli2ISSCT_Mac" disabled/></td>
                </tr>
                <tr id="trHEstSoli2ISSCT_Mac">
                    <td class="tdIzq" >Establecimiento</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtEstablemientoSoli2ISSCT_Mac" name="txtEstablemientoSoli2ISSCT_Mac" disabled/></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirSoli2ISSCT_Mac" name="txtDirSoli2ISSCT_Mac" disabled /></td>
                </tr>                
            </tbody>
        </table>
        <br/>
    </div>
    <datalist id="datalistManzanasMuniISSCT_Mac">
    </datalist>
    <div id="dialog-GuardarISSCT_Mac"></div>
    <div id="dialog-GuardarORISSCT_Mac"></div>
    <input type="hidden" id="indicadorNumOficioServicioCambioTitular" value="0" name="indicadorNumOficioServicioCambioTitular"/>
    <input type="hidden" id="txtHNumOficioISSCT_Mac" name="txtHNumOficioISSCT_Mac"/>
    <input type="hidden" id="txtHIdProvinciaISSCT_Mac" name="txtHIdProvinciaISSCT_Mac"/>
    <input type="hidden" id="txtHIdDistritoISSCT_Mac" name="txtHIdDistritoISSCT_Mac"/>
</div>
<script>
    function getProvinciasISSCT_Mac(){return ${listaProvinciaSF};}
    function getListaTipoDocISSCT_Mac(){return ${listaTipoDocSolicitante};}
    function getListaAreaInicialISSCT_Mac(){return ${listaAreaInicial};}
    function getListaManzanasMunicipalesISSCT_Mac(){ return ${listaManzanaMunicipal};}
    function getListaZonalesISSCT_Mac(){ return ${listaZonales};}
    $(document).ready(function() {
        iniciar_mac_ingresoSolicitudServicioCambioTitular('${fechaActual.getFecha()}');        
    });
</script>