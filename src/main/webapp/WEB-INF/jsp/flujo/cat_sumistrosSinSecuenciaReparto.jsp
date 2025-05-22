<%-- 
    Document   : cat_sumistrosSinSecuenciaReparto
    Created on : 2/05/2016, 04:45:18 PM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">SUMINISTROS SIN SECUENCIA DE REPARTO</p>
            <hr>
            <div align="center" id="mensajeReporteSSR_CAT" class="mensaje lbinfo">COMPLETAR DATOS OBLIGATORIOS</div>
            <hr>
                <table class="w70" align="right" >
                    <thead><tr><th class="w5"></th><th class="w30"></th><th class="w5"></th><th class="w30"></th></tr></thead>

                    <tbody>
                        <tr>
                            <td>(*)PROVINCIA</td>
                            <td><input type="text" id="txtIdProvinciaSSR_CAT" name="txtIdProvinciaSSR_CAT" size="4" maxlength="1"  class="textUpper tdCent" tabindex="1"/>
                                <input type="text" id="txtDescProvinciaSSR_CAT" name="txtDescProvinciaSSR_CAT" readonly="" class="textUpper" />
                            </td>
                        </tr>
                        <tr>
                            <td>(*)DISTRITO</td>
                            <td>
                                <input type="text" id="txtIdDistritoSSR_CAT" name="txtIdDistritoSSR_CAT" size="4" maxlength="1"  class="textUpper tdCent" tabindex="2"/>
                                <input type="text" id="txtDescDistritoSSR_CAT" name="txtDescDistritoSSR_CAT" readonly=""  class="textUpper"/>
                            </td>
                        </tr>
                        <tr>
                            <td>(*)CICLO</td>
                            <td>
                                <input type="text" id="txtIdCicloSSR_CAT" name="txtIdCicloSSR_CAT" size="4" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloSSR_CAT" name="txtDescCicloSSR_CAT" value="" readonly />
                            </td>
                        </tr>
                        <tr>
                            <td align="center" colspan="2">
                                <button type="button" id="btnSuminSinSecRepartoSSR_CAT" name="btnSuminSinSecRepartoSSR_CAT" value="Ver Suministros Sin Secuencia Reparto" >Ver Suministros Sin Secuencia</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            <br/>
            <br/><br/>
            <table>
                <tr><td><div id="id_Tabla_SuministrosSinSecuenciaRepartoSSR_CAT" align='center'></div></td></tr>
            </table>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function() {
        inicializar_cat_sumistrosSinSecuenciaReparto(${listaProvincias},${usuarioProvincia},${usuarioDistrito});    
    });
</script>
