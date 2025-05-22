<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<c:set var="SERV_RECCONAGUA" value="<%=comercial.helper.Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getInt()%>" scope="request"/>
<c:set var="SERV_CONSAGUANOFACT" value="<%=comercial.helper.Parametro.SERVICIO_CosumoAguaNoFacturado.getInt()%>" scope="request"/>
<%
    String idClaseActividad = String.valueOf(((comercial.entity.TbServicio) request.getAttribute("tbServicio")).getIdClaseActividadT());
%>
<c:set var="isColateral" value="<%=comercial.helper.Parametro.IdClaseActividadServ_COLATERAL.compare(idClaseActividad)%>" scope="request"/>
<c:set var="isSinCosto" value="<%=comercial.helper.Parametro.IdClaseActividadServ_SIN_COSTO.compare(idClaseActividad)%>" scope="request"/>
<div id="divIngSolServCC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <form id="form${sufijo}">
                <p class="titulo1 ui-widget-header ui-corner-all">INGRESO DE SOLICITUD DE SERVICIO - ${tbServicio.descripcion}</p>
                <hr />
                <div  class="tdCent tdBot h20px mensaje" id="mensaje${sufijo}">
                    <span class="lbinfo">
                        <c:if test="${soloSuministro}">INGRESE N&Uacute;MERO DE SUMINISTRO</c:if>
                    </span>                    
                </div>
                    <hr />
                    <br/>
                    <div id="tabs${sufijo}DatosIniciales">                    
                    <div class="w95 tdCent h45px">
                        <table class="w100">
                            <thead>
                                <tr>
                                    <th class="w60"></th>
                                    <th class="w40"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td class="tdIzq">

                                    </td>
                                    <td class="tdDer">
                                        N&deg; SOLICITUD
                                        <input type="text" id="txtNumSol${sufijo}" name="txtNumSol${sufijo}" size="10" maxlength="9" readonly class="tdCent" />
                                    </td>
                                </tr>
                                <tr>
                                    <td class="tdIzq">
                                        <span class="lblInfo" id="txtLugarSol${sufijo}" >SOLICITUD SE REGISTRAR&Aacute; EN ${provincia} - ${distrito}</span>
                                    </td>
                                    <td class="tdDer">
                                        SUMINISTRO
                                        <input type="text" id="txtNumInscripcion${sufijo}" name="txtNumInscripcion${sufijo}" size="15" maxlength="9"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                                        <button type="button" id="btnBuscarSuministro${sufijo}" name="btnBuscarSuministro${sufijo}">BUSCAR</button>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>                    
                    <br>
                    <div id="tabs${sufijo}" class="h380px w95" >
                        <ul>
                            <li><a id="tServ${sufijo}" href="#tabsServ${sufijo}">Servicio</a></li>                    
                            <li><a id="tSoli${sufijo}" href="#tabsSoli${sufijo}">Solicitante</a></li>
                            <li><a id="tRepr${sufijo}" href="#tabsRepr${sufijo}">Representante</a></li>
                                <c:if test="${isColateral || (tbServicio.numServicio eq SERV_RECCONAGUA) || (tbServicio.numServicio eq SERV_CONSAGUANOFACT)}">
                                <li><a id="tComp${sufijo}" href="#tabsComp${sufijo}">Complementarios</a></li>                                
                                </c:if>
                        </ul>
                        <div id="tabsServ${sufijo}">
                            <c:if test="${isColateral}">
                                <c:import url="sis_ingresoSolicitudServicioColateralServicios.jsp"/>
                            </c:if>
                            <c:if test="${!isColateral}">
                                <c:import url="sis_ingresoSolicitudServicioUnicoServicios.jsp"/>
                            </c:if>
                        </div>
                        <div id="tabsSoli${sufijo}"><c:import url="sis_ingresoSolicitudServicioUnicoSolicitante.jsp"/></div>
                        <div id="tabsRepr${sufijo}"><c:import url="sis_ingresoSolicitudServicioUnicoRepresentante.jsp"/></div>                        
                        <div id="tabsComp${sufijo}">
                            <c:if test="${isColateral || (tbServicio.numServicio eq SERV_RECCONAGUA) || (tbServicio.numServicio eq SERV_CONSAGUANOFACT)}">
                                <c:set var="comp" value="sis_ingresoSolicitudServicioUnicoComp.jsp" />
                                <c:if test="${isColateral}">
                                    <c:set var="comp" value="sis_ingresoSolicitudServicioColateralComp.jsp" />
                                </c:if>
                                <c:import url="${comp}"/>
                            </c:if>
                        </div>
                    </div>
                    <div>
                        <table class="w100"> 
                            <tr>
                                <td class="tdMid">
                                    <div class="tdCent w100">  
                                        <button type="button" id="btnNuevo${sufijo}" name="btnNuevo${sufijo}">NUEVO</button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnAceptar${sufijo}" name="btnAceptar${sufijo}"> GUARDAR </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpSol${sufijo}" name="btnImpSol${sufijo}" >IMPRIMIR SOLICITUD </button>&nbsp;&nbsp;&nbsp;
                                        <button type="button" id="btnImpRcb${sufijo}" name="btnImpRcb${sufijo}" >IMPRIMIR RECIBO </button>&nbsp;&nbsp;&nbsp;                                        
                                        <button type="button" id="btnSalir${sufijo}" name="btnSalir${sufijo}" >REGRESAR</button>                                        
                                    </div>
                                </td> 
                            </tr>
                        </table>
                    </div>
                </div>
            </form>
            <div>                
                <input type="hidden" id="txtHFechaActual${sufijo}" value="${fechaActual.getFecha()}"/>
                <input type="hidden" id="txtHIdProvinciaSolicitud${sufijo}" value="${idProvincia}"/>
                <input type="hidden" id="txtHIdDistritoSolicitud${sufijo}" value="${idDistrito}"/>
                <input type="hidden" id="txtHDescProvinciaSolicitud${sufijo}" name="txtHDescProvinciaSolicitud${sufijo}" value="${provincia}"/>
                <input type="hidden" id="txtHDescDistritoSolicitud${sufijo}" name="txtHDescDistritoSolicitud${sufijo}" value="${distrito}"/>
                <input type="hidden" id="txtHIdServicio${sufijo}" value="${tbServicio.numServicio}"/>
                <input type="hidden" id="txtHIdAreaRes${sufijo}" value="${area.tbObjetoTipoPK.idObjetoTipo}"/>
                <input type="hidden" id="txtHIGV${sufijo}" value="${igv}"/>
                <input type="hidden" id="txtHCosto${sufijo}" value=""/>
                <input type="hidden" id="txtHNumInscripcion${sufijo}" value=""/>
                <input type="hidden" id="txtHSoloSuministro${sufijo}" value="${soloSuministro}"/>
                <input type="hidden" id="txtHIsSinCosto${sufijo}" value="${isSinCosto}"/>
                <input type="hidden" id="idFlujo${sufijo}" value="${flowExecutionUrl}"/>
                <input type="hidden" id="txtHIdTipoServicioPC${sufijo}" name="txtHIdTipoServicioPC${sufijo}"/>
                <input type="hidden" id="txtHIdNumPredio${sufijo}" name="txtHIdNumPredio${sufijo}"/>
                <input type="hidden" id="txtUsarProvDistrSuministro${sufijo}" name="txtUsarProvDistrSuministro${sufijo}" value="false" />
            </div>   
        </div>
    </div>
    <div id="dialog-BuscarSuministro${sufijo}"></div>        
    <div id="dialog-Nuevo${sufijo}"></div>
    <div id="dialog-Cancelar${sufijo}"></div>
    <div id="dialog-Guardar${sufijo}"></div>     
    <datalist id="datalistManzanasMuni${sufijo}">        
    </datalist>
    <div id="dialog-ListaProyectoConexiones${sufijo}" class="tdCent">
        <br/><div id="mensajeDialogPC${sufijo}"></div><br/>
        <table id="listProyectoConexiones${sufijo}" class="centro">            
        </table>
        <div id="pListProyectoConexiones${sufijo}"></div>
    </div>
</div>
<script>
                                            function getProvinciasISSU_Sis() {
                                                return ${listaProvinciaSF};
                                            }
                                            function getListaTipoDocISSG_Sis() {
                                                return ${listaTipoDocSolicitante};
                                            }
                                            function getListaManzanasMunicipalesISSU_Sis() {
                                                return ${listaManzanaMunicipal};
                                            }
                                            $(document).ready(function() {
    <c:if test="${isColateral}">
                                                inicia_sis_ingresoSolicitudServicioColateral('${sufijo}');
    </c:if>
    <c:if test="${!isColateral}">
            inicia_sis_ingresoSolicitudServicioUnico('${sufijo}');
    </c:if>
        });
</script>