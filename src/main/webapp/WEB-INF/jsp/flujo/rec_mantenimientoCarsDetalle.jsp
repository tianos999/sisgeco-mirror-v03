<%-- 
    Document   : rec_mantenimientoCarsDetalle
    Created on : 22/02/2016, 10:50:30 AM
    Author     : Matrix
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="esNuevo"  value="${cars == null? true:false}"></c:set>
    <div id="divPadreMantCarsDet_Rec">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE CARS</p>        
            </c:if>
            <c:if test="${not esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DE CARS</p>        
            </c:if>
            <hr/>        
            <div id="mensajeMCD_Rec" class="mensaje">
                <c:if test="${esNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR CARS</span>
                </c:if>
                <c:if test="${not esNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR CARS</span>
                </c:if>
            </div>
            <hr/>        
            <br/>
            <div>
                <table class="w45" border="0" cellspacing="6">
                    <thead>
                        <tr>
                            <th class="w25"></th>
                            <th class="w15"></th>
                            <th class="w60"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)ID CARS</td>
                            <td colspan="2">
                                <input type="text" id="txtIdCarsMCD_Rec" name="txtIdCarsMCD_Rec" size="10" class="txtLabel tdIzq"/>
                            </td>       
                        </tr>
                        <tr>
                            <td>(*)NOMBRE</td>
                            <td colspan="2">
                                <input type="text" id="txtNombreMCD_Rec" name="txtNombreMCD_Rec" class="textUpper" size="50" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)OFICINA</td>
                            <td><input type="text" id="txtIdOficinaMCD_Rec" name="txtIdOficinaMCD_Rec" class="w100" maxlength="5" onkeydown="permiteOnkeyDown(event, 'num_car')"></td>
                            <td><input type="text" id="txtDescOficinaMCD_Rec" name="txtDescOficinaMCD_Rec" readonly class="w100"></td>
                        </tr>
                        <tr>
                            <td><label for="chkHabilitadoMCD_Rec">HABILITADO</label></td>
                            <td colspan="2">
                                <input type="checkbox" id="chkHabilitadoMCD_Rec">
                                    <label id="lblHabilitadoMCD_Rec" for="chkHabilitadoMCD_Rec"></label>
                                </td>
                        </tr>                        
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <button type="button" id="btnGuardarMCD_Rec">GUARDAR</button>                
                <button type="button" id="btnRegresarMCD_Rec">REGRESAR</button>
                <button type="button" id="btnCancelarMCD_Rec">CERRAR</button>
            </div>                        
            <input type="hidden" id="idFlujoMCD_Rec" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarCarsMCD_Rec">
    </div>
</div>
<script type="text/javascript">
    var esNuevoCars = ${esNuevo};
    var listasTO = {
        oficinas: ${listaOficinasRecaudacion}
    };
    var toCars = '${cars}';
    $().ready(function(){
        inicializar_rec_mantenimientoCarsDetalle();                
    });
</script>