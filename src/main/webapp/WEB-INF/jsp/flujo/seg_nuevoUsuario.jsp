<%-- 
    Document   : administrarUsuario
    Created on : 02/05/2013, 03:20:27 PM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<c:set var="esNuevo"  value="${usuario == null? true:false}"></c:set>
<!DOCTYPE html>
<div id="divPadre_IUS" style="text-transform: uppercase">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all" >
            <c:if test="${esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE USUARIO</p>        
            </c:if>
            <c:if test="${not esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DE USUARIO</p>        
            </c:if>

            <div  id="mensaje_IUS" class="lbinfo mensaje"> 
                <c:if test="${esNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR USUARIO</span>
                </c:if>
                <c:if test="${not esNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR USUARIO</span>
                </c:if>
            </div>

            <table class="w95" cellspacing="4" >
                <thead>
                    <tr>
                        <th class ="w20"></th>
                        <th class ="w25"></th>
                        <th class ="w20"></th>
                        <th class ="w25"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td>(*)Tipo Usuario</td>
                        <td>
                            <input type="text" id="txtIdTipUsu_IUS"  name="txtIdTipUsu_IUS" maxlength="50" class="w20 textUpper " onkeypress="return permiteOnkeyPress(event, 'car')"></input>                            
                            <input type="text" id="txtDesTipUsu_IUS"  name="txtDesTipUsu_IUS" maxlength="50" size="21" class="textUpper " readonly="" onkeypress="return permiteOnkeyPress(event, 'car')" tabindex="5"></input>                            
                        </td>
                        <td class="tdSupervisor_IUS">(*)Supervisor</td>
                        <td class="tdSupervisor_IUS">
                            <input type="text" id="txtIdSupervisor_IUS" readonly="true" name="txtIdSupervisor_IUS" class="w20 textUpper"></input>
                            <input type="text" id="txtDesSupervisor_IUS" readonly="true" name="txtDesSupervisor_IUS" size="19" class="textUpper"></input>
                        </td>
                        <td class="tdTipoService_IUS">(*)Service</td>
                        <td class="tdTipoService_IUS">
                            <input type="text" id="txtIdTipoService_IUS" name="txtIdTipoService_IUS" size="5" maxlength="5" class="w20 textUpper"/>
                            <input type="text" id="txtDescTipoService_IUS" name="txtDescTipoService_IUS" readonly="true" size="19" class="textUpper"></input>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)Id Usuario</td>                        
                        <td>
                            <input type="text" id="txtIdUsuario_IUS" class="w100 center"  name="txtIdUsuario_IUS" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                        </td>
                        <td>Fecha de Creación:</td>
                        <td>
                            <input type="text" id="txtFecCrea_IUS" readonly="" name="txtFecCrea_IUS" class="w60"></input>
                        </td>
                    </tr>
                    <tr id="trEntidad">                       
                        <td>(*)Entidad</td>
                        <td colspan="3">
                            <input type="text" id="txtEntidad_IUS"  name="txtEntidad_IUS" maxlength="110" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'car')" ></input>                                
                        </td>
                    </tr>
                    <tr id ="trPersonalAp">
                        <td>(*)Apellido Paterno</td>
                        <td>
                            <input type="text" id="txtApePaterno_IUS"  name="txtApePaterno_IUS" maxlength="30" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'car')" ></input>                    
                        </td>                
                        <td>(*)Apellido Materno</td>
                        <td>
                            <input type="text" id="txtApeMaterno_IUS" name="txtApeMaterno_IUS" maxlength="30" class="w100 textUpper" onkeypress="return permiteOnkeyPress(event, 'car')" />
                        </td>                
                    </tr> 
                    <tr id="trPersonalNom">
                        <td>(*)Nombres</td>
                        <td colspan="2">
                            <input type="text" id="txtNombres_IUS" name="txtNombres_IUS" maxlength="50" class="w90 textUpper " onkeypress="return permiteOnkeyPress(event, 'car')" />
                        </td>                
                    </tr>
                    <tr >
                        <td >(*)E-mail</td>
                        <td colspan="2">
                            <input type="text" id="txtEmail_IUS"  name="txtEmail_IUS" maxlength="100" class="w90"  />
                        </td>
                        <td><label id="lblMsjeEmail_IUS" class="lbFracaso"></label></td>
                    </tr>
                    <tr>
                        <td>Telefono Celular</td>
                        <td>
                            <input type="text" id="txtTelCel_IUS"  name="txtTelCel_IUS" maxlength="10" class="w100 textUpper " onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </td>
                        <td>Telefono fijo</td>
                        <td>
                            <input type="text" id="txtTelFijo_IUS"  name="txtTelFijo_IUS" maxlength="10" class="w100 textUpper " onkeydown="return permiteOnkeyDown(event, 'num')" />
                        </td>
                    </tr>
                    <tr>
                        <td>
                            (*)Contrase&ntilde;a
                        </td>
                        <td>
                            <input type="password" id="txtPassw_IUS"  name="txtPassw_IUS" maxlength="20" class="w50 textUpper" onkeypress="return permite(event, 'num_car');"/>
                        </td>
                        <td>
                            (*)Confirma Contrase&ntilde;a
                        </td>
                        <td>
                            <input type="password" id="txtPassw1_IUS"  name="txtPassw1_IUS" maxlength="20" class="w50 textUpper" onkeypress="return permite(event, 'num_car');" />
                            <input type="checkbox" id="chkChanguePass_IUS" style="font-size: 2 "name="chkChanguePass_IUS"  ></input>
                            <label id ="lblchkChangue"for="chkChanguePass_IUS">cambiar</label>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)Zonal</td>
                        <td>
                            <form:select  path="listadoDistritos" class="cmbNADM" id="cmbProvincia" name="cmbProvincia">
                                <c:if test="${esNuevo == true}">
                                    <form:option value="${prov}" label="" ></form:option>    
                                </c:if>                                
                                <c:forEach  items="${listadoDistritos}" var="tbProviView">
                                    <c:choose>
                                        <c:when test="${tbProviView.tbDistritoPK.idProvincia eq zonalbd.idProvincia and tbProviView.tbDistritoPK.idDistrito eq zonalbd.idDistrito}" >
                                            <form:option value="${tbProviView.tbDistritoPK.idProvincia}-${tbProviView.tbDistritoPK.idDistrito}" selected="selected" label="${tbProviView.tbDistritoPK.idProvincia}-${tbProviView.tbDistritoPK.idDistrito}-${tbProviView.descripcionDistrito}"></form:option>
                                        </c:when>
                                        <c:otherwise>
                                            <form:option value="${tbProviView.tbDistritoPK.idProvincia}-${tbProviView.tbDistritoPK.idDistrito}" label="${tbProviView.tbDistritoPK.idProvincia}-${tbProviView.tbDistritoPK.idDistrito}-${tbProviView.descripcionDistrito}"></form:option>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </form:select>
                        </td>
                    </tr>
                    <tr>
                        <td>Ip host permitido</td>
                        <td>
                            <input type="text" id="txtIpHostPermitido_IUS"  name="txtIpHostPermitido_IUS" style="width: 180%" onkeydown="return permiteOnkeyDown(event, 'num_punto_coma')" placeholder="VALORES SEPARADOS POR COMAS"/>
                        </td>
                    </tr>
                    <tr>
                        <td>Nombre host permitido</td>
                        <td>
                            <input type="text" id="txtNombreHostPermitido_IUS"  name="txtNombreHostPermitido_IUS" style="width: 180%" onkeydown="return permiteOnkeyDown(event, 'all')" placeholder="VALORES SEPARADOS POR COMAS"/>
                        </td>
                    </tr>
                    <tr id ="trHabilitado_IUS">
                        <td>
                            (*)¿Habilitado?
                        </td>
                        <td>
                            <input type="checkbox" id="chkHabilitado_IUS" >
                        </td>
                        <td>Fecha de Baja:</td>
                        <td>
                            <input type="text" id="txtFecBaja_IUS" readonly name="txtFecBaja_IUS" class="w60"></input>
                        </td>
                    </tr>                    
                    <tr></tr>

                </tbody>
            </table>
            <br><br>
            <div>
                <table class="w100"> 
                    <tr>
                        <td class="tdMid">
                            <div class="tdCent w100">  
                                <button type="button" id="btnGuardar_IUS" name="btnGuardar_IUS">Guardar</button>&nbsp;&nbsp;&nbsp;
                                <button type="button" id="btnRegresar_IUS" name="btnRegresar_IUS"> Regresar </button>&nbsp;&nbsp;&nbsp;
                            </div>
                        </td> 
                    </tr>
                </table>
                <input type="hidden" id="idFlujoIUS" name="idFlujoIUS" value="${flowExecutionUrl}">  
                <div id="dialog-Guardar_IUS"></div>

            </div>
        </div>
    </div>

</div>
<script>
   
    inicia_adm_administrarUsuarios();
    $(document).ready(function(){
        after_ready_adm_administrarUsuarios('${usuario}','${esNuevo}', ${listaUsuarios},${listaTipoServiceCAS})
    })
       
 
</script>