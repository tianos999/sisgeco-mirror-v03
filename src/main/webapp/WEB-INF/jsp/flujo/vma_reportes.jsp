<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>   
<div>  
    <div class="toggler">
        <form action="GenerarReporteVMA.htm"  name="formREP_VMA" method="post" id="formREP_VMA">
            <div id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">Reportes del sistema de VMA</p>
                <div align="center" >
                    <table id="list48REP_VMA" ></table>
                    <div id="plist48REP_VMA"></div>
                </div>
                <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p>
                <p></p>
                <div  class="mensaje" id="msjReporte_VMA"> <span class="lbFracaso"></span> </div>
                <div id="div_Rep_VMA_1" class="divTipoBusqueda_VMA divReporteVMA w90 tdIzq" >
                    <table align="center" cellspacing="1">
                        <tr>
                            <td> 
                                <div id="divPD21Opc"  class="divReporteVMA inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaOpcRep_VMA" name="txtIdProvinciaOpcRep_VMA" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescProvinciaOpcRep_VMA" name="txtDescProvinciaOpcRep_VMA" size="15" readonly />                                
                                </div>
                                <div id="divPD11"  class="divReporteVMA inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaRep_VMA" name="txtIdProvinciaRep_VMA" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescProvinciaRep_VMA" name="txtDescProvinciaRep_VMA" size="15" readonly />
                                </div>
                            </td>
                            <td> 
                                <div id="divPD12Opc" class="divReporteVMA inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DISTRITO </span><br/>
                                    <input type="text"  id="txtIdDistritoOpcRep_VMA" name="txtIdDistritoOpcRep_VMA" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescDistritoOpcRep_VMA" name="txtDescDistritoOpcRep_VMA" size="15"  readonly/>
                                </div>  
                                <div id="divPD12"  class="divReporteVMA inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DISTRITO</span><br/>
                                    <input type="text"  id="txtIdDistritoRep_VMA" name="txtIdDistritoRep_VMA" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescDistritoRep_VMA" name="txtDescDistritoRep_VMA" size="15"  readonly/>
                                </div>  
                            </td>
                            <td>
                                <div id="divPD13"  class="divReporteVMA inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)SECTOR </span><br/>
                                    <input type="text"  id="txtIdSectorRep_VMA" name="txtIdSectorRep_VMA" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescSectorRep_VMA" name="txtDescSectorRep_VMA" size="18"  readonly />
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div id="divPD14"  class="divReporteVMA inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)MANZANA </span><br/>
                                    <input type="text"  id="txtIdMznRep_VMA" name="txtIdMznRep_VMA" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescMznRep_VMA" name="txtDescMznRep_VMA" size="15"  readonly />
                                </div>
                            </td>
                            <td align="center">
                                <div id="divPD15"  class="divReporteVMA inLine"><span>LOTE</span><br/>
                                    <input type="text"  id="txtIdLoteRep_VMA" name="txtIdLoteRep_VMA" size="8" class="tdCent"/>                                    
                                </div>
                            </td>
                            <td align="center">
                                <div id="divPD16"  class="divReporteVMA inLine"><span>SUBLOTE </span><br/>
                                    <input type="text"  id="txtIdSubLoteRep_VMA" name="txtIdSubLoteRep_VMA" size="8" class="tdCent"/>                                    
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td align="center">
                                <div id="divCategoria_VMA_Rep" class="divReporteVMA inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*) CATEGOR&Iacute;A</span><br/>
                                    <input type="text"  id="txtIdCategoriaRep_VMA" name="txtIdCategoriaRep_VMA" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescCategoriaRep_VMA" name="txtDescCategoriaRep_VMA" size="15"  readonly />
                                </div>
                            </td>
                            <td>
                                <div id="divEstadoPotencialUnd_VMA_Rep" class="divReporteVMA inLine">
                                    (*) ESTADO <br>
                                    <input type="text" name="txtIdEstadoUsuarioPotecialRep_VMA" id="txtIdEstadoUsuarioPotecialRep_VMA" maxlength="2" size="5" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                    <input type="text" name="txtdescEstadoUsuarioPotecialRep_VMA" id="txtdescEstadoUsuarioPotecialRep_VMA"  class="tdCent txtBusquedadGeneral" size="15"  readonly />                                        

                                </div>
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="div_Rep_VMA_3"  class="divReporteVMA inLine w90 tdCent">
                    <table class="w90" align="center">
                        <tr>
                            <td class="w30">
                                <div class="w45 inLine">
                                    <label for="txt_fechaInicioRep_Vma">DESDE</label>    
                                </div>
                                <div class="w55 inLine">
                                    <input type="Text" id="txt_fechaInicioRep_Vma" size="23"  class="tdCent" name="txt_fechaInicioRep_Vma" placeholder="dd/mm/yyyy" />  
                                </div>
                            </td>
                            <td class="w30">
                                <div class="w45 inLine">
                                    <label for="txt_fechaFinRep_Vma">HASTA</label>   
                                </div>
                                <div class="w55 inLine">
                                    <input type="Text" id="txt_fechaFinRep_Vma" size="23"   class="tdCent" name="txt_fechaFinRep_Vma" placeholder="dd/mm/yyyy"/>
                                </div>
                            </td> 
                        </tr>
                    </table>
                </div>
                <div id="divRepConexNuevasInst_VMA" class="divReporteVMA cssConexNuevasInst  w75 tdCent">
                    <table width="95%">
                        <tr><td>(*)MES
                                <input type="text" id="txt_id_mesRepConexNuevasInst_VMA" name="txt_id_mesRepConexNuevasInst_VMA" class="w5 textUpper " />
                                <input type="text" id="txt_desc_mesRepConexNuevasInst_VMA" name="txt_desc_mesRepConexNuevasInst_VMA" class="w20 textUpper " readonly />  
                                (*)AÑO
                                <input type="text" id="txt_id_anioRepConexNuevasInst_VMA" name="txt_id_anioRepConexNuevasInst_VMA" class="w5 textUpper " />
                                <input type="text" id="txt_desc_anioRepConexNuevasInst_VMA" name="txt_desc_anioRepConexNuevasInst_VMA" class="w20 textUpper " readonly />
                            </td>
                        </tr>                     
                    </table>
                </div>

                <div class="divReporteVMA" id="divCajaNumInscripcion">
                    <div class="inLineBlock tdIzq" >(*)SUMINISTRO:</div>  
                    <input type="Text" id="txt_numInscripcionRep_Vma"  name="txt_numInscripcionRep_Vma" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="9" size="20"/> 
                </div><br>



                <div id="div_Rep_Excel" class="divPD_CheckExcel divReporteVMA">
                    <input type="checkbox" id="chkExcel_VMA" name="chkExcel_VMA" value="0" /><label for="chkExcel_VMA">Exportar en excel</label>
                </div>
                <br/>
                <div align="center">
                    <table width="85%" >
                        <tr>
                            <td align="right" >
                                <button type="button" id="btnGenerarREP_VMA" name="btnGenerarREP_VMA"  disabled onclick="return generarReporteVMA();" > GENERAR REPORTE</button>
                            </td>
                        </tr>
                    </table>
                </div>
            </div>
        </form>
    </div>
</div>
<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var fechaActualRepVma = '${fechaActual.getFecha()}';
    $(document).ready(function () {
    var mydataReportesVMA = [
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTE_01')">
    {
    num: "1",
            id: "1",
            invdate: "SUMINISTROS CON VMA",
            name: "<input type=radio id=b1REP_VMA name=bREP_VMA value='1'  onclick='habilitar_VMA()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTE_02')">
    {
    num: "2",
            id: "2",
            invdate: "SUMINISTROS SIN VMA PARA IDENTIFICACI\xD3N",
            name: "<input type=radio id=b2REP_VMA name=bREP_VMA value='2'  onclick='habilitar_VMA()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTE_03')">
    {
    num: "3",
            id: "3",
            invdate: "UND FACTURADOS POR EXCEDER VMA",
            name: "<input type=radio id=b3REP_VMA name=bREP_VMA value='3'  onclick='habilitar_VMA()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTE_04')">
    {
    num: "4",
            id: "4",
            invdate: "ESTADO DE AVANCE DEL REGISTRO UND ACTUALIZADO",
            name: "<input type=radio id=b4REP_VMA name=bREP_VMA value='4'  onclick='habilitar_VMA()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTE_05')">
    {
    num: "5",
            id: "5",
            invdate: "RESULTADOS TOMA DE MUESTRA VMA",
            name: "<input type=radio id=b5REP_VMA name=bREP_VMA value='5'  onclick='habilitar_VMA()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTE_06')">
    {
    num: "6",
            id: "6",
            invdate: "ASIGNACION DE PLAZOS (CONTROLES)",
            name: "<input type=radio id=b6REP_VMA name=bREP_VMA value='6'  onclick='habilitar_VMA()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTE_07')">
    {
    num: "7",
            id: "7",
            invdate: "SEGUIMIENTO UND",
            name: "<input type=radio id=b7REP_VMA name=bREP_VMA value='7'  onclick='habilitar_VMA()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_VMA_REPORTE_08')">
    {
    num: "8",
            id: "8",
            invdate: "RECLAMOS TIPO VMA",
            name: "<input type=radio id=b8REP_VMA name=bREP_VMA value='8'  onclick='habilitar_VMA()'/>"
    }
    </security:authorize>
    ];
    after_ready_vma_reportes(${listaEstadoPredio},${listaTipoSuministro},${listaSituacionAgua},${listaAnio},${listaMes},${listaOrigenConexionFisica}, '${fechaActual.getFecha()}',
    ${listaTipoDocumento},${listaSituacionDatComp},${listaCategorias},${listaDiametroCoagua},${listaDiametroCodesa},${listaServicios},${listaTipoSolicitudFactibilidad}, mydataReportesVMA,${listaEstadoUsuariosPotencialesUND});
    inicializar_vma_reportes();
    });
</script>
