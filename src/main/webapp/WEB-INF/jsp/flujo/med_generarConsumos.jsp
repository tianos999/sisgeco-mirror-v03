<%-- 
    Document   : med_levantarCriticas
    Created on : 08/09/2011, 05:38:21 PM
    Author     : pablojesus
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"  %>
<!DOCTYPE html>
<div id="divPadreLC_Med">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERACI&Oacute;N DE CONSUMOS </p>

            <hr/>
            <div id="mensajeGC_Med" class="mensaje">
                <span class="lbinfo">INGRESE LOS PAR&Aacute;METROS PARA LA GENERACI&Oacute;N</span>
            </div>
            <hr/>
            <div class="w35">
                <table class="w100 center" cellspacing="5">
                    <thead>
                        <tr>                        
                            <th width="30%"></th>
                            <th width="70%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>
                                (*)PERIODO
                            </td>
                            <td>
                                MES
                                <input type="text" id="txtMesGC_Med" name="txtMesGC_Med" maxlength="3" size="3" class="tdCent" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioGC_Med" name="txtAnioGC_Med" maxlength="4" size="4" class="tdCent"/>
                            </td>
                        </tr>
                        <tr >
                            <td>
                                (*)PROVINCIA   
                            </td>                        
                            <td >                            
                                <input type="text" id="txtIdProvinciaGC_Med" name="txtIdProvinciaGC_Med"  maxlength="3"  class="w20 textUpper tdCent"/>
                                <input type="text" id="txtDescProvinciaGC_Med" name="txtDescProvinciaGC_Med"  maxlength="8" readonly class="w70 textUpper" />
                            </td>    
                        </tr> 
                        <tr>                        
                            <td>
                                (*)DISTRITO
                            </td>
                            <td >                            
                                <input type="text" id="txtIdDistritoGC_Med" name="txtIdDistritoGC_Med" maxlength="3"  class="w20 textUpper tdCent"/>
                                <input type="text" id="txtDescDistritoGC_Med" name="txtDescDistritoGC_Med" maxlength="10" readonly  class="w70 textUpper"/>
                            </td>    
                        </tr>     
                        <tr>                        
                            <td>
                                (*)CICLO
                            </td>
                            <td >                            
                                <input type="text" id="txtIdCicloGC_Med" name="txtIdCicloGC_Med" maxlength="3"  class="w20 textUpper tdCent"/>
                                <input type="text" id="txtDescCicloGC_Med" name="txtDescCicloGC_Med" maxlength="3"  class="w70 textUpper" readonly/>
                            </td>
                        </tr>
                    </tbody>
                </table>                
            </div>
            <br/>
            <div>
                <button type="button" id="btnProcesarGC_Med" class="tdDer" name="btnProcesarGC_Med" >PROCESAR</button>
                <input type="hidden" id="hdd_anio_GC_Med" name="hdd_anio_GC_Med" />
                <input type="hidden" id="hdd_mes_GC_Med" name="hdd_mes_GC_Med" />
                <input type="hidden" id="hdd_id_provincia_GC_Med" name="hdd_id_provincia_GC_Med" />
                <input type="hidden" id="hdd_id_distrito_GC_Med" name="hdd_id_distrito_GC_Med" />
                <input type="hidden" id="hdd_id_ciclo_GC_Med" name="hdd_id_ciclo_GC_Med" />
            </div>
            <br/>
            <br/>
            <br/>
            
                <div id="id_avance_GC_Med" class="w75"></div>
                <div id="id_valor_avance_GC_Med"><strong>59 % DEL PROCESO COMPLETADO</strong></div>
            
            
            <br/>
            
            
        </div>
        <input type="hidden" name="idFlujoGC_Med" id="idFlujoGC_Med" value="${flowExecutionUrl}" />        
        <input type="hidden" name="txtHPeriodoGC_Med" id="txtHPeriodoGC_Med" />        
    </div> 
</div>
<div  id="dialog-ConfirmaGC_Med" title="Lista de Suministros-Consumos">
    <div id="id_div_Tabla_GenerarConsumos_Med" align='center'></div>
</div>
<style>
	.ui-progressbar .ui-progressbar-value { background-image: url(resources/imagenes/progress_bar.gif); }
	</style>
<script type="text/javascript">
    $(document).ready(function(){
        $( "#id_avance_GC_Med" ).progressbar({value: 0});
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };                
        inicializar_med_generarConsumos(${listaProvincias},${usuarioProvincia},${usuarioDistrito}, objPeriodo,eval("${isAbiertoPeriodoActual}"));
        
    });
</script>