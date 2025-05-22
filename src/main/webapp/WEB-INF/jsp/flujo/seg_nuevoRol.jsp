<%-- 
    Document   : nuevoRol
    Created on : 08/05/2013, 12:09:18 PM
    Author     : cristina
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var ="esNewRol" value="${rol==null? true:false}"></c:set>
<!DOCTYPE html>

<div id="div_Det_Tabla" style="text-transform: uppercase">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNewRol}">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMM_ADR">REGISTRO DE ROL</p>    
            </c:if>
            <c:if test="${not esNewRol}">
                <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMM_ADR">ACTUALIZACI&Oacute;N DE ROL</p>    
            </c:if>
            <div  id="mensaje_IRR" class="lbinfo mensaje"> 
                <c:if test="${esNewRol}">
                    <span class="lbinfo" >INGRESE LOS DATOS PARA REGISTRAR NUEVO ROL</span>
                </c:if>
                <c:if test="${not esNewRol}">
                    <span class="lbinfo" >MODIFIQUE LOS DATOS PARA ACTUALIZAR ROL</span>
                </c:if>    
            </div>
            <div class="w90">
                <table border="0" cellspacing="5" class="w90">
                    <thead>
                        <tr>
                            <th class="w30"></th>
                            <th class="w70"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr >
                            <td>N&uacute;mero de Rol</td>
                            <td >
                                <c:if test="${esNewRol}">
                                    <input id="txtNroRol_IRR" name="txtNroRol_IRR" maxlength="3" class="w20 textUpper tdCent "   readOnly ="" ></input>
                                </c:if>
                                <c:if test="${not esNewRol}">
                                    <input  id="txtNroRol_IRR" name="txtNroRol_IRR" maxlength="3" class="w20 textUpper " readOnly ="" value="${rol.numRol}" ></input>
                                </c:if>
                            </td>               
                        </tr>
                        <tr>
                            <td>(*)Sistema</td>
                            <td >
                                <c:if test="${esNewRol}">
                                    <input  id="txtIdStma_IRR" name="txtIdStma_IRR" maxlength="50" class="w10 textUpper "  ></input>                                               
                                </c:if>
                                <c:if test="${not esNewRol}">
                                    <input  id="txtIdStma_IRR" name="txtIdStma_IRR" maxlength="50" class="w10 textUpper "  value="${rol.numStma}"></input>                                                   
                                </c:if>

                                <c:if test="${esNewRol}">
                                    <input  id="txtNomStma_IRR" name="txtNomStma_IRR" maxlength="50" class="w80 textUpper " readonly="" ></input>                            
                                </c:if>
                                <c:if test="${not esNewRol}">
                                    <input  id="txtNomStma_IRR" name="txtNomStma_IRR" maxlength="50" class="w80 textUpper " readonly="" value="${rol.descripcionSistema}" ></input>                            
                                </c:if>
                            </td>
                        </tr>

                        <tr>
                            <td>                            
                                <label id="idHabilitado_IRR"  for="idHabilitado_ADR">SubRol de:</label>
                            </td>
                            <td>

                                <input  id="txtIdRolPadre_IRR" name="txtIdRolPadre_IRR" maxlength="50" class="w10 textUpper "  ></input>                                               
                                <input  id="txtNomRolPadre_IRR" name="txtNomRolPadre_IRR" maxlength="50" class="w80 textUpper " readonly="" ></input>                            

                            </td>
                        </tr>
                        <tr>
                            <td>(*)Descripci&oacute;n</td>
                            <td>
                                <c:if test="${esNewRol}">
                                    <input  id="txtNomRol_IRR" name="txtNomRol_IRR" maxlength="100" class="w90 textUpper " onkeypress="return permiteOnkeyPress(event, 'num_car')" ></input>                    
                                </c:if>
                                <c:if test="${ not esNewRol}">
                                    <input  id="txtNomRol_IRR" name="txtNomRol_IRR" maxlength="100" class="w90 textUpper " onkeypress="return permiteOnkeyPress(event, 'num_car')" value ="${rol.descripcionRol}" ></input>                    
                                </c:if>
                            </td>   
                        </tr>
                        <tr>
                            <td>(*)Nombre Spring</td>
                            <td>
                                <c:if test="${esNewRol}">
                                    <input  id="txtNomSpr_IRR" name="txtNomSpr_IRR" maxlength="100" class="w90 textUpper " ></input>                    
                                </c:if>
                                <c:if test="${ not esNewRol}">
                                    <input  id="txtNomSpr_IRR" name="txtNomSpr_IRR" maxlength="100" class="w90 textUpper " value ="${rol.nombreSpring}" ></input>                    
                                </c:if>
                            </td>   
                        </tr>
                    </tbody>
                </table>
                <div>
                    <button type="button" id="btnGuarda_IRR" name="btnGuarda_IRR">Guardar</button>&nbsp;&nbsp;&nbsp;
                    <button type="button" id="btnRegresar_IRR" name="btnRegresar_IRR">Regresar</button>&nbsp;&nbsp;&nbsp;
                </div>
                
                <br>
                <div id="dialog-Guardar_IRR"></div>

            </div>
        </div>
    </div>
    <input type="hidden" id="idFlujo_nvoRol" value="${flowExecutionUrl}"/>  
</div>

<script>
    iniciaNvoRol();
    $(document).ready(function(){
        after_ready_cat_iniciaNvoRol('${rol.numStma}','${rol.numRolPadre}','${rol.descripcionRolPadre}','${rol.nombreSpring}');      
    });
</script>