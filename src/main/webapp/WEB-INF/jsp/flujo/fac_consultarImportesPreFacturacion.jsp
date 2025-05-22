<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="div_consultar_importe_CIP_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">            
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR IMPORTES FACTURADOS</p>  


            <div>
                <table class="w40" align="center">
                    <thead>
                        <tr>
                            <th>PERIODO:</th>                            
                            <th>MES:</th>
                            <th> A&Ntilde;O:</th>
                            <th>SUMINISTRO</th>
                            <TH></TH>

                        </tr>
                    </thead>
                    <tbody>                                                          
                        <tr>
                            <td></td>
                            <td >
                                <input type="text" id="txtMesCIP_Fac" name="txtMesCIP_Fac" maxlength="3" size="3" class="tdCent" />
                            </td>
                            <td>  
                                <input type="text" id="txtAnioCIP_Fac" name="txtAnioCIP_Fac" maxlength="4" size="4" class="tdCent" />
                            </td>  
                            <td>  
                                <input type="text" id="txtNumInscripcionCIP_Fac" name="txtNumInscripcionCIP_Fac" size="29"  maxlength="9" class="tdCent" title="INGRESE SUMINISTRO" onkeydown="return permiteOnkeyDown(event,'num');" placeholder="B&Uacute;SQUEDA AVANZADA CON F3"/>
                            </td>   
                            <td>  
                                <button  type="button" id="buscarCIP_Fac" name="buscarCIP_Fac" title="BUSCAR IMPORTES DE LA PREFACTURACI&Oacute;N" >CONSULTAR</button>
                            </td>   
                        </tr>
                    </tbody>
                </table>
            </div>
            <div class="tdCent w100">



            </div>  
            <hr/>
            <div id="mensajesCIP_Fac" class="mensaje">
                <span class="lbinfo">Ingrese el Suministro</span>
            </div>
            <hr/>

            <div id="datosCIP_Fac">
                <table  class="w95 tdCent">
                    <thead>
                        <tr><th class="w25"></th><th class="w30"></th><th class="w20"></th><th class="w25"></th></tr>
                    </thead>
                    <tr>
                        <td class="tdIzq">NOMBRE TITULAR</td>
                        <td><input type="text" class="txtLabel" id="txt_nombre_CIP_Fac" name="txt_nombre_CIP_Fac" disabled/></td>
                        <td class="tdIzq">CONSUMO AGUA</td>
                        <td><input type="text" class="txtLabel" id="txt_consumoAgua_CIP_Fac" name="txt_consumoAgua_CIP_Fac" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">ORIGEN DE CONSUMO</td>
                        <td ><input type="text" class="txtLabel" id="txt_origen_CIP_Fac" name="txt_origen_CIP_Fac" disabled/></td>
                        <td class="tdIzq">CONSUMO DESAG&Uuml;E</td>
                        <td><input type="text" class="txtLabel" id="txt_consumoDesague_CIP_Fac" name="txt_consumoDesague_CIP_Fac" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">FECHA LECTURAS</td>
                        <td ><input type="text" class="txtLabel" id="txt_fecha_CIP_Fac" name="txt_fecha_CIP_Fac"  disabled /></td>
                        <td class="tdIzq">TIPO DE LECTURA</td>
                        <td><input type="text" class="txtLabel" id="txt_tipo_lectura_CIP_Fac" name="txt_tipo_lectura_CIP_Fac" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">LECTURA</td>
                        <td ><input type="text" class="txtLabel" id="txt_lectura_CIP_Fac" name="txt_lectura_CIP_Fac"  disabled /></td>
                        <td class="tdIzq">IMPEDIMENTO</td>
                        <td><input type="text" class="txtLabel" id="txt_impedimento_CIP_Fac" name="txt_impedimento_CIP_Fac" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">LECTURA ANTERIOR</td>
                        <td ><input type="text" class="txtLabel" id="txt_lectura_ant_CIP_Fac" name="txt_lectura_ant_CIP_Fac"  disabled /></td>
                        <td class="tdIzq">SUMINISTRO</td>
                        <td ><input type="text" class="txtLabel" id="txt_estado_suministro_CIP_Fac" name="txt_estado_suministro_CIP_Fac"  disabled /></td>                        
<!--                        <td class="tdIzq">CANTIDAD UNIDAD USO</td>
                        <td><input type="text" class="txtLabel" id="txt_cant_unidad_CIP_Fac" name="txt_cant_unidad_CIP_Fac" disabled /></td>-->
                    </tr>
<!--                    <tr>
                        <td class="tdIzq">SUMINISTRO</td>
                        <td ><input type="text" class="txtLabel" id="txt_estado_suministro_CIP_Fac" name="txt_estado_suministro_CIP_Fac"  disabled /></td>                        
                        <td class="tdIzq">TARIFA</td>
                        <td ><input type="text" class="txtLabel" id="txt_tarifa_suministro_CIP_Fac" name="txt_tarifa_suministro_CIP_Fac"  disabled /></td>                        
                    </tr>-->
                    <tr>
                        <td class="tdIzq">CATEGOR&Iacute;A / UNIDADES DE USO</td>
                        <td colspan="3"><input type="text" class="txtLabel" id="txt_categoria_suministro_CIP_Fac" name="txt_categoria_suministro_CIP_Fac"  disabled /></td>                        
                    </tr>
                </table>

            </div>

            <p class="titulo1 ui-widget-header ui-corner-all">IMPORTES GENERADOS</p>
            <div id="listadoImportesCIP_Fac">
                <table id="listaImportesCIP_Fac"></table><div id="plistaImportesCIP_Fac"></div>
            </div>
            <div id="dialogInportePreFacturacionMAC"></div>
            <br>
        </div>
        <input type="hidden" id="txtHPeriodoCIP_Fac" name="txtHPeriodoCIP_Fac" >
    </div>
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
        inicializar_fac_consultarImportesPreFacturacion(objPeriodo);        
    });
</script>