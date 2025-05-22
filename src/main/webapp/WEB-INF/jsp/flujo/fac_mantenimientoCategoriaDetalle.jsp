
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<c:set var="esNuevo" value="${idCategoria eq null}"></c:set>
<div id="div_Mant_Tabla_DetalleCategoria">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}"><p id="title_MCD_Fac" class="titulo1 ui-widget-header ui-corner-all">REGISTRAR CATEGOR&Iacute;A</p> </c:if> 
            <c:if test="${not esNuevo}"><p id="title_MCD_Fac" class="titulo1 ui-widget-header ui-corner-all">ACTUALIZAR CATEGOR&Iacute;A</p> </c:if> 
            <hr />
            <div class="mensaje" id="mensajeMCD_Fac" >
                <c:if test="${esNuevo}"><span class='lbinfo'>INGRESE LOS CAMPOS NECESARIOS PARA REGISTRAR LA CATEGOR&Iacute;A</span></c:if> 
                <c:if test="${not esNuevo}"><span class='lbinfo'>INGRESE LOS CAMPOS NECESARIOS PARA ACTUALIZAR LA CATEGOR&Iacute;A</span></c:if> 
            </div>
            <hr />
            <br>
            <div class="w50 tdIzq"><strong>DATOS DE LA CATEGOR&Iacute;A</strong></div>    
            <table cellspacing="5" class="w50">
                <thead>
                    <tr><th class="w30"></th><th class="w60"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td>ID CATEGOR&Iacute;A</td>
                        <td><input type="text" id="txtIdCategoriaMCD_Fac" name="txtIdCategoriaMCD_Fac" value="<c:out value="${categoria.id}" default="Nuevo"></c:out>" maxlength="5" class="w20" disabled ></td>
                    </tr>
                    <tr>
                        <td>(*)DESCRIPCI&Oacute;N </td>
                        <td><input type="text" id="txtDescripcionMCD_Fac" name="txtDescripcionMCD_Fac" value="<c:out value="${categoria.descripcion}" default=""></c:out>" maxlength="25" class="w90 textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car')"></td>
                    </tr>
                    <tr>
                        <td>(*)ABREVIATURA </td>
                        <td><input type="text" id="txtAbreviaturaMCD_Fac" name="txtAbreviaturaMCD_Fac" value="<c:out value="${categoria.abreviatura}" default=""></c:out>" maxlength="5" class="w20 textUpper" ></td>
                    </tr>
                    <tr>
                        <td>(*)CLASE </td>
                        <td>
                            <input type="text" id="txtIdClaseMCD_Fac" name="txtIdClaseMCD_Fac" value="<c:out value="${categoria.idClaseUnidUso}" default=""></c:out>" maxlength="5" class="w20 textUpper" >
                            <input type="text" id="txtDescClaseMCD_Fac" name="txtDescClaseMCD_Fac" value="<c:out value="${categoria.descClaseUnidUso}" default=""></c:out>" class="w60 textUpper" readonly>
                        </td>
                    </tr>                                                                                                          
                </tbody>
            </table>  
            <br><br>
            <div class="w50 tdIzq">
                <span class="lbinfo">
                    LOS CAMPOS CON (*) SON OBLIGATORIOS
                </span>
            </div>
            <br>
            <div >
                <button type="button" align="center" id="btnGuardarCategoriaMCD_Fac" name="btnGuardarCategoriaMCD_Fac" >GUARDAR</button>
                <button type="button" align="center" id="btnCancelarCategoriaMCD_Fac" name="btnCancelarCategoriaMCD_Fac" >REGRESAR</button>                
            </div>
            <br>
            <input type="hidden" name="idFlujoMCD_Fac" id="idFlujoMCD_Fac" value="${flowExecutionUrl}" />
            <input type="hidden" id="txtHIdCategoriaMCD_Fac" name="txtHIdCategoriaMCD_Fac" value="<c:out value="${categoria.id}" default=""></c:out>" >
            <div id="dialog-ConfirmaGuardarCategoriaMCD_Fac"></div>            
            <div id="dialog-ConfirmaEliminarCategoriaMCD_Fac"></div>
        </div>            
    </div>
</div>
<script type="text/javascript">    
    $(document).ready(function() {
        var listaClaseUU = eval(${listaClaseUU});
        var esNuevo = ${esNuevo}
        inicia_fac_mantenimientoCategoriaDetalle(listaClaseUU, esNuevo);        
    });
</script>
