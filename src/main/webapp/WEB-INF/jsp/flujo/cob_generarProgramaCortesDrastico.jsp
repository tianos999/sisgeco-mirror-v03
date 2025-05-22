<%-- 
    Document   : cob_generarProgramaCortesDrastico
    Created on : 6/07/2016, 10:17:13 AM
    Author     : jacostap
--%>

<%@page import="comercial.helper.Parametro"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>

<div id="divGenerarProgramaCortesDrastico">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR PROGRAMA DE CORTES DR&Aacute;STICO DE AGUA</p>
            <table class="w100" >
                <tr><td align="center">                 
                        <input type="radio" name="rbtGenerarProgCorteDrastico_Cob" value="0"  checked id="rbt_SectorGPCDRASTICO_Cob" ><label for="rbt_SectorGPCDRASTICO_Cob">POR SECTOR</label>
                        <input type="radio" name="rbtGenerarProgCorteDrastico_Cob" value="1"  id="rbtZonaGPCDRASTICO_Cob" ><label for="rbtZonaGPCDRASTICO_Cob"> POR ZONA</label>                        
                    </td></tr>
                <tr><td><br/></td></tr>                
            </table>
            <hr/><div id="mensajeGPCDRASTICO_Cob" class="mensaje"><span class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div> <hr/>
            <div>                
                <table width="100%" align="center"  id="tablaGenProgCortesDrastico_Cob">
                    <thead>
                        <tr>
                            <th>(*)PERIODO</th>
                            <th>(*)PROVINCIA</th>
                            <th>(*)DISTRITO</th>
                            <th>(*)CICLO</th>
                            <th class="op_1_GPCDRASTICO_Cob">(*)SECTOR</th>
                            <th class="op_2_GPCDRASTICO_Cob">(*)ZONA</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>                                    
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesGPCDRASTICO_Cob" name="txtMesGPCDRASTICO_Cob" maxlength="2" size="2" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioGPCDRASTICO_Cob" name="txtAnioGPCDRASTICO_Cob" maxlength="4" size="4"/>
                            </td>
                            <td>
                                <input type="text" id="txt_idProvinciaGPCDRASTICO_Cob" name="txt_idProvinciaGPCDRASTICO_Cob" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1"/> 
                                <input type="text" id="txt_descProvinciaGPCDRASTICO_Cob" name="txt_descProvinciaGPCDRASTICO_Cob"  maxlength="15" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txt_idDistritoGPCDRASTICO_Cob" name="txt_idDistritoGPCDRASTICO_Cob" size="2" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent" tabindex="2"/>  
                                <input type="text" id="txt_descDistritoGPCDRASTICO_Cob" name="txt_descDistritoGPCDRASTICO_Cob" maxlength="15" size="10" readonly  class="textUpper"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloGPCDRASTICO_Cob" id="txtIdCicloGPCDRASTICO_Cob" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                <input type="text" name="txtDescCicloGPCDRASTICO_Cob" id="txtDescCicloGPCDRASTICO_Cob"  class="textUpper" size="10"  readonly />                                        
                            </td>
                            <td class="op_1_GPCDRASTICO_Cob">
                                <input type="text" id="txt_idSectorGPCDRASTICO_Cob" name="txt_idSectorGPCDRASTICO_Cob" size="2" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clasCajasOp1GPCDRASTICO_Cob" tabindex="4"/>
                                <input type="text" id="txt_descSectorGPCDRASTICO_Cob" name="txt_descSectorGPCDRASTICO_Cob" maxlength="15" size="10" readonly class="textUpper clasCajasOp1GPCDRASTICO_Cob"/>
                            </td>
                            <td class="op_2_GPCDRASTICO_Cob">
                                <input type="text" id="txtNumZonaGPCDRASTICO_Cob" name="txtNumZonaGPCDRASTICO_Cob" maxlength="3" size="4" class="tdCent textUpper clasCajasOp2GPCDRASTICO_Cob"  tabindex="5">
                                <input type="text" id="txtTipoZonaGPCDRASTICO_Cob" name="txtTipoZonaGPCDRASTICO_Cob" maxlength="3" size="4" class="textUpper clasCajasOp2GPCDRASTICO_Cob" readonly >
                                <input type="text" id="txtDescZonaGPCDRASTICO_Cob" name="txtDescZonaGPCDRASTICO_Cob" maxlength="15" size="15" class="textUpper clasCajasOp2GPCDRASTICO_Cob" readonly >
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
                                <input type="text" id="txtIdTipoServiceGPCDRASTICO_Cob" name="txtIdTipoServiceGPCDRASTICO_Cob" class="textUpper w15 tdCent" >
                                <input type="text" id="txtDescTipoServiceGPCDRASTICO_Cob" name="txtIdTipoServiceGPCDRASTICO_Cob" class="textUpper w70" readonly>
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
                                <label class="lblBold">(*)ANTIG&Uuml;EDAD DEL CORTE</label>
                            </td>
                            <td class="tdIzq">
                               <input type="checkbox" id="chkRangoDeudaGPCDRASTICO_Cob" name="chkRangoDeudaGPCDRASTICO_Cob"/>
                               <label for="chkRangoDeudaGPCDRASTICO_Cob" class="lblBold">POR RANGO DE DEUDA</label>                             
                            </td>
                            <td class="tdIzq">
                               <input type="text" id="txtRIDeudaGPCDRASTICO_Cob" size="10" disabled readonly placeholder="000.00" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdDer"/>&nbsp;&nbsp;Y
                               &nbsp;&nbsp;<input type="text" id="txtRMDeudaGPCDRASTICO_Cob" size="10" disabled readonly placeholder="000.00" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdDer"/>
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCDRASTICO_Cob" id="radOpcIgualAGPCDRASTICO_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_IGUAL_A.getInt());%>" checked/><label for="radOpcIgualAGPCDRASTICO_Cob">Igual a</label><br/>                                                              
                           </td>
                           <td class="tdIzq tdMid" rowspan="3" style="border-right: 2px solid skyblue;">
                               <input type="number" id="txtNumMesesGPCDRASTICO_Cob" style="width: 40px" min="2" onkeydown="return permiteOnkeyDown(event, 'num')"/>&ensp;<label>Meses Cortado</label>
                           </td>                                                      
                           <td class="tdDer">
                                <label class="lblBold">(*)N&deg; DE CORTES</label>                            
                            </td>                                                         
                           <td class="">
                               <input type="text" size="12" class="tdCent" id="txtCanCortesGPCDRASTICO_Cob" name="txtCanCortesGPCDRASTICO_Cob" onkeydown="return permiteOnkeyDown(event, 'num')" />
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCDRASTICO_Cob" id="radOpcMayorAGPCDRASTICO_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_MAYOR_A.getInt());%>"/><label for="radOpcMayorAGPCDRASTICO_Cob">Mayor a</label><br/>
                           </td>
                           <td class="tdDer">
                               <label class="lblBold">TOTAL DE CORTES ENCONTRADOS</label>
                           </td>
                           <td>
                               <input type="text" class="txtLabel lbinfo tdCent" id="txtTotalCortesEncontradosGPCDRASTICO_Cob" disabled style="width: 78px !important"/>
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCDRASTICO_Cob" id="radOpcMayorIgualAGPCDRASTICO_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_MAYOR_IGUAL_A.getInt());%>"/><label for="radOpcMayorIgualAGPCDRASTICO_Cob">Igual y Mayor a</label>
                           </td>
                           <td class="tdDer">
                               <label class="lblBold">TOTAL DE CORTES POR GENERAR</label>
                           </td>
                           <td>
                               <input type="text" class="txtLabel lbFracaso tdCent" id="txtTotalCortesXGenerarGPCDRASTICO_Cob" disabled style="width: 78px !important"/>
                           </td>
                       </tr>
                    </tbody>                    
                </table>
                <br/>

                <table>
                    <tr>
                        <td valign="top">
                            <div id="tablaZonasGPCDRASTICO_Cob" class="w100 op_2_GPCDRASTICO_Cob"> 
                            </div>
                        </td>
                        <td valign="top">
                            <table id="listCategoriasGPCDRASTICO_Cob">
                            </table>
                        </td>
                        <td>
                            <button type="button" id="btnGenerarPrevioProgramaCortesGPCDRASTICO_Cob" name="btnGenerarPrevioProgramaCortesGPCDRASTICO_Cob" tabindex="6">PREVIO</button>
                        </td>
                    </tr>
                </table>

                <br/>
                <div>
                    <div id="divTablaPrevioProgramaCortesGPCDRASTICO_Cob"></div>
                </div>
                <p></p>
                <br/>
                <div>
                    <button type="button" id="btn_generarProgCortesGPCDRASTICO_Cob" name="btn_generarProgCortesGPCDRASTICO_Cob" tabindex="6">GENERAR PROGRAMA</button>
                    <button type="button" id="btn_imprimirGPCDRASTICO_Cob" name="btn_imprimirGPCDRASTICO_Cob"  tabindex="7">IMPRIMIR PROGRAMA</button>
                </div>
            </div>            
        </div>
    </div>
    <input type="hidden" id="txtHPeriodoGPCDRASTICO_Cob" name="txtHPeriodoGPCDRASTICO_Cob"/>
    <input type="hidden" id="txtNumProgramaCortesGPCDRASTICO_Cob" name="txtNumProgramaCortesGPCDRASTICO_Cob"/>
    <div id="dialog_generarProgramaCortesGPCDRASTICO_Cob"></div>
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
        inicializar_cob_generarProgramaCortesDrastico(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo,'${listaCategorias}',${listaTipoServiceCAS});
    });
    
</script>