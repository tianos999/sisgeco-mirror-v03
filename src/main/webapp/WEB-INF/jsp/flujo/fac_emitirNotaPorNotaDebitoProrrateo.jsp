<%-- 
    Document   : fac_emitirNotaPorNotaDebitoProrrateo
    Created on : 01/04/2021, 04:43:33 AM
    Author     : Luis Gabriel
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="div_refact_notaDebitoProrrateo">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all">EMITIR NOTA POR NOTA DEBITO PRORRATEO</p>
            <div class="tdCent h30px">
                N° SOLICITUD&nbsp;
                <input type="text" id="txtNumSolicitudENCNDP_Fac" name="txtNumSolicitudENCNDP_Fac" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" />
                &nbsp;
                <input type="button" id="btnBuscarSolicitudENCNDP_Fac" name="btnBuscarSolicitudENCNDP_Fac" value="BUSCAR"/>
                <br/>
                <input type="hidden" id="numInscripcionENCNDP_Fac" />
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
                                <input type="text" id="txtMesENCNDP_Fac" name="txtMesENCNDP_Fac" maxlength="3" size="3" class="tdCent" />
                            </td>
                            <td>
                                <input type="text" id="txtAnioENCNDP_Fac" name="txtAnioENCNDP_Fac" maxlength="4" size="4" class="tdCent" />
                            </td>
                            <td>
                                <input type="text" id="txtNroInsBuscarENCNDP_Fac" name="txtNroInsBuscarENCNDP_Fac" size="20"  maxlength="9" class="tdCent" title="INGRESE SUMINISTRO" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                            </td>   
                            <td>  
                                <button  type="button" id="buscarENCNDP_Fac" name="buscarENCNDP_Fac" title="BUSCAR IMPORTES FACTURADOS" >CONSULTAR</button>
                            </td>   
                        </tr>
                    </tbody>
                </table>
            </div>
            <div class="tdCent w100">



            </div>  
            <hr/>
            <div id="mensajesENCNDP_Fac" class="mensaje">
                <span class="lbinfo">Ingrese Suministro</span>
            </div>
            <hr/>


            <table  class="w95 tdCent">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th><th class="w20"></th><th class="w30"></th></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Nombre titular :</td>
                    <td><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_nombre_ENCNDP_Fac" name="txt_nombre_ENCNDP_Fac" disabled/></td>
                    <td class="tdIzq">Consumo :</td>
                    <td><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_consumo_ENCNDP_Fac" name="txt_consumo_ENCNDP_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Origen de consumo :</td>
                    <td ><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_origen_ENCNDP_Fac" name="txt_origen_ENCNDP_Fac" disabled/></td>
                    <td class="tdIzq">Tipo de lectura</td>
                    <td><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_tipo_lectura_ENCNDP_Fac" name="txt_tipo_lectura_ENCNDP_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Fecha lectura</td>
                    <td ><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_fecha_ENCNDP_Fac" name="txt_fecha_ENCNDP_Fac"  disabled /></td>
                    <td class="tdIzq">Fecha lectura anterior</td>
                    <td ><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_fecha_ant_ENCNDP_Fac" name="txt_fecha_ant_ENCNDP_Fac"  disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Lectura</td>
                    <td ><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_lectura_ENCNDP_Fac" name="txt_lectura_ENCNDP_Fac"  disabled /></td>
                    <td class="tdIzq">Cantidad unidad uso :</td>
                    <td><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_cant_unidad_ENCNDP_Fac" name="txt_cant_unidad_ENCNDP_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Lectura anterior</td>
                    <td ><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_lectura_ant_ENCNDP_Fac" name="txt_lectura_ant_ENCNDP_Fac"  disabled /></td>
                    <td class="tdIzq">Impedimento</td>
                    <td><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_impedimento_ENCNDP_Fac" name="txt_impedimento_ENCNDP_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Fecha cancelado</td>
                    <td ><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_fecha_cancelado_ENCNDP_Fac" name="txt_fecha_cancelado_ENCNDP_Fac"  disabled /></td>                    
                    <td class="tdIzq">Consumo nota de d&eacute;bito</td>
                    <td><input type="text" class="txtCajasENCNDP_Fac txtLabel" id="txt_ConsumoFacturadoEnNotaDebito_ENCNDP_Fac" name="txt_ConsumoFacturadoEnNotaDebito_ENCNDP_Fac" disabled /></td>
                </tr>
            </table>

