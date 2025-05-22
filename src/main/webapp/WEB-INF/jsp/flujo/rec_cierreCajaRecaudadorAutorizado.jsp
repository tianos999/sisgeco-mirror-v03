<%-- 
    Document   : rec_cierreCajaRecaudadorAutorizado
    Created on : 2012, 10:28:01 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<jsp:useBean id="myJSON" class="net.sf.json.JSONSerializer" scope="page"></jsp:useBean>
<%--<jsp:useBean id="supervisor" class="pojo.Supervisor" scope="request"></jsp:useBean>--%>
<div id="divPadreCCRA_Rec">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AUTORIZAR CIERRE DE CAJA RECAUDADOR</p>        
            <hr/>        
            <div id="mensajeCCRA_Rec" class="mensaje">
                <c:if test="${supervisor eq null}">
                    <span class="lbFracaso">UD. NO SE ENCUENTRA REGISTRADO COMO SUPERVISOR</span>
                </c:if>
                <c:if test="${supervisor ne null}">
                    <c:if test="${supervisor.flagHabilitado ne true}">
                        <span class="lbFracaso">UD. NO SE ENCUENTRA HABILITADO PARA RELIZAR ACCIONES EN EL SISTEMA</span>
                    </c:if>
                    <c:if test="${supervisor.flagHabilitado eq true}">
                        <span class="lbinfo">SELECCIONE EL RECAUDADOR Y LA FECHA PARA EL REGISTRO DE LA AUTORIZACI&Oacute;N</span>                        
                    </c:if>                    
                </c:if>
            </div>
            <hr/> 
            <br/>
            <c:if test="${supervisor ne null}">
                <div class="w100">
                    <table class="w95" border="0">
                        <thead>
                            <tr>
                                <th class="w50"></th>
                                <th class="w35"></th>
                                <th class="w15"></th>
                            </tr>
                        </thead>
                        <tbody>
                            <tr>
                                <td>
                                    SUPERVISOR:
                                    <label class="txtLabel">${supervisor.dniSupervisor}</label>-
                                    <label class="txtLabel">${supervisor.nombres}</label>
                                </td>
                                <td>                                    
                                    OFICINA:
                                    <label class="txtLabel">${supervisor.oficinaRecaudacion.idOficinaRecaudacion}</label>-
                                    <label class="txtLabel">${supervisor.oficinaRecaudacion.descirpcion}</label>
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
                                    <th style="width: 22%"></th>
                                    <th style="width: 87%"></th>
                                </tr>
                            </thead>
                            <tbody>
                                <tr>
                                    <td>(*)DNI RECAUDADOR</td>
                                    <td>
                                        <input type="text" id="txtIdDniAutoCCRA_Rec" class="w15 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                                        <input type="text" id="txtDescDniAutoCCRA_Rec" class="w80" readonly/>
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)FECHA AUTORIZADA</td>
                                    <td>
                                        <input type="text" id="txtFechaAutoCCRA_Rec" class="tdCent" readonly/>
                                    </td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                    <br/>
                    <div>
                        <button id="btnAutorizarCCRA_Rec" >AUTORIZAR</button>&nbsp;&nbsp;
                        <button id="btnCancelarCCRA_Rec" >CERRAR</button>
                    </div>
                    <br/>
                </c:if>                
            </c:if>
<!--            <button id="btnRecargarCCRA_Rec" >RECARGAR</button>-->
            <input type="hidden" id="idFlujoCCRA_Rec" value="${flowExecutionUrl}">   
            <input type="hidden" id="txtHIdDniAutoCCRA_Rec" value="${supervisor.dniSupervisor}">   

        </div>
    </div>
</div>
<div id="dialog-autorizarCCRA_Rec"></div>
<div id="dialog-cerrarCCRA_Rec"></div>
<script type="text/javascript">
    $(document).ready(function(){
        var listaUsuarios = ${myJSON.toJSON(supervisor.listaRecaudadores).toString()};          ;
        $("#btnRecargarCCRA_Rec").click(function(){            
            cargaDinamicoComercial($("#idFlujoCCRA_Rec").val(),"recargar","#divPadreCCRA_Rec"); 
        });          
        inicializar_rec_cierreCajaRecaudadorAutorizado(listaUsuarios, '${fechaActual.getFecha()}');
    });
</script>