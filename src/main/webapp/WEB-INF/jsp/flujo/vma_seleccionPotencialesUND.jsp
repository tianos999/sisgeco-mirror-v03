<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">SELECCIÓN DE POTENCIALES UND</p>
        <hr />
        <div id="mensajeSPU_VMA" class="mensaje">
            <span class="lbinfo">SELECCIÓN DE POTENCIALES USUARIOS NO DOMESTICAS(UND)</span>
        </div>
        <hr>
        <br>
        <div>
            <div style="width: 50%" class="tdIzq tdMid">
                <input type="radio" name="miRadioTipoBusquedaSPU_VMA" checked id="rbtRadioParametrosSPU_VMA" value="2"/>
                <label for="rbtRadioParametrosSPU_VMA"> B&Uacute;SQUEDA GENERAL</label>
                <input type="radio" name="miRadioTipoBusquedaSPU_VMA" id="rbtRadioSuministroSPU_VMA" value="1"/> 
                <label for="rbtRadioSuministroSPU_VMA"> B&Uacute;SQUEDA POR SUMINISTRO</label>
            </div>
        </div>
        <div id="divTipoBusquedaGeneralSPU_VMA">
            <table width="100%" align="center" cellspacing="6">
                <tbody>                                                          
                    <tr>
                        <td class="tdCent">
                            (*) PROVINCIA <br>
                            <input type="text" name="txtIdProvinciaSPU_VMA" id="txtIdProvinciaSPU_VMA" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                            <input type="text" name="txtDescProvinciaSPU_VMA" id="txtDescProvinciaSPU_VMA" maxlength="15" size="15" class="textUpper" readonly />
                        </td>
                        <td class="tdCent">
                            (*) DISTRITO <br>
                            <input type="text" name="txtIdDistritoSPU_VMA" id="txtIdDistritoSPU_VMA" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                            <input type="text" name="txtDescDistritoSPU_VMA" id="txtDescDistritoSPU_VMA" maxlength="15" size="15" class="textUpper" readonly/>
                        </td>
                        <td class="tdCent">
                            (*) CATEGOR&Iacute;A <br>
                            <input type="text" name="txtIdCategoriaSPU_VMA" id="txtIdCategoriaSPU_VMA" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                            <input type="text" name="txtDescCategoriaSPU_VMA" id="txtDescCategoriaSPU_VMA"  class="tdCent" size="15"  readonly />                                        
                        </td>
                        <td class="tdCent">
                            (*) EST. CONEX. DESAG. <br>
                            <input type="text" name="txtIdEstadoConDesSPU_VMA" id="txtIdEstadoConDesSPU_VMA" maxlength="2" size="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                            <input type="text" name="txtDesEstadoConDesSPU_VMA" id="txtDesEstadoConDesSPU_VMA" maxlength="15" size="15" class="textUpper" readonly />
                        </td>
                        <td rowspan="2">
                            <button type="button" name="btn_BuscarGeneralSPU_VMA" id="btn_BuscarGeneralSPU_VMA" align="right"  tabindex="5">BUSCAR</button>  
                        </td>
                    </tr>
                    <tr>
                        <td  class="tdCent">
                            (*) CIIU (CLASIFICACI&Oacute;N INDUSTRIAL INTERN. UNIFORME)<br>
                            <input type="text" name="txtIdCIIUSPU_VMA" id="txtIdCIIUSPU_VMA" maxlength="5" size="3" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                            <input type="text" name="txtDescCIIUSPU_VMA" id="txtDescCIIUSPU_VMA" maxlength="15" size="40" class="textUpper" readonly/>
                        </td>
                        <td class="tdCent">
                            M&Iacute;NIMO CONSUMO PROM. <br>
                            <input type="text" name="txtMinConsPromSPU_VMA" id="txtMinConsPromSPU_VMA" maxlength="5" size="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="2"/>
                        </td>
                        <td class="tdCent">
                            M&Aacute;XIMO CONSUMO PROM. <br>
                            <input type="text" name="txtMaxConsPromSPU_VMA" id="txtMaxConsPromSPU_VMA" maxlength="5" size="12" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')"  tabindex="3"/>
                        </td>
                         <td class="tdCent">
                            DIRECCION <br>
                            <input type="text" name="txtDireccionSPU_VMA" id="txtDireccionSPU_VMA" maxlength="20" size="12" class="tdCent"  tabindex="3"/>
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>
        <div id="divTipoBusquedaSuministroSPU_VMA">
            <table width="60%" align="center">
                <tbody>                                                          
                    <tr>
                        <td>
                            (*) N&Uacute;M. INSCRIPCI&Oacute;N <input type="text" name="txtNumInscripcionSPU_VMA" id="txtNumInscripcionSPU_VMA" maxlength="8" size="15" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="1" />
                        </td>     
                        <td>
                            <button type="button" name="btn_BuscarPorSuministroSPU_VMA" id="btn_BuscarPorSuministroSPU_VMA" align="right"  tabindex="5">BUSCAR</button>  
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>
        <div>
            <table id="tblUsuariosSeleccionPotencialesSPU_VMA"></table>
            <div id="pTblUsuariosSeleccionPotencialesSPU_VMA"></div>
        </div>
        <br>  
        <br/>
        <div>
            <button type="button" id="btnGuardarPotencialesUNDSPU_VMA" name="btnGuardarPotencialesUNDSPU_VMA">GUARDAR</button>
            <button type="button" id="btnImprimirPDFPotencialesUNDSPU_VMA" name="btnImprimirPDFPotencialesUNDSPU_VMA">IMPRIMIR PDF</button>
            <button type="button" id="btnExportarExcelPotencialesUNDSPU_VMA" name="btnExportarExcelPotencialesUNDSPU_VMA">EXPORTAR EXCEL</button>           
        </div>
    </div>
    <input type="hidden" id="txtHFlujoSPU_VMA" name="txtHFlujoSPU_VMA" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
    </div>

    <div id="dialog-ConfirmaGuardarPotencialesUNDSPU_VMA">
    </div>
   
    <script type="text/javascript">

        $(document).ready(function () {
            inicializar_vma_seleccionPotencialesUND(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito},${listaCategorias},${listaCIIU},${listaSituacionDesague});
        });
        var fechaActual = '${fechaActual.getFecha()}';
</script>
