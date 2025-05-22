<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="saveZonaDetalleAdmin">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloMZC_CAT">MANTENIMIENTO DE ZONA</p>            
            <div id="divSaveZonaDetalleAdmin">
                <hr/>
                <div class="mensaje" id="mensaSaveZonaDetalleAdmin_Cat">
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
                                                <label for="txtdescProviZonaDetalle_Cat">PROVINCIA</label>
                                            </td>
                                            <td>
                                                <input type="text"  id="txtdescProviZonaDetalle_Cat" class="txtLabel" align="left" disabled >
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtdescDistriZonaDetalle_Cat">DISTRITO</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtdescDistriZonaDetalle_Cat" align="left" class="txtLabel" disabled>
                                            </td>
                                        </tr>                                    
                                        <tr>
                                            <td>
                                                <label for="txtdescDistriZonaDetalle_Cat">(*)SECTOR COMERCIAL</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtIdSectorComercialDetalle_Cat" name="txtIdSectorComercialDetalle_Cat"  maxlength="3" class="w10 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                                <input type="text" id="txtDescSectorComercialDetalle_Cat" name="txtDescSectorComercialDetalle_Cat" readonly class="w65"/>
                                            </td>
                                        </tr>                                    
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td>
                            </td>
                        </tr>
                        <tr>
                            <td align="center">
                                <table width="75%" cellspacing="5">
                                    <caption style="width: 75%;"> <div align="left"> <b>DATOS DE ZONA</b></div><hr></caption>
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
                                                <label>N&deg; ZONA</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtNumZonaDetalle_Cat" class="txtLabel lblBold" align="left" disabled>
                                            </td>                                        
                                            <td>

                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtIdZonaDetalle_Cat">ID ZONA</label>
                                            </td>
                                            <td>
                                                <input type="text" id="txtIdZonaDetalle_Cat" name="txtIdZonaDetalle_Cat"   class="txtLabel"  align="left" disabled />
                                            </td>                                    
                                        </tr>
                                        <tr>
                                            <td >
                                                <label>(*)TIPO ZONA </label>
                                            </td>
                                            <td  width="80%" >                                            
                                                <input type="text"  id="txtIdTipoZonaDetalle_Cat" name="txtIdTipoZonaDetalle_Cat"  maxlength="3" class="w10 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                                <input type="text"  id="txtDescIdTipoZonaDetalle_Cat" name="txtDescIdTipoZonaDetalle_Cat"  readonly  class="w75"/>                                                             
                                            </td>
                                        </tr>                                            
                                        <tr>
                                            <td>
                                                <label for="txtDescZonaDetalle_Cat">(*)DESCRIPCI&Oacute;N </label>
                                            </td>
                                            <td width="80%">
                                                <input type="text" id="txtDescZonaDetalle_Cat" name="txtDescZonaDetalle_Cat"  class="w90 textUpper toEditAcSU_Cat" maxlength="50" onkeypress="return permite(event,'num_car')" />
                                            </td>                                            
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtDescZonaDetalle_Cat">(*)SECTOR CALIDAD AGUA </label>
                                            </td>
                                            <td width="80%">
                                                <input type="text"  id="txtIdSectorCalidadAguaDetalle_Cat" name="txtIdSectorCalidadAguaDetalle_Cat"  maxlength="3" class="w10 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                                <input type="text"  id="txtDescSectorCalidadAguaDetalle_Cat" name="txtDescSectorCalidadAguaDetalle_Cat"  readonly  class="w75"/>                                                             
                                            </td>                                            
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtDescZonaDetalle_Cat">(*)SECTOR AGUA </label>
                                            </td>
                                            <td width="80%">
                                                <input type="text"  id="txtIdSectorAguaDetalle_Cat" name="txtIdSectorAguaDetalle_Cat"  maxlength="3" class="w10 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                                <input type="text"  id="txtDescSectorAguaDetalle_Cat" name="txtDescSectorAguaDetalle_Cat"  readonly  class="w75"/>                                                             
                                            </td>                                            
                                        </tr>
                                        <tr>
                                            
                                        </tr>
                                        <tr>
                                            <td colspan="5">
                                                <b>HORARIO DE SERVICIO DE AGUA</b><hr style="width: 75%;" />
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtHoraInicioAtencion_cat">(*)HORA INICIO</label>
                                            </td>
                                            <td><input  type="text" id="txtHoraInicioAtencion_cat" name="txtHoraInicioAtencion_cat" class="textUpper" maxlength="30"> &nbsp;HH:MM AM/PM
                                                <div align="left" class="lbFracaso " id="txtFormatoHoraInicio"></div>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtHoraFinAtencion_cat">(*)HORA FIN</label>
                                            </td>
                                            <td>
                                                <input  type="text" id="txtHoraFinAtencion_cat" name="txtHoraFinAtencion_cat" class="textUpper" maxlength="30"> &nbsp;HH:MM AM/PM                                                
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtHoraInicio2Atencion_cat">HORA INICIO 2</label>
                                            </td>
                                            <td><input  type="text" id="txtHoraInicio2Atencion_cat" name="txtHoraInicio2Atencion_cat" class="textUpper" maxlength="30"> &nbsp;HH:MM AM/PM
                                                <div align="left" class="lbFracaso " id="txtFormatoHoraInicio"></div>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtHoraFin2Atencion_cat">HORA FIN 2</label>
                                            </td>
                                            <td>
                                                <input  type="text" id="txtHoraFin2Atencion_cat" name="txtHoraFin2Atencion_cat" class="textUpper" maxlength="30"> &nbsp;HH:MM AM/PM                                                
                                            </td>
                                        </tr>
                                        <tr>                                      <td>
                                                <label for="txtHorasPorDia_cat">(*)HORAS DE ABASTECIMIENTO/D&Iacute;A</label>
                                            </td>
                                            <td>
                                                <input  type="text" id="txtHorasPorDia_cat" name="txtHorasPorDia_cat" maxlength="5" onkeypress="return permite(event,'num')"  min="0" max="24"> &nbsp;Hora(s).
                                            </td>
                                        </tr>
                                        <tr>
                                            <td>
                                                <label for="txtDiasPorSemana_cat">(*)D&Iacute;AS DE ABASTECIMIENTO/SEMANA</label>
                                            </td>
                                            <td>
                                                <input  type="text" id="txtDiasPorSemana_cat" name="txtDiasPorSemana_cat" maxlength="4" onkeypress="return permite(event,'num')"  min="0" max="7"> &nbsp;D&iacute;a(s).
                                            </td>
                                        </tr>                                      
                                        <tr>
                                            <td>
                                                <label for="txtPresionPromedioMca_cat">(*)PRESI&Oacute;N PROMEDIO M.C.A.</label>
                                            </td>
                                            <td>
                                                <input  type="text" id="txtPresionPromedioMca_cat" name="txtPresionPromedioMca_cat" maxlength="8" onkeypress="return permite(event,'num')" > M.C.A.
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
                        <tr><td><input type="hidden" name="id_flujo_ZonaDetalleAdmin" id="id_flujo_ZonaDetalleAdmin" value="${flowExecutionUrl}" /></td></tr>
                    </tbody>
                </table>

                <br/>
                <div align="center">
                    <button  type="button" id="btnSaveZonaDetalleAdmin" name="btnSaveZonaDetalleAdmin" >GUARDAR</button>&nbsp;&nbsp;                
                    <button  type="button" id="btnCancelZonaDetalleAdmin" name="btnCancelZonaDetalleAdmin" >REGRESAR</button> 
                </div>
                <div>
                    <input type="hidden" id="txtIdProvinciaZonaDetalle_Cat" name="txtIdProvinciaZonaDetalle_Cat" />
                    <input type="hidden" id="txtNumZonaDetalleAux_Cat" name="txtNumZonaDetalleAux_Cat" />                
                    <input type="hidden" id="txtIdDistritoZonaDetalle_Cat" name="txtIdDistritoZonaDetalle_Cat" />
                    <input type="hidden"  id="txtAbrevIdTipoZonaDetalle_Cat" name="txtAbrevIdTipoZonaDetalle_Cat" />
                </div>
                <br/>
            </div>
        </div>        
    </div>    
</div>
<div id="dialog-guardarZonaDetalle" title="MENSAJE DE CONFIRMACI&Oacute;N">

</div>
<script type="text/javascript" >
    var listaTODetalle_Cat = {
        listaSectorComercial: ${listaSectorComercial},
        listaSectorAgua: ${listaSectorAgua},
        listaSectorCalidadAgua: ${listaSectorCalidadAgua}
    };
    inicializar_cat_mantenimientoZonasCatastroDetalle();
    $(document).ready(function(){
        after_ready_cat_mantenimientoZonasCatastroDetalle(${listaTipoZonas},'${idProvincia}','${descProvi}','${idDistrito}','${descDistri}','${idZona}',
        '${numZona}','${descZona}',"${idTipoZona}",'${idZonaNeo}','${horarioAtencionZona}', '${idSectorComercial}', '${numSectorAgua}','${numSectorCalidadAgua}','${horasAbastecimiento}','${diasAbastecimiento}', '${presionPromedioMca}', '${horarioAtencionZona2}');
    });
</script>
