<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<style type="text/css">    
    #calendarioMDNeg_Mac .ui-datepicker {
        width: 40em !important
    }

    .ui-state-active .ui-state-default{   
        background: #CCC !important;
    }
</style>
<div id="divGenerarOficioRespuesta_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloDatSumRUF_Mac">MANTENIMIENTO DE DIAS DE NEGOCIACION </p>
            <hr><div id="mensajeReporte_AS" class="mensaje "><span class="lbinfo">SELECCIONE PROVINCIA Y DISTRITO</span></div>
            <hr>
            <table class="tdIzq w100">
                <tr>
                    <td>(*)PROVINCIA</td>
                    <td><input type="text" id="txtIdProvinciaMDNeg_Mac" name="txtIdProvinciaMDNeg_Mac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                        <input type="text" id="txtDescProvinciaMDNeg_Mac" name="txtDescProvinciaMDNeg_Mac" size="15" readonly="" class="textUpper" />
                    </td>
                    <td>(*)DISTRITO</td>
                    <td>
                        <input type="text" id="txtIdDistritoMDNeg_Mac" name="txtIdDistritoMDNeg_Mac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                        <input type="text" id="txtDescDistritoMDNeg_Mac" name="txtDescDistritoMDNeg_Mac" size="15" readonly=""  class="textUpper"/>
                    </td>
                    <td>(*)LOCALIDAD</td>
                    <td>
                        <input type="text" id="txtIdLocalidadMDNeg_Mac" name="txtIdLocalidadMDNeg_Mac" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2" />
                        <input type="text" id="txtDescLocalidadMDNeg_Mac" name="txtDescLocalidadMDNeg_Mac" size="15" readonly=""  class="textUpper" disabled="disabled"/>
                    </td>
                    <td>
                        <button type="button" id="btnMostrarDiasNegociacionMDNeg_Mac" name="btnMostrarDiasNegociacionMDNeg_Mac"  >BUSCAR</button>
                    </td>
                </tr>

            </table>
            <div id="tabs_Gen_MantDiasNeg_Mac" style="min-height: 200px">
                <ul>
                    <li><a id="t_tabs_1_MDNeg_Mac" href="#tabs-1_MDNeg_Mac">LISTADO DE DIAS</a></li>
                    <li><a id="t_tabs_2_MDNeg_Mac" href="#tabs-2_MDNeg_Mac">AGREGAR/HABILITAR</a></li>
                    <li><a id="t_tabs_3_MDNeg_Mac" href="#tabs-3_MDNeg_Mac">DESHABILITAR</a></li>
                </ul>
                <div id="tabs-1_MDNeg_Mac">                   
                    <table class="tdIzq w88">                        
                        <tr>
                            <td class="tdIzq60">
                                <div class="tdDer" id="calendarioMDNeg_Mac" style="font-size: 30px"></div>
                            </td>                            
                            <td class="tdIzq20">
                                <div id="divNumInsNeg">
                                    <table>
                                        <tr>
                                            <td>Fecha:</td>
                                            <td>
                                                <input id="txtFechaNumInsNegDNeg_Mac" class="txtLabel rstGOR_Mac" type="text" align="left" disabled>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td><input type="radio" id="rbInsNegPorDiaMDNeg_Mac" name="rbInsNegMDNeg_Mac" checked="true"><label for="rbInsNegPorDiaMDNeg_Mac">POR D&Iacute;A</label></td>
                                            <td><input type="radio" id="rbInsNegPorMesMDNeg_Mac" name="rbInsNegMDNeg_Mac"><label for="rbInsNegPorMesMDNeg_Mac">POR MES</label></td>
                                        </tr>
                                        <tr>
                                            <td>N° Negociadores&nbsp</td>
                                            <td><input type="text" id="txtNumNegociadoresMDNeg_Mac" name="txtNumNegociadoresMDNeg_Mac" size="4" maxlength="3"  class="textUpper tdCent" tabindex="2"/></td> 
                                        </tr>
                                        <tr>
                                            <td>N° Inspectores&nbsp</td>
                                            <td><input type="text" id="txtNumInspectoresMDNeg_Mac" name="txtNumInspectoresMDNeg_Mac" size="4" maxlength="3"  class="textUpper tdCent" tabindex="2"/></td>
                                        </tr>
                                        <tr>
                                            <td colspan="2" class="tdCent">
                                                <button type="button" id="btnNumInsNeg" name="btnNumInsNeg">MODIFICAR</button>
                                            </td>
                                        </tr>
                                    </table> 
                                </div>

                            </td>
                        </tr>
                    </table>
                </div>
                <div id="tabs-2_MDNeg_Mac">
                    <form action=""  name="formTab2MDNeg_Mac" method="post" id="formTab2MDNeg_Mac">
                        <table class="tdIzq w100">
                            <tr>
                                <td>
                                    <input type="radio" id="rbTodosDiasAnioMDNeg_Mac" checked  name="rbAgregarDiasNeg"><label for="rbTodosDiasAnioMDNeg_Mac">AGREGAR TODOS LOS D&Iacute;AS DEL A&Ntilde;O</label>                        

                                </td>
                                <td>
                                    <input type="text" id="txtTodosDiasAnioMDNeg_Mac"  class="tdCent habilitarMDNeg_Mac" name="txtTodosDiasAnioMDNeg_Mac" size="5" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                                    <input type="text" id="txtDescTodosDiasAnioMDNeg_Mac"  class="tdIzq deshabilitarMDNeg_Mac" name="txtDescTodosDiasAnioMDNeg_Mac" size="10" readonly/>
                                    <input type="checkbox" id="chkTodosDiasAnioExceptoSabadosMDNeg_Mac" class="deshabilitarMDNeg_Mac" disabled name="chkTodosDiasAnioExceptoSabadosMDNeg_Mac"><label for="chkTodosDiasAnioExceptoSabadosMDNeg_Mac">Excepto S&aacute;bados</label>
                                    <input type="checkbox" id="chkTodosDiasAnioExceptoDomingosMDNeg_Mac"disabled class="deshabilitarMDNeg_Mac"name="chkTodosDiasAnioExceptoDomingosMDNeg_Mac"><label for="chkTodosDiasAnioExceptoDomingosMDNeg_Mac">Excepto Domingos</label>
                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <input type="radio" id="rbTodosDiasMesAnioMDNeg_Mac"   name="rbAgregarDiasNeg"><label for="rbTodosDiasMesAnioMDNeg_Mac">AGREGAR TODOS LOS D&Iacute;AS DEL MES</label>                        
                                </td>
                                <td>
                                    <input type="text" id="txtTodosDiasMesAnioMesMDNeg_Mac"    class="tdCent habilitarMDNeg_Mac" name="txtTodosDiasMesAnioMesMDNeg_Mac" size="5" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                                    <input type="text" id="txtDescTodosDiasMesAnioMesMDNeg_Mac"    class="tdCent habilitarMDNeg_Mac" name="txtDescTodosDiasMesAnioMesMDNeg_Mac" size="10" readonly/>
                                    <input type="text" id="txtTodosDiasMesAnioAnioMDNeg_Mac"  class="tdCent habilitarMDNeg_Mac" name="txtTodosDiasMesAnioAnioMDNeg_Mac" size="5" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                                    <input type="text" id="txtDescTodosDiasMesAnioAnioMDNeg_Mac"  class="tdCent habilitarMDNeg_Mac" name="txtDescTodosDiasMesAnioAnioMDNeg_Mac" size="10" readonly/>
                                    <input type="checkbox" id="chkTodosDiasMesAnioExceptoSabadosMDNeg_Mac" class="habilitarMDNeg_Mac" disabled name="chkTodosDiasMesAnioExceptoSabadosMDNeg_Mac"><label for="chkTodosDiasMesAnioExceptoSabadosMDNeg_Mac">Excepto S&aacute;bados</label>
                                    <input type="checkbox" id="chkTodosDiasMesAnioExceptoDomingosMDNeg_Mac"class="habilitarMDNeg_Mac" disabled name="chkTodosDiasMesAnioExceptoDomingosMDNeg_Mac"><label for="chkTodosDiasMesAnioExceptoDomingosMDNeg_Mac">Excepto Domingos</label>
                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <input type="radio" id="rbTodosDiasDiaAnioMDNeg_Mac"   name="rbAgregarDiasNeg"><label for="rbTodosDiasDiaAnioMDNeg_Mac">AGREGAR D&Iacute;A ESPEC&Iacute;FICO</label>                        
                                </td>
                                <td>
                                    <input type="text" id="txtTodosDiasDiaAnioDiasMDNeg_Mac"  class="tdCent habilitarMDNeg_Mac" name="txtTodosDiasDiaAnioDiasMDNeg_Mac" size="20" readonly/>
                                    <!--                                    <input type="text" id="txtTodosDiasDiaAnioMesMDNeg_Mac"  class="tdCent habilitarMDNeg_Mac" name="txtTodosDiasDiaAnioMesMDNeg_Mac" size="10" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                                                                        <input type="text" id="txtTodosDiasDiaAnioAnioMDNeg_Mac"  class="tdCent habilitarMDNeg_Mac" name="txtTodosDiasDiaAnioAnioMDNeg_Mac" size="10" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')"/>-->
                                </td>
                            </tr>

                        </table>
                    </form>
                </div>
                <div id="tabs-3_MDNeg_Mac">
                    <form action=""  name="formTab3MDNeg_Mac" method="post" id="formTab3MDNeg_Mac">
                        <table class="tdIzq w80">
                            <tr>
                                <td>
                                    <input type="radio" id="rbDeshabilitarDiasMesAnioMDNeg_Mac"  checked name="rbDeshabilitarDiasNeg"><label for="rbDeshabilitarDiasMesAnioMDNeg_Mac">DESHABILITAR D&Iacute;AS ESPEC&Iacute;FICOS</label>                        

                                </td>
                                <td>
                                    <input type="text" id="txtDeshabilitarDiasMesAnioDiasMDNeg_Mac"  class="tdCent deshabilitarMDNeg_Mac" name="txtDeshabilitarDiasMesAnioDiasMDNeg_Mac" size="20" readonly/>
                                    <!--                                    <input type="text" id="txtDeshabilitarDiasMesAnioMesMDNeg_Mac"  class="tdCent deshabilitarMDNeg_Mac" name="txtDeshabilitarDiasMesAnioMesMDNeg_Mac" size="10" maxlength="2" onkeydown="return permiteOnkeyDown(event, 'num')"/>-->
                                    <!--                                <input type="text" id="txtDeshabilitarDiasMesAnioAnioMDNeg_Mac"  class="tdCent deshabilitarMDNeg_Mac" name="txtDeshabilitarDiasMesAnioAnioMDNeg_Mac" size="10" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')"/>-->
                                    <button type="button" id="btnDeshabilitarDiasMesAnioMDNeg_Mac" name="btnDeshabilitarDiasMesAnioMDNeg_Mac"  class="w25" >AGREGAR</button>
                                </td>
                            </tr>
                            <tr class="tdCent">
                                <td></td>
                                <td >

                                    <div id="tablaDeshabilitarDiasMesAnioMDNeg_Mac" class="w100 ">                                            
                                    </div>

                                </td>
                            </tr>
                            <tr>
                                <td>
                                    <input type="radio" id="rbDeshabilitarDiasEspecialAnioMDNeg_Mac"  name="rbDeshabilitarDiasNeg"><label for="rbDeshabilitarDiasEspecialAnioMDNeg_Mac">DESHABILITAR D&Iacute;A ESPECIAL </label>                        
                                </td>
                                <td>
                                    <input type="text" id="txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac"  class="tdCent deshabilitarMDNeg_Mac" name="txtDeshabilitarDiasEspecialAnioDiaMDNeg_Mac" size="5" maxlength="2"/>
                                    <input type="text" id="txtDescDeshabilitarDiasEspecialAnioDiaMDNeg_Mac"  class="tdIzq deshabilitarMDNeg_Mac" name="txtDescDeshabilitarDiasEspecialAnioDiaMDNeg_Mac" size="10" readonly/>
                                    <input type="text" id="txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac"  class="tdCent deshabilitarMDNeg_Mac" name="txtDeshabilitarDiasEspecialAnioAnioMDNeg_Mac" size="10" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')"/>
                                    <input type="text" id="txtDescDeshabilitarDiasEspecialAnioAnioMDNeg_Mac"  class="tdCent habilitarMDNeg_Mac" name="txtDescDeshabilitarDiasEspecialAnioAnioMDNeg_Mac" size="10" readonly/>
                                </td>
                            </tr>
                        </table>
                    </form>
                </div>                
            </div>    
            <div id="">
                <table>
                    <tr>
                        <td>
                            <button id="btnAceptarDiasNegMDNeg_Mac">ACEPTAR</button>
                        </td>
                    </tr>

                </table>

            </div>

        </div>
    </div>
    <div id="dialog_ConfirmarAgregarDiaMDNeg_Mac" >
    </div> 
    <div id="dialog_ConfirmarDeshabilitarDiaMDNeg_Mac" >
    </div> 
    <div id="dialog_ModificarNumInspectoresNegociadoresMDNeg_Mac" >
    </div> 
    <div id="dialog-informacionDiaNEgociacionMDNeg_Mac">
        <table>
            <tr>
                <td>Fecha:</td>
                <td>
                    <input id="txtDlgFechaNegociacion" class="txtLabel rstGOR_Mac" type="text" align="left" disabled>

                </td>
            </tr>
        </table>

    </div>
</div>
<script  type="text/javascript">
    inicializar_mac_mantenimientoDiasNegociacion(${listaProvincias},${usuarioProvincia},${usuarioDistrito},${listaAnio},${listaMes},${listaDiasSemana},'${fechaActual.getFecha()}');    
    $(document).ready(function() {
        after_ready_mac_mantenimientoDiasNegociacion(); 
    });
</script>

