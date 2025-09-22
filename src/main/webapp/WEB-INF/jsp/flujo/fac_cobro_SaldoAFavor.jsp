<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divGenerarProgramaFact">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">COBRO DE RECIBOS PARA SUMINISTROS CON SALDO A FAVOR</p>
            <hr><div class="mensaje"id="mensajeCSAF_Fac"><span  class="lbinfo">B&Uacute;SQUEDA DE CICLOS EN EL PERIODO ACTUAL</span></div><hr>            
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
                                <input type="text" name="txtMesCSAF_Fact" id="txtMesCSAF_Fact" class="w20 tdCent"/>
                                (*)A&Ntilde;O
                                <input type="text" name="txtAnioCSAF_Fact" id="txtAnioCSAF_Fact" class="w20 tdCent"  />                                
                            </td>                           
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td>
                                <input type="text" id="txtIdProvinciaCSAF_Fac" name="txtIdProvinciaCSAF_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaCSAF_Fac" name="txtDescProvinciaCSAF_Fac" style="width: 70%"  readonly="" class="textUpper" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoCSAF_Fac" name="txtIdDistritoCSAF_Fac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoCSAF_Fac" name="txtDescDistritoCSAF_Fac"style="width: 70%"  readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)CICLO</td>
                            <td>
                                <input type="text" id="txtIdCicloCSAF_Fac" name="txtIdCicloCSAF_Fac" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloCSAF_Fac" name="txtDescCicloCSAF_Fac" value="" style="width: 70%" readonly />
                            </td>
                        </tr>
                       
                    </tbody>
                </table>
                <br/>

                <br/>
                <div>
                    <button type="button" id="btnProcesarCSAF_Fac" name="btnProcesarCSAF_Fac"  >PROCESAR</button>
                    
                    <input type="hidden" id="hdd_anioCSAF_Fac" name="hdd_anioCSAF_Fac" />
                    <input type="hidden" id="hdd_mesCSAF_Fac" name="hdd_mesCSAF_Fac" />
                    <input type="hidden" id="hdd_id_provinciaCSAF_Fac" name="hdd_id_provinciaCSAF_Fac" />
                    <input type="hidden" id="hdd_id_distritoCSAF_Fac" name="hdd_id_distritoCSAF_Fac" />
                    <input type="hidden" id="hdd_id_cicloCSAF_Fac" name="hdd_id_cicloCSAF_Fac" />
                </div>
                <input type="hidden" name="txtHPeriodoCSAF_Fact" id="txtHPeriodoCSAF_Fact"/>
                <input type="hidden" name="txt_id_estado_CSAF_Fact" id="txt_id_estado_CSAF_Fact"/>
                <br/>
                <br/>
                <br/>
                <div id="id_avance_CSAF_Fac" class="w75"></div>
                <div id="id_valor_avance_CSAF_Fac"><strong>59 % DEL PROCESO COMPLETADO</strong></div>
            </div>
        </div>

    </div>
</div>
<style>
    .ui-progressbar .ui-progressbar-value { background-image: url(resources/imagenes/progress_bar.gif); }
</style>

<div id="dialog-procesar_CSAF_Fac"></div>

<script type="text/javascript">
    $(document).ready(function(){
        $( "#id_avance_CSAF_Fac" ).progressbar({value: 0});
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        }; 
        asignarComponentesCSAF_Fac();
        inicializar_fac_cobro_SaldoAFavor(${listaProvincias},${usuarioProvincia},${usuarioDistrito},objPeriodo);
    });     
</script>
