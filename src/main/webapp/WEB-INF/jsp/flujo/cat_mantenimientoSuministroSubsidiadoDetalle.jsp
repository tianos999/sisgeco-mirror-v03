<%@taglib prefix="spring" uri="http://www.springframework.org/tags" %>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<c:set var="esNuevo"  value="${suministroSubsidiado == null? true:false}"></c:set>
<div id="cat_MantServicioDetalle" >
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">ADMINISTRAR SUMINISTRO SUBSIDIADO</p>
            <hr>
            <div id="mensajeMSSD_Cat" class="mensaje">
                <c:if test="${esNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR DEL EL SUMINISTRO SUBSIDIADO</span>
                </c:if>
                <c:if test="${not esNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR EL SUMINISTRO SUBSIDIADO</span>
                </c:if>
            </div>
            <hr>
            <div class="w80">
                <table class="w100" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w30"></th>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w10"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>N&deg; SUBSIDIO </td>
                            <td>
                                <input type="text" id="txtNumSubsidioMSSD_Cat" name="txtNumSubsidioMSSD_Cat" class="txtLabel" disabled="true" value="Por generar"/>
                            </td>
                            <td>(*)SUMINISTRO: </td>
                            <td>
                                <input type="text" id="txtSuministroMSSD_Cat" name="txtSuministroMSSD_Cat"  maxlength="75" class="w95 textUpper"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')"/>
                            </td>
                            <td>
                                <button type="button" id="btnBuscarMSSD_Cat" name="btnBuscarMSSD_Cat"  >BUSCAR</button>
                            </td>
                        </tr>
                        <tr>
                            <td>TITULAR: </td>
                            <td colspan="4">
                                <input type="text" id="txtTitularMSSD_Cat" name="txtTitularMSSD_Cat" class="w100 textUpper" readonly />
                            </td>
                        </tr>
                        <tr>
                            <td>DIRECCION: </td>
                            <td colspan="4">
                                <input type="text" id="txtDireccionMSSD_Cat" name="txtDireccionMSSD_Cat" class="w100 textUpper" readonly  />
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2"><input type="checkbox" id="chkSubsidioVigenteMSSD_Cat"  name="chkSubsidioVigenteMSSD_Cat"/><label>SUBSIDIO VIGENTE</label><br/><br/></td>                           
                       
                            <td class="w30">
                                <div class="w45 inLine">
                                    <label for="tx2t_fechaInicioMSSD_Cat">(*)FECHA DE VIGENCIA</label>    
                                </div>
                            </td>
                            <td>
                                <div class="w55 inLine">
                                    <input type="Text" id="txtFechaVigenciaMSSD_Cat" size="23"  class="tdCent" name="txtFechaVigenciaMSSD_Cat" placeholder="dd/mm/yyyy"  />  
                                </div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br>
            <hr>
            <br><br>
            <div>
                <button type="button" id="btnNuevoMSSD_Cat" name="btnNuevoMSSD_Cat">NUEVO</button>
                <button type="button" id="btnGuardarMSSD_Cat" name="btnGuardarMSSD_Cat"  >GUARDAR</button>
            </div>
        </div>
        <input type="hidden" id="idFlujoMSSD_Cat" name="idFlujoMSSD_Cat" value="${flowExecutionUrl}" />
        <input type="hidden" id="txtHNumSuministroSubsidioMSSD_Cat" name="txtHNumSuministroSubsidioMSSD_Cat" />
        
    </div>
</div>

<div id="dialog-ConfirmaGuardarSuministroSubsudioMSSD_Cat">
</div>
<div id="dialog-ConfirmaActualizarSuministroSubsudioMSSD_Cat">
</div>        

<script type="text/javascript">
    inicializar_mac_mantenimientoSuministroSubsidiadoDetalle(${esNuevo});
</script>

