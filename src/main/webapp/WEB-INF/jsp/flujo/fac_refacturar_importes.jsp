<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="div_refact_importes">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all">REFACTURAR IMPORTES</p>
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
                            <td >
                                <input type="text" id="txtMesRFI_Fac" name="txtMesRFI_Fac" maxlength="3" size="3" class="tdCent" />
                            </td>
                            <td>  
                                <input type="text" id="txtAnioRFI_Fac" name="txtAnioRFI_Fac" maxlength="4" size="4" class="tdCent" />
                            </td>  
                            <td>  
                                <input type="text" id="txtNroInsBuscarRFI_Fac" name="txtNroInsBuscarRFI_Fac" size="20"  maxlength="9" class="tdCent" title="INGRESE SUMINISTRO" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                            </td>   
                            <td>  
                                <button  type="button" id="buscarRFI_Fac" name="buscarRFI_Fac" title="BUSCAR IMPORTES DE LA PREFACTURACI&Oacute;N" >CONSULTAR</button>
                            </td>   
                        </tr>
                    </tbody>
                </table>
            </div>
            <div class="tdCent w100">



            </div>  
            <hr/>
            <div id="mensajesRFI_Fac" class="mensaje">
                <span class="lbinfo">Ingrese Suministro</span>
            </div>
            <hr/>


            <table  class="w95 tdCent">
                <thead>
                    <tr><th class="w20"></th><th class="w30"></th><th class="w20"></th><th class="w30"></th></tr>
                </thead>
                <tr>
                    <td class="tdIzq">NOMBRE TITULAR :</td>
                    <td><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_nombre_RFI_Fac" name="txt_nombre_RFI_Fac" disabled/></td>
                    <td class="tdIzq">CONSUMO :</td>
                    <td><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_consumo_RFI_Fac" name="txt_consumo_RFI_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">ORIGEN DE CONSUMO :</td>
                    <td ><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_origen_RFI_Fac" name="txt_origen_RFI_Fac" disabled/></td>
                    <td class="tdIzq">TIPO DE LECTURA</td>
                    <td><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_tipo_lectura_RFI_Fac" name="txt_tipo_lectura_RFI_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">FECHA LECTURA</td>
                    <td ><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_fecha_RFI_Fac" name="txt_fecha_RFI_Fac"  disabled /></td>
                    <td class="tdIzq">FECHA LECTURA ANTERIOR</td>
                    <td ><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_fecha_ant_RFI_Fac" name="txt_fecha_ant_RFI_Fac"  disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">LECTURA</td>
                    <td ><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_lectura_RFI_Fac" name="txt_lectura_RFI_Fac"  disabled /></td>
                    <td class="tdIzq">CANTIDAD UNIDAD USO :</td>
                    <td><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_cant_unidad_RFI_Fac" name="txt_cant_unidad_RFI_Fac" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">LECTURA ANTERIOR</td>
                    <td ><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_lectura_ant_RFI_Fac" name="txt_lectura_ant_RFI_Fac"  disabled /></td>
                    <td class="tdIzq">IMPEDIMENTO</td>
                    <td><input type="text" class="txtCajasRFI_Fac txtLabel" id="txt_impedimento_RFI_Fac" name="txt_impedimento_RFI_Fac" disabled /></td>
                </tr>
            </table>

            <p class="titulo1 ui-widget-header ui-corner-all">IMPORTES GENERADOS</p>
            <div id="listadoImportesRFI_Fac">
                <table id="listaImportesRFI_Fac"></table><div id="plistaImportesRFI_Fac"></div>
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
                        <td><input type="text" class="txtCajasRFI_Fac tdCent " id="txt_consumo_agua_RFI_Fac" name="txt_consumo_agua_RFI_Fac" size="8" maxlength="6" onkeydown="return permiteOnkeyDown(event,'num');"  /></td>
                        <td></td>
                    </tr>
                    <tr class="classOcultaFilasRFI_Fac">
                        <td>CONSUMO DE DESAGUE</td>
                        <td><input type="text" class="txtCajasRFI_Fac tdCent " id="txt_consumo_desague_RFI_Fac" name="txt_consumo_desague_RFI_Fac" size="8" maxlength="6" onkeydown="return permiteOnkeyDown(event,'num');" /></td>
                        <td></td>
                    </tr>
                    <tr class="classOcultaFilasRFI_Fac">
                        <td>CONSUMO POR AREA COMUN</td>
                        <td><input type="text" class="txtCajasRFI_Fac tdCent " id="txt_consumo_area_RFI_Fac" name="txt_consumo_area_RFI_Fac" size="8" maxlength="5"/></td>
                        <td></td>
                    </tr>
                    <tr>
                        <td>
                            <input type="checkbox" name="isGenerarNota_RFI_Fac" id="isGenerarNota_RFI_Fac" />
                            <label for="isGenerarNota_RFI_Fac">GENERAR NOTA</label>                                
                        </td>
                    </tr>
                    <tr>
                        <td>MOTIVO</td>
                        <td>
                            <textarea id="txtMotivo_RFI_Fac" name="txtMotivo_RFI_Fac" class="txtCajasRFI_Fac textUpper" cols="55" rows="3" maxlength="200" title="INDIQUE EL MOTIVO DE REFACTURACI&Oacute;N"></textarea>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="3" class="tdCent"> 
                            <button  type="button" id="guardar_RFI_Fac" name="guardar_RFI_Fac" title="ACTUALIZAR IMPORTES" >REFACTURAR</button>
                            <button type="button" id="btnImprimirReciboNota_RFI_Fac" name="btnImprimirReciboNota_RFI_Fac">IMPRIMIR NOTA</button>
                        </td>

                    </tr>
                </tbody>
            </table>
        </div>
        <input type="hidden" id="txtHPeriodoRFI_Fac" name="txtHPeriodoRFI_Fac" />
        <input type="hidden" id="txt_num_inscripcion_RFI_Fac" name="txt_num_inscripcion_RFI_Fac" />
        <input type="hidden" id="txt_hddConsumo_RFI_Fac" name="txt_hddConsumo_RFI_Fac" />
        <input type="hidden" id="hddIdCorrNota_RFI_Fac" name="hddIdCorrNota_RFI_Fac" />
        <input type="hidden" id="hddIdTipoServicioSuministro_RFI_Fac" name="hddIdTipoServicioSuministro_RFI_Fac" />
    </div>
</div>

<div id="dialog-refacturar_importes_RFI_Fac">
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
        inicializar_fac_ReFacturar_Importes(objPeriodo);        
    });
</script>