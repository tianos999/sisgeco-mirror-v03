<%-- 
    Document   : med_cerrar_ciclo_medicion
    Created on : 26/01/2012, 04:54:26 PM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"  %>
<div id="div_cierre_ciclo_medicion">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalCCM_Med">CIERRE CICLO DE MEDICI&Oacute;N  </p>
            <hr>
            <div id="msjCierreCicloMedicion_Med" class="mensaje">
                <span class='lbinfo'>INGRESE PROVINCIA Y DISTRITO</span>
            </div>
            <hr>
            <br/>
            <div class="tdIzq">
                <strong>OPCIONES DE CONSULTA</strong>                   
            </div>
            <hr/>
            <br/>
            <div>
                <table class="w85 tdCent">
                    <thead>
                        <tr>
                            <th class="tdCent">(*)PERIODO :</th>
                            <th class="tdCent">(*)PROVINCIA :</th>
                            <th class="tdCent">(*)DISTRITO :</th>
                            <th class="tdCent">(*)CICLO :</th>
                            <th class="tdCent"></th>
                        </tr>
                    </thead><tbody>                                                          
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesCCM_Med" name="txtMesCCM_Med" maxlength="3" size="3" class="tdCent" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioCCM_Med" name="txtAnioCCM_Med" maxlength="4" size="4" class="tdCent"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdProvinciaCCM_Med" id="txtIdProvinciaCCM_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                                <input type="text" name="txtDescProvinciaCCM_Med" id="txtDescProvinciaCCM_Med" maxlength="15" size="12" class="textUpper" readonly />

                            </td>
                            <td>
                                <input type="text" name="txtIdDistritoCCM_Med" id="txtIdDistritoCCM_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                                <input type="text" name="txtDescDistritoCCM_Med" id="txtDescDistritoCCM_Med" maxlength="15" size="12" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txtIdCicloCCM_Med" name="txtIdCicloCCM_Med" size="2" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloCCM_Med" name="txtDescCicloCCM_Med" value="" size="12"  readonly />
                            </td>
                            <td>
                                <button type="button" name="btnBuscarCCM_Med" id="btnBuscarCCM_Med" align="right"  tabindex="5">CONSULTAR</button>  
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>     
            <div>
                <div id="divTablaCCM_Med" >
                    <table width='100%' id='listaCCM_Med' ></table>
                    <div style='width:100%;' id='plistaCCM_Med' align='left'></div>
                </div>
            </div>
            <br>            
<!--            <hr>
            <div id="msjConfirmaCierreCicloMedicion_Med" class="mensaje"><span class='lbinfo'></span></div>            
            <hr>-->
            <br>
            <div>
                <button type="button" id="btnCerrarCicloMedicion_Med" name="btnCerrarCicloMedicion_Med" >CERRAR CICLO</button>                         
            </div>
        </div>
    </div>
    <div >        
        <input type="hidden" id="hddIdProvinCCM_Med" class="rstCajasCCM_Med">
        <input type="hidden" id="hddIdDistriCCM_Med" class="rstCajasCCM_Med">
        <input type="hidden" id="hddIdFlujoCCM_Med" value="${flowExecutionUrl}" >
        <input type="hidden" id="txtHPeriodoCCM_Med" class="txtHPeriodoCCM_Med">
        <input type="hidden" id="txtHAnioCCM_Med" name="txtHAnioCCM_Med" >
        <input type="hidden" id="txtHMesCCM_Med" name="txtHMesCCM_Med" >
    </div>
    <div id="dialog-ConfirmaCCM_Med">
    </div>
</div>

<script type="text/javascript">        
    $(document).ready(function() {
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}')
        };
        inicia_med_cerrar_ciclo_medicion(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito}, objPeriodo);        
    });
</script>