<%-- 
    Document   : fac_prefacturacion
    Created on : 17/12/2015, 11:35:37 AM
    Author     : jacostap
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divGenerarProgramaPreFact">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PROCESO DE PREFACTURACI&Oacute;N</p>
            <hr><div class="mensaje"id="mensajeOnlyPre_Fac"><span  class="lbinfo">B&Uacute;SQUEDA DE CICLOS EN EL PERIODO ACTUAL</span></div><hr>            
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
                                <input type="text" name="txtMesOnlyPre_Fact" id="txtMesOnlyPre_Fact" class="w20 tdCent"/>
                                (*)A&Ntilde;O
                                <input type="text" name="txtAnioOnlyPre_Fact" id="txtAnioOnlyPre_Fact" class="w20 tdCent"  />                                
                            </td>                           
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td>
                                <input type="text" id="txtIdProvinciaOnlyPre_Fac" name="txtIdProvinciaOnlyPre_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaOnlyPre_Fac" name="txtDescProvinciaOnlyPre_Fac" style="width: 70%"  readonly="" class="textUpper" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoOnlyPre_Fac" name="txtIdDistritoOnlyPre_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoOnlyPre_Fac" name="txtDescDistritoOnlyPre_Fac"style="width: 70%"  readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)CICLO</td>
                            <td>
                                <input type="text" id="txtIdCicloOnlyPre_Fac" name="txtIdCicloOnlyPre_Fac" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloOnlyPre_Fac" name="txtDescCicloOnlyPre_Fac" value="" style="width: 70%" readonly />
                            </td>
                        </tr>
                        <tr>
                            <td colspan="2" class="ocultarCheckOnlyPre_Fac">
                                <input type="checkbox" name="isPrefacturacion_OnlyPre_Fac" id="isPrefacturacion_OnlyPre_Fac" />
                                <label for="isPrefacturacion_OnlyPre_Fac">FACTURAR SIN REALIZAR PRE-FACTURACI&Oacute;N</label>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>

                <br/>
                <div>
                    <button type="button" id="btnPreFacturarOnlyPre_Fac" name="btnPreFacturarOnlyPre_Fac"  >PRE-FACTURAR</button>
                    <button type="button" id="btnEliminarOnlyPre_Fac" name="btnEliminarOnlyPre_Fac"  >ELIMINAR PREFACTURACI&Oacute;N</button>
                    
                    <input type="hidden" id="hdd_anioOnlyPre_Fac" name="hdd_anioOnlyPre_Fac" />
                    <input type="hidden" id="hdd_mesOnlyPre_Fac" name="hdd_mesOnlyPre_Fac" />
                    <input type="hidden" id="hdd_id_provinciaOnlyPre_Fac" name="hdd_id_provinciaOnlyPre_Fac" />
                    <input type="hidden" id="hdd_id_distritoOnlyPre_Fac" name="hdd_id_distritoOnlyPre_Fac" />
                    <input type="hidden" id="hdd_id_cicloOnlyPre_Fac" name="hdd_id_cicloOnlyPre_Fac" />
                </div>
                <input type="hidden" name="txtHPeriodoOnlyPre_Fact" id="txtHPeriodoOnlyPre_Fact"/>
                <input type="hidden" name="txt_id_estado_OnlyPre_Fact" id="txt_id_estado_OnlyPre_Fact"/>
                <br/>
                <br/>
                <br/>
                <div id="id_avance_OnlyPre_Fac" class="w75"></div>
                <div id="id_valor_avance_OnlyPre_Fac"><strong>59 % DEL PROCESO COMPLETADO</strong></div>
                <div id="idListaConceptosSinAsientoOnlyPre_Fac"></div>
            </div>
        </div>

    </div>
</div>
<style>
    .ui-progressbar .ui-progressbar-value { background-image: url(resources/imagenes/progress_bar.gif); }
</style>
<div id="dialog-generar_prefacturacion_OnlyPre_Fac"></div>
<div id="dialog-eliminar_OnlyPre_Fac"></div>

<script type="text/javascript">
    $(document).ready(function(){
        $( "#id_avance_OnlyPre_Fac" ).progressbar({value: 0});
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        }; 
        asignarComponentesOnlyPre_Fac();
        inicializar_fac_prefacturacion(${listaProvincias},${usuarioProvincia},${usuarioDistrito},objPeriodo);
    });     
</script>
