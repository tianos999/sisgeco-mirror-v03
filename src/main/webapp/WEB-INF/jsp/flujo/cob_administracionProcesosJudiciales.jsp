<%-- 
    Document   : mac_consultarConvenio
    Created on : 2012, 03:57:58 PM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreAPJ_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRACI&Oacute;N DE PROCESOS JUDICIALES</p>        
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionAPJ_Cob" name="txtNumInscripcionAPJ_Cob" title="N&ordm; CONVENIO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                
                <button type="button" id="btnBuscarAPJ_Cob" name="btnBuscarAPJ_Cob"  title="BUSQUE CONVENIO POR SUMINISTRO O POR N&Uacute;MERO DE CONVENIO">BUSCAR</button>
            </div>
            <hr/>        
            <div id="mensajeAPJ_Cob" class="mensaje">
                <span class="lbinfo">INGRESAR N&Uacute;MERO DE CONVENIO &Oacute; SUMINISTRO  </span>
            </div>            
            <hr/> 
            <div id="divDatosAPJ_Cob">
                <table class="w90">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th> 
                        </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td>
                                <label class="txtLabel" id="lblNumInscripcionAPJ_Cob"></label>
                            </td>
                            <td class="tdIzq">Titular Suministro</td>
                            <td colspan="3">
                                <label class="txtLabel" id="lblNombreAPJ_Cob"></label>                                
                            </td>
                            
                        </tr>
                        <tr>
                            <td class="tdIzq">Cod. Catastral</td>
                            <td>
                                <label class="txtLabel" id="lblCodCatastralAPJ_Cob"></label>
                            </td>
                            <td class="tdIzq">Direcci&oacute;n del predio</td>
                            <td colspan="3">
                                <label class="txtLabel" id="lblDireccionAPJ_Cob"></label>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>  
            <div id="tabsRegistrarReclamoAPJ_Cob" class="h380px w95" >
                <ul>
                    <li><a id="tInfoPrimariaReclamoAPJ_Cob" href="#tabsdivInfoPrimarioReclamoAPJ_Cob">CREAR NUEVO PROCESO</a></li>
                    <li><a id="tSolicitanteAPJ_Cob" href="#tabsdivSoliInquilinoAPJ_Cob">LISTA PROCESOS<label  id="txt_cantidad_procesosAPJ_Cob"></label></a></li>
                    <li><a id="tPredioSuministroAPJ_Cob" href="#tabsdivPredioSuministroAPJ_Cob">PROCESO JUDICIAL DETALLE</a></li>
                    
                </ul>
                <div id="tabsdivInfoPrimarioReclamoAPJ_Cob" class="w95 tdIzq">
                    <c:import url="cob_administrarProcesosJudiciales_Datos.jsp"/>
                </div>
                <div id="tabsdivSoliInquilinoAPJ_Cob" class="w95 tdIzq">
                    <c:import url="cob_administrarProcesosJudiciales_Procesos.jsp"/>
                </div>
                <div id="tabsdivPredioSuministroAPJ_Cob" class="w95 tdIzq">
                    <c:import url="cob_administrarProcesosJudiciales_ProcesosDetalle.jsp"/>
                </div>
                
            </div>
            <br/>
            
            
            
            <input type="hidden" id="idFlujoAPJ_Cob"  value="${flowExecutionUrl}">
            <input type="hidden" id="ids_notasAPJ_Cob"  name="ids_notasAPJ_Cob"  value="${flowExecutionUrl}">
            <input type="hidden" id="idcodigoAPJ_Cob"  name="idcodigoAPJ_Cob"  value="${flowExecutionUrl}">
            <input type="hidden" id="idverificacionAC_Mac"  name="idverificacionAC_Mac"  value="${flowExecutionUrl}">
            
        </div>
    </div>
</div>
<div id="dialog-guardarProcesoJudicialAPJ_Cob">
</div>
<div id="dialog-guardarEstadoProcesoJudicialAPJ_Cob">
</div>       
<div id="dialog-consultarRecibosProcesoJudicialAPJ_Cob">
        <div align="center">
                        <table id="listaRecibosdelProcesosAPJ_Cob" align="left"></table>
                        <div id="plistaRecibosdelProcesosAPJ_Cob" align="left"></div>
                    </div>
</div>                   
            
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_mac_administracionProcesosJudiciales(${listaTipoDocumento});        
    });
</script>