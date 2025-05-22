<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="saveViaDetalleAdmin">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMVC_CAT">MANTENIMIENTO DE V&Iacute;A</p>            
            <div id="divSaveViaDetalleAdmin">
                <hr/>
                <div class="mensaje" id="mensaSaveViaDetalleAdmin_Cat">
                    <span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span>
                </div>
                <hr/>
                <table width="100%" cellspacing="5">                
                    <tbody>
                        <tr>                        
                            <td align="center">
                                <table width="75%" cellspacing="5">
                                    <caption style="width: 75%;"> <div align="left"> <b>DATOS DE PROVINCIA-DISTRITO</b></div><hr ></caption>                                
                                    <tbody>                                    
                                        <tr>
                                            <td >

                                            </td>
                                        </tr>                                    
                                        <tr>
                                            <td>
                                                <label>PROVINCIA</label>
                                            </td>
                                            <td>
                                                <input type="text"  id="txtdescProviViaDetalle_Cat" class="txtLabel" align="left" disabled >
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                DISTRITO
                                            </td>
                                            <td>
                                                <input type="text" id="txtdescDistriViaDetalle_Cat" align="left" class="txtLabel" disabled>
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
                                    <caption style="width: 75%;"> <div align="left"> <b>DATOS DE V&Iacute;A</b></div><hr></caption>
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
                                                <label>N&deg; V&Iacute;A</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtNumViaDetalle_Cat" class="txtLabel" align="left" disabled>
                                            </td>                                        
                                            <td>

                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtIdViaDetalle_Cat">ID V&Iacute;A</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtIdViaDetalle_Cat" name="txtIdViaDetalle_Cat" class="txtLabel" align="left" disabled/>
                                            </td>                                    
                                        </tr>
                                        <tr>
                                            <td >
                                                <label>(*)TIPO V&Iacute;A </label>
                                            </td>
                                            <td width="80%">                                            
                                                <input type="text"  id="txtIdTipoViaDetalle_Cat" name="txtIdTipoViaDetalle_Cat"  maxlength="3" class="w10 tdCent" />
                                                <input type="text"  id="txtDescIdTipoViaDetalle_Cat" name="txtDescIdTipoViaDetalle_Cat"  readonly  class="w75" />                                                             
                                            </td>
                                        </tr>                                            
                                        <tr>
                                            <td>
                                                <label for="txtDescViaDetalle_Cat">(*)DESCRIPCI&Oacute;N </label>
                                            </td>
                                            <td width="80%">
                                                <input type="text" id="txtDescViaDetalle_Cat" name="txtDescViaDetalle_Cat" class="w90 textUpper toEditAcSU_Cat"  size="100" maxlength="50" onkeypress="return permite(event,'num_car')" />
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
                        <tr><td><input type="hidden" name="id_flujo_ViaDetalleAdmin" id="id_flujo_ViaDetalleAdmin" value="${flowExecutionUrl}" /></td></tr>
                    </tbody>
                </table>

                <br/>
                <div align="center">
                    <button  type="button" id="btnSaveViaDetalleAdmin" name="btnSaveViaDetalleAdmin" >GUARDAR</button>&nbsp;&nbsp;                
                    <button  type="button" id="btnCancelViaDetalleAdmin" name="btnCancelViaDetalleAdmin"> REGRESAR</button>
                </div>
                <div>
                    <input type="hidden"  id="txtAbrevIdTipoViaDetalle_Cat" name="txtAbrevIdTipoViaDetalle_Cat" class="w10 tdCent" />
                    <input type="hidden" id="txtIdProvinciaViaDetalle_Cat" name="txtIdProvinciaViaDetalle_Cat" />
                    <input type="hidden" id="txtNumViaDetalleAux_Cat" name="txtNumViaDetalleAux_Cat" />                
                    <input type="hidden" id="txtIdDistritoViaDetalle_Cat" name="txtIdDistritoViaDetalle_Cat" />

                </div>
                <br/>
            </div>
        </div>        
    </div>    
</div>
<div id="dialog-guardarViaDetalle" title="MENSAJE DE CONFIRMACI&Oacute;N">

</div>
<script type="text/javascript" >
    inicializar_cat_mantenimientoViasCatastroDetalle();
    $(document).ready(function(){
        after_ready_cat_mantenimientoViasCatastroDetalle(${listaTipoVias},'${idProvincia}','${descProvi}','${idDistrito}','${descDistri}',"${idVia}",'${numVia}','${descVia}',
        '${idTipoVia}','${idViaNeo}');       
    });
</script>
