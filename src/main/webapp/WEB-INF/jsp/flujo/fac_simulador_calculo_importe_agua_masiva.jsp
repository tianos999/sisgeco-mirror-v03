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
            <p class="titulo1 ui-widget-header ui-corner-all">SIMULACI&Oacute;N DE CALCULO DE IMPORTES MASIVOS</p>
            <hr><div class="mensaje"id="mensajeSCIM_Fac"><span  class="lbinfo">COMPLETE DATOS DE LA SIMULACI&Oacute;N</span></div><hr>            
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
                                <input type="text" name="txtMesSCIM_Fact" id="txtMesSCIM_Fact" class="w20 tdCent"/>
                                (*)A&Ntilde;O
                                <input type="text" name="txtAnioSCIM_Fact" id="txtAnioSCIM_Fact" class="w20 tdCent"  />                                
                            </td>                           
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td>
                                <input type="text" id="txtIdProvinciaSCIM_Fac" name="txtIdProvinciaSCIM_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaSCIM_Fac" name="txtDescProvinciaSCIM_Fac" style="width: 70%"  readonly="" class="textUpper" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoSCIM_Fac" name="txtIdDistritoSCIM_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoSCIM_Fac" name="txtDescDistritoSCIM_Fac"style="width: 70%"  readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <!--
                        <tr>
                            <td>(*)CICLO</td>
                            <td>
                                <input type="text" id="txtIdCicloSCIM_Fac" name="txtIdCicloSCIM_Fac" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloSCIM_Fac" name="txtDescCicloSCIM_Fac" value="" style="width: 70%" readonly />
                            </td>
                        </tr> -->
                        <tr>
                            <td colspan="2" class="ocultarCheckSCIM_Fac">
                                <input type="checkbox" name="isPrefacturacion_SCIM_Fac" id="isPrefacturacion_SCIM_Fac" />
                                <label for="isPrefacturacion_SCIM_Fac">FACTURAR SIN REALIZAR PRE-FACTURACI&Oacute;N</label>                                
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>

                <br/>
                <div>
                    <button type="button" id="btnNuevoSCIM_Fac" name="btnNuevoSCIM_Fac"  >NUEVO</button>
                    <button type="button" id="btnPreFacturarSCIM_Fac" name="btnPreFacturarSCIM_Fac"  >SIMULAR</button>
                    <button type="button" id="btnImprimirSCIM_Fac" name="btnImprimirSCIM_Fac"  >IMPRIMIR</button>
                    <input type="hidden" id="hdd_anioSCIM_Fac" name="hdd_anioSCIM_Fac" />
                    <input type="hidden" id="hdd_mesSCIM_Fac" name="hdd_mesSCIM_Fac" />
                    <input type="hidden" id="hdd_id_provinciaSCIM_Fac" name="hdd_id_provinciaSCIM_Fac" />
                    <input type="hidden" id="hdd_id_distritoSCIM_Fac" name="hdd_id_distritoSCIM_Fac" />
                    <input type="hidden" id="hdd_id_cicloSCIM_Fac" name="hdd_id_cicloSCIM_Fac" />
                </div>
                <input type="hidden" name="txtHPeriodoSCIM_Fact" id="txtHPeriodoSCIM_Fact"/>
                <input type="hidden" name="txt_id_estado_SCIM_Fact" id="txt_id_estado_SCIM_Fact"/>
                <br/>
                <br/>
                <br/>
                <div id="id_avance_SCIM_Fac" class="w75"></div>
                <div id="id_valor_avance_SCIM_Fac"><strong>0 % DEL PROCESO COMPLETADO</strong></div>
                <div id="idListaConceptosSinAsientoSCIM_Fac"></div>
            </div>
        </div>

    </div>
</div>
<style>
    .ui-progressbar .ui-progressbar-value { background-image: url(resources/imagenes/progress_bar.gif); }
</style>
<div id="dialog-generar_prefacturacion_SCIM_Fac"></div>
<div id="dialog-eliminar_SCIM_Fac"></div>

<script type="text/javascript">
    $(document).ready(function(){
        $( "#id_avance_SCIM_Fac" ).progressbar({value: 0});
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        }; 
        asignarComponentesSCIM_Fac();
        inicializar_fac_simulacion(${listaProvincias},${usuarioProvincia},${usuarioDistrito},objPeriodo);
    });     
</script>
