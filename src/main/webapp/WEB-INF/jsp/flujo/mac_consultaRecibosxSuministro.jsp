<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="consultarSumiPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR RECIBOS POR SUMINISTRO</p>                        
            <div class="tdCent w90">
                <label for="txtNumInscripcion_CRS_Mac">SUMINISTRO</label>
                <input id="txtNumInscripcion_CRS_Mac" name="txtNumInscripcion_CRS_Mac" class="tdCent" title="Ingrese Suministro"  onkeydown="return permiteOnkeyDown(event,'num')" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3" />                        
                <input type="hidden" id="id_elejido_CRS_Mac" name="id_elejido_CRS_Mac" />
                <input type="hidden" id="id_recibo_elejido_CRS_Mac" name="id_recibo_elejido_CRS_Mac" />

            </div>
            <div>
                <table width="90%" class="center">
                    <thead>
                        <tr>                           
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w20"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td></td>
                            <td><input type="radio" id="rb1_todos_CRS_Mac" name="grupo_radio_CRS_Mac"  value="1" checked >
                                <label for="rb1_todos_CRS_Mac">Todos los recibos</label>
                            </td>
                            <td><input type="radio" id="rb2_periodo_CRS_Mac" name="grupo_radio_CRS_Mac" value="2" >
                                <label for="rb2_periodo_CRS_Mac"> Por periodo </label>
                            </td>
                            <td><input type="radio" id="rb1_rango_CRS_Mac" name="grupo_radio_CRS_Mac" value="3" >
                                <label for="rb1_rango_CRS_Mac"> Por rango de fechas</label>
                            </td>  
                            <td class="tdCent">
                                <button type="button" id="btnBuscar_CRS_Mac" name="btnBuscar_CRS_Mac" >BUSCAR </button>
                            </td>
                        </tr>
                        <tr>
                            <td></td>
                            <td></td>
                            <td align="center">
                                <input type="text" id="fecha1_CRS_Mac" name="fecha1_CRS_Mac" class="w90" readonly >                                                              
                            </td>
                            <td align="center">
                                <input type="text" id="fecha2_CRS_Mac" name="fecha2_CRS_Mac" class="w90" readonly >  
                            </td>
                            <td></td>
                        </tr>
                    </tbody>                    
                </table>
            </div>
            <hr><div id="mensa_CRS_Mac" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <p></p>
            <div id="divDatosCRS_Mac"class="w90 centro">
                <table class="w100">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w35"></th>
                            <th class="w15"></th>
                            <th class="w35"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>Cliente:</td>
                            <td colspan="3">
                                <input  type="text" class="txtLabel" id="txt_nombre_cliente_CRS_Mac" name="txt_nombre_cliente_CRS_Mac" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n del predio:</td>
                            <td colspan="3">
                                <input  type="text" class="txtLabel" id="txt_direccion_predio_CRS_Mac" name="txt_nombre_cliente_CRS_Mac" disabled/>
                            </td>
                        </tr>
                        <tr>
                            <td>Categoria:</td>
                            <td colspan="3">
                                <input type="text" class="txtLabel" id="txtCategoria_CRS_Mac" name="txtCategoria_CRS_Mac" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td>C&oacute;digo catastral:</td>
                            <td>
                                <input  type="text" class="txtLabel" id="txt_cod_catastral_CRS_Mac" name="txt_cod_catastral_CRS_Mac" disabled />
                            </td>
                            <td>Suministro:</td>
                            <td>
                                <input  type="text" class="txtLabel" id="txt_habilitado_CRS_Mac" name="txt_habilitado_CRS_Mac" disabled />
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>

            <p class="titulo1 ui-widget-header ui-corner-all">RECIBOS EMITIDOS AL SUMINISTRO</p>

            <div id="div_tabla_recibos_CRS_Mac">
                <table id="tabla_recibos_CRS_Mac"></table><div id="ptabla_recibos_CRS_Mac"></div>
            </div>
            <input type="hidden" id="txtHNumInscripcion_CRS_Mac"/>

        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function(){ 
        inicializar_mac_consultaRecibosxSuministro();
    });
</script>
