<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="consultarCargaTrabajo_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR CARGA DE TRABAJO</p>
            <div align="center">
                <hr><div class="mensaje"><div align="center" id="mensa1CONSUCT_CAS" class="lbinfo"><span class="lbinfo">LOS CAMPOS CON (*) SON OBLIGATORIOS</span></div></div><hr>
                <table class="tdCent" width="98%">
                    <tr>
                        <th class="tdCent">(*)PERIODO :</th>
                        <th class="tdCent">(*)PROVINCIA :</th>
                        <th class="tdCent">(*)DISTRITO :</th>
                        <th class="tdCent">(*)CICLO :</th>
                    </tr>
                    <tr>
                        <td width="140">
                            MES
                            <input type="text" class="paramBusquedaCONSUCT_CAS tdCent" id="txtMesCONSUCT_CAS" name="txtMesCONSUCT_CAS" maxlength="3" size="1" />
                            A&Ntilde;O
                            <input type="text" class="paramBusquedaCONSUCT_CAS tdCent" id="txtAnioCONSUCT_CAS" name="txtAnioCONSUCT_CAS" maxlength="4" size="4"/>
                        </td>
                        <td width="120"><input type="text" id="txtIdProvinciaCONSUCT_CAS" name="txtIdProvinciaCONSUCT_CAS" size="2" maxlength="1"  class="textUpper tdCent paramBusquedaCONSUCT_CAS" tabindex="1"/>
                            <input type="text" id="txtDescProvinciaCONSUCT_CAS" name="txtDescProvinciaCONSUCT_CAS" size="10"  readonly class="textUpper" />
                        </td>
                        <td width="130">
                            <input type="text" id="txtIdDistritoCONSUCT_CAS" name="txtIdDistritoCONSUCT_CAS" size="2" maxlength="1"  class="textUpper tdCent paramBusquedaCONSUCT_CAS" tabindex="2"/>
                            <input type="text" id="txtDescDistritoCONSUCT_CAS" name="txtDescDistritoCONSUCT_CAS" size="12"  readonly  class="textUpper"/>
                        </td>
                        <td width="130" align="center">
                            <input type="text" id="txtIdCicloCONSUCT_CAS" name="txtIdCicloCONSUCT_CAS" size="2" class="tdCent paramBusquedaCONSUCT_CAS" value="" tabindex="3"/>
                            <input type="text" id="txtDescCicloCONSUCT_CAS" name="txtDescCicloCONSUCT_CAS" value="" size="12"  readonly />
                        </td>
                    </tr>
                </table>
                <table class="tdCent" width="98%">
                    <tr>
                        <th class="tdCent"><label for="txtIdTipoServiceCONSUCT_CAS">(*)SERVICE</label></th>
                        <th class="tdCent"><label for="txtIdAreaCONSUCT_CAS">(*)&Aacute;REA</label></th>
                        <th class="tdCent"><label for="txtFechaCONSUCT_CAS">(*)FECHA</label></th>
                        <th class="tdCent"><label for="txtDescAccionCONSUCT_CAS">ACCI&Oacute;N</label></th>                
                    </tr>
                    <tr>
                        <td align="center"> 
                            <input type="text" name="txtIdTipoServiceCONSUCT_CAS" value="" id="txtIdTipoServiceCONSUCT_CAS" size="2" maxlength="5" class="textUpper paramBusquedaCONSUCT_CAS tdCent"/>
                            <input type="text" name="txtDescTipoServiceCONSUCT_CAS" value="" id="txtDescTipoServiceCONSUCT_CAS" size="12" readonly="true"/>
                        </td>
                        <td align="center"> 
                            <input type="text" name="txtIdAreaCONSUCT_CAS" value="" id="txtIdAreaCONSUCT_CAS" size="2" maxlength="5" class="textUpper paramBusquedaCONSUCT_CAS tdCent"/>
                            <input type="text" name="txtDescAreaCONSUCT_CAS" value="" id="txtDescAreaCONSUCT_CAS" size="12" readonly="true"/>
                        </td>
                        <td align="center">
                            <input type="text" name="txtFechaCONSUCT_CAS"  id="txtFechaCONSUCT_CAS" class="tdCent paramBusquedaCONSUCT_CAS estiloDisabled" size="12" placeholder="dd/mm/yyyy" />
                        </td>
                        <td align="center"> 
                            <input type="text" name="txtIdAccionCONSUCT_CAS" id="txtIdAccionCONSUCT_CAS" size="2" maxlength="5" class="textUpper paramBusquedaCONSUCT_CAS tdCent"/>
                            <input type="text" name="txtDescAccionCONSUCT_CAS" id="txtDescAccionCONSUCT_CAS" size="20" readonly="true"/>
                        </td>                        
                        <td align="center">
                            <button type="button" id="btnGenerarPrevioCONSUCT_CAS" name="btnGenerarPrevioCONSUCT_CAS" value="Previo" >Previo</button>
                            <button type="button" id="btnReiniciarPrevioCONSUCT_CAS" name="btnReiniciarPrevioCONSUCT_CAS" value="Limpiar" >Limpiar</button>                            
                        </td>
                    </tr>
                </table>
                <br/>
                <div>
                    <div id="div_Tabla_PrevioCargaTrabajo_CONSUCT_CAS"></div>
                </div>
                <p></p>
                <div>
                    <button type="button" id="btnDImprimirCONSUCT_CAS" name="btnDImprimirCONSUCT_CAS"  >Imprimir</button>
                    <button type="button" id="btnCerrarCONSUCT_CAS" name="btnCerrarCONSUCT_CAS" value="Cerrar" onclick="cerrarPestania();">Cerrar</button>
                </div>
                <br/>
                <div id="divTablaResumenCTCONSUCT_CAS">
                    <table id="tbResumenCargaTrabajoCONSUCT_CAS"></table>
                </div>
                <br />
            </div>
            <input type="hidden" id="txtHPeriodoCONSUCT_CAS" name="txtHPeriodoCONSUCT_CAS"/>
            <input type="hidden" id="idNumMuestreoGeneradoCONSUCT_CAS" />
            <input type="hidden" name="id_flujo_ConsultarCargaTrabajoCAS" id="id_flujo_ConsultarCargaTrabajoCAS" value="${flowExecutionUrl}" />
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        }; 
        inicializar_cas_consultarCargaTrabajo(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito},objPeriodo,${listaSistemasCAS},'${fechaActual.getFecha()}','${listaAccionesOcurrenciasCAS}',${listaTipoServiceCAS});
    });
</script>