<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="divMORD_Rec">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${id_oficina!='-1'}">
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR OFICINAS RECAUDACION</p>
            </c:if>
            <c:if test="${id_oficina=='-1'}">
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE OFICINA DE RECAUDACION</p>
            </c:if>
            <hr /><div class="mensaje" id="mensajeMORD_Rec"><span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR OFICINA DE RECAUDACION</span></div><hr />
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
                                <input type="text" class="txtLabel tdIzq" disabled size="20" name="idOficinaMORD_Rec" id="idOficinaMORD_Rec" value="" />
                            </td>
                        </tr>
                        <tr>
                            <td>PROVINCIA</td>
                            <td>                              
                                <input type="text" class="tdCent" size="5" name="idProvinciaMORD_Rec" id="idProvinciaMORD_Rec" value="" />
                                <input type="text" readonly name="descProvinciaMORD_Rec" id="descProvinciaMORD_Rec" value="" />
                            </td>
                        </tr>
                        <tr>
                            <td>DISTRITO</td>
                            <td>
                                <input type="text" class="tdCent" size="5" name="idDistritoMORD_Rec" id="idDistritoMORD_Rec" value=""/>
                                <input type="text" readonly name="descDistritoMORD_Rec" id="descDistritoMORD_Rec" value=""/>                                
                            </td>

                        </tr>                       
                        <tr>
                            <td>DESCRIPCION</td>
                            <td ><input type="text" name="descripcionMORD_Rec" id="descripcionMORD_Rec" class="w100 textUpper" value="" maxlength="100"/> </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="chkHabilitadoMORD_Rec">HABILITADO</label>
                            </td>
                            <td >
                                <input type="checkbox" id="chkHabilitadoMORD_Rec" checked onclick="evaluarCHKHabilitadoMORD_Rec()">
                                <label id="idHabilitadoMORD_Rec" for="chkHabilitadoMORD_Rec"></label>
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br>
                <div>
                    <button type="button" class="tdCent" id="btnGuardarMORD_Rec" name="btnGuardarMORD_Rec" >GUARDAR</button>&nbsp;&nbsp;
                    <button type="button" class="tdCent" id="btnRegresarMORD_Rec" name="btnRegresarMORD_Rec" >REGRESAR</button>&nbsp;  &nbsp;                              
                    <button type="button" class="tdCent" id="btnCancelarMORD_Rec" name="btnCancelarMORD_Rec" >CERRAR</button>
                </div>
            </div>
        </div>
    </div>
</div>
<input type="hidden" name="idFlujoMORD_Rec" id="idFlujoMORD_Rec" value="${flowExecutionUrl}" />

<div id="dialog-ConfirmaGuardarMORD_Rec">
</div>
<div id="dialog-ConfirmaDarBajaMORD_Rec">
</div>
<script type="text/javascript">
    inicializar_rec_mantenimiento_oficinas_recaudadoras_detalle();    
    $(document).ready(function(){
        after_ready_rec_mantenimiento_oficinas_recaudadoras_detalle(${id_oficina},${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito});        
    });
    
    //deberia ser historica la tabla tb_categoria_tasas_convenio 
</script>
