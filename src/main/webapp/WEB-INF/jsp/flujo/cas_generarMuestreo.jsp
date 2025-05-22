<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="div_generarMuestreo_CAS">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR MUESTREO</p>
            <div align="center">
                <div>
                    <input type="radio" id="rdoRepartoRecibosGM_CAS" name="rdoGM_CAS" checked="true"/><label for="rdoRepartoRecibosGM_CAS" >REPARTO RECIBOS</label>
                    <input type="radio" id="rdoTomaLecturasGM_CAS" name="rdoGM_CAS" /><label for="rdoTomaLecturasGM_CAS" >TOMA LECTURAS</label>                
                </div>
                <hr><div class="mensaje"><div align="center" id="mensa1GM_CAS" class="lbinfo"><span class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div></div><hr>
                <table class="tdCent" width="98%">
                    <tr>
                        <th class="tdCent">(*)PERIODO :</th>
                        <th class="tdCent">(*)PROVINCIA :</th>
                        <th class="tdCent">(*)DISTRITO :</th>                                    
                        <th class="tdCent">(*)CICLO :</th>
                        <th class="tdCent"></th>
                    </tr>
                    <tr>                    
                        <td width="140">
                            MES
                            <input type="text" class="paramBusquedaGM_CAS" id="txtMesGM_CAS" name="txtMesGM_CAS" maxlength="3" size="1" />
                            A&Ntilde;O
                            <input type="text" class="paramBusquedaGM_CAS" id="txtAnioGM_CAS" name="txtAnioGM_CAS" maxlength="4" size="4"/>
                        </td>
                        <td width="120"><input type="text" id="txtIdProvinciaGM_CAS" name="txtIdProvinciaGM_CAS" size="2" maxlength="1"  class="textUpper tdCent paramBusquedaGM_CAS" tabindex="1"/>
                            <input type="text" id="txtDescProvinciaGM_CAS" name="txtDescProvinciaGM_CAS" size="10"  readonly class="textUpper" />
                        </td>
                        <td width="130">
                            <input type="text" id="txtIdDistritoGM_CAS" name="txtIdDistritoGM_CAS" size="2" maxlength="1"  class="textUpper tdCent paramBusquedaGM_CAS" tabindex="2"/>
                            <input type="text" id="txtDescDistritoGM_CAS" name="txtDescDistritoGM_CAS" size="12"  readonly  class="textUpper"/>
                        </td>
                        <td width="130" align="center">
                            <input type="text" id="txtIdCicloGM_CAS" name="txtIdCicloGM_CAS" size="2" class="tdCent paramBusquedaGM_CAS" value="" tabindex="3"/>
                            <input type="text" id="txtDescCicloGM_CAS" name="txtDescCicloGM_CAS" value="" size="12"  readonly />
                        </td>               
                        <td>
                            <button type="button" id="btnGenerarPrevioGM_CAS" name="btnGenerarPrevioGM_CAS" value="Previo" >Previo</button>
                            <button type="button" id="btnReiniciarPrevioGM_CAS" name="btnReiniciarPrevioGM_CAS" value="Limpiar" >Limpiar</button>                            
                        </td>
                    </tr>
                </table>
                
                <br/>
                <br/>
                <div>
                    <div id="div_Tabla_PrevioMuestreo_GM_CAS"></div>
                </div>
                <p></p>
                <div>
                    <button type="button" id="btnGenerarGM_CAS" name="btnGenerarGM_CAS" value="Generar Muestreo " >Generar Muestreo </button>
                    <button type="button" id="btnDescargarGM_CAS" name="btnDescargarGM_CAS" value="Descargar Muestreo " >Descargar Muestreo </button>
                    <button type="button" id="btnCerrarGM_CAS" name="btnCerrarGM_CAS" value="Cerrar" onclick="cerrarPestania();">Cerrar</button>
                </div>
            </div>
            <br />
        </div>
        <input type="hidden" id="txtHPeriodoGM_CAS" name="txtHPeriodoGM_CAS"/>
        <input type="hidden" id="idNumMuestreoGeneradoGM_CAS" />
        <input type="hidden" name="id_flujo_GeneraMuestreoCAS" id="id_flujo_GeneraMuestreoCAS" value="${flowExecutionUrl}" />
    </div>
</div>

<div id="dialog-generarMuestreo_CAS">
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
        inicializar_cas_generarMuestreo(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito},objPeriodo );
    });
</script>