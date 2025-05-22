<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>   
<div>
    <div class="toggler">        
        <form action="generarEstadisticos.htm"  name="formEstadisticos" method="post" id="formEstadisticos">
            <div id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">Estad&iacute;sticos</p>
                <div align="center" >
                    <table id="list48Estadisticos" ></table>
                    <div id="plist48Estadisticos"></div>
                </div>
                <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del Estad&iacute;stico</p>
                <div  class="mensaje" id="msjEstadisticos"> <span class="lbFracaso"></span> </div>
                <div id="divOpcionesTipoBusquedaEst" class="divEstadisticos w90 tdIzq" >
                    <table align="center" cellspacing="5">
                        <tr>
                            <td id="item01_TipoBusquedaEst" class="divEstadisticos itemBusquedaEst">
                                <input type="radio" name="miRadioTipoBusquedaEst" id="rbtRadioTodaEmpresaEst" checked onclick="cargar_div_tipoBusqueda_Est('1');"/>
                                <label for="rbtRadioTodaEmpresaEst" onclick="cargar_div_tipoBusqueda_Est('1');"> EMPRESA </label>
                            </td>
                            <td id="item02_TipoBusquedaEst" class="divEstadisticos itemBusquedaEst">
                                <input type="radio" name="miRadioTipoBusquedaEst" id="rbtRadioZonalEst" onclick="cargar_div_tipoBusqueda_Est('2');"/>
                                <label for="rbtRadioZonalEst" onclick="cargar_div_tipoBusqueda_Est('2');"> ZONAL</label>
                            </td>
                            <td id="item03_TipoBusquedaEst" class="divEstadisticos itemBusquedaEst">
                                <input type="radio" name="miRadioTipoBusquedaEst" id="rbtRadioLocalidadEst"onclick="cargar_div_tipoBusqueda_Est('3');" /> 
                                <label for="rbtRadioLocalidadEst" onclick="cargar_div_tipoBusqueda_Est('3');"> LOCALIDAD</label>
                            </td>
                            <td id="item04_TipoBusquedaEst" class="divEstadisticos itemBusquedaEst">
                                <input type="radio" name="miRadioTipoBusquedaEst" id="rbtRadioProvinciaEst"onclick="cargar_div_tipoBusqueda_Est('4');" /> 
                                <label for="rbtRadioProvinciaEst" onclick="cargar_div_tipoBusqueda_Est('4');"> PROVINCIA</label>
                            </td>
                        </tr>
                    </table>
                    <input type="text" class="hidden" id="txtTipoBusquedaEst" name="txtTipoBusquedaEst" hidden>
                </div>
                <div id="divEstadisticosTipoBusqueda" class="divEstadisticos w90 tdCent">
                    <table width="95%">
                        <tr>
                            <td> 
                                <div id="divZonalEst"  class="divEstadisticos  divTipoBusquedaLugarEst inLineBlock"><span align="center">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)ZONAL </span><br/>
                                    <input type="text"  id="txtIdZonalEstadisticos" name="txtIdZonalEstadisticos" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescZonalEstadistico" name="txtDescZonalEstadistico" readonly />
                                </div>  
                                <div id="divProvinciaEst"  class="divEstadisticos  divTipoBusquedaLugarEst inLineBlock"><span align="center">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaEstadisticos" name="txtIdProvinciaEstadisticos" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescProvinciaEstadisticos" name="txtDescProvinciaEstadisticos" size="15" readonly />
                                </div>
                                <div id="divDistritoEst"  class="divEstadisticos  divTipoBusquedaLugarEst inLineBlock"><span align="center">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DISTRITO </span><br/>
                                    <input type="text"  id="txtIdDistritoEstadisticos" name="txtIdDistritoEstadisticos" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescDistritoEstadisticos" name="txtDescDistritoEstadisticos" size="15"  readonly/>
                                </div>  
                                <div id="divLocalidadEst"  class="divEstadisticos  divTipoBusquedaLugarEst inLineBlock"><span align="center">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)LOCALIDAD </span><br/>
                                    <input type="text"  id="txtIdLocalidadEstadisticos" name="txtIdLocalidadEstadisticos" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescLocalidadEstadistico" name="txtDescLocalidadEstadistico" readonly />
                                </div>  
                            </td>
                        </tr>                       
                    </table>
                </div>
                <div id="divEstadisticosTipoNotaMesAnio" class="divEstadisticos  w95 tdCent inLineBlock" cellspacing="5">
                    <table width="95%">
                        <tr>
                            <td>
                                <div id="divTipoNotaEst" class="tdDer divEstadisticos w40 floatleft inLineBlock">
                                    (*)TIPO NOTA
                                    <input type="text"  id="txtIdTipoNotaEstadisticos" name="txtIdTipoNotaEstadisticos" size="2" class="tdCent"/>
                                    <input type="text"  id="txtDescTipoNotaEstadistico" name="txtDescTipoNotaEstadistico" size="17" readonly /> 
                                </div>
<!--                            </td>
                            <td>-->
                                <div id="divSectorOperacionalEst" class="tdCent divEstadisticos w40 floatleft inLineBlock">
                                    <label for="txtIdSectOperGerEst">(*)SECT OPERAC</label>
                                    <input type="text" id="txtIdSectOperGerEst" name="txtIdSectOperGerEst" size="2" class="tdCent"/>
                                    <input type="text" id="txtDescSectOperEst" name="txtDescSectOperEst" size="17" readonly />
                                </div>
<!--                            </td>
                            <td>-->
                                <div id="divMesAnioEst" class="tdCent divEstadisticos w55 inLineBlock">
                                    (*)MES
                                    <input id="txtIdMesEstadisticos" type="text" name="txtIdMesEstadisticos" class="w10 textUpper tdCent" >
                                    <input id="txtDescMesEstadisticos" type="text" name="txtDescMesEstadisticos" class="w25 textUpper" readonly>&ensp;&ensp;
                                    (*)AÑO
                                    <input id="txtIdAnioEstadisticos" type="text" name="txtIdAnioEstadisticos" class="w10 textUpper tdCent" >
                                    <input id="txtDescAnioEstadisticos" type="text" name="txtDescAnioEstadisticos" class="w25 textUpper " readonly>                                        
                                </div>
                            </td>                            
                        </tr>                       
                    </table>
                </div>
                <div id="divSoloAgua" class="divEstadisticos">
                    <input type="checkbox" id="chkSoloAguaEst_Ger" name="chkSoloAguaEst_Ger" value="0" /><label for="chkSoloAguaEst_Ger">Mostrar importes sólo concepto Agua</label>
                </div>
                <div id="divEstadisticosExcel" class="divEstadisticos">
                    <input type="checkbox" id="chkExcelEst_Ger" name="chkExcelEst_Ger" value="0" /><label for="chkExcelEst_Ger">Exportar en excel</label>
                </div>
                <div align="center">
                    <table width="85%" >
                        <tr>
                            <td align="right" >
                                <button type="button" id="btnGenerarEstadisticos" align="right" name="btnGenerarEstadisticos"  disabled onclick="return generarEstadisticos();" >GENERAR REPORTE</button>
                            </td>
                        </tr>
                    </table>
                </div>
            </div>
        </form>
    </div>
</div>
<script type="text/javascript">
    var listaProvincias = ${listaProvinciasGenCarg};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var listatiponotass=${listaTipoNotaCreditoDebito};
    $(document).ready(function () {
        after_ready_estadisticos(${listaAnio},${listaMes}, '${usuarioZonal}',${listaTipoBusquedaEmpresarial},${listaTipoNotaCreditoDebito},${listaZonales},${listaLocalidad});
    });

</script>
