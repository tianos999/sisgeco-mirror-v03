<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divGenerarProgramaFact">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CARGAR DESABASTECIMIENTOS</p>
            <hr><div class="mensaje"id="mensajeCD_FAC"><span  class="lbinfo">SELECCION EL PERIODO Y LA PROVINCIA</span></div><hr>            
            <div align="center" class="w90">                
                <table class="w50" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w30"/><th class="w70"/>
                        </tr>
                    </thead>
                    <tbody>
<!--                        <tr>
                            <td>ESPECIFICAR DISTRITO</td>
                            <td>                                
                                <input type="checkbox" name="chkEspecifcarDistrito_FAC" id="chkEspecifcarDistrito_FAC"/>                                
                            </td>                           
                        </tr>
                        <tr>
                            <td>FORMA DESCUENTO</td>
                            <td>                                
                                <input type="checkbox" name="chkDescuentoPorPorcentaje_FAC" id="chkDescuentoPorPorcentaje_FAC" checked="true"/>                                
                                <label for id="chkDescuentoPorPorcentaje_FAC">PORCENTAJE</label>
                                <input type="checkbox" name="chkDescuentoPorVolumen_FAC" id="chkDescuentoPorVolumen_FAC" />                                
                                <label for id="chkDescuentoPorVolumen_FAC">VOLUMEN</label>
                            </td>                           
                        </tr>-->
                        <tr>
                            <td>(*)PERIODO</td>
                            <td>
                                (*)MES
                                <input type="text" name="txtMesCD_FAC" id="txtMesCD_FAC" class="w20 tdCent"/>
                                (*)A&Ntilde;O
                                <input type="text" name="txtAnioCD_FAC" id="txtAnioCD_FAC" class="w20 tdCent"  />                                
                            </td>                           
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td>
                                <input type="text" id="txtIdProvinciaCD_FAC" name="txtIdProvinciaCD_FAC" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaCD_FAC" name="txtDescProvinciaCD_FAC" style="width: 70%"  readonly="" class="textUpper" />
                            </td>
                        </tr>
                        <tr hidden="">
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoCD_FAC" name="txtIdDistritoCD_FAC" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoCD_FAC" name="txtDescDistritoCD_FAC"style="width: 70%"  readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <tr hidden="">
                            <td>(*)CICLO</td>
                            <td>
                                <input type="text" id="txtIdCicloCD_FAC" name="txtIdCicloCD_FAC" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloCD_FAC" name="txtDescCicloCD_FAC" value="" style="width: 70%" readonly />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)ARCHIVO</td>
                            <td>
                                <input type="file" id="archivoCD_FAC" accept=".xls, .xlsx"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;                                
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnCargarDesabastecimientosCD_FAC" class="">CARGAR</button>
                    <button type="button" id="btnEliminarDesabastecimientosCD_FAC" class="">ELIMINAR</button>
                    <input type="hidden" id="hdd_anioDesabastecimientosCD_FAC" name="hdd_anioDesabastecimientosCD_FAC" />
                    <input type="hidden" id="hdd_mesDesabastecimientosCD_FAC" name="hdd_mesDesabastecimientosCD_FAC" />
                </div>
                <br>
                <div id="divTbsuministrosCD_FAC" hidden="">
                    <table id='tbSuministrosCD_FAC'></table><div id='pTbSuministrosCD_FAC'></div>
                <div>
                <br>
            </div>
        </div>

    </div>
</div>
<div id="dialog-cargar-desabastecimientos_CD_FAC"></div>
<div id="dialog-eliminar-desabastecimientos_CD_FAC"></div>

<script type="text/javascript">
    $(document).ready(function(){
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        }; 
        inicializar_fac_cargar_desabastecimientos(${listaProvincias},${usuarioProvincia},${usuarioDistrito},objPeriodo);
    });     
</script>