<!--            <p class="titulo1 ui-widget-header ui-corner-all">IMPORTES GENERADOS</p>
            <div id="listadoImportesENCNDP_Fac">
                <table id="listaImportesENCNDP_Fac"></table><div id="plistaImportesENCNDP_Fac"></div>
            </div>-->
            <br>
            <table border="0" width="95%" cellspacing="5">
                <thead>
                    <tr><th width="30%"></th><th width="50%"></th><th width="20%"></th></tr>
                </thead>
                <tbody>
                    <tr><td colspan="3"><b>CONSUMOS FACTURADOS AL SUMINISTRO</b><hr></td></tr>
                    <tr>
                        <td>CONSUMO</td>
                        <td><input type="text" class="txtCajasENCNDP_Fac tdCent " id="txt_consumo_agua_ENCNDP_Fac" name="txt_consumo_agua_ENCNDP_Fac" size="8" maxlength="6" onkeydown="return permiteOnkeyDown(event,'num');"  /></td>
                        <td></td>
                    </tr>
                    <tr class="classOcultaFilasENCNDP_Fac">
                        <td>CONSUMO DE DESAGUE</td>
                        <td><input type="text" class="txtCajasENCNDP_Fac tdCent " id="txt_consumo_desague_ENCNDP_Fac" name="txt_consumo_desague_ENCNDP_Fac" size="8" maxlength="6" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                        <td></td>
                    </tr>
                    <tr class="classOcultaFilasENCNDP_Fac">
                        <td>CONSUMO POR AREA COMUN</td>
                        <td><input type="text" class="txtCajasENCNDP_Fac tdCent " id="txt_consumo_area_ENCNDP_Fac" name="txt_consumo_area_ENCNDP_Fac" size="8" maxlength="5"/></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td>
                            <input type="checkbox" name="isGenerarNota_ENCNDP_Fac" id="isGenerarNota_ENCNDP_Fac" />
                            <label for="isGenerarNota_ENCNDP_Fac">GENERAR NOTA</label>                                
                        </td>
                    </tr>
                    <tr>
                        <td colspan="3" class="tdCent"> 
                            <button  type="button" id="guardar_ENCNDP_Fac" name="guardar_ENCNDP_Fac" title="ACTUALIZAR IMPORTES" >GENERAR NOTA</button>
                            <button type="button" id="btnImprimirReciboNota_ENCNDP_Fac" name="btnImprimirReciboNota_ENCNDP_Fac">IMPRIMIR NOTA</button>
                        </td>

                    </tr>
                </tbody>
            </table>
        </div>
        <input type="hidden" id="txtHPeriodoENCNDP_Fac" name="txtHPeriodoENCNDP_Fac" />
        <input type="hidden" id="txt_num_inscripcion_ENCNDP_Fac" name="txt_num_inscripcion_ENCNDP_Fac" />
        <input type="hidden" id="txt_hddConsumo_ENCNDP_Fac" name="txt_hddConsumo_ENCNDP_Fac" />
        <input type="hidden" id="hddIdCorrNota_ENCNDP_Fac" name="hddIdCorrNota_ENCNDP_Fac" />
        <input type="hidden" id="hddIdTipoServicioSuministro_ENCNDP_Fac" name="hddIdTipoServicioSuministro_ENCNDP_Fac" />
    </div>
</div>

<div id="dialog-refacturar_importes_ENCNDP_Fac">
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
        inicializar_fac_emitirNotaPorProrrateoGenerado(objPeriodo);        
    });
</script>