<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreSDA_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DOCUMENTOS ADJUNTOS</p>
            <div class="tdCent h30px">
                <label for="txtNumSolicitudSDA_Mac">N&Uacute;MERO DE SOLICITUD &nbsp;</label>
                <input  type="text" id="txtNumSolicitudSDA_Mac" name="txtNumSolicitudSDA_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="40" class="tdCent" maxlength="15" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button  type="button" id="btnBuscarSDA_Mac" name="btnBuscarSDA_Mac" >BUSCAR</button>
            </div>
            <hr /><div id="mensajeSDA_Mac" class="mensaje "><span class="lbinfo">INGRESE N&Uacute;MERO DE SOLICITUD</span></div>
            <hr />
            <table class="w90 tdCent" cellspacing="3">
                <thead>
                    <tr>
                        <th class="w15"></th>
                        <th class="w35"></th>
                        <th class="w15"></th>
                        <th class="w35"></th>
                    </tr>
                </thead>
                <tr>
                    <td class="tdIzq">N&uacute;m. solicitud</td>
                    <td class="tdIzq"><span id="txtNumSolSDA_Mac" class="tdIzq txtLabel" ></span></td>
                    <td class="tdIzq">Estado solicitud</td>
                    <td class="tdIzq"><span id="txtEstadoSolSDA_Mac" class="tdIzq txtLabel" ></span></td>
                </tr>
                <tr>
                    <td class="tdIzq">Servicio solicitado</td>
                    <td class="tdIzq" colspan="3"><span id="txtServicioSDA_Mac" class="txtLabel" ></span></td>                    
                </tr>
            </table>
            <br/>
            <div>
                 <br/>
                <div>
                       <label class="tdIzq">Los documentos con Id 1,3,4,50 acreditan la propiedad del predio y solo basta con seleccionar uno para el registro de la solicitud de factibilidad</label>
                  <br/>
                </div>
                <table id="tablaSDA_Mac">
                    <thead>   
                        <tr>
                            <th>idDato</th>                            
                            <th>descripcionDato</th>
                            <th>numero</th>
                            <th>bnumero</th>
                            <th>lugar</th>
                            <th>blugar</th>
                            <th>fecha</th>
                            <th>bfecha</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="ot" items="${listaDocumentosAdjuntos}">
                            <tr>
                                <td>${ot.id}</td>                                             
                                <td>${ot.descripcion}</td>
                                <td></td>
                                <td>true</td>
                                <td></td>
                                <td>true</td>
                                <td></td>
                                <td>true</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
                <div id="ptablaSDA_Mac"></div>
            </div>
            <security:authorize access="hasAuthority('PERFIL_MAC_SOLMODDOCAJU')">
                <br/>
                <div>
                    <button class="displayNone" id="btnNuevoSDA_Mac" name="btnNuevoSDA_Mac" title="NUEVA CONSULTA" >NUEVA CONSULTA</button>
                    <button id="btnAceptarSDA_Mac" name="btnAceptarSDA_Mac" title="ACEPTAR" >GUARDAR</button>
                    <security:authorize access="hasAuthority('PERFIL_MAC_CONSOLSER')">
                        <button id="btnConfirmarSolSDA_Mac" name="btnConfirmarSolSDA_Mac" title="CONFIRMAR" >CONFIRMAR</button>
                    </security:authorize>                    
                    <button id="btnCancelarSDA_Mac" name="btnCancelarSDA_Mac" title="CERRAR" >CERRAR</button>
                </div>
            </security:authorize>
        </div>
        <input type="hidden" id="idFlujoSDA_Mac" name="idFlujoSDA_Mac" value="${flowExecutionUrl}"/> 
    </div>
</div>
<div id ="dialog-confirmacionSDA_Mac"/>
<div id ="dialog-cerrarSDA_Mac"/>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_mac_solDocAdjuntos('${fechaActual.getFecha()}');    
    });
</script>
