<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divLevantarImpedimentosMasivo_Cas">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">LEVANTAR IMPEDIMENTOS MASIVO</p>
            <hr><div class="mensaje"id="mensajeISM_Cas"><span  class="lbinfo">SELECCION EL PERIODO Y LA PROVINCIA</span></div><hr>            
            <div align="center" class="w90">                
                <table class="w50" cellspacing="5">
                    <thead>
                        <tr>
                            <th class="w30"/><th class="w70"/>
                        </tr>
                    </thead>
                    <tbody>
<!--                        <tr>
                            <td>(*)PERIODO</td>
                            <td>
                                (*)MES
                                <input type="text" name="txtMesISM_Cas" id="txtMesISM_Cas" class="w20 tdCent"/>
                                (*)A&Ntilde;O
                                <input type="text" name="txtAnioISM_Cas" id="txtAnioISM_Cas" class="w20 tdCent"  />                                
                            </td>                           
                        </tr>-->
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td>
                                <input type="text" id="txtIdProvinciaISM_Cas" name="txtIdProvinciaISM_Cas" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaISM_Cas" name="txtDescProvinciaISM_Cas" style="width: 70%"  readonly="" class="textUpper" />
                            </td>
                        </tr>
                        <tr hidden="">
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoISM_Cas" name="txtIdDistritoISM_Cas" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoISM_Cas" name="txtDescDistritoISM_Cas"style="width: 70%"  readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)ARCHIVO</td>
                            <td>
                                <input type="file" id="archivoISM_Cas" accept=".xls, .xlsx"/>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;                                
                            </td>
                        </tr>
                    </tbody>
                </table>
                <br/>
                <div>
                    <button type="button" id="btnLevantarImpedimentosISM_Cas" class="clsBtnISM_Cas">LEVANTAR IMPEDIMENTOS</button>                    
                    <input type="hidden" id="hdd_anioDesabastecimientosISM_Cas" name="hdd_anioDesabastecimientosISM_Cas" />
                    <input type="hidden" id="hdd_mesDesabastecimientosISM_Cas" name="hdd_mesDesabastecimientosISM_Cas" />
                </div>
                <br>
                <div id="divTbsuministrosISM_Cas" hidden="">
                    <table id='tbSuministrosISM_Cas'></table><div id='pTbSuministrosISM_Cas'></div>
                <div>
                <br>
            </div>
        </div>

    </div>
</div>
<div id="dialog-levantar-impedimentos_ISM_Cas"></div>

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
        inicializar_cas_impedimentoSuministroMasivo(${listaProvincias},${usuarioProvincia},${usuarioDistrito},objPeriodo);
    });     
</script>
