<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="saveManzanaDetalleAdmin">
    <div class="toggler">
        <div id="effectSaveManzanaDetalleAdmin" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMM_CAT">MANTENIMIENTO DE MANZANA</p>
            <div id="divSaveManzanaDetalleAdmin">
                <div id="mensaSaveManzanaDetalleAdmin_Cat" class="mensaje">
                    <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
                </div>
                <hr/>
                <table width="100%" cellspacing="5">                
                    <tbody>
                        <tr>                        
                            <td align="center">
                                <table width="75%" cellspacing="5">
                                    <caption style="width: 85%;"> <div align="left"> <b>DATOS DEL SECTOR COMERCIAL</b></div><hr ></caption>                                
                                    <thead>
                                        <tr>
                                            <th width="18%"></th>
                                            <th width="35%"></th>                                   
                                        </tr>
                                    </thead>
                                    <tbody>                                                                      
                                        <tr>
                                            <td>
                                                <label>PROVINCIA</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtdescProviManzanaDetalle_Cat" class="txtLabel" align="left" disabled >
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                DISTRITO
                                            </td>
                                            <td>
                                                <input type="text" id="txtdescDistriManzanaDetalle_Cat" align="left" class="txtLabel" disabled>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                SECTOR COMERCIAL
                                            </td>
                                            <td>
                                                <input type="text" id="txtdescSectorManzanaDetalle_Cat" align="left" class="txtLabel" disabled>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <br/>
                            </td>
                        </tr>
                        <tr>
                            <td align="center">
                                <table width="75%" cellspacing="5">
                                    <caption style="width: 85%;"> <div align="left"> <b>DATOS DE MANZANA</b></div><hr></caption>
                                    <thead>
                                        <tr>
                                            <th width="35%"></th>
                                            <th width="15%"></th>                                   
                                            <th width="25%"></th>
                                            <th width="25%"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td>
                                                <label>N&deg; MANZANA</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtIdManzanaDetalle_Cat" class="txtLabel" align="left" disabled>
                                            </td>                                        
                                            <td>

                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtNuevoIdManzanaDetalle_cat">(*)N&Uacute;MERO MANZANA</label>
                                            </td>
                                            <td width="80%">
                                                <input type="text" id="txtNuevoIdManzanaDetalle_cat" name="txtNuevoIdManzanaDetalle_cat"  class="textUpper toEditAcSU_Cat"  size="15" maxlength="5" onkeypress="return permite(event,'num_car')" />
                                            </td>                                    
                                        </tr>                                    
                                        <tr>                                        
                                            <td colspan="4">
                                                <br/>
                                                <span class="lbinfo">(*) CAMPOS OBLIGATORIOS</span> 
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                        <tr><td><input type="hidden" name="id_flujo_ManzanaDetalleAdmin" id="id_flujo_ManzanaDetalleAdmin" value="${flowExecutionUrl}" /></td></tr>
                    </tbody>
                </table>

                <br/>
                <div align="center">
                    <button  type="button" id="btnSaveManzanaDetalleAdmin" name="btnSaveManzanaDetalleAdmin" >GUARDAR</button>&nbsp;&nbsp;                
                    <button  type="button" id="btnCancelManzanaDetalleAdmin" name="btnCancelManzanaDetalleAdmin"> REGRESAR</button>
                </div>
                <div>
                    <input type="hidden" id="txtIdProvinciaManzanasDetalle_Cat" name="txtIdProvinciaManzanasDetalle_Cat" />
                    <input type="hidden" id="txtIdManzanaDetalleAux_Cat" name="txtIdManzanaDetalleAux_Cat" />
                    <input type="hidden" id="txtIdDistritoManzanasDetalle_Cat" name="txtIdDistritoManzanasDetalle_Cat" />
                    <input type="hidden" id="txtIdSectorManzanasDetalle_Cat" name="txtIdSectorManzanasDetalle_Cat" />
                </div>
                <br/>
            </div>
        </div>        
    </div>    
</div>
<div id="dialog-guardarManzanaDetalle" title="MENSAJE DE CONFIRMACI&Oacute;N">

</div>
<script type="text/javascript" >
    inicializar_cat_mantenimientoManzanasDetalle();
    $(document).ready(function(){
        after_ready_cat_mantenimientoManzanasDetalle('${idProvincia}','${idDistrito}',
        '${idSector}','${idManzana}','${descProvi}','${descDistri}','${descSector}',
        '${descManzana}','${cantManzanas}');        
    });
</script>
