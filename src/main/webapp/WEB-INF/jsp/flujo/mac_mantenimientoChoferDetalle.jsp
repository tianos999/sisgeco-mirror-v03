<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<c:set var="esNuevo"  value="${toChofer == null? true:false}"></c:set>
    <div id="divPadreMantChoferDet_Mac">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
            <c:if test="${esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE CHOFER</p>        
            </c:if>
            <c:if test="${not esNuevo}">                                
                <p class="titulo1 ui-widget-header ui-corner-all">ACTUALIZACI&Oacute;N DE CHOFER</p>        
            </c:if>
            <hr/>        
            <div id="mensajeMChD_Mac" class="mensaje">
                <c:if test="${esNuevo}">                                
                    <span class="lbinfo">INGRESE LOS DATOS PARA REGISTRAR CHOFER</span>
                </c:if>
                <c:if test="${not esNuevo}">                                
                    <span class="lbinfo">MODIFIQUE LOS DATOS PARA ACTUALIZAR CHOFER</span>
                </c:if>
            </div>
            <hr/>        
            <br/>
            <div>
                <table class="w75" border="0" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w35"></th>
                            <th class="w20"></th>
                            <th class="w30"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><label for="txtIdTipoDocMChD_Mac">(*)TIPO DOC.</label></td>
                            <td>
                                <input type="text" id="txtIdTipoDocMChD_Mac" name="txtIdTipoDocMChD_Mac" class="tdCent textUpper" size="5"/>
                                <input type="text" id="txtDescTipoDocMChD_Mac" name="txtDescTipoDocMChD_Mac"  class="textUpper w65" readonly/>
                            </td>       
                            <td><label for="txtNumDocMChD_Mac">(*)N&deg; DOCUMENTO</label></td>
                            <td><input type="text" id="txtNumDocMChD_Mac" name="txtNumDocMChD_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" /></td>
                        </tr>
                        <tr>
                            <td><label for="txtNombresMChD_Mac">(*)NOMBRES</label></td>
                            <td colspan="3">
                                <input type="text" id="txtNombresMChD_Mac" class="w100 textUpper" name="txtNombresMChD_Mac" maxlength="50" onkeypress="return permiteOnkeyPress(event, 'car')"/>
                            </td>
                        </tr>
                        <tr>
                            <td><label for="txtApePatChoMChD_Mac">(*)AP. PATERNO</label></td>
                            <td>                                    
                                <input type="text" id="txtApePatChoMChD_Mac" class="w100 textUpper" name="txtApePatChoMChD_Mac" maxlength="30" onkeypress="return permiteOnkeyPress(event, 'car')"/>
                            </td>
                            <td><label for="txtApeMatChoMChD_Mac">&nbsp;(*)AP. MATERNO</label></td>
                            <td>
                                <input type="text" id="txtApeMatChoMChD_Mac" class="w100 textUpper" name="txtApeMatChoMChD_Mac" maxlength="30" onkeypress="return permiteOnkeyPress(event, 'car')"/>
                            </td>
                        </tr>
                        <tr>
                            <td><label for="txtDirChoMChD_Mac">DIRECCI&Oacute;N</label></td>
                            <td colspan="3">
                                <input type="text" id="txtDirChoMChD_Mac" name="txtDirChoMChD_Mac" class="w100 textUpper" maxlength="100"/>
                            </td>                                    
                        </tr>
                        <tr>
                            <td><label for="txtLicChoMChD_Mac">(*)LICENCIA</label></td>
                            <td>
                                <input type="text" id="txtLicChoMChD_Mac" name="txtLicChoMChD_Mac" class="tdCent textUpper" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')" size="25"/>
                            </td>
                            <td><label for="txtTelChoMChD_Mac">&nbsp;TEL&Eacute;FONO</label></td>
                            <td>
                                <input type="text" id="txtTelChoMChD_Mac" name="txtTelChoMChD_Mac" class="tdCent" maxlength="10" onkeydown="return permiteOnkeyDown(event, 'num')" size="25"/>
                            </td>
                        </tr>                        
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
                <button type="button" id="btnGuardarMChD_Mac">GUARDAR</button>                
                &ensp;&ensp;<button type="button" id="btnRegresarMChD_Mac">REGRESAR</button>
            </div>                        
            <input type="hidden" id="idFlujoMChD_Mac" value="${flowExecutionUrl}">
        </div>
    </div>
    <div id="dialog-registrarChoferMChD_Mac">
    </div>
</div>
<script type="text/javascript">
    var esNuevoChofer = ${esNuevo};
    var listasTOMChD_Mac = {
        listaTipoDocs: ${listaTipoDocumentos}
    };
    var toChofer = '${toChofer}';
    $().ready(function(){
        inicializar_mac_mantenimientoChoferDetalle();                
    });
</script>