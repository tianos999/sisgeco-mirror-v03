<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="saveTasaMunDetalleAdmin">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMantTasaMunicipal_Mac">MANTENIMIENTO DE TASA MUNICIPAL</p>            
            <div id="divSaveTasaMunicipalDetalleAdmin">
                <hr/>
                <div class="mensaje" id="mensaSaveTasaMunDetalleAdmin_Mac">
                    <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
                </div>
                <hr/>
                <table width="100%" cellspacing="5">                
                    <tbody>
                        <tr>                        
                            <td align="center">
                                <table width="75%" cellspacing="5">
                                    <tbody>                                    
                                        <tr>
                                            <td >
                                            </td>
                                        </tr>  
                                        <tr>
                                            <td>
                                                <label for="txtIdCorrTasaMunicipalDetalle_Mac">ID TASA</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtIdCorrTasaMunicipalDetalle_Mac" class="txtLabel" align="left" disabled >
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtdescProviTasaMunicipalDetalle_Mac">PROVINCIA</label>
                                            </td>
                                            <td>
                                                <input type="text"  id="txtdescProviTasaMunicipalDetalle_Mac" class="txtLabel" align="left" disabled >
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtdescDistriTasaMunicipalDetalle_Mac">DISTRITO</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtdescDistriTasaMunicipalDetalle_Mac" align="left" class="txtLabel" disabled>
                                            </td>
                                        </tr>                                    
                                        <tr>
                                            <td>
                                                <label for="txtDescripcionTasaMunicipalDetalle_Mac">DESCRIPCION</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtDescripcionTasaMunicipalDetalle_Mac" align="left" class="textUpper" >
                                            </td>
                                        </tr>                                    
                                        <tr>
                                            <td>
                                                <label for="txtPrecioTasaMunicipalDetalle_Mac">PRECIO</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtPrecioTasaMunicipalDetalle_Mac" align="right" onkeypress="return permite(event, 'num')">
                                            </td>
                                        </tr>                                    
                                        <tr>
                                            <td>
                                                <label for="chkHabilitado_TasaMunicipalDetalle_Mac">¿HABILITADO?</label>
                                            </td>
                                            <td>
                                                <input type="checkbox" id="chkHabilitado_TasaMunicipalDetalle_Mac" >
                                            </td>
                                        </tr>                                    

                                    </tbody>
                                </table>
                            </td>
                        </tr>
                        <tr><td><input type="hidden" name="id_flujo_TasaMunDetalleAdmin" id="id_flujo_TasaMunDetalleAdmin" value="${flowExecutionUrl}" /></td></tr>
                    </tbody>
                </table>

                <br/>
                <div align="center">
                    <button  type="button" id="btnGuardarTasaMunDetalleAdmin" name="btnGuardarTasaMunDetalleAdmin" >GUARDAR</button>&nbsp;&nbsp;                
                    <button  type="button" id="btnCancelTasaMunDetalleAdmin" name="btnCancelTasaMunDetalleAdmin" >REGRESAR</button> 
                </div>
                <div>
                    <input type="hidden" id="txtIdProvinciaTasaMunicipalDetalle_Mac" name="txtIdProvinciaTasaMunicipalDetalle_Mac" />
                    <input type="hidden" id="txtIdDistritoTasaMunicipalDetalle_Mac" name="txtIdDistritoTasaMunicipalDetalle_Mac" />
                </div>
                <br/>
            </div>
        </div>        
    </div>    
</div>
<div id="dialog-guardarTasaMunicipalDetalle" title="MENSAJE DE CONFIRMACI&Oacute;N">

</div>
<script type="text/javascript" >
    inicializar_mac_mantenimientoTasasMunicipalesDetalle();
    $(document).ready(function () {
        after_ready_mac_mantenimientoTasasMunicipalesDetalle('${idCorrTasaMunicipal}', '${idProvincia}', '${descProvincia}', '${idDistrito}', '${descDistrito}',
                '${descripcion}', '${precio}', '${habilitado}');
    });
</script>
