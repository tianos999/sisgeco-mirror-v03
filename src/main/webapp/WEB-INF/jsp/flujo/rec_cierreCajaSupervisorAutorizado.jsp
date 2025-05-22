<%-- 
    Document   : rec_cierreCajaSupervisorAutorizado
    Created on : 2012, 10:28:01 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<jsp:useBean id="myJSON" class="net.sf.json.JSONSerializer" scope="page"></jsp:useBean>
<%--<jsp:useBean id="supervisor" class="pojo.Supervisor" scope="request"></jsp:useBean>--%>
<div id="divPadreCCSA_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR CIERRE DE CAJA OFICINA</p>        
            <hr/>        
            <div id="mensajeCCSA_Rec" class="mensaje">
                <c:if test="${supervisor eq null}">
                    <span class="lbFracaso">UD. NO SE ENCUENTRA REGISTRADO COMO SUPERVISOR</span>
                </c:if>
                <c:if test="${supervisor ne null}">
                    <c:if test="${supervisor.flagAdmin ne true}">
                        <span class="lbFracaso">UD. NO ES ADMINISTRADOR DE CAJA</span>
                    </c:if>
                    <c:if test="${supervisor.flagAdmin eq true}">
                        <c:if test="${supervisor.flagHabilitado ne true}">                        
                            <span class="lbFracaso">UD. NO SE ENCUENTRA HABILITADO PARA RELIZAR ACCIONES EN EL SISTEMA</span>
                        </c:if>
                        <c:if test="${supervisor.flagHabilitado eq true}">
                            <span class="lbinfo">SELECCIONE LA OFICINA Y LA FECHA PARA EL REGISTRO DE LA AUTORIZACI&Oacute;N</span>
                        </c:if>                    
                    </c:if>                     
                </c:if>
            </div>
            <hr/> 
            <br/>
            <c:if test="${supervisor ne null and supervisor.flagAdmin eq true}">
                <div class="w100">
                    <table class="w95" border="0">
                        <thead>
                            <tr>
                                <th class="w85"></th>                               
                                <th class="w15"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>
                                    ADMINISTRADOR CAJA:
                                    <label class="txtLabel">${supervisor.dniSupervisor}</label>-
                                    <label class="txtLabel">${supervisor.nombres}</label>
                                </td>
                                <td>
                                    FECHA:
                                    <label class="txtLabel">${fechaActual.getFecha()}</label>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
                <br/>
                <c:if test="${supervisor.flagHabilitado eq true}">                
                    <div class="">
                        <div class="w95 tdIzq">
                            <strong>
                                DATOS DE AUTORIZACI&Oacute;N
                            </strong>
                            <hr/>
                        </div>

                        <table class="w75" cellspacing="5">
                            <thead>
                                <tr>
                                    <th style="width: 25%"></th>
                                    <th style="width: 75%"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>(*)OFICINA RECAUDACI&Oacute;N</td>
                                    <td>
                                        <input type="text" id="txtIdOficinaCCSA_Rec" class="w15 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                                        <input type="text" id="txtDescOficinaCCSA_Rec" class="w80" readonly/>
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)FECHA AUTORIZADA</td>
                                    <td>
                                        <input type="text" id="txtFechaAutoCCSA_Rec" class="tdCent" placeholder="dd/mm/yyyy"/>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                    <br/>
                    <div>
                        <button id="btnAutorizarCCSA_Rec" >AUTORIZAR</button>&nbsp;&nbsp;
                        <button id="btnCancelarCCSA_Rec" >CERRAR</button>
                    </div>
                    <br/>
                </c:if>
            </c:if>
<!--            <button id="btnRecargarCCSA_Rec" >RECARGAR</button>-->
            <input type="hidden" id="idFlujoCCSA_Rec" value="${flowExecutionUrl}">   
            <input type="hidden" id="txtHIdOficinaCCSA_Rec" value="${supervisor.dniSupervisor}">   

        </div>
    </div>
</div>
<div id="dialog-autorizarCCSA_Rec"></div>
<div id="dialog-cerrarCCSA_Rec"></div>
<script type="text/javascript">
    $(document).ready(function(){
        var listaOficinas = ${myJSON.toJSON(supervisor.listaOficinaRecaudacion).toString()};          ;
        $("#btnRecargarCCSA_Rec").click(function(){            
            cargaDinamicoComercial($("#idFlujoCCSA_Rec").val(),"recargar","#divPadreCCSA_Rec"); 
        });          
        inicializar_rec_cierreCajaSupervisorAutorizado(listaOficinas, '${fechaActual.getFecha()}');
    });
</script>