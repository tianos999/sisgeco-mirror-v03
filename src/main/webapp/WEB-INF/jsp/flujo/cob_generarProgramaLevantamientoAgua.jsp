<%-- 
    Document   : cob_generarProgramaLevantamientoAgua
    Created on : 10/04/2022, 09:12:38 AM
    Author     : Luis Gabriel
--%>

<%@page import="comercial.helper.Parametro"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>

<div id="divGenerarProgramaLevantamientoAgua">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR PROGRAMA DE LEVANTAMIENTO DE CONEXI&Oacute;N DE AGUA</p>
            <table class="w100" >
                <tr><td align="center">                 
                        <input type="radio" name="rbtGenerarProgLevantamientoAgua_Cob" value="0"  checked id="rbt_SectorGPLAgua_Cob" ><label for="rbt_SectorGPLAgua_Cob">POR SECTOR</label>
                        <input type="radio" name="rbtGenerarProgLevantamientoAgua_Cob" value="1"  id="rbtZonaGPLAgua_Cob" ><label for="rbtZonaGPLAgua_Cob"> POR ZONA</label>                        
                    </td></tr>
                <tr><td><br/></td></tr>                
            </table>
            <hr/><div id="mensajeGPLAgua_Cob" class="mensaje"><span class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div> <hr/>
            <div>
                <table width="100%" align="center"  id="tablaGenProgCortesDesague_Cob">
                    <thead>
                        <tr>
                            <th>(*)PERIODO</th>
                            <th>(*)PROVINCIA</th>
                            <th>(*)DISTRITO</th>
                            <th>(*)CICLO</th>
                            <th class="op_1_GPLAgua_Cob">(*)SECTOR</th>
                            <th class="op_2_GPLAgua_Cob">(*)ZONA</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>                                    
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesGPLAgua_Cob" name="txtMesGPLAgua_Cob" maxlength="2" size="2" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioGPLAgua_Cob" name="txtAnioGPLAgua_Cob" maxlength="4" size="4"/>
                            </td>
                            <td>
                                <input type="text" id="txt_idProvinciaGPLAgua_Cob" name="txt_idProvinciaGPLAgua_Cob" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1"/> 
                                <input type="text" id="txt_descProvinciaGPLAgua_Cob" name="txt_descProvinciaGPLAgua_Cob"  maxlength="15" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txt_idDistritoGPLAgua_Cob" name="txt_idDistritoGPLAgua_Cob" size="2" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent" tabindex="2"/>  
                                <input type="text" id="txt_descDistritoGPLAgua_Cob" name="txt_descDistritoGPLAgua_Cob" maxlength="15" size="10" readonly  class="textUpper"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloGPLAgua_Cob" id="txtIdCicloGPLAgua_Cob" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                <input type="text" name="txtDescCicloGPLAgua_Cob" id="txtDescCicloGPLAgua_Cob"  class="textUpper" size="10"  readonly />                                        
                            </td>
                            <td class="op_1_GPLAgua_Cob">
                                <input type="text" id="txt_idSectorGPLAgua_Cob" name="txt_idSectorGPLAgua_Cob" size="2" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clasCajasOp1GPLAgua_Cob" tabindex="4"/>
                                <input type="text" id="txt_descSectorGPLAgua_Cob" name="txt_descSectorGPLAgua_Cob" maxlength="15" size="10" readonly class="textUpper clasCajasOp1GPLAgua_Cob"/>
                            </td>
                            <td class="op_2_GPLAgua_Cob">
                                <input type="text" id="txtNumZonaGPLAgua_Cob" name="txtNumZonaGPLAgua_Cob" maxlength="3" size="4" class="tdCent textUpper clasCajasOp2GPLAgua_Cob"  tabindex="5">
                                <input type="text" id="txtTipoZonaGPLAgua_Cob" name="txtTipoZonaGPLAgua_Cob" maxlength="3" size="4" class="textUpper clasCajasOp2GPLAgua_Cob" readonly >
                                <input type="text" id="txtDescZonaGPLAgua_Cob" name="txtDescZonaGPLAgua_Cob" maxlength="15" size="15" class="textUpper clasCajasOp2GPLAgua_Cob" readonly >
                            </td>
                        </tr>
                    </tbody>
                </table>
                <table width="70%" align="center" cellspacing="4">
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w20"></th>
                            <th class="w60"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                           <td class="tdDer">(*)SERVICE</td>
                           <td class="tdIzq" colspan="2">
                                <input type="text" id="txtIdTipoServiceGPLAgua_Cob" name="txtIdTipoServiceGPLAgua_Cob" class="textUpper w15 tdCent" >
                                <input type="text" id="txtDescTipoServiceGPLAgua_Cob" name="txtDescTipoServiceGPLAgua_Cob" class="textUpper w70" readonly>
                            </td>
                        </tr>
                    </tbody>
                </table>
                    
                <table width="90%" align="center">
                    <thead>
                        <tr>
                            <th class="w65"></th>
                            <th class="w25"></th>
                            <th class="w10"></th>
                            <!--<th class="w30"></th>
                            <th class="w40"></th>-->
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq" style="border-right: 2px solid skyblue;">
                                <label class="lblBold">(*)CASO DE APLICACI&Oacute;N LEVANTAMIENTO DE AGUA</label>
                            </td>
                            <td class="tdIzq" colspan="2">
                                <label class="lblBold">(*)CANTIDAD LEVANTAMIENTOS</label>
                            </td>
                             <!--  <input type="checkbox" id="chkRangoDeudaGPLAgua_Cob" name="chkRangoDeudaGPLAgua_Cob"/>
                               <label for="chkRangoDeudaGPLAgua_Cob" class="lblBold">POR RANGO DE DEUDA</label>                             
                            </td>
                            <td class="tdIzq">
                               <input type="text" id="txtRIDeudaGPLAgua_Cob" size="10" disabled readonly placeholder="000.00" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdDer"/>&nbsp;&nbsp;Y
                               &nbsp;&nbsp;<input type="text" id="txtRMDeudaGPLAgua_Cob" size="10" disabled readonly placeholder="000.00" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdDer"/>
                           </td>-->
                       </tr>
                       <tr>
                           <td style="border-right: 2px solid skyblue;">
                                <input type="radio" name="radOpcionesCasosGPLAgua_Cob" id="radOpcDosGPLAgua_Cob" value="<%out.print(Parametro.opcionLevantamientoConexionAgua_Caso2.getInt());%>" checked/><label for="radOpcDosGPLAgua_Cob">No solicitar la rehabilitación del servicio transcurridos seis (6) meses de haberse realizado el cierre drástico</label><br/>                                                              
                           </td>
<!--                           <td class="tdIzq tdMid" rowspan="3" style="border-right: 2px solid skyblue;">
                               <input type="number" id="txtNumMesesGPLAgua_Cob" style="width: 40px" min="1" onkeydown="return permiteOnkeyDown(event, 'num')"/>&ensp;<label>Cantidad Meses </label>
                           </td>                                                      -->
                           <td class="tdDer">
                                <label class="lblBold">(*)N&deg; DE LEVANTAMIENTOS</label>                            
                            </td> 
                           <td class="">
                               <input type="text" size="12" class="tdCent" id="txtCanLevantamientosGPLAgua_Cob" name="txtCanLevantamientosGPLAgua_Cob" onkeydown="return permiteOnkeyDown(event, 'num')" />
                           </td>
                       </tr>
                       <tr>
                           <td style="border-right: 2px solid skyblue;">
                               <input type="radio" name="radOpcionesCasosGPLAgua_Cob" id="radOpcTresGPLAgua_Cob" value="<%out.print(Parametro.opcionLevantamientoConexionAgua_Caso3.getInt());%>"/><label for="radOpcTresGPLAgua_Cob">No solicitar la rehabilitación del servicio transcurridos doce (12) meses de haberse realizado el cierre simple debido a: Incumplir el pago de dos (2) facturaciones mensuales vencidas. o Incumplir el pago de una (1) facturación de crédito vencida derivada del convenio de pago correspondiente.</label><br/>
                           </td>
                           <td class="tdDer">
                               <label class="lblBold">TOTAL DE LEVANTAMIENTOS ENCONTRADOS</label>
                           </td>
                           <td>
                               <input type="text" class="txtLabel lbinfo tdCent" id="txtTotalCortesEncontradosGPLAgua_Cob" disabled style="width: 78px !important"/>
                           </td>
                       </tr>
                       <tr>
                           <td style="border-right: 2px solid skyblue;">
                               <input type="radio" name="radOpcionesCasosGPLAgua_Cob" id="radOpcOchoGPLAgua_Cob" value="<%out.print(Parametro.opcionLevantamientoConexionAgua_Caso8.getInt());%>"/><label for="radOpcOchoGPLAgua_Cob">No solicitar la rehabilitación del servicio transcurridos seis (6) meses de haberse realizado el cierre simple debido a: El usuario se opuso por dos (2) meses o más a la instalación del medidor o El usuario no permite la reinstalación, reemplazo o reubicación del medidor.</label>
                           </td>
                           <td class="tdDer">
                               <label class="lblBold">TOTAL DE LEVANTAMIENTOS POR GENERAR</label>
                           </td>
                           <td>
                               <input type="text" class="txtLabel lbFracaso tdCent" id="txtTotalCortesXGenerarGPLAgua_Cob" disabled style="width: 78px !important"/>
                           </td>
                       </tr>
                    </tbody>                    
                </table>
                <br/>

                <table>
                    <tr>
                        <td valign="top">
                            <div id="tablaZonasGPLAgua_Cob" class="w100 op_2_GPLAgua_Cob"> 
                            </div>
                        </td>
                        <td valign="top">
                            <table id="listCategoriasGPLAgua_Cob">
                            </table>
                        </td>
                        <td>
                            <button type="button" id="btnGenerarPrevioProgramaLevantamientoGPLAgua_Cob" name="btnGenerarPrevioProgramaLevantamientoGPLAgua_Cob" tabindex="6">PREVIO</button>
                        </td>
                    </tr>
                </table>

                <br/>
                <div>
                    <div id="divTablaPrevioProgramaLevantamientoGPLAgua_Cob"></div>
                </div>
                <p></p>
                <br/>
                <div>
                    <button type="button" id="btn_generarProgCortesGPLAgua_Cob" name="btn_generarProgCortesGPLAgua_Cob" tabindex="6">GENERAR PROGRAMA</button>
                    <button type="button" id="btn_imprimirGPLAgua_Cob" name="btn_imprimirGPLAgua_Cob"  tabindex="7">IMPRIMIR PROGRAMA</button>
                </div>
            </div>            
        </div>
    </div>
    <input type="hidden" id="txtHPeriodoGPLAgua_Cob" name="txtHPeriodoGPLAgua_Cob"/>
    <input type="hidden" id="txtNumProgramaLevantamientoGPLAgua_Cob" name="txtNumProgramaLevantamientoGPLAgua_Cob"/>
    <div id="dialog_generarProgramaLevantamientoGPLAgua_Cob"></div>
</div>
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
        inicializar_cob_generarProgramaLevantamientoAgua(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo,'${listaCategorias}',${listaTipoServiceCAS});
    });
    
</script>