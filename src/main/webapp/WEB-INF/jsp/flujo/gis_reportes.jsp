<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>   
<div>  
    <div class="toggler">
        <form action="GenerarReporteVMA.htm"  name="formREP_GIS" method="post" id="formREP_GIS">
            <div id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">Reportes GISTECO</p>
                <div align="center" >
                    <table id="list48REP_GIS" ></table>
                    <div id="plist48REP_GIS"></div>
                </div>
                <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p>
                <p></p>
                <div  class="mensaje" id="msjReporte_GIS"> <span class="lbFracaso"></span> </div>
                <div id="div_Rep_GIS_1" class="divTipoBusqueda_GIS divReporteGIS w90 tdIzq" >
                    <table align="center" cellspacing="1">
                        <tr>
                            <td> 
                                <div id="divPD21Opc"  class="divReporteGIS inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaOpcRep_GIS" name="txtIdProvinciaOpcRep_GIS" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescProvinciaOpcRep_GIS" name="txtDescProvinciaOpcRep_GIS" size="15" readonly />                                
                                </div>
                                <div id="divPD11"  class="divReporteGIS inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaRep_GIS" name="txtIdProvinciaRep_GIS" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescProvinciaRep_GIS" name="txtDescProvinciaRep_GIS" size="15" readonly />
                                </div>
                            </td>
                            <td> 
                                <div id="divPD12Opc" class="divReporteGIS inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DISTRITO </span><br/>
                                    <input type="text"  id="txtIdDistritoOpcRep_GIS" name="txtIdDistritoOpcRep_GIS" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescDistritoOpcRep_GIS" name="txtDescDistritoOpcRep_GIS" size="15"  readonly/>
                                </div>  
                                <div id="divPD12"  class="divReporteGIS inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DISTRITO</span><br/>
                                    <input type="text"  id="txtIdDistritoRep_GIS" name="txtIdDistritoRep_GIS" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescDistritoRep_GIS" name="txtDescDistritoRep_GIS" size="15"  readonly/>
                                </div>  
                            </td>
                            <td>
                                <div id="divPD13"  class="divReporteGIS inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)SECTOR </span><br/>
                                    <input type="text"  id="txtIdSectorRep_GIS" name="txtIdSectorRep_GIS" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescSectorRep_GIS" name="txtDescSectorRep_GIS" size="18"  readonly />
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div id="divPD14"  class="divReporteGIS inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)MANZANA </span><br/>
                                    <input type="text"  id="txtIdMznRep_GIS" name="txtIdMznRep_GIS" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescMznRep_GIS" name="txtDescMznRep_GIS" size="15"  readonly />
                                </div>
                            </td>
                            <td align="center">
                                <div id="divPD15"  class="divReporteGIS inLine"><span>LOTE</span><br/>
                                    <input type="text"  id="txtIdLoteRep_GIS" name="txtIdLoteRep_GIS" size="8" class="tdCent"/>                                    
                                </div>
                            </td>
                            <td align="center">
                                <div id="divPD16"  class="divReporteGIS inLine"><span>SUBLOTE </span><br/>
                                    <input type="text"  id="txtIdSubLoteRep_GIS" name="txtIdSubLoteRep_GIS" size="8" class="tdCent"/>                                    
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td align="center">
                                <div id="divCategoria_GIS_Rep" class="divReporteGIS inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*) CATEGOR&Iacute;A</span><br/>
                                    <input type="text"  id="txtIdCategoriaRep_GIS" name="txtIdCategoriaRep_GIS" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescCategoriaRep_GIS" name="txtDescCategoriaRep_GIS" size="15"  readonly />
                                </div>
                            </td>
                            <td>
                                <div id="divEstadoPotencialUnd_GIS_Rep" class="divReporteGIS inLine">
                                    (*) ESTADO <br>
                                    <input type="text" name="txtIdEstadoUsuarioPotecialRep_GIS" id="txtIdEstadoUsuarioPotecialRep_GIS" maxlength="2" size="5" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                                    <input type="text" name="txtdescEstadoUsuarioPotecialRep_GIS" id="txtdescEstadoUsuarioPotecialRep_GIS"  class="tdCent txtBusquedadGeneral" size="15"  readonly />                                        

                                </div>
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="div_Rep_GIS_3"  class="divReporteGIS inLine w90 tdCent">
                    <table class="w90" align="center">
                        <tr>
                            <td class="w30">
                                <div class="w45 inLine">
                                    <label for="txt_fechaInicioRep_GIS">DESDE</label>    
                                </div>
                                <div class="w55 inLine">
                                    <input type="Text" id="txt_fechaInicioRep_GIS" size="23"  class="tdCent" name="txt_fechaInicioRep_GIS" placeholder="dd/mm/yyyy" />  
                                </div>
                            </td>
                            <td class="w30">
                                <div class="w45 inLine">
                                    <label for="txt_fechaFinRep_GIS">HASTA</label>   
                                </div>
                                <div class="w55 inLine">
                                    <input type="Text" id="txt_fechaFinRep_GIS" size="23"   class="tdCent" name="txt_fechaFinRep_GIS" placeholder="dd/mm/yyyy"/>
                                </div>
                            </td> 
                        </tr>
                    </table>
                </div>
                <div id="divRepConexNuevasInst_GIS" class="divReporteGIS cssConexNuevasInst  w75 tdCent">
                    <table width="95%">
                        <tr><td>(*)MES
                                <input type="text" id="txt_id_mesRepConexNuevasInst_GIS" name="txt_id_mesRepConexNuevasInst_GIS" class="w5 textUpper " />
                                <input type="text" id="txt_desc_mesRepConexNuevasInst_GIS" name="txt_desc_mesRepConexNuevasInst_GIS" class="w20 textUpper " readonly />  
                                (*)AÑO
                                <input type="text" id="txt_id_anioRepConexNuevasInst_GIS" name="txt_id_anioRepConexNuevasInst_GIS" class="w5 textUpper " />
                                <input type="text" id="txt_desc_anioRepConexNuevasInst_GIS" name="txt_desc_anioRepConexNuevasInst_GIS" class="w20 textUpper " readonly />
                            </td>
                        </tr>                     
                    </table>
                </div>

                <div class="divReporteGIS" id="divCajaNumInscripcion">
                    <div class="inLineBlock tdIzq" >(*)SUMINISTRO:</div>  
                    <input type="Text" id="txt_numInscripcionRep_GIS"  name="txt_numInscripcionRep_GIS" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="9" size="20"/> 
                </div><br>



                <div id="div_Rep_Excel" class="divPD_CheckExcel divReporteGIS">
                    <input type="checkbox" id="chkExcel_GIS" name="chkExcel_GIS" value="0" /><label for="chkExcel_GIS">Exportar en excel</label>
                </div>
                <br/>
                <div align="center">
                    <table width="85%" >
                        <tr>
                            <td align="right" >
                                <button type="button" id="btnGenerarREP_GIS" name="btnGenerarREP_GIS"  disabled onclick="return generarReporteGIS();" > GENERAR REPORTE</button>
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
    var fechaActualRepGIS = '${fechaActual.getFecha()}';
    $(document).ready(function () {
        var mydataReportesGIS = [
    <security:authorize access="hasAuthority('PERFIL_GIS_REPORTE_01')">
        {
        num: "1",
                id: "1",
                invdate: "CALCULO DE PERDIDA DE VOLUMEN POR OPERACIÓN, MANTENIMIENTO Y PURGA DE GRIFOS CONTRA INCENDIOS",
                name: "<input type=radio id=b1REP_GIS name=bREP_GIS value='1'  onclick='habilitar_GIS()'/>"
        },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_GIS_REPORTE_01')">
        {
        num: "2",
                id: "2",
                invdate: "CALCULO DE VOLUMEN DE DESPACHO DE CISTERNAS NO MONETARIAS",
                name: "<input type=radio id=b2REP_GIS name=bREP_GIS value='2'  onclick='habilitar_GIS()'/>"
        }
    </security:authorize>
        ];
        after_ready_gis_reportes(${listaAnio},${listaMes}, mydataReportesGIS, '${fechaActual.getFecha()}');
        inicializar_gis_reportes();
    });
</script>
