<%-- 
    Document   : med_cerrar_rutas_lectura
    Created on : 26/01/2012, 08:28:44 AM
    Author     : jacosta
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jstl/core" prefix="c"  %>
<div id="div_cierre_ruta_lectura">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalCRL_Med">CIERRE DE RUTAS DE LECTURA </p>
            <hr>
            <div id="msjCierreRutaLectura_Med" class="mensaje">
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
                <table class="w100 tdCent">
                    <thead>
                        <tr>
                            <th class="tdCent">(*)PERIODO :</th>
                            <th class="tdCent">(*)PROVINCIA :</th>
                            <th class="tdCent">(*)DISTRITO :</th>
                            <th class="tdCent">(*)CICLO</th>
                            <th class="tdCent"></th>
                        </tr>
                    </thead><tbody>                                                          
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesCRL_Med" name="txtMesCRL_Med" maxlength="3" size="3" class="tdCent" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioCRL_Med" name="txtAnioCRL_Med" maxlength="4" size="4" class="tdCent"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdProvinciaCRL_Med" id="txtIdProvinciaCRL_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                                <input type="text" name="txtDescProvinciaCRL_Med" id="txtDescProvinciaCRL_Med" maxlength="15" size="12" class="textUpper" readonly />

                            </td>
                            <td>
                                <input type="text" name="txtIdDistritoCRL_Med" id="txtIdDistritoCRL_Med" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                                <input type="text" name="txtDescDistritoCRL_Med" id="txtDescDistritoCRL_Med" maxlength="15" size="12" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txtIdCicloCRL_Med" name="txtIdCicloCRL_Med" size="2" class="tdCent" value="" tabindex="3"/>
                                <input type="text" id="txtDescCicloCRL_Med" name="txtDescCicloCRL_Med" value="" size="12"  readonly />
                            </td>
                            <td>
                                <button type="button" name="btnBuscarCRL_Med" id="btnBuscarCRL_Med" align="right"  tabindex="5">CONSULTAR</button>  
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div>
               
            <table class="w100">
            <thead>
            <th class="w70"></th>
            <th class="w30"></th>
            </thead>
            <tbody> 
                <tr>
                    <td class="tdCent" >
                        <div id="divTablaCRL_Med" align="center" >
                        <table width='100%' id='listaCRL_Med' align="center" ></table>
                        <div style='width:100%;' id='plistaCRL_Med' align='left'></div>
                    </div>
                  </td>
                  <td class="tdTop tdIzq">                        
                        <strong>SELECCIONE</strong>
                        <br />
                        RUTA INICIO&nbsp;:
                        <input type="text" id="txt_num_ruta_inicioCRL_Med" name="txt_num_ruta_inicioCRL_Med" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"  />
                        <br /><br />
                        RUTA FIN&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;:
                        <input type="text" id="txt_num_ruta_finCRL_Med" name="txt_num_ruta_finCRL_Med" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"  />
                        <br />&nbsp;
                        <br />
                        <button type="button" name="btn_seleccionar_rangoCRL_Med" id="btn_seleccionar_rangoCRL_Med" >SELECCIONAR RANGO</button>                        
                        <br /><br />
                        <button type="button" name="btn_chekear_todosCRL_Med"  id="btn_chekear_todosCRL_Med">SELECCIONAR TODOS</button>
                    </td>
                    
                </tr>                
            </tbody>
        </table>
            </div>
            <br>
<!--            <hr>
            <div id="msjConfirmaCierreRutaLectura_Med" class="mensaje"></div>
            <hr>
            <br>            -->
            <div>
                <button type="button" id="btnCerrarRuta_Med" name="btnCerrarRuta_Med" >CERRAR RUTA</button>                              
            </div>            
        </div>        
    </div>
    <input type="hidden" id="hIdProvinciaCRL_Med" name="hIdProvinciaCRL_Med" >
    <input type="hidden" id="hIdDistritoCRL_Med" name="hIdDistritoCRL_Med">
    <input type="hidden" id="txtHPeriodoCRL_Med" name="txtHPeriodoCRL_Med" >
    <input type="hidden" id="txtHAnioCRL_Med" name="txtHAnioCRL_Med" >
    <input type="hidden" id="txtHMesCRL_Med" name="txtHMesCRL_Med" >
    <input type="hidden" id="hddIdFlujoCRL_Med" value="${flowExecutionUrl}" >
    <div id="dialog-ConfirmaCRL_Med">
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
        inicializar_med_cerrar_rutas_lectura(${listaProvinciasUsuario},${usuarioProvincia},${usuarioDistrito}, objPeriodo,eval("${isAbiertoPeriodoActual}"));
    });
</script>