<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divMPAD_Mac">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${idPozo!='-1'}">
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR POZO</p>
            </c:if>
            <c:if test="${idPozo=='-1'}">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE POZO</p>
            </c:if>
            <hr /><div class="mensaje" id="mensajeMPAD_Mac"><span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR EL POZO</span></div><hr />
            <div class="w60 center">
                <%--><h2>Id oficina</h2><c:out value="${id_oficina}"></c:out>--%>
                <table>
                    <thead>
                        <tr><th class="w30"></th><th class="w65"></th></tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>ID OFICINA</td>
                            <td>                              
                                <input type="text" class="txtLabel w35 tdIzq" disabled size="20" name="idPozoMPAD_Mac" id="idPozoMPAD_Mac" value="" />
                            </td>
                        </tr>
                        <tr>
                            <td>PROVINCIA</td>
                            <td>                              
                                <input type="text" class="tdCent" size="5" name="idProvinciaMPAD_Mac" id="idProvinciaMPAD_Mac" value="" />
                                <input type="text" readonly name="descProvinciaMPAD_Mac" id="descProvinciaMPAD_Mac" value="" />
                            </td>
                        </tr>
                        <tr>
                            <td>DISTRITO</td>
                            <td>
                                <input type="text" class="tdCent" size="5" name="idDistritoMPAD_Mac" id="idDistritoMPAD_Mac" value=""/>
                                <input type="text" readonly name="descDistritoMPAD_Mac" id="descDistritoMPAD_Mac" value=""/>                                
                            </td>

                        </tr>                       
                        <tr>
                            <td>DESCRIPCION</td>
                            <td ><input type="text" name="descripcionMPAD_Mac" id="descripcionMPAD_Mac" class="w100 textUpper" value="" maxlength="100"/> </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="chkHabilitadoMPAD_Mac">HABILITADO</label>
                            </td>
                            <td >
                                <input type="checkbox" id="chkHabilitadoMPAD_Mac" checked onclick="evaluarCHKHabilitadoMPAD_Mac()">
                                <label id="idHabilitadoMPAD_Mac" for="chkHabilitadoMPAD_Mac"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br>
                <div>
                    <button type="button" class="tdCent" id="btnGuardarMPAD_Mac" name="btnGuardarMPAD_Mac" >GUARDAR</button>&nbsp;&nbsp;
                    <button type="button" class="tdCent" id="btnRegresarMPAD_Mac" name="btnRegresarMPAD_Mac" >REGRESAR</button>&nbsp;  &nbsp;                              
                    <button type="button" class="tdCent" id="btnCancelarMPAD_Mac" name="btnCancelarMPAD_Mac" >CERRAR</button>
                </div>
            </div>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoMPAD_Mac" id="idFlujoMPAD_Mac" value="${flowExecutionUrl}" />

<div id="dialog-ConfirmaGuardarMPAD_Mac">
</div>
<div id="dialog-ConfirmaDarBajaMPAD_Mac">
</div>
<script type="text/javascript">
    inicializar_mac_mantenimientoPozoAguaDetalle();    
    $(document).ready(function(){
        after_ready_mac_mantenimientoPozoAguaDetalle(${idPozo},${usuarioProvincia},${usuarioDistrito},${listaProvincias});
    });
    
    //deberia ser historica la tabla tb_categoria_tasas_convenio 
</script>
