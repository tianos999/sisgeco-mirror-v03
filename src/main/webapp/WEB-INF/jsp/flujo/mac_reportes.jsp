<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<div class="toggler">
    <form action=""  name="formREP_MAC" method="post" id="formREP_MAC">
        <div  id="effect"  class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Reportes de MAC</p>
            <br />
            <!--                
            <input id="txt_num_servicio_areaRep_Mac">
            <input id="txt_desc_servicio_areaRep_Mac">
            -->
            <div id="tabsREP_Mac" class="h380px w95" >
                <ul>
                    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_COMERCIALIZACION')">
                        <li><a id="tMacREP_Mac" href="#tabsMacREP_Mac">COMERCIALIZACI&Oacute;N</a></li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_CONVENIOS')">
                        <li><a id="tConvenioREP_Mac" href="#tabsConvenioREP_Mac">CONVENIOS</a></li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_PROBLEMAS')">
                        <li><a id="tProblemaREP_Mac" href="#tabsProblemaREP_Mac">PROBLEMAS</a></li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_RECLAMOS')">
                        <li><a id="tReclamosREP_Mac" href="#tabsReclamosREP_Mac">RECLAMOS</a></li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_DESPAGUA')">
                        <li><a id="tDespachoAguaREP_Mac" href="#tabsDespachoAguaREP_Mac">DESPACHO AGUA</a></li>
                        </security:authorize>
                        <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_OTROS')">
                        <li><a id="tOtrosREP_Mac" href="#tabsOtrosREP_Mac">OTROS</a></li>
                        </security:authorize>
                </ul>
                <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_COMERCIALIZACION')">
                    <div id="tabsMacREP_Mac" align="center">
                        <table id="listMacREP_MAC" ></table>
                        <div id="plistMacREP_MAC"></div>
                    </div>    
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_CONVENIOS')">
                    <div id="tabsConvenioREP_Mac">
                        <table id="listConvREP_MAC"></table>
                        <div id="plistConvREP_MAC"></div>
                    </div>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_PROBLEMAS')">
                    <div id="tabsProblemaREP_Mac">
                        <table id="listProbREP_MAC"></table>
                        <div id="plistProbREP_MAC"></div>
                    </div>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_RECLAMOS')">
                    <div id="tabsReclamosREP_Mac">
                        <table id="listReclamoREP_MAC"></table>
                        <div id="plistReclamoREP_MAC"></div>
                    </div>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_DESPAGUA')">
                    <div id="tabsDespachoAguaREP_Mac">
                        <table id="listDespachoAguaREP_MAC"></table>
                        <div id="plistDespachoAguaREP_MAC"></div>
                    </div>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_MAC_REPORTES_OTROS')">
                    <div id="tabsOtrosREP_Mac">
                        <table id="listOtrosREP_MAC"></table>
                        <div id="plistOtrosREP_MAC"></div>
                    </div>
                </security:authorize>
            </div>

            <p class="titulo1 ui-widget-header ui-corner-all">Par&Aacute;metros del reporte</p>
            <div id="mensaje_MAC_REP" class="mensaje tdCent">
            </div>
            <div id="div_Rep_Mac_5" class="divReporteMac w90 tdCent" >
                <table class="w80" align="center">
                    <tr>
                        <td colspan="2" class="tdCent w30" >
                            <div id="divPDMac51"  class="divReporteMac inLine">(*) SUMINISTRO :
                                <input type="text"  id="txtnum_inscripcionRep_Mac" name="txtnum_inscripcionRep_Mac" size="40" class="tdCent" maxlength="20" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                            </div>   
                        </td>
                    </tr>
                </table>
            </div>

            <div id="divBtnGroupDespachoAgua" class="divReporteMac inLine">
                <table>
                    <tr><td><input type="radio" name="rbDespachoAgua" checked="checked" id="rbDA_Mes_Anio" value="1"/><label for="rbDA_Mes_Anio">MES Y A&Ntilde;O</label></td>
                        <td><input type="radio" name="rbDespachoAgua" id="rbDA_Rango_Fechas" value="2"/><label for="rbDA_Rango_Fechas">RANGO DE FECHAS</label></td>
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Mac_OpcionesTipoBusqueda" class="divReporteMac w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr>
                        <td id="item01_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioLugarFechaReclamo_Rep_Mac" checked onclick="cargar_div_tipoBusqueda_Mac('1');"/>
                            <label for="rbtRadioLugarFechaReclamo_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('1');"> FECHA RECLAMO</label>
                        </td>                            
                        <td id="item02_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioLugarFechaFinReclamo_Rep_Mac" checked onclick="cargar_div_tipoBusqueda_Mac('2');"/>
                            <label for="rbtRadioLugarFechaFinReclamo_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('2');"> FECHA FINALIZACI&Oacute;N RECLAMO</label>
                        </td>
                        <td id="item03_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioNumeroReclamo_Rep_Mac"onclick="cargar_div_tipoBusqueda_Mac('3');" /> 
                            <label for="rbtRadioNumeroReclamo_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('3');"> N° DE RECLAMO</label>
                        </td>
                        <td id="item04_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioNumeroSuministro_Rep_Mac"onclick="cargar_div_tipoBusqueda_Mac('4');" /> 
                            <label for="rbtRadioNumeroSuministro_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('4');"> N° DE SUMINISTRO</label>
                        </td>
                        <td id="item05_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioFechaReconsideracion_Rep_Mac" checked onclick="cargar_div_tipoBusqueda_Mac('5');"/>
                            <label for="rbtRadioFechaReconsideracion_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('5');"> FECHA RECONSIDERACION</label>
                        </td>
                        <td id="item06_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioFechaApelacion_Rep_Mac" checked onclick="cargar_div_tipoBusqueda_Mac('6');"/>
                            <label for="rbtRadioFechaApelacion_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('6');"> FECHA APELACION</label>
                        </td>
                    </tr>
                    <tr>
                        <td id="item07_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioFechaNegociacionReclamo_Rep_Mac" checked onclick="cargar_div_tipoBusqueda_Mac('7');"/>
                            <label for="rbtRadioFechaNegociacionReclamo_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('7');"> FECHA NEGOCIACION RECLAMO</label>
                        </td>                            
                        <td id="item08_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioFechaNegociacionReconsideracion_Rep_Mac" checked onclick="cargar_div_tipoBusqueda_Mac('8');"/>
                            <label for="rbtRadioFechaNegociacionReconsideracion_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('8');"> FECHA NEGOCIACION DE RECONSIDERACIÓN</label>
                        </td>
                        <td id="item09_TipoBusqueda_Rep_Mac" class="divReporteMac">
                            <input type="radio" name="miRadioTipoBusqueda_Mac" id="rbtRadioFechaActaExtrajudicial_Rep_Mac" checked onclick="cargar_div_tipoBusqueda_Mac('9');"/>
                            <label for="rbtRadioFechaActaExtrajudicial_Rep_Mac" onclick="cargar_div_tipoBusqueda_Mac('9');"> FECHA ACTA EXTRAJUDICIAL</label>
                        </td>
                    </tr>
                </table>
                <br>
                <input type="text" class="hidden" id="txtTipoBusqueda_Rep_Mac" name="txtTipoBusqueda_Rep_Mac" hidden>
            </div>
            <!--
            <div id="div_Rep_Mac_TipoBusquedaReporte9" class="divReporteMac w90 tdIzq" >
                <table align="center" cellspacing="5">
                    <tr>
                        <td id="tipoBusquedaReporte9_Rep_Mac">
                            <input type="radio" name="rdoTipoBusquedaReporte9_Mac" id="rdoTipoBusquedaFechaReclamo_Rep_Mac" checked onclick="cargar_div_tipoBusquedaReporte9_Mac('1');"/>
                            <label for="rdoTipoBusquedaFechaReclamo_Rep_Mac" onclick="cargar_div_tipoBusquedaReporte9_Mac('1');"> FECHA DE RECLAMO</label>
                        </td>
                        <td id="tipoBusquedaReporte9_Rep_Mac">
                            <input type="radio" name="rdoTipoBusquedaReporte9_Mac" id="rdoTipoBusquedaSuministro_Rep_Mac" onclick="cargar_div_tipoBusquedaReporte9_Mac('2');"/>
                            <label for="rdoTipoBusquedaSuministro_Rep_Mac" onclick="cargar_div_tipoBusquedaReporte9_Mac('2');"> NUMERO DE SUMINISTRO</label>
                        </td>
                    </tr>
                </table>
                <br>
                <input type="text" class="hidden" id="txtTipoBusquedaReporte9_Rep_Mac" name="txtTipoBusquedaReporte9_Rep_Mac" hidden>
            </div>
            -->
            <div id="div_numeroDocumento_Rep_Mac"  class="div_Rep_Mac_TipoBusqueda divReporteMac w80 tdCent">
                <div class="inLineBlock tdIzq">(*)N&Uacute;MERO : </div>  <input type="text" id="txt_numeroDocumentoREP_MAC" onkeydown="return permiteOnkeyDown(event, 'num');" name="txt_numeroDocumentoREP_MAC" />
            </div> 
            <div id="div_Rep_Mac_1" class="divReporteMac div_Rep_Mac_TipoBusqueda w90 tdCent" >
                <table class="w90" align="center">
                    <tr>
                        <td class="w30">
                            <div id="divPDMac11"  class="divReporteMac inLine">
                                <div class="w45 inLine">(*)PROVINCIA</div>
                                <div class="w55 inLine">
                                    <input type="text"  id="txtIdProvinciaRep_Mac" name="txtIdProvinciaRep_Mac" size="5" class="tdCent"/>
                                    <input type="hidden"  id="txtIdProvinciaRep_Mac_H" name="txtIdProvinciaRep_Mac_H"/>
                                    <input type="text"  id="txtDescProvinciaRep_Mac" name="txtDescProvinciaRep_Mac" size="15" readonly />
                                </div>
                            </div>   
                        </td>
                        <td class="w30">
                            <div id="divPDMac12"  class="divReporteMac inLine">
                                <div class="w45 inLine">(*)DISTRITO</div>
                                <div class="w55 inLine">
                                    <input type="text"  id="txtIdDistritoRep_Mac" name="txtIdDistritoRep_Mac" size="5" class="tdCent"/>
                                    <input type="hidden"  id="txtIdDistritoRep_Mac_H" name="txtIdDistritoRep_Mac_H"/>
                                    <input type="text"  id="txtDescDistritoRep_Mac" name="txtDescDistritoRep_Mac" size="15"  readonly/>
                                </div>
                            </div>
                        </td> 
                    </tr>
                </table> 
                <br>
            </div>            
            <div id="div_Rep_Mac_2" class="divReporteMac w90 tdCent" >
                <table class="w80" align="center">
                    <tr>
                        <td class="tdCent w30" >
                            <div id="divPDMac21"  class="divReporteMac inLine">(*)COD. MEDIDOR
                                <input type="text"  id="txtIdMedidorRep_Mac" name="txtIdMedidorRep_Mac" size="30" class="tdCent" maxlength="20"/>
                            </div>   
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Mac_10"  class="divReporteMac w90 tdCent">
                <table class="w90" align="center">
                    <tr>     
                        <td class="w30">
                            (*)ESTADO&nbsp;&nbsp;&nbsp;
                            <input type="text"  id="txtIdEstadoAtencionProbRep_Mac" name="txtIdEstadoAtencionProbRep_Mac" size="5" class="tdCent"/>                                
                            <input type="text"  id="txtDescEstadoAtencionProbRep_Mac" name="txtDescEstadoAtencionProbRep_Mac" size="15" readonly />
                        </td>
                        <td class="w30">      
                            (*)MODALIDAD
                            <input type="text"  id="txtIdModalidadProbRep_Mac" name="txtIdModalidadProbRep_Mac" size="5" class="tdCent"/>                                
                            <input type="text"  id="txtDescModalidadProbRep_Mac" name="txtDescModalidadProbRep_Mac" size="15" readonly />
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Mac_8" class="divReporteMac w90 tdCent" >

                <table class="w90" align="center">
                    <tr>
                        <td class="w30">
                            <!--                                <div class="inLineBlock  tdCent">(*)USUARIO : </div>  <input type="text"  id="txt_usuarioRep_Mac" size="23"  class="tdCent" name="txt_usuarioRep_Mac"  />-->
                            USUARIO&nbsp;&nbsp; 
                            <input id="txt_id_usuarioRep_Mac" name="txt_id_usuarioRep_Mac" class="w20 textUpper tdCent" >
                            <input id="txt_desc_usuarioRep_Mac" name="txt_desc_usuarioRep_Mac" class="w45 textUpper" readonly> 
                        </td>
                        <td class="w30">
                            <!--                                <div class="inLineBlock  tdCent">(*)AREA : </div>  <input type="Text" id="txt_areaRep_Mac" size="23"   class="tdCent" name="txt_areaRep_Mac" /><br>                    -->
                            AREA&nbsp;&nbsp; 
                            <input id="txt_id_areaRep_Mac" name="txt_id_areaRep_Mac" class="w15 textUpper tdCent" >
                            <input id="txt_desc_areaRep_Mac" name="txt_desc_areaRep_Mac" class="w35 textUpper" readonly> 
                        </td> 
                    </tr>
                </table>
            </div>
            <div id="div_ChkRangoFechas_Rep_Mac" class="divReporteMac w90 tdCent inLine">
                <input type="checkbox" id="chkRangoFechas_Rep_Mac" name="chkRangoFechas_Rep_Mac" /><label for="chkRangoFechas_Rep_Mac">FILTRAR POR FECHAS</label>
            </div>
            <div id="div_Rep_Mac_3"  class="divReporteMac div_Rep_Mac_TipoBusqueda w90 tdCent">
                <table class="w90" align="center">
                    <tr>
                        <td class="w30">
                            <div class="w45 inLine">
                                <label for="txt_fechaInicioRep_Mac">DESDE</label>    
                            </div>
                            <div class="w55 inLine">
                                <input type="Text" id="txt_fechaInicioRep_Mac" size="23"  class="tdCent" name="txt_fechaInicioRep_Mac" placeholder="dd/mm/yyyy" />  
                            </div>
                        </td>
                        <td class="w30">
                            <div class="w45 inLine">
                                <label for="txt_fechaFinRep_Mac">HASTA</label>   
                            </div>
                            <div class="w55 inLine">
                                <input type="Text" id="txt_fechaFinRep_Mac" size="23"   class="tdCent" name="txt_fechaFinRep_Mac" placeholder="dd/mm/yyyy"/>
                            </div>
                        </td> 
                    </tr>
                </table>
            </div>
            <br>
            <div id="div_Rep_Mac_RecFin" class="divReporteMac div_Rep_Mac_TipoBusqueda w90 tdCent" >
                <table class="w80" align="center">
                    <tr>
                        <td class="tdCent w30" >
                            <div class="inLine">(*)ESTADO PROCESO: </div>
                            <div class="w55 inLine">
                                    <input type="text"  id="txtIdEstadoProcesoReclamoRep_Mac" name="txtIdEstadoProcesoReclamoRep_Mac" size="5" class="tdCent"/>                                    
                                    <input type="text"  id="txtDescEstadoProcesoReclamoRep_Mac" name="txtDescEstadoProcesoReclamoRep_Mac" size="15"  readonly/>
                            </div>
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Mac_Problemas"  class="divReporteMac w90 tdCent">
                <table class="w90" align="center">
                    <tr>
                        <td class="w30">
                            <div class="w45 inLine">(*) TIPO PROBLEMA</div>
                            <div class="w55 inLine">
                                <input type="text"  id="txtIdTipoProblemaRep_Mac" name="txtIdTipoProblemaRep_Mac" size="5" class="tdCent"/>
                                <input type="text"  id="txtDesTipoProblemaRep_Mac" name="txtDesTipoProblemaRep_Mac" size="56" readonly />
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td class="w30">
                            <div class="w45 inLine">(*) PROBLEMA</div>
                            <div class="w55 inLine">
                                <input type="text"  id="txtIdProblemaRep_Mac" name="txtIdProblemaRep_Mac" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescProblemaRep_Mac" name="txtDescProblemaRep_Mac" size="70" readonly />
                            </div>
                        </td>
                    </tr>
                </table>
            </div>
            <div id="div_Rep_Mac_12"  class="divReporteMac w90 tdCent">
                <table class="w80" align="center">
                    <tr >
                        <td class="tdDer w55">
                            (*)&nbsp;ESTADO ATENCI&Oacute;N&nbsp;&nbsp;
                        </td>
                        <td>
                            <input type="text"  id="txtIdEstadoAtencionSolicitudRep_Mac" name="txtIdEstadoAtencionSolicitudRep_Mac" size="5" class="tdCent"/>                                                                
                        </td>
                        <td class="tdIzq">
                            <input type="text"  id="txtDescEstadoAtencionSolicitudRep_Mac" name="txtDescEstadoAtencionSolicitudRep_Mac" size="20" readonly />
                        </td> 
                    </tr>
                    <tr>
                        <td class="tdDer">
                            (*)&nbsp;ESTADO PAGO&nbsp;&nbsp;
                        </td>
                        <td>
                            <input type="text"  id="txtIdEstadoPagoSolicitudRep_Mac" name="txtIdEstadoPagoSolicitudRep_Mac" size="5" class="tdCent"/>                                                                
                        </td>
                        <td class="tdIzq">
                            <input type="text"  id="txtDescEstadoPagoSolicitudRep_Mac" name="txtDescEstadoPagoSolicitudRep_Mac" size="20" readonly />
                        </td> 
                    </tr>
                    <tr>
                        <td class="tdDer">
                            (*)&nbsp;&Aacute;REA ACTUAL&nbsp;&nbsp;
                        </td>
                        <td>
                            <input type="text"  id="txtIdAreaSolicitudRep_Mac" name="txtIdAreaSolicitudRep_Mac" size="5" class="tdCent"/>                                
                        </td>
                        <td class="tdIzq">
                            <input type="text"  id="txtDescAreaSolicitudRep_Mac" name="txtDescAreaSolicitudRep_Mac" size="20" readonly />
                        </td>
                    </tr>
                    <tr>
                        <td class="tdDer">
                            (*)&nbsp;SERVICIO SOLICITADO&nbsp;&nbsp;
                        </td>
                        <td>
                            <input type="text"  id="txtIdServicioSolicitadoRep_Mac" name="txtIdServicioSolicitadoRep_Mac" size="5" class="tdCent"/>                                
                        </td>
                        <td>
                            <input type="text"  id="txtDescServicioSolicitadoRep_Mac" name="txtDescServicioSolicitadoRep_Mac" size="40" readonly />
                        </td>
                    </tr>
                </table>
            </div>
            <div id="divBtnGroupTipoFechaNegociacion" style="padding: 6px;border-radius: 10px;width: 200px;display: block;position: relative;text-align: left;left: 20px;" class="divReporteMac "><!--inLine sirve para preguntar si se toma fecha de reclamo o fecha de negociacion programada-->
                <br><table>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;BUSCAR POR FECHA DE :<br><br>
                    <tr><input type="radio" name="rbTipoFechaNegociacion" checked="checked" id="rbDA_Fecha_Reclamo" value="1"/><label for="rbDA_Fecha_Reclamo"> RECLAMO</label></tr><br>
                    <tr><input type="radio" name="rbTipoFechaNegociacion" id="rbDA_Fecha_Negociacion_Programada" value="2"/><label for="rbDA_Fecha_Negociacion_Programada"> NEGOCIACI&Oacute;N PROGRAMADA</label></tr><br>
                    <tr><input type="radio" name="rbTipoFechaNegociacion" id="rbDA_Fecha_Negociacion_Realizada" value="3"/><label for="rbDA_Fecha_Negociacion_Realizada"> NEGOCIACI&Oacute;N REALIZADA</label></tr>
                </table>
            </div>
            <div id="divBtnGroupTipoFechaRefacturacion" style="padding: 6px;border-radius: 10px;width: 200px;display: block;position: relative;text-align: left;left: 20px;" class="divReporteMac "><!--inLine sirve para preguntar si se toma fecha de reclamo o fecha de negociacion programada-->
                <br><table>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;BUSCAR POR FECHA DE :<br>
                    <tr><input type="radio" name="rbTipoFechaRefacturacion" checked="checked" id="rbDA_Fecha_Reclamo_rbTipoFechaRefacturacion" value="1"/><label for="rbDA_Fecha_Reclamo_rbTipoFechaRefacturacion"> RECLAMO</label></tr><br>
                    <tr><input type="radio" name="rbTipoFechaRefacturacion" id="rbDA_Fecha_Refacturacion_rbTipoFechaRefacturacion" value="2"/><label for="rbDA_Fecha_Refacturacion_rbTipoFechaRefacturacion"> REBAJA</label></tr><br>
                    <input type="hidden"  id="txt_rbTipoFechaRefacturacion" name="txt_rbTipoFechaRefacturacion">
                </table>
            </div>
            <div id="div_Rep_Mac_6" class="divReporteMac  w90 tdCent">
                <table class="w90" align="center">
                    <tr>
                        <td class="w30 tdCent"> 
                            &nbsp;&nbsp;&nbsp;(*)MES
                            <input id="txt_id_mesRep_Mac" name="txt_id_mesRep_Mac" class="w10 textUpper tdCent" />
                            <input id="txt_desc_mesRep_Mac" name="txt_desc_mesRep_Mac" class="w35 textUpper " readonly />  
                        </td>
                        <td class="w30 tdCent">
                            <!--div id="txtAnioRep_Mac"-->
                            &nbsp;&nbsp;&nbsp;(*)A&Ntilde;O
                            <input id="txt_id_anioRep_Mac" name="txt_id_anioRep_Mac" class="w10 textUpper tdCent" />
                            <input id="txt_desc_anioRep_Mac" name="txt_desc_anioRep_Mac" class="w35 textUpper " readonly /> 
                            <!--/div-->
                        </td> 
                    </tr>
                </table>
            </div>

            <div id="div_AnioRep_Mac" class="divReporteMac  w90 tdCent">
                &nbsp;&nbsp;&nbsp;(*)A&Ntilde;O
                <input id="txt_id_DA_anioRep_Mac" name="txt_id_DA_anioRep_Mac" class="w5 textUpper tdCent" />
                <input id="txt_desc_DA_anioRep_Mac" name="txt_desc_DA_anioRep_Mac" class="w20 textUpper " readonly />
            </div>

            <div id="div_Rep_Mac_7" class="divReporteMac w90 tdCent" >
                (*)N&Uacute;MERO DE RECLAMO&nbsp;&nbsp;&nbsp;<input type="text"  id="txtNumReclamoRep_Mac" placeholder="B&Uacute;SQUEDA AVANZADA CON F3" name="txtNumReclamoRep_Mac" size="30" class="tdCent" maxlength="20" onkeydown="return permiteOnkeyDown(event, 'num')"/>
            </div>
            <div id="divChkDetallado"  class="divReporteMac tdIzq inLine"><input type="checkbox" id="chkDetallado_REP_MEd" name="chkDetallado_REP_MEd" value="1"/><label for="chkDetallado_REP_MEd">VER REPORTE DETALLADO</label></div><br />
            <div id="divRepLiquidacionDespachoAguaRep_Mac" class="divReporteMac w90 tdCent">
                <label for="txtIdPozoDespachoRep_Mac">(*)POZO AGUA</label>
                <input  type="text" id="txtIdPozoDespachoRep_Mac" name="txtIdPozoDespachoRep_Mac" size="5" class="tdCent" />
                <input  type="text" id="txtDescPozoDespachoRep_Mac" name="txtDescPozoDespachoRep_Mac" size="35" class="tdCent" disabled/>&ensp;&ensp;&ensp;
                <label class="inLineBlock  tdCent" for="txtFechaDespachoRep_Mac">(*)D&Iacute;A DESPACHO</label>  <input type="text" id="txtFechaDespachoRep_Mac" size="23"  class="tdCent" name="txtFechaDespachoRep_Mac" readonly />
            </div>
            <div  id="divTipoDocumentoRep_Mac"  class="divReporteMac inLine tdCent" >
                <!--<div class="inLine">-->
                <div class="inLineBlock tdDer w15">(*)TIPO DOCUMENTO</div>
                <input type="text"  id="txtIdTipoDocumentoRep_Mac" name="txtIdTipoDocumentoRep_Mac" size="5" class="tdCent"/>
                <input type="text"  id="txtDescTipoDocumentoRep_Mac" name="txtDescTipoDocumentoRep_Mac" readonly />
                <!--</div>-->
            </div>
            <div id="divNumeroDocumentoRep_Mac"  class="divReporteMac inLine">(*)N° DOCUMENTO
                <input type="text"  id="txtNumeroDocumentoRep_Mac" name="txtNumeroDocumentoRep_Mac" size="20" class="tdCent" maxlength="20"/>
            </div>
            <div id="div_Rep_Mac_finalizadoAutomatico_Mac" class="divPD_CheckFinalizadoAutomaticoRep_Mac div_Rep_Mac_TipoBusqueda divReporteMac">
                <input type="checkbox" id="chkFinalizadoAutomaticoRep_Mac" name="chkFinalizadoAutomaticoRep_Mac" value="0" /><label for="chkFinalizadoAutomaticoRep_Mac">Finalizado Autom&aacute;tico</label>
                <br><br>
            </div>
            <div id="div_Rep_Mac_DocUsuario" class="divReporteMac w90 tdCent" >

                <table class="w90" align="center">
                    <tr>
                        <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_12_SUPERVISOR')">
                            <td class="w55">
                                (*)USUARIO&nbsp;&nbsp; 
                                <input id="txtIdUsuarioRep_Mac" name="txtIdUsuarioRep_Mac" class="textUpper tdCent" size="8">
                                <input id="txtDescUsuarioRep_Mac" name="txtDescUsuarioRep_Mac" class="textUpper" readonly size="30"> 
                            </td>
                        </security:authorize>
                        <td class="w45">
                            (*)DOCUMENTO&nbsp;&nbsp; 
                            <input id="txtIdDocumentoRep_Mac" name="txtIdDocumentoRep_Mac" class="textUpper tdCent" size="5">
                            <input id="txtDescDocumentoRep_Mac" name="txtDescDocumentoRep_Mac" class="textUpper" size="20" readonly> 
                        </td> 
                    </tr>
                </table>
                <br/>
            </div>
            <div id="div_Rep_Mac_NumOficio" class="tdCent divReporteMac"> 
                                <strong>N&deg; OFICIO</strong> &nbsp;
                                <input type="text" id="txtOficioRep_Mac" name="txtOficioRep_Mac" size="10" class="tdCent" />
                                <input type="text" id="txtIdCorrZonalRep_MAC" name="txtIdCorrZonalRep_MAC" size="2" class="tdCent h15px" />
                                <input type="text" id="txtDescZonalRep_MAC" name="txtDescZonalRep_MAC" size="20" class="tdIzq h15px" disabled="" placeholder="SELECCIONE ZONAL"/>
                                <input type="hidden"  id="txtNumeroOficio" name="txtNumeroOficio">

            </div>

            <div id="div_Rep_Mac_11" class="divPD_CheckExcelRep_Mac divReporteMac">
                <input type="checkbox" id="chkExcelRep_Mac" name="chkExcelRep_Mac" value="0" class="tdMid"/><label for="chkExcelRep_Mac" class="tdMid">Exportar en excel</label>
            </div>
            <br/><br />
            <div class="tdDer w85">
                <button type="button" id="btnGenerarREP_MAC" name="btnGenerarREP_MAC" onclick="return generarReporteMAC();" >GENERAR REPORTE</button>
                <input style="display: none" type="radio" id="txtHHHMacRep_Mac" name="bMacREP_MAC"/>
                <!--                    <input style="display: none" type="radio" id="txtHHHConvRep_Mac" name="bConvREP_MAC"/>
                                    <input style="display: none" type="radio" id="txtHHHProbRep_Mac" name="bProbREP_MAC"/>-->
            </div>
            <input type="hidden"  id="txtIdCorrConvenioREP_MAC" name="txtIdCorrConvenioREP_MAC"/>
            <input type="hidden"  id="txtIdTablaREP_MAC" name="txtIdTablaREP_MAC"/>
            <div id="dialog-opcRepHistRecREP_MAC" style="padding-left: 30px">
                <input type="checkbox" id="radSoloReclamosREP_MAC" value="1" name="radSoloReclamosREP_MAC"/><label for="radSoloReclamosREP_MAC">S&Oacute;LO RECLAMOS</label><br/>
                <input type="checkbox" id="radSoloReconsideracionesREP_MAC" value="2" name="radSoloReconsideracionesREP_MAC"/><label for="radSoloReconsideracionesREP_MAC">S&Oacute;LO RECONSIDERACIONES</label><br/>
                <input type="checkbox" id="radSoloApelacionesREP_MAC" value="3" name="radSoloApelacionesREP_MAC"/><label for="radSoloApelacionesREP_MAC">S&Oacute;LO APELACIONES</label><br/>
                <input type="checkbox" id="radTodasOpcionesREP_MAC" value="-1" name="radTodasOpcionesREP_MAC"/><label for="radTodasOpcionesREP_MAC">TODOS</label><br/>
                <input type="hidden" id="txtOpcionRepHistRecREP_MAC"/>
            </div>
        </div>            
    </form>
</div>
<script type="text/javascript">
    var listaProvincias = ${listaProvincias};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};
    var usuarioLogueagoRepMac = ": <strong>" + $("#spnUsuarioLogueadoSisgeco").html() + "</strong>";
    var fechaActualRepMac = '${fechaActual.getFecha()}';
    $(document).ready(function () {
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_12_SUPERVISOR')">
    usuarioLogueagoRepMac = "";
    </security:authorize>
    var myDataTablaMacREP_Mac = [
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_01')">
    {
    id: "1",
            num: "1",
            invdate: "Detalle del Medidor ",
            name: "<input  type=radio id=b1REP_MAC name=bMacREP_MAC value='1' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_02')">
    {
    id: "2",
            num: "2",
            invdate: "REPORTE DE SOLICITUDES",
            name: "<input  type=radio id=b2REP_MAC name=bMacREP_MAC value='2' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_03')">
    {
    id: "3",
            num: "3",
            invdate: "COMPORTAMIENTO COMERCIAL",
            name: "<input  type=radio id=b3REP_MAC name=bMacREP_MAC value='3' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_04')">
    {
    id: "4",
            num: "4",
            invdate: "TIEMPO EJECUCI&Oacute;N DE CONEXIONES",
            name: "<input  type=radio id=b4REP_MAC name=bMacREP_MAC value='4' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_05')">
    {
    id: "5",
            num: "5",
            invdate: "RESUMEN DE EJECUCI&Oacute;N DE CONEXIONES",
            name: "<input  type=radio id=b5REP_MAC name=bMacREP_MAC value='5' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_06')">
    {
    id: "6",
            num: "6",
            invdate: "SOLICITUDES VENTA DE AGUA",
            name: "<input  type=radio id=b6REP_MAC name=bMacREP_MAC value='6' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_07')">
    {
    id: "7",
            num: "7",
            invdate: "RECUPEROS PENDIENTES - VENTA DE AGUA",
            name: "<input  type=radio id=b7REP_MAC name=bMacREP_MAC value='7' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_08')">
    {
    id: "8",
            num: "8",
            invdate: "REPORTE DE IMPORTES A FONAVI",
            name: "<input  type=radio id=b8REP_MAC name=bMacREP_MAC value='8' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_09')">
    {
    id: "9",
            num: "9",
            invdate: "TRAZA DE RECLAMO",
            name: "<input  type=radio id=b9REP_MAC name=bMacREP_MAC value='9' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_10')">
    {
    id: "10",
            num: "10",
            invdate: "CARTAS A USUARIOS",
            name: "<input type=radio id=b10REP_MAC name=bMacREP_MAC value='10' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_11')">
    {
    id: "11",
            num: "11",
            invdate: "SOLICITUDES DE RECUPERO Y LUCRO CESANTE",
            name: "<input type=radio id=b11REP_MAC name=bMacREP_MAC value='11' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_COMERCIALIZACION_12')">
    {
    id: "12",
            num: "12",
            invdate: "DOCUMENTOS REGISTRADOS POR USUARIO " + usuarioLogueagoRepMac,
            name: "<input type=radio id=b12REP_MAC name=bMacREP_MAC value='12' onclick='habilitarREP_Mac()' />"
    }
    </security:authorize>
    ];
    var myDataTablaConvREP_Mac = [
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_CONVENIOS_01')">
    {
    id: "101",
            num: "1",
            invdate: "CRONOGRAMA DE PAGOS DE CONVENIO POR SUMINISTRO",
            name: "<input  type=radio id=b101REP_MAC name=bMacREP_MAC value='101' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_CONVENIOS_02')">
    {
    id: "102",
            num: "2",
            invdate: "TOTAL CUOTAS CONVENIO",
            name: "<input  type=radio id=b102REP_MAC name=bMacREP_MAC value='102' onclick='habilitarREP_Mac()' />"
    }
    </security:authorize>
    ];
    var myDataTablaProbREP_Mac = [
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_PROBLEMAS_01')">
    {
    id: "201",
            num: "1",
            invdate: "ATENCION DE PROBLEMAS",
            name: "<input  type=radio id=b201REP_MAC name=bMacREP_MAC value='201' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_PROBLEMAS_02')">
    {
    id: "202",
            num: "2",
            invdate: "REPORTE DE PROBLEMAS",
            name: "<input type=radio id=b202REP_MAC name=bMacREP_MAC value='202' onclick='habilitarREP_Mac()'/>"
    }
    </security:authorize>
    ];
    var myDataTablaReclamoREP_Mac = [
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_01')">
    {
    id: "301",
            num: "1",
            invdate: "RESUMEN HISTORICO DE LA FACTURACION DEL RECLAMANTE",
            name: "<input  type=radio id=b301REP_MAC name=bMacREP_MAC value='301' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_02')">
    {
    id: "302",
            num: "2",
            invdate: "REPORTE DE RECLAMOS",
            name: "<input type=radio id=b302REP_MAC name=bMacREP_MAC value='302' onclick='habilitarREP_Mac()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_03')">
    {
    id: "303",
            num: "3",
            invdate: "REPORTE DE RECONSIDERACIONES",
            name: "<input type=radio id=b303REP_MAC name=bMacREP_MAC value='303' onclick='habilitarREP_Mac()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_04')">
    {
    id: "304",
            num: "4",
            invdate: "HIST\xd3RICO DE RECLAMOS DEL USUARIO",
            name: "<input type=radio id=b304REP_MAC name=bMacREP_MAC value='304' onclick='habilitarREP_Mac()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_05')">
    {
    id: "305",
            num: "5",
            invdate: "REPORTE DETALLADO DE PROBLEMAS \x2F RECLAMOS",
            name: "<input type=radio id=b305REP_MAC name=bMacREP_MAC value='305' onclick='habilitarREP_Mac()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_06')">
    {
    id: "306",
            num: "6",
            invdate: "REPORTE FECHA DE INSPECCIONES Y NEGOCIACIONES DE RECLAMOS",
            name: "<input type=radio id=b306REP_MAC name=bMacREP_MAC value='306' onclick='habilitarREP_Mac()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_07')">
    {
    id: "307",
            num: "7",
            invdate: "HISTORICO DE RECLAMOS",
            name: "<input type=radio id=b307REP_MAC name=bMacREP_MAC value='307' onclick='habilitarREP_Mac()'/>"
    },</security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_08')">
    {
    id: "308",
            num: "8",
            invdate: "REFACTURACIONES POR PROCESO DE RECLAMO",
            name: "<input type=radio id=b308REP_MAC name=bMacREP_MAC value='308' onclick='habilitarREP_Mac()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_09')">
    {
    id: "309",
            num: "9",
            invdate: "NEGOCIACIONES",
            name: "<input type=radio id=b309REP_MAC name=bMacREP_MAC value='309' onclick='habilitarREP_Mac()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_10')">
    {
    id: "310",
            num: "10",
            invdate: "REPORTE DE INSPECCIONES DE RECLAMOS",
            name: "<input  type=radio id=b310REP_MAC name=bMacREP_MAC value='310' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_11')">
    {
    id: "311",
            num: "11",
            invdate: "IMPRESION MASIVA FORMATO 2 DE RECLAMOS",
            name: "<input  type=radio id=b311REP_MAC name=bMacREP_MAC value='311' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>    
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_RECLAMOS_12')">
    {
    id: "312",
            num: "12",
            invdate: "IMPRESION MASIVA RESOLUCION / CEDULA DE NOTIFICACION",
            name: "<input  type=radio id=b312REP_MAC name=bMacREP_MAC value='312' onclick='habilitarREP_Mac()' />"
    }
    </security:authorize>    
    ];
    var myDataTablaDespachoAguaREP_Mac = [
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_DESPAGUA_01')">
    {
    id: "401",
            num: "1",
            invdate: "CONTROL Y DESPACHO AGUA VIA CISTERNAS/CILINDROS",
            name: "<input  type=radio id=b401REP_MAC name=bMacREP_MAC value='401' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_DESPAGUA_03')">
    {
    id: "402",
            num: "2",
            invdate: "REPORTE MENSUAL DE VENTA Y DESPACHO DE AGUA POR CISTERNAS",
            name: "<input  type=radio id=b402REP_MAC name=bMacREP_MAC value='402' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_DESPAGUA_03')">
    {
    id: "403",
            num: "3",
            invdate: "REPORTE LECTURA DE MEDIDORES",
            name: "<input  type=radio id=b403REP_MAC name=bMacREP_MAC value='403' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_DESPAGUA_04')">
    {
    id: "404",
            num: "4",
            invdate: "REPORTE DE LIQUIDACI\xD3N DE DESPACHO DE AGUA",
            name: "<input  type=radio id=b404REP_MAC name=bMacREP_MAC value='404' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_DESPAGUA_05')">
    {
    id: "405",
            num: "5",
            invdate: "REPORTE DE VALES DE AGUA EMITIDOS Y DESPACHO A VEHICULOS CISTERNA",
            name: "<input  type=radio id=b405REP_MAC name=bMacREP_MAC value='405' onclick='habilitarREP_Mac()' />"
    }
    </security:authorize>
    ];    
    var myDataTablaOtrosREP_Mac = [
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_OTROS_01')">
    {
    id: "501",
            num: "1",
            invdate: "REPORTE DE QUEJAS",
            name: "<input  type=radio id=b501REP_MAC name=bMacREP_MAC value='501' onclick='habilitarREP_Mac()' />"
    },
    </security:authorize> 
    <security:authorize access="hasAuthority('PERFIL_MAC_REPORTE_OTROS_02')">
    {
    id: "502",                
            num: "2",
            invdate: "PRESUPUESTO AGUA Y DESAGUE POR OFICIO",
            name: "<input type=radio id=b502REP_MAC name=bMacREP_MAC value='502'  onclick='habilitarREP_Mac()'/>"
    }
    </security:authorize>      
    ];
    after_ready_mac_reportes(${listaAnio},${listaMes}, '${fechaActual.getFecha()}',${listaTipoModalidadProblemaReclamo},${listaTipoAreaSolicitud},${listaUsuarios},${listaPozosAgua},${listaTipoBusquedaTipoDocumento},${listaEstadoPagoSolicitud},${listaEstadoAtencionSolicitud},${listaProblemas},${listaServicios},
            myDataTablaMacREP_Mac, myDataTablaConvREP_Mac, myDataTablaProbREP_Mac, myDataTablaReclamoREP_Mac, myDataTablaDespachoAguaREP_Mac,myDataTablaOtrosREP_Mac,${listaDocumentos},${listaTipoProblema},${listaZonales});
    });
</script>