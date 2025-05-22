<%@page import="comercial.helper.Parametro"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>

<div id="divGenerarProgramaCortesSimple">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR PROGRAMA DE CORTES SIMPLE DE AGUA</p>
            <table class="w100" >
                <tr><td align="center">                 
                        <input type="radio" name="rbtGenerarProgCorteSimple_Cob" value="0"  checked id="rbt_SectorGPCSIMPLE_Cob" ><label for="rbt_SectorGPCSIMPLE_Cob">POR SECTOR</label>
                        <input type="radio" name="rbtGenerarProgCorteSimple_Cob" value="1"  id="rbtZonaGPCSIMPLE_Cob" ><label for="rbtZonaGPCSIMPLE_Cob"> POR ZONA</label>                        
                    </td></tr>
                <tr><td><br/></td></tr>                
            </table>
            <hr/><div id="mensajeGPCSIMPLE_Cob" class="mensaje"><span class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div> <hr/>
            <div>                
                <table width="100%" align="center"  id="tablaGenProgCortesSimple_Cob">
                    <thead>
                        <tr>
                            <th>(*)PERIODO</th>
                            <th>(*)PROVINCIA</th>
                            <th>(*)DISTRITO</th>
                            <th>(*)CICLO</th>
                            <th class="op_1_GPCSIMPLE_Cob">(*)SECTOR</th>
                            <th class="op_2_GPCSIMPLE_Cob">(*)ZONA</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>                                    
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesGPCSIMPLE_Cob" name="txtMesGPCSIMPLE_Cob" maxlength="2" size="2" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioGPCSIMPLE_Cob" name="txtAnioGPCSIMPLE_Cob" maxlength="4" size="4"/>
                            </td>
                            <td>
                                <input type="text" id="txt_idProvinciaGPCSIMPLE_Cob" name="txt_idProvinciaGPCSIMPLE_Cob" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1"/> 
                                <input type="text" id="txt_descProvinciaGPCSIMPLE_Cob" name="txt_descProvinciaGPCSIMPLE_Cob"  maxlength="15" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txt_idDistritoGPCSIMPLE_Cob" name="txt_idDistritoGPCSIMPLE_Cob" size="2" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent" tabindex="2"/>  
                                <input type="text" id="txt_descDistritoGPCSIMPLE_Cob" name="txt_descDistritoGPCSIMPLE_Cob" maxlength="15" size="10" readonly  class="textUpper"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloGPCSIMPLE_Cob" id="txtIdCicloGPCSIMPLE_Cob" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                <input type="text" name="txtDescCicloGPCSIMPLE_Cob" id="txtDescCicloGPCSIMPLE_Cob"  class="textUpper" size="10"  readonly />                                        
                            </td>
                            <td class="op_1_GPCSIMPLE_Cob">
                                <input type="text" id="txt_idSectorGPCSIMPLE_Cob" name="txt_idSectorGPCSIMPLE_Cob" size="2" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clasCajasOp1GPCSIMPLE_Cob" tabindex="4"/>
                                <input type="text" id="txt_descSectorGPCSIMPLE_Cob" name="txt_descSectorGPCSIMPLE_Cob" maxlength="15" size="10" readonly class="textUpper clasCajasOp1GPCSIMPLE_Cob"/>
                            </td>
                            <td class="op_2_GPCSIMPLE_Cob">
                                <input type="text" id="txtNumZonaGPCSIMPLE_Cob" name="txtNumZonaGPCSIMPLE_Cob" maxlength="3" size="4" class="tdCent textUpper clasCajasOp2GPCSIMPLE_Cob"  tabindex="5">
                                <input type="text" id="txtTipoZonaGPCSIMPLE_Cob" name="txtTipoZonaGPCSIMPLE_Cob" maxlength="3" size="4" class="textUpper clasCajasOp2GPCSIMPLE_Cob" readonly >
                                <input type="text" id="txtDescZonaGPCSIMPLE_Cob" name="txtDescZonaGPCSIMPLE_Cob" maxlength="15" size="15" class="textUpper clasCajasOp2GPCSIMPLE_Cob" readonly >
                            </td>
                        </tr>
                    </tbody>
                </table>                
                <!--
                <table>
                    <tr>
                        <td class="op_2_GPCSIMPLE_Cob">(*)ZONA</td>
                        <td class="op_2_GPCSIMPLE_Cob">
                                <input type="text" id="txtNumZonaGPCSIMPLE_Cob" name="txtNumZonaGPCSIMPLE_Cob" maxlength="3" size="4" class="tdCent textUpper clasCajasOp2GPCSIMPLE_Cob"  tabindex="5">
                                <input type="text" id="txtTipoZonaGPCSIMPLE_Cob" name="txtTipoZonaGPCSIMPLE_Cob" maxlength="3" size="4" class="textUpper clasCajasOp2GPCSIMPLE_Cob" readonly >
                                <input type="text" id="txtDescZonaGPCSIMPLE_Cob" name="txtDescZonaGPCSIMPLE_Cob" maxlength="15" size="10" class="textUpper clasCajasOp2GPCSIMPLE_Cob" readonly >
                            </td>
                    </tr>
                </table>
                -->
                <!--<div id="tablaZonasGPCSIMPLE_Cob" class="w100 op_2_GPCSIMPLE_Cob"> 
                </div>-->
                <table width="100%" align="center" cellspacing="2">
                    <thead>
                        <tr>
                            <th class="w10"></th>
                            <th class="w10"></th>
                            <th class="w80"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                           <td class="tdDer">(*)SERVICE</td>
                           <td class="tdIzq" colspan="2">
                                <input type="text" id="txtIdTipoServiceGPCSIMPLE_Cob" name="txtIdTipoServiceGPCSIMPLE_Cob" class="textUpper w10 tdCent" >
                                <input type="text" id="txtDescTipoServiceGPCSIMPLE_Cob" name="txtDescTipoServiceGPCSIMPLE_Cob" class="textUpper w50" readonly>
                                <input type="checkbox" id="chkSoloSuministrosConConvenioGPCSIMPLE_Cob" name="chkSoloSuministrosConConvenioGPCSIMPLE_Cob"/><label for="chkSoloSuministrosConConvenioGPCSIMPLE_Cob">Solo Suministros con Convenio</label>
                            </td>
                        </tr>
                    </tbody>
                </table>
                <table width="90%" align="center">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w25"></th>
                            <th class="w30"></th>
                            <th class="w40"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdIzq" colspan="2" style="border-right: 2px solid skyblue;">
                                <label class="lblBold">(*)N&deg; DE MESES</label>
                            </td>
                            <td class="tdIzq">
                               <input type="checkbox" id="chkRangoDeudaGPCSIMPLE_Cob" name="chkRangoDeudaGPCSIMPLE_Cob"/>
                               <label for="chkRangoDeudaGPCSIMPLE_Cob" class="lblBold">POR RANGO DE DEUDA</label>                             
                            </td>
                            <td class="tdIzq">
                               <input type="text" id="txtRIDeudaGPCSIMPLE_Cob" size="10" disabled readonly placeholder="000.00" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdDer"/>&nbsp;&nbsp;Y
                               &nbsp;&nbsp;<input type="text" id="txtRMDeudaGPCSIMPLE_Cob" size="10" disabled readonly placeholder="000.00" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdDer"/>
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCSIMPLE_Cob" id="radOpcIgualAGPCSIMPLE_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_IGUAL_A.getInt());%>" checked/><label for="radOpcIgualAGPCSIMPLE_Cob">Igual a</label><br/>                                                              
                           </td>
                           <td class="tdIzq tdMid" rowspan="3" style="border-right: 2px solid skyblue;">
                               <input type="number" id="txtNumMesesGPCSIMPLE_Cob" style="width: 40px" min="2" onkeydown="return permiteOnkeyDown(event, 'num')"/>&ensp;<label>Meses de Deuda</label>
                           </td>                                                      
                           <td class="tdDer">
                                <label class="lblBold">(*)N&deg; DE CORTES</label>                            
                            </td>                                                         
                           <td class="">
                               <input type="text" size="12" class="tdCent" id="txtCanCortesGPCSIMPLE_Cob" name="txtCanCortesGPCSIMPLE_Cob" onkeydown="return permiteOnkeyDown(event, 'num')" />
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCSIMPLE_Cob" id="radOpcMayorAGPCSIMPLE_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_MAYOR_A.getInt());%>"/><label for="radOpcMayorAGPCSIMPLE_Cob">Mayor a</label><br/>
                           </td>
                           <td class="tdDer">
                               <label class="lblBold">TOTAL DE CORTES ENCONTRADOS</label>
                           </td>
                           <td>
                               <input type="text" class="txtLabel lbinfo tdCent" id="txtTotalCortesEncontradosGPCSIMPLE_Cob" disabled style="width: 78px !important"/>
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCSIMPLE_Cob" id="radOpcMayorIgualAGPCSIMPLE_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_MAYOR_IGUAL_A.getInt());%>"/><label for="radOpcMayorIgualAGPCSIMPLE_Cob">Igual y Mayor a</label>
                           </td>
                           <td class="tdDer">
                               <label class="lblBold">TOTAL DE CORTES POR GENERAR</label>
                           </td>
                           <td>
                               <input type="text" class="txtLabel lbFracaso tdCent" id="txtTotalCortesXGenerarGPCSIMPLE_Cob" disabled style="width: 78px !important"/>
                           </td>
                       </tr>
<!--                       <tr>
                           <td class="tdCent" colspan="2">
                               <input type="checkbox" id="chkPrioridadMesesAdeudadosGPCSIMPLE_Cob" name="chkPrioridadMesesAdeudadosGPCSIMPLE_Cob" checked/>
                               <label for="chkPrioridadMesesAdeudadosGPCSIMPLE_Cob" class="lbinfo2">PRIORIDAD: SUMINISTROS CON MENOR N&Uacute;MERO DE MESES ADEUDADOS</label>
                            </td>
                       </tr>-->
                    </tbody>                    
                </table>
                <br/>

                <table>
                    <tr>
                        <td valign="top">
                            <div id="tablaZonasGPCSIMPLE_Cob" class="w100 op_2_GPCSIMPLE_Cob"> 
                            </div>
                        </td>
                        <td valign="top">
                            <table id="listCategoriasGPCSIMPLE_Cob">
                            </table>
                        </td>
                        <td>
                            <button type="button" id="btnGenerarPrevioProgramaCortesGPCSIMPLE_Cob" name="btnGenerarPrevioProgramaCortesGPCSIMPLE_Cob" tabindex="6">PREVIO</button>
                        </td>
                    </tr>
                </table>

                <br/>
                <div>
                    <div id="divTablaPrevioProgramaCortesGPCSIMPLE_Cob"></div>
                </div>
                <p></p>
                <br/>
                <div>
                    <button type="button" id="btn_generarProgCortesGPCSIMPLE_Cob" name="btn_generarProgCortesGPCSIMPLE_Cob" tabindex="6">GENERAR PROGRAMA</button>
                    <button type="button" id="btn_imprimirGPCSIMPLE_Cob" name="btn_imprimirGPCSIMPLE_Cob"  tabindex="7">IMPRIMIR PROGRAMA</button>
                </div>
            </div>            
        </div>
    </div>
    <input type="hidden" id="txtHPeriodoGPCSIMPLE_Cob" name="txtHPeriodoGPCSIMPLE_Cob"/>
    <input type="hidden" id="txtNumProgramaCortesGPCSIMPLE_Cob" name="txtNumProgramaCortesGPCSIMPLE_Cob"/>
    <div id="dialog_generarProgramaCortes_Cob"></div>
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
        inicializar_cob_generarProgramaCortesSimple(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo,'${listaCategorias}',${listaTipoServiceCAS});
    });
    
</script>