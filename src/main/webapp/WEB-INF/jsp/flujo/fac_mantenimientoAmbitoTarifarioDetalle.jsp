<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="/tlds/funciones" prefix="fun"%>
<c:set var="esNuevo" value="${ambitoTarifario eq null}"></c:set>
<div id="divMATD_FAC">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p><div  class="titulo1 ui-widget-header ui-corner-all" id="tituloMATD_Fac">REGISTRAR &Aacute;MBITO TARIFARIO</div></p>            
            <hr />            
            <div class="mensaje" id="mensajeMATD_Fac"><span class="lbinfo">LOS CAMPOS CON (*) SON OBLIGATORIOS</span></div>
            <hr />
            <br>
            <div class="w100 tdTop">
                <table class="w100 tdTop" >
                    <tr>
                        <td class="tdTop">
                            <table cellspacing="5" >
                                <thead>
                                    <tr><th></th><th></th></tr>
                                </thead>
                                <tbody>
                                    <tr>
                                        <td class="tdIzq"><label for="txtIdCategoriasMTA_Fac">ID &Aacute;MBITO TARIFARIO</label></td>
                                        <td colspan="2">
                                            <input type="text"  id="txtIdAmbitoTarifarioMTA_Fac"  name="txtIdAmbitoTarifarioMTA_Fac" readonly class="w20" value="<c:out value="${ambitoTarifario.idAmbitoTarifario}" default="Nuevo"/>"> 
                                        </td>
                                    </tr>                                    
                                    <tr>
                                        <td>CARGO FIJO (*)</td>
                                        <td colspan="2">
                                            <input type="text" id="txtCargoFijoMATD_Fac" name="txtCargoFijoMATD_Fac" maxlength="7" class="w40" value="<c:out value="${ambitoTarifario.cargoFijo}"/>" >
                                            Soles
                                        </td>
                                    </tr>
                                    <tr>
                                        <td>DESCRIPCI&Oacute;N </td>
                                        <td colspan="2" class="w60">
<!--                                           <input type="text" id="txtDescripcionMATD_Fac" name="txtDescripcionMATD_Fac" maxlength="25" class="w100 textUpper" value="<c:out value="${ambitoTarifario.descripcion}" default="SIN ASIGNAR"/>" onkeydown="return permiteOnkeyDown(event, 'num_car');">-->
                                            <textarea id="txtDescripcionMATD_Fac" name="txtDescripcionMATD_Fac" cols="35" rows="3" class="textUpper" onkeydown="return permiteOnkeyDown(event, 'num_car');" maxlength="200"><c:out value="${ambitoTarifario.descripcion}" default="SIN ASIGNAR"/></textarea>
                                        </td>
                                    </tr>
                                </tbody>
                            </table>  
                        </td>
                        <td class="tdTop" >
                            <table border="0" id="tablaCategoriasMATD_Fac">
                                <thead>
                                    <tr>
                                        <th>id</th>
                                        <th>acc</th>
                                        <th>descripcion</th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <c:forEach var="ambcat" items="${ambitoTarifario.tbAmbitoTarifarioCategoriaCollection}" >
                                        <c:if test="${ambcat.habilitado}">
                                        <c:set var="categoria" value="${ambcat.tbCategoria}" />
                                        <c:set value="${fun:parse(categoria.idCorrCategoria,10)}" var="order"></c:set> 
                                        <tr>
                                            <td>${ambcat.idAmbitoTarifarioCategoria}</td>
                                            <td><input type="button" id="btn_MATD_Fac_${ambcat.idAmbitoTarifarioCategoria}" class="btnTr" value="${ambcat.idAmbitoTarifarioCategoria}" onclick="cargaAmbitoTarifarioCategoria(${ambcat.idAmbitoTarifarioCategoria})"></td>
                                            <td>${categoria.descripcionCategoria}</td>
                                        </tr>
                                        </c:if>
                                    </c:forEach>
                                </tbody>
                            </table>
                            <div id="ptablaCategoriasMATD_Fac">
                            </div>
                            <div class="tdCent">
                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<button  type="button" id="btnNuevaCategoriaMATD_Fac" name="btnNuevaCategoriaMATD_Fac" >AGREGAR CATEGOR&Iacute;A</button>
                            </div>
                        </td>
                    </tr> 
                </table>
            </div>
            <br>
            <div>
                <button type="button" id="btnGuardarMATD_Fac" name="btnGuardarMATD_Fac" >GUARDAR</button>
                <button type="button" id="btnEliminarMATD_Fac" name="btnEliminarMATD_Fac" >DESHABILITAR</button>
                <button type="button" id="btnCancelarMATD_Fac" name="btnCancelarMATD_Fac" >REGRESAR</button>
            </div>
            <input type="hidden" name="idFlujoMATD_Fac" id="idFlujoMATD_Fac" value="${flowExecutionUrl}" />
            <input type="hidden" name="idAmbitoTarifarioMATD_Fac" id="idAmbitoTarifarioMATD_Fac" value="<c:out value="${ambitoTarifario.idAmbitoTarifario}"/>"/> 
        </div>
        <div id="dialog-ConfirmaGuardarMATD_Fac">
        </div>
        <div id="dialog-ConfirmaModificarMATD_Fac">
        </div>
        <div id="dialog-ConfirmaEliminarMATD_Fac">
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){
        inicializar_fac_mantenimientoAmbitoTarifarioDetalle();
    });    
</script>

