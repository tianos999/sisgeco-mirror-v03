<%-- 
    Document   : fac_emitirNotaVolumen
    Created on : 9/02/2016, 08:10:33 AM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="div_refact_importes">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all">EMITIR NOTA POR VOLUMEN</p>
            <div class="tdCent h30px">
                N° SOLICITUD&nbsp;
                <input type="text" id="txtNumSolicitudENV_Fac" name="txtNumSolicitudENV_Fac" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" />
                &nbsp;
                <input type="button" id="btnBuscarSolicitudENV_Fac" name="btnBuscarSolicitudENV_Fac" value="BUSCAR"/>
                <br/>
                <input type="hidden" id="numInscripcionENV_Fac" />
            </div>
            <div>
                <table class="w40" align="center">
                    <thead>
                        <tr>
                            <th>PERIODO:</th>                            
                            <th>MES:</th>
                            <th> A&Ntilde;O:</th>
                            <th>Nº DE INCRIPCI&Oacute;N</th>
                            <TH></TH>

                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td></td>
                            <td>
                                <input type="text" id="txtMesENOTVOL_Fac" name="txtMesENOTVOL_Fac" maxlength="3" size="3" class="tdCent" />
                            </td>
                            <td>
                                <input type="text" id="txtAnioENOTVOL_Fac" name="txtAnioENOTVOL_Fac" maxlength="4" size="4" class="tdCent" />
                            </td>
                            <td>
                                <input type="text" id="txtNroInsBuscarENOTVOL_Fac" name="txtNroInsBuscarENOTVOL_Fac" size="20"  maxlength="9" class="tdCent" title="INGRESE SUMINISTRO" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                            </td>   
                            <td>  
                                <button  type="button" id="buscarENOTVOL_Fac" name="buscarENOTVOL_Fac" title="BUSCAR IMPORTES FACTURADOS" >CONSULTAR</button>
                            </td>   
                        </tr>
                    </tbody>
                </table>
            </div>
            <div class="tdCent w100">



            </div>  
            <hr/>
            <div id="mensajesENOTVOL_Fac" class="mensaje">
                <span class="lbinfo">Ingrese Suministro</span>
            </div>
            <hr/>


            <table  class="w95 tdCent">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th><th class="w20"></th><th class="w30"></th></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Nombre titular :</td>
                    <td><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_nombre_ENOTVOL_Fac" name="txt_nombre_ENOTVOL_Fac" disabled/></td>
                    <td class="tdIzq">Consumo :</td>
                    <td><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_consumo_ENOTVOL_Fac" name="txt_consumo_ENOTVOL_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Origen de consumo :</td>
                    <td ><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_origen_ENOTVOL_Fac" name="txt_origen_ENOTVOL_Fac" disabled/></td>
                    <td class="tdIzq">Tipo de lectura</td>
                    <td><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_tipo_lectura_ENOTVOL_Fac" name="txt_tipo_lectura_ENOTVOL_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Fecha lectura</td>
                    <td ><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_fecha_ENOTVOL_Fac" name="txt_fecha_ENOTVOL_Fac"  disabled /></td>
                    <td class="tdIzq">Fecha lectura anterior</td>
                    <td ><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_fecha_ant_ENOTVOL_Fac" name="txt_fecha_ant_ENOTVOL_Fac"  disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Lectura</td>
                    <td ><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_lectura_ENOTVOL_Fac" name="txt_lectura_ENOTVOL_Fac"  disabled /></td>
                    <td class="tdIzq">Cantidad unidad uso :</td>
                    <td><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_cant_unidad_ENOTVOL_Fac" name="txt_cant_unidad_ENOTVOL_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Lectura anterior</td>
                    <td ><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_lectura_ant_ENOTVOL_Fac" name="txt_lectura_ant_ENOTVOL_Fac"  disabled /></td>
                    <td class="tdIzq">Impedimento</td>
                    <td><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_impedimento_ENOTVOL_Fac" name="txt_impedimento_ENOTVOL_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Fecha cancelado</td>
                    <td ><input type="text" class="txtCajasENOTVOL_Fac txtLabel" id="txt_fecha_cancelado_ENOTVOL_Fac" name="txt_fecha_cancelado_ENOTVOL_Fac"  disabled /></td>                    
                    <td>Servicio solicitado</td><td colspan="3"><label  id="txtServicioSolicitadoENOTVOL_Fac" class="txtLabel" /></td>                  
                </tr>
            </table>

            <p class="titulo1 ui-widget-header ui-corner-all">IMPORTES GENERADOS</p>
            <div id="listadoImportesENOTVOL_Fac">
                <table id="listaImportesENOTVOL_Fac"></table><div id="plistaImportesENOTVOL_Fac"></div>
            </div>
            <br>
            <table border="0" width="95%" cellspacing="5">
                <thead>
                    <tr><th width="30%"></th><th width="50%"></th><th width="20%"></th></tr>
                </thead>
                <tbody>
                    <tr><td colspan="3"><b>CONSUMOS FACTURADOS AL SUMINISTRO</b><hr></td></tr>
                    <tr>
                        <td>CONSUMO</td>
                        <td><input type="text" class="txtCajasENOTVOL_Fac tdCent " id="txt_consumo_agua_ENOTVOL_Fac" name="txt_consumo_agua_ENOTVOL_Fac" size="8" maxlength="6" onkeydown="return permiteOnkeyDown(event,'num');"  /></td>
                        <td></td>
                    </tr>
                    <tr class="classOcultaFilasENOTVOL_Fac">
                        <td>CONSUMO DE DESAGUE</td>
                        <td><input type="text" class="txtCajasENOTVOL_Fac tdCent " id="txt_consumo_desague_ENOTVOL_Fac" name="txt_consumo_desague_ENOTVOL_Fac" size="8" maxlength="6" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                        <td></td>
                    </tr>
                    <tr class="classOcultaFilasENOTVOL_Fac">
                        <td>CONSUMO POR AREA COMUN</td>
                        <td><input type="text" class="txtCajasENOTVOL_Fac tdCent " id="txt_consumo_area_ENOTVOL_Fac" name="txt_consumo_area_ENOTVOL_Fac" size="8" maxlength="5"/></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td>
                            <input type="checkbox" name="isGenerarNota_ENOTVOL_Fac" id="isGenerarNota_ENOTVOL_Fac" />
                            <label for="isGenerarNota_ENOTVOL_Fac">GENERAR NOTA</label>                                
                        </td>
                    </tr>
                    <tr>
                        <td colspan="3" class="tdCent"> 
                            <button  type="button" id="guardar_ENOTVOL_Fac" name="guardar_ENOTVOL_Fac" title="ACTUALIZAR IMPORTES" >REFACTURAR</button>
                            <button type="button" id="btnImprimirReciboNota_ENOTVOL_Fac" name="btnImprimirReciboNota_ENOTVOL_Fac">IMPRIMIR NOTA</button>
                        </td>

                    </tr>
                </tbody>
            </table>
        </div>
        <input type="hidden" id="txtHPeriodoENOTVOL_Fac" name="txtHPeriodoENOTVOL_Fac" />
        <input type="hidden" id="txt_num_inscripcion_ENOTVOL_Fac" name="txt_num_inscripcion_ENOTVOL_Fac" />
        <input type="hidden" id="txt_hddConsumo_ENOTVOL_Fac" name="txt_hddConsumo_ENOTVOL_Fac" />
        <input type="hidden" id="hddIdCorrNota_ENOTVOL_Fac" name="hddIdCorrNota_ENOTVOL_Fac" />
        <input type="hidden" id="hddIdTipoServicioSuministro_ENOTVOL_Fac" name="hddIdTipoServicioSuministro_ENOTVOL_Fac" />
    </div>
</div>

<div id="dialog-refacturar_importes_ENOTVOL_Fac">
</div>
<script type="text/javascript" >
    
    $(document).ready(function(){
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };
        inicializar_fac_emitirNotaVolumen(objPeriodo);        
    });
</script>