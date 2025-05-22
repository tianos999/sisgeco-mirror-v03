<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_generarArchivoCargaTrabajo_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR ARCHIVO CARGA DE TRABAJO</p>
            <div align="center">
                <hr><div class="mensaje"><div align="center" id="mensa1GACT_CAS" class="lbinfo"><span class="lbinfo">LOS CAMPOS CON (*) SON OBLIGATORIOS</span></div></div><hr>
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
                            <input type="text" class="paramBusquedaGACT_CAS tdCent" id="txtMesGACT_CAS" name="txtMesGACT_CAS" maxlength="3" size="1" />
                            A&Ntilde;O
                            <input type="text" class="paramBusquedaGACT_CAS tdCent" id="txtAnioGACT_CAS" name="txtAnioGACT_CAS" maxlength="4" size="4"/>
                        </td>
                        <td width="120"><input type="text" id="txtIdProvinciaGACT_CAS" name="txtIdProvinciaGACT_CAS" size="2" maxlength="1"  class="textUpper tdCent paramBusquedaGACT_CAS" tabindex="1"/>
                            <input type="text" id="txtDescProvinciaGACT_CAS" name="txtDescProvinciaGACT_CAS" size="10"  readonly class="textUpper" />
                        </td>
                        <td width="130">
                            <input type="text" id="txtIdDistritoGACT_CAS" name="txtIdDistritoGACT_CAS" size="2" maxlength="1"  class="textUpper tdCent paramBusquedaGACT_CAS" tabindex="2"/>
                            <input type="text" id="txtDescDistritoGACT_CAS" name="txtDescDistritoGACT_CAS" size="12"  readonly  class="textUpper"/>
                        </td>
                        <td width="130" align="center">
                            <input type="text" id="txtIdCicloGACT_CAS" name="txtIdCicloGACT_CAS" size="2" class="tdCent paramBusquedaGACT_CAS" value="" tabindex="3"/>
                            <input type="text" id="txtDescCicloGACT_CAS" name="txtDescCicloGACT_CAS" value="" size="12"  readonly />
                        </td>
                    </tr>
                </table>
                <table class="tdCent" width="98%">
                    <tr>
                        <th class="tdCent"><label for="txtIdTipoServiceGACT_CAS">(*)SERVICE</label></th>
                        <th class="tdCent"><label for="txtIdAreaGACT_CAS">(*)&Aacute;REA</label></th>
                        <th class="tdCent"><label for="txtFechaGACT_CAS">(*)FECHA</label></th>
                        <th class="tdCent"><label for="txtDescAccionGACT_CAS">ACCI&Oacute;N</label></th>                
                    </tr>
                    <tr>
                        <td align="center"> 
                            <input type="text" name="txtIdTipoServiceGACT_CAS" value="" id="txtIdTipoServiceGACT_CAS" size="2" maxlength="5" class="textUpper paramBusquedaGACT_CAS tdCent"/>
                            <input type="text" name="txtDescTipoServiceGACT_CAS" value="" id="txtDescTipoServiceGACT_CAS" size="12" readonly="true"/>
                        </td>
                        <td align="center"> 
                            <input type="text" name="txtIdAreaGACT_CAS" value="" id="txtIdAreaGACT_CAS" size="2" maxlength="5" class="textUpper paramBusquedaGACT_CAS tdCent"/>
                            <input type="text" name="txtDescAreaGACT_CAS" value="" id="txtDescAreaGACT_CAS" size="12" readonly="true"/>
                        </td>
                        <td align="center">
                            <input type="text" name="txtFechaGACT_CAS"  id="txtFechaGACT_CAS" class="tdCent paramBusquedaGACT_CAS estiloDisabled" size="12" placeholder="dd/mm/yyyy" />
                        </td>
                        <td align="center"> 
                            <input type="text" name="txtIdAccionGACT_CAS" id="txtIdAccionGACT_CAS" size="2" maxlength="5" class="textUpper paramBusquedaGACT_CAS tdCent"/>
                            <input type="text" name="txtDescAccionGACT_CAS" id="txtDescAccionGACT_CAS" size="20" readonly="true"/>
                        </td>                        
                        <td align="center">
                            <button type="button" id="btnGenerarPrevioGACT_CAS" name="btnGenerarPrevioGACT_CAS" value="Previo" >Previo</button>
                            <button type="button" id="btnReiniciarPrevioGACT_CAS" name="btnReiniciarPrevioGACT_CAS" value="Limpiar" >Limpiar</button>                            
                        </td>
                    </tr>
                </table>
                <br/>
                <div>
                    <div id="div_Tabla_PrevioCargaTrabajo_GACT_CAS"></div>
                </div>
                <p></p>
                <div>
                    <button type="button" id="btnGenerarGACT_CAS" name="btnGenerarGACT_CAS" value="Generar Archivo Carga de Trabajo " >Generar Archivo </button>
                    <button type="button" id="btnDImprimirGACT_CAS" name="btnDImprimirGACT_CAS"  >Imprimir</button>
                    <button type="button" id="btnCerrarGACT_CAS" name="btnCerrarGACT_CAS" value="Cerrar" onclick="cerrarPestania();">Cerrar</button>
                </div>
                <br/>
                <div id="divTablaResumenCTGACT_CAS">
                    <table id="tbResumenCargaTrabajoGACT_CAS"></table>
                </div>
                <br />
            </div>
            <input type="hidden" id="txtHPeriodoGACT_CAS" name="txtHPeriodoGACT_CAS"/>
            <input type="hidden" id="idNumMuestreoGeneradoGACT_CAS" />
            <input type="hidden" name="id_flujo_GeneraArchivoCargaTrabajoCAS" id="id_flujo_GeneraArchivoCargaTrabajoCAS" value="${flowExecutionUrl}" />
        </div>
    </div>
</div>
<div id="dialog-generarArchivoCargaTrabajo_CAS">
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
        inicializar_cas_generarArchivoCargaTrabajo(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito},objPeriodo,${listaSistemasCAS},'${fechaActual.getFecha()}','${listaAccionesOcurrenciasCAS}',${listaTipoServiceCAS});
    });
</script>