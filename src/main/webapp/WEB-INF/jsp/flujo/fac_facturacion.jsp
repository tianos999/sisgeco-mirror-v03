<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divGenerarProgramaFact">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PROCESO DE FACTURACI&Oacute;N</p>
            <hr><div class="mensaje"id="mensajePre_Fac"><span  class="lbinfo">B&Uacute;SQUEDA DE CICLOS EN EL PERIODO ACTUAL</span></div><hr>            
            <div align="center" class="w90">                
                <table class="w50" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w30"/><th class="w70"/>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>(*)PERIODO</td>
                            <td>
                                (*)MES
                                <input type="text" name="txtMesPre_Fact" id="txtMesPre_Fact" class="w20 tdCent"/>
                                (*)A&Ntilde;O
                                <input type="text" name="txtAnioPre_Fact" id="txtAnioPre_Fact" class="w20 tdCent"  />                                
                            </td>                           
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td>
                                <input type="text" id="txtIdProvinciaPre_Fac" name="txtIdProvinciaPre_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaPre_Fac" name="txtDescProvinciaPre_Fac" style="width: 70%"  readonly="" class="textUpper" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoPre_Fac" name="txtIdDistritoPre_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoPre_Fac" name="txtDescDistritoPre_Fac"style="width: 70%"  readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)CICLO</td>
                            <td>
                                <input type="text" id="txtIdCicloPre_Fac" name="txtIdCicloPre_Fac" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloPre_Fac" name="txtDescCicloPre_Fac" value="" style="width: 70%" readonly />
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2">
                                <input type="checkbox" name="isPrefacturacion_Pre_Fac" id="isPrefacturacion_Pre_Fac" />
                                <label for="isPrefacturacion_Pre_Fac">FACTURAR SIN REALIZAR PRE-FACTURACI&Oacute;N</label>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>

                <br/>
                <div>
                    <button type="button" id="btnPreFacturarPre_Fac" name="btnPreFacturarPre_Fac"  >PRE-FACTURAR</button>
                    <button type="button" id="btnEliminarPre_Fac" name="btnEliminarPre_Fac"  >ELIMINAR PREFACTURACI&Oacute;N</button>
                    <button type="button" id="btnReporteAsientosGeneradosPre_Fac" name="btnReporteAsientosGeneradosPre_Fac"  >REPORTE ASIENTOS CONTABLES</button>
                    
                    <input type="hidden" id="hdd_anioPre_Fac" name="hdd_anioPre_Fac" />
                    <input type="hidden" id="hdd_mesPre_Fac" name="hdd_mesPre_Fac" />
                    <input type="hidden" id="hdd_id_provinciaPre_Fac" name="hdd_id_provinciaPre_Fac" />
                    <input type="hidden" id="hdd_id_distritoPre_Fac" name="hdd_id_distritoPre_Fac" />
                    <input type="hidden" id="hdd_id_cicloPre_Fac" name="hdd_id_cicloPre_Fac" />
                </div>
                <input type="hidden" name="txtHPeriodoPre_Fact" id="txtHPeriodoPre_Fact"/>
                <input type="hidden" name="txt_id_estado_Pre_Fact" id="txt_id_estado_Pre_Fact"/>
                <br/>
                <br/>
                <br/>
                <div id="id_avance_Pre_Fac" class="w75"></div>
                <div id="id_valor_avance_Pre_Fac"><strong>59 % DEL PROCESO COMPLETADO</strong></div>
                <div id="idListaConceptosSinAsientoPre_Fac"></div>
            </div>
        </div>

    </div>
</div>
<style>
    .ui-progressbar .ui-progressbar-value { background-image: url(resources/imagenes/progress_bar.gif); }
</style>
<div id="dialog-generar_prefacturacion_Pre_Fac"></div>
<div id="dialog-eliminar_Pre_Fac"></div>
<div id="dialog-facturar_Pre_Fac"></div>

<script type="text/javascript">
    $(document).ready(function(){
        $( "#id_avance_Pre_Fac" ).progressbar({value: 0});
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        }; 
        asignarComponentesPre_Fac();
        inicializar_fac_facturacion(${listaProvincias},${usuarioProvincia},${usuarioDistrito},objPeriodo);
    });     
</script>
