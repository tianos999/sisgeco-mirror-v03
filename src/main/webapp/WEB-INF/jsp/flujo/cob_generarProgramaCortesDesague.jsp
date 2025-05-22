<%-- 
    Document   : cob_generarProgramaCortesDesague
    Created on : 11/07/2016, 09:15:38 AM
    Author     : jacostap
--%>

<%@page import="comercial.helper.Parametro"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8" %>

<div id="divGenerarProgramaCortesDesague">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR PROGRAMA DE CORTES DE DESAG&Uuml;E</p>
            <table class="w100" >
                <tr><td align="center">                 
                        <input type="radio" name="rbtGenerarProgCorteDrastico_Cob" value="0"  checked id="rbt_SectorGPCDesague_Cob" ><label for="rbt_SectorGPCDesague_Cob">POR SECTOR</label>
                        <input type="radio" name="rbtGenerarProgCorteDrastico_Cob" value="1"  id="rbtZonaGPCDesague_Cob" ><label for="rbtZonaGPCDesague_Cob"> POR ZONA</label>                        
                    </td></tr>
                <tr><td><br/></td></tr>                
            </table>
            <hr/><div id="mensajeGPCDesague_Cob" class="mensaje"><span class="lbinfo">SELECCIONE PAR&Aacute;METROS</span></div> <hr/>
            <div>
                <table width="100%" align="center"  id="tablaGenProgCortesDesague_Cob">
                    <thead>
                        <tr>
                            <th>(*)PERIODO</th>
                            <th>(*)PROVINCIA</th>
                            <th>(*)DISTRITO</th>
                            <th>(*)CICLO</th>
                            <th class="op_1_GPCDesague_Cob">(*)SECTOR</th>
                            <th class="op_2_GPCDesague_Cob">(*)ZONA</th>
                            <th></th>
                        </tr>
                    </thead>
                    <tbody>                                    
                        <tr>
                            <td>
                                MES
                                <input type="text" id="txtMesGPCDesague_Cob" name="txtMesGPCDesague_Cob" maxlength="2" size="2" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioGPCDesague_Cob" name="txtAnioGPCDesague_Cob" maxlength="4" size="4"/>
                            </td>
                            <td>
                                <input type="text" id="txt_idProvinciaGPCDesague_Cob" name="txt_idProvinciaGPCDesague_Cob" size="3" maxlength="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1"/> 
                                <input type="text" id="txt_descProvinciaGPCDesague_Cob" name="txt_descProvinciaGPCDesague_Cob"  maxlength="15" size="10" class="textUpper" readonly/>
                            </td>
                            <td>
                                <input type="text" id="txt_idDistritoGPCDesague_Cob" name="txt_idDistritoGPCDesague_Cob" size="2" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent" tabindex="2"/>  
                                <input type="text" id="txt_descDistritoGPCDesague_Cob" name="txt_descDistritoGPCDesague_Cob" maxlength="15" size="10" readonly  class="textUpper"/>
                            </td>
                            <td>
                                <input type="text" name="txtIdCicloGPCDesague_Cob" id="txtIdCicloGPCDesague_Cob" maxlength="2" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                <input type="text" name="txtDescCicloGPCDesague_Cob" id="txtDescCicloGPCDesague_Cob"  class="textUpper" size="10"  readonly />                                        
                            </td>
                            <td class="op_1_GPCDesague_Cob">
                                <input type="text" id="txt_idSectorGPCDesague_Cob" name="txt_idSectorGPCDesague_Cob" size="2" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent clasCajasOp1GPCDesague_Cob" tabindex="4"/>
                                <input type="text" id="txt_descSectorGPCDesague_Cob" name="txt_descSectorGPCDesague_Cob" maxlength="15" size="10" readonly class="textUpper clasCajasOp1GPCDesague_Cob"/>
                            </td>
                            <td class="op_2_GPCDesague_Cob">
                                <input type="text" id="txtNumZonaGPCDesague_Cob" name="txtNumZonaGPCDesague_Cob" maxlength="3" size="4" class="tdCent textUpper clasCajasOp2GPCDesague_Cob"  tabindex="5">
                                <input type="text" id="txtTipoZonaGPCDesague_Cob" name="txtTipoZonaGPCDesague_Cob" maxlength="3" size="4" class="textUpper clasCajasOp2GPCDesague_Cob" readonly >
                                <input type="text" id="txtDescZonaGPCDesague_Cob" name="txtDescZonaGPCDesague_Cob" maxlength="15" size="15" class="textUpper clasCajasOp2GPCDesague_Cob" readonly >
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
                                <input type="text" id="txtIdTipoServiceGPCDesague_Cob" name="txtIdTipoServiceGPCDesague_Cob" class="textUpper w15 tdCent" >
                                <input type="text" id="txtDescTipoServiceGPCDesague_Cob" name="txtDescTipoServiceGPCDesague_Cob" class="textUpper w70" readonly>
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
                               <input type="checkbox" id="chkRangoDeudaGPCDesague_Cob" name="chkRangoDeudaGPCDesague_Cob"/>
                               <label for="chkRangoDeudaGPCDesague_Cob" class="lblBold">POR RANGO DE DEUDA</label>                             
                            </td>
                            <td class="tdIzq">
                               <input type="text" id="txtRIDeudaGPCDesague_Cob" size="10" disabled readonly placeholder="000.00" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdDer"/>&nbsp;&nbsp;Y
                               &nbsp;&nbsp;<input type="text" id="txtRMDeudaGPCDesague_Cob" size="10" disabled readonly placeholder="000.00" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdDer"/>
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCDesague_Cob" id="radOpcIgualAGPCDesague_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_IGUAL_A.getInt());%>" checked/><label for="radOpcIgualAGPCDesague_Cob">Igual a</label><br/>                                                              
                           </td>
                           <td class="tdIzq tdMid" rowspan="3" style="border-right: 2px solid skyblue;">
                               <input type="number" id="txtNumMesesGPCDesague_Cob" style="width: 40px" min="2" onkeydown="return permiteOnkeyDown(event, 'num')"/>&ensp;<label>Meses Cortado</label>
                           </td>                                                      
                           <td class="tdDer">
                                <label class="lblBold">(*)N&deg; DE CORTES</label>                            
                            </td>                                                         
                           <td class="">
                               <input type="text" size="12" class="tdCent" id="txtCanCortesGPCDesague_Cob" name="txtCanCortesGPCDesague_Cob" onkeydown="return permiteOnkeyDown(event, 'num')" />
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCDesague_Cob" id="radOpcMayorAGPCDesague_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_MAYOR_A.getInt());%>"/><label for="radOpcMayorAGPCDesague_Cob">Mayor a</label><br/>
                           </td>
                           <td class="tdDer">
                               <label class="lblBold">TOTAL DE CORTES ENCONTRADOS</label>
                           </td>
                           <td>
                               <input type="text" class="txtLabel lbinfo tdCent" id="txtTotalCortesEncontradosGPCDesague_Cob" disabled style="width: 78px !important"/>
                           </td>
                       </tr>
                       <tr>
                           <td>
                               <input type="radio" name="radOpcionesMesesGPCDesague_Cob" id="radOpcMayorIgualAGPCDesague_Cob" value="<%out.print(Parametro.opcionCorteNumMeses_MAYOR_IGUAL_A.getInt());%>"/><label for="radOpcMayorIgualAGPCDesague_Cob">Igual y Mayor a</label>
                           </td>
                           <td class="tdDer">
                               <label class="lblBold">TOTAL DE CORTES POR GENERAR</label>
                           </td>
                           <td>
                               <input type="text" class="txtLabel lbFracaso tdCent" id="txtTotalCortesXGenerarGPCDesague_Cob" disabled style="width: 78px !important"/>
                           </td>
                       </tr>
                    </tbody>                    
                </table>
                <br/>

                <table>
                    <tr>
                        <td valign="top">
                            <div id="tablaZonasGPCDesague_Cob" class="w100 op_2_GPCDesague_Cob"> 
                            </div>
                        </td>
                        <td valign="top">
                            <table id="listCategoriasGPCDesague_Cob">
                            </table>
                        </td>
                        <td>
                            <button type="button" id="btnGenerarPrevioProgramaCortesGPCDesague_Cob" name="btnGenerarPrevioProgramaCortesGPCDesague_Cob" tabindex="6">PREVIO</button>
                        </td>
                    </tr>
                </table>

                <br/>
                <div>
                    <div id="divTablaPrevioProgramaCortesGPCDesague_Cob"></div>
                </div>
                <p></p>
                <br/>
                <div>
                    <button type="button" id="btn_generarProgCortesGPCDesague_Cob" name="btn_generarProgCortesGPCDesague_Cob" tabindex="6">GENERAR PROGRAMA</button>
                    <button type="button" id="btn_imprimirGPCDesague_Cob" name="btn_imprimirGPCDesague_Cob"  tabindex="7">IMPRIMIR PROGRAMA</button>
                </div>
            </div>            
        </div>
    </div>
    <input type="hidden" id="txtHPeriodoGPCDesague_Cob" name="txtHPeriodoGPCDesague_Cob"/>
    <input type="hidden" id="txtNumProgramaCortesGPCDesague_Cob" name="txtNumProgramaCortesGPCDesague_Cob"/>
    <div id="dialog_generarProgramaCortesGPCDesague_Cob"></div>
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
        inicializar_cob_generarProgramaCortesDesague(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito}, objPeriodo,'${listaCategorias}',${listaTipoServiceCAS});
    });
    
</script>