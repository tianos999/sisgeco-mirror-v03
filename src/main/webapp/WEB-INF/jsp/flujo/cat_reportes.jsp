<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>   
<div>  
    <div class="toggler">
        <form action="GenerarReporteCatastro.htm"  name="formREP_CAT" method="post" id="formREP_CAT">
            <div id="effect"  class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">Reportes del sistema de catastro</p>
                <div align="center" >
                    <table id="list48REP_CAT" ></table>
                    <div id="plist48REP_CAT"></div>
                </div>
                <p class="titulo1 ui-widget-header ui-corner-all">Par&aacute;metros del reporte</p>
                <p></p>
                <div  class="mensaje" id="msjReporteCAT"> <span class="lbFracaso"></span> </div>
                <div id="divImpresionMasiva" class="divReporteCat">
                    <input type="checkbox" id="chkImpresionMasivaFCOpcRep_Cat" name="chkImpresionMasivaFCOpcRep_Cat" class="tdCent"/>
                    <label for="chkImpresionMasivaFCOpcRep_Cat">IMPRESI&Oacute;N MASIVA DE FICHAS CATASTRALES</label><br/><br/>
                </div>
                <div id="div_Rep_Cat_3"  class="divReporteCat">                    
                    (*)SUMINISTRO : <input type="Text" id="txt_numInscripcionREP_CAT"  name="txt_numInscripcionREP_CAT" class="tdCent" value="" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="9" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                </div>
                <div id="divOpcionesImpresionMasiva" class="divReporteCat">
                    <table cellspacing="5">
                        <tr>
                            <td rowspan="2"><strong>RANGO INICIAL</strong></td>
                            <td>(*)PROVINCIA</td>
                            <td>(*)DISTRITO</td>
                            <td>(*)CICLO</td>
                            <td>(*)SECTOR</td>
                            <td>(*)MANZANA</td>
                        </tr>
                        <tr class="tdCent">
                            <td><input type="text"  id="txtIdProvinciaRIOpcRep_Cat" name="txtIdProvinciaRIOpcRep_Cat" size="7" class="tdCent"/><input type="text"  id="txtDescProvinciaRIOpcRep_Cat" name="txtDescProvinciaRIOpcRep_Cat" size="7" class="tdCent"/></td>
                            <td><input type="text"  id="txtIdDistritoRIOpcRep_Cat" name="txtIdDistritoRIOpcRep_Cat" size="7" class="tdCent"/><input type="text"  id="txtDescDistritoRIOpcRep_Cat" name="txtDescDistritoRIOpcRep_Cat" size="7" class="tdCent"/></td>
                            <td><input type="text"  id="txtIdCicloRIOpcRep_Cat" name="txtIdCicloRIOpcRep_Cat" size="7" class="tdCent"/><input type="text"  id="txtDescCicloRIOpcRep_Cat" name="txtDescCicloRIOpcRep_Cat" size="7" class="tdCent"/></td>
                            <td><input type="text"  id="txtIdSectorRIOpcRep_Cat" name="txtIdSectorRIOpcRep_Cat" size="7" class="tdCent"/><input type="text"  id="txtDescSectorRIOpcRep_Cat" name="txtDescSectorRIOpcRep_Cat" size="7" class="tdCent"/></td>
                            <td><input type="text"  id="txtIdManzanaRIOpcRep_Cat" name="txtIdManzanaRIOpcRep_Cat" size="7" class="tdCent"/><input type="text"  id="txtDescManzanaRIOpcRep_Cat" name="txtDescManzanaRIOpcRep_Cat" size="7" class="tdCent"/></td>
                        </tr>
                        <tr>
                            <td rowspan="2"><strong>RANGO FINAL</strong></td>
                            <td>(*)PROVINCIA</td>
                            <td>(*)DISTRITO</td>
                            <td>(*)CICLO</td>
                            <td>(*)SECTOR</td>
                            <td>(*)MANZANA</td>
                        </tr>
                        <tr class="tdCent">
                            <td><input type="text"  id="txtIdProvinciaRFOpcRep_Cat" name="txtIdProvinciaRFOpcRep_Cat" size="7" class="tdCent autocomp"/><input type="text"  id="txtDescProvinciaRFOpcRep_Cat" name="txtDescProvinciaRFOpcRep_Cat" size="7" class="tdCent"/></td>
                            <td><input type="text"  id="txtIdDistritoRFOpcRep_Cat" name="txtIdDistritoRFOpcRep_Cat" size="7" class="tdCent autocomp"/><input type="text"  id="txtDescDistritoRFOpcRep_Cat" name="txtDescDistRFtoRFOpcRep_Cat" size="7" class="tdCent"/></td>
                            <td><input type="text"  id="txtIdCicloRFOpcRep_Cat" name="txtIdCicloRFOpcRep_Cat" size="7" class="tdCent autocomp"/><input type="text"  id="txtDescCicloRFOpcRep_Cat" name="txtDescCicloRFOpcRep_Cat" size="7" class="tdCent"/></td>
                            <td><input type="text"  id="txtIdSectorRFOpcRep_Cat" name="txtIdSectorRFOpcRep_Cat" size="7" class="tdCent autocomp"/><input type="text"  id="txtDescSectorRFOpcRep_Cat" name="txtDescSectorRFOpcRep_Cat" size="7" class="tdCent"/></td>
                            <td><input type="text"  id="txtIdManzanaRFOpcRep_Cat" name="txtIdManzanaRFOpcRep_Cat" size="7" class="tdCent autocomp"/><input type="text"  id="txtDescManzanaRFOpcRep_Cat" name="txtDescManzanaRFOpcRep_Cat" size="7" class="tdCent"/></td>
                        </tr>
                    </table>
                </div>
                <div id="divOpcionesFichaBlancoCat" class="divReporteCat tdIzq w50">                    
                    <input type="checkbox" id="chkFichaUnifamiliarRepCat" name="chkFichaUnifamiliarRepCat" checked/><label for="chkFichaUnifamiliarRepCat">FICHA UNIFAMILIAR, MULTIF. SECUNDARIO, MULTIF. &Aacute;REA COM&Uacute;N</label><br/>
                    <input type="checkbox" id="chkFichaMultifamiliarPrincipalRepCat" name="chkFichaMultifamiliarPrincipalRepCat"/><label for="chkFichaMultifamiliarPrincipalRepCat">FICHA MULTIFAMILIAR PRINCIPAL</label>
                </div>

                <div id="div_Rep_Contabilidad" class="divPD_CheckContabilidad divReporteCat">
                    <input type="checkbox" id="chkContabilidad_cat" name="chkContabilidad_cat" value="0" /><label for="chkContabilidad_cat">Resumen Contabilidad</label>
                    <br>
                    <br>
                </div>
                <div id="div_Rep_Cat_TipoFecha" class="divReporteCat w90 tdIzq" >
                    <table align="center" cellspacing="5">
                        <tr >
                        <div id="div_Opciones_TipoFecha_Cat" style="float: left;width: 100%;padding: 3px;text-align: center;" class="tdCent">
                            <input type="radio" name="miRadioTipoFecha_Cat" id="rbtRadioFechaRegistroSolicitud_Cat" checked onclick="cargar_div_tipofecha_Cat('1');"/>
                            <label id="lblFecha1_Cat" for="rbtRadioFechaRegistroSolicitud_Cat" onclick="cargar_div_tipofecha_Cat('1');"> FECHA REG. SOL.</label>
                            <input type="radio" name="miRadioTipoFecha_Cat" id="rbtRadioFechaRegistroSuministro_Cat"onclick="cargar_div_tipofecha_Cat('2');" /> 
                            <label id="lblFecha2_Cat" for="rbtRadioFechaRegistroSuministro_Cat" onclick="cargar_div_tipofecha_Cat('2');"> FECHA REG. SUMIN.</label>
                            <input type="radio" name="miRadioTipoFecha_Cat" id="rbtRadioSolicitudFactibilidad_Cat"onclick="cargar_div_tipofecha_Cat('3');" /> 
                            <label id="lblDocumento1_Cat" for="rbtRadioSolicitudFactibilidad_Cat" onclick="cargar_div_tipofecha_Cat('3');"> SOL. FACT.</label>
                            <input type="radio" name="miRadioTipoFecha_Cat" id="rbtRadioSolicitudConfirmacion_Cat"onclick="cargar_div_tipofecha_Cat('4');" /> 
                            <label id="lblDocumento2_Cat" for="rbtRadioSolicitudConfirmacion_Cat" onclick="cargar_div_tipofecha_Cat('4');"> SOL. CONFIRM.</label>
                            <input type="radio" name="miRadioTipoFecha_Cat" id="rbtRadioNumeroFactibilidad_Cat"onclick="cargar_div_tipofecha_Cat('5');" /> 
                            <label id="lblDocumento3_Cat" for="rbtRadioNumeroFactibilidad_Cat" onclick="cargar_div_tipofecha_Cat('5');"> N&Uacute;M. DE FACT.</label>
                            <input type="radio" name="miRadioTipoFecha_Cat" id="rbtRadioSuministro_Cat"onclick="cargar_div_tipofecha_Cat('6');" /> 
                            <label id="lblDocumento4_Cat" for="rbtRadioSuministro_Cat" onclick="cargar_div_tipofecha_Cat('6');"> SUMINISTRO</label>
                        </div>
                        </tr>
                    </table>
                    <input type="text" class="hidden" id="txtTipoFecha_Cat" name="txtTipoFecha_Cat" hidden>
                </div>
                <br/>
                <div id="div_Rep_Cat_1" class="divTipoBusqueda_Cat divReporteCat w90 tdIzq" >
                    <table align="center" cellspacing="1">
                        <tr>
                            <td> 
                                <div id="divPD21Opc"  class="divReporteCat inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaOpcRep_Cat" name="txtIdProvinciaOpcRep_Cat" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescProvinciaOpcRep_Cat" name="txtDescProvinciaOpcRep_Cat" size="15" readonly />                                
                                </div>
                                <div id="divPD11"  class="divReporteCat inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)PROVINCIA </span><br/>
                                    <input type="text"  id="txtIdProvinciaRep_Cat" name="txtIdProvinciaRep_Cat" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescProvinciaRep_Cat" name="txtDescProvinciaRep_Cat" size="15" readonly />
                                </div>
                            </td>
                            <td> 
                                <div id="divPD12Opc" class="divReporteCat inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DISTRITO </span><br/>
                                    <input type="text"  id="txtIdDistritoOpcRep_Cat" name="txtIdDistritoOpcRep_Cat" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescDistritoOpcRep_Cat" name="txtDescDistritoOpcRep_Cat" size="15"  readonly/>
                                </div>  
                                <div id="divPD12"  class="divReporteCat inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)DISTRITO</span><br/>
                                    <input type="text"  id="txtIdDistritoRep_Cat" name="txtIdDistritoRep_Cat" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescDistritoRep_Cat" name="txtDescDistritoRep_Cat" size="15"  readonly/>
                                </div>  
                            </td>
                            <td>
                                <div id="divPD13"  class="divReporteCat inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)SECTOR </span><br/>
                                    <input type="text"  id="txtIdSectorRep_Cat" name="txtIdSectorRep_Cat" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescSectorRep_Cat" name="txtDescSectorRep_Cat" size="18"  readonly />
                                </div>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div id="divPD14"  class="divReporteCat inLine"><span>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;(*)MANZANA </span><br/>
                                    <input type="text"  id="txtIdMznRep_Cat" name="txtIdMznRep_Cat" size="5" class="tdCent"/>
                                    <input type="text"  id="txtDescMznRep_Cat" name="txtDescMznRep_Cat" size="15"  readonly />
                                </div>
                            </td>
                            <td align="center">
                                <div id="divPD15"  class="divReporteCat inLine"><span>LOTE</span><br/>
                                    <input type="text"  id="txtIdLoteRep_Cat" name="txtIdLoteRep_Cat" size="8" class="tdCent"/>                                    
                                </div>
                            </td>
                            <td align="center">
                                <div id="divPD16"  class="divReporteCat inLine"><span>SUBLOTE </span><br/>
                                    <input type="text"  id="txtIdSubLoteRep_Cat" name="txtIdSubLoteRep_Cat" size="8" class="tdCent"/>                                    
                                </div>
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="div_periodo_2"  class="divTipoBusqueda_Cat divReporteCat w80 tdCent"><br/>
                    <div class="inLineBlock tdIzq">(*)DESDE : </div>  <input type="Text" id="txt_fechaInicio_2_REP_CAT"  name="txt_fechaInicio_2_REP_CAT" />
                    <div class="inLineBlock tdIzq">(*)HASTA : </div>  <input type="Text" id="txt_fechaFin_2_REP_CAT"  name="txt_fechaFin_2_REP_CAT" /><br>
                </div> 
                <div id="divRepTipoSolicitudesFact_Cat" class="divReporteCat w75 tdCent">
                    <table width="95%" cellspacing="10">
                        <tr><td>(*)TIPO SOLICITUD FACTIBILIDAD
                                <input type="text" id="txtIdTipoSolicitudFactibilidadRep_Cat" name="txtIdTipoSolicitudFactibilidadRep_Cat" class="w5 textUpper tdCent" />
                                <input type="text" id="txtDescTipoSolicitudFactibilidadRep_Cat" name="txtDescTipoSolicitudFactibilidadRep_Cat" class="w45 textUpper" readonly />  
                            </td>
                        </tr>                     
                    </table>
                </div>
                <div id="divRepUsuarioRegistro_Cat" class="divReporteCat w75 tdCent">
                    <table width="95%" cellspacing="1">
                        <tr><td>(*) USUARIO REGISTRO SUMINISTRO
                                <input type="text" id="txtIdUsuarioRegistroRep_Cat" name="txtIdUsuarioRegistroRep_Cat" class="w10 textUpper tdCent" />
                                <input type="text" id="txtDescUsuarioRegistroRep_Cat" name="txtDescUsuarioRegistroRep_Cat" class="w40 textUpper" readonly /> <!--<input type="checkbox" id="chkSoloUsuariosHabilitadosRep_Cat" name="chkSoloUsuariosHabilitadosRep_Cat" value="1" checked="" class="tdCent tdMid"/><label class="tdMid" for="chkSoloUsuariosHabilitadosRep_Cat">SOLO HABILITADOS</label>-->
                            </td>
                        </tr>                     
                    </table>
                </div>
                <div id="div_numeroDocumento_Cat"  class="divTipoBusqueda_Cat divReporteCat w80 tdCent">
                    <div class="inLineBlock tdIzq">(*)N&Uacute;MERO : </div>  <input type="text" id="txt_numeroDocumentoREP_CAT" onkeydown="return permiteOnkeyDown(event, 'num');" name="txt_numeroDocumentoREP_CAT" />
                </div> 
                <div><p></p></div>

                <p></p>
                <div  id="div_Rep_Cat_2"  class="divReporteCat w90 tdCent" >
                    <div  id="divPD01"  class="divReporteCat inLine w90" ><div class="inLineBlock w90 tdIzq"><b>SUMINISTROS FILTRADOS POR :</b><br /><hr /></div>
                        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                    </div>
                    <p></p>
                    <div class="divReporteCat inLine" id="divPD31">
                        <div id="lblTipSumRep_Cat" class="inLineBlock tdIzq w20">(*)TIPO SUMINISTRO</div>
                        <input type="text"  id="txtIdTipoSuministroRep_Cat" name="txtIdTipoSuministroRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescTipoSuministroRep_Cat" name="txtDescTipoSuministroRep_Cat" readonly />
                    </div>
                    <div class="divReporteCat inLine"  id="divPD32" ><div class="inLineBlock tdIzq w20">&nbsp;&nbsp;&nbsp;&nbsp;(*)CICLO </div>
                        <input type="text"  id="txtIdCicloRep_Cat" name="txtIdCicloRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescCicloRep_Cat" name="txtDescCicloRep_Cat" readonly />
                    </div>
                    <div class="divReporteCat inLine"  id="divPD34" ><div class="inLineBlock tdIzq w20">&nbsp;&nbsp;&nbsp;&nbsp;(*)CICLO </div>
                        <input type="text"  id="txtIdCicloOpcRep_Cat" name="txtIdCicloOpcRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescCicloOpcRep_Cat" name="txtDescCicloOpcRep_Cat" readonly />
                    </div>
                    <div id="divPD33"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20"> (*)CATEGOR&Iacute;A</div>
                        <input id="txt_id_categoriaREP_CAT" name="txt_id_categoriaREP_CAT" size="5" class="tdCent " />
                        <input id="txt_desc_categoriaREP_CAT" name="txt_desc_categoriaREP_CAT"   readonly />        
                    </div>
                    <div class="divReporteCat inLine" id="divPD41"  ><div class="inLineBlock tdIzq w20" >&nbsp;&nbsp;(*)MEDIDOR </div>
                        <input type="text"  id="txtIdMedidorRep_Cat" name="txtIdMedidorRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescMedidorRep_Cat" name="txtDescMedidorRep_Cat" readonly />
                    </div>
                    <div id="divPD42"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20">(*)ESTADO DEL PREDIO </div>
                        <input type="text"  id="txtIdEstadoPredioRep_Cat" name="txtIdEstadoPredioRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescEstadoPredioRep_Cat" name="txtDescEstadoPredioRep_Cat" readonly />
                    </div>
                    <div id="divPD51"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20">(*)TIPO SERVICIO </div>
                        <input type="text"  id="txtIdTipoServicioRep_Cat" name="txtIdTipoServicioRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescTipoServicioRep_Cat" name="txtDescTipoServicioRep_Cat" readonly />
                    </div>                    
                    <div id="divPDTieneCaja"  class="divReporteCat inLine"><!--<br/></br>-->
                        <br/><br/><input type="checkbox"  id="chkIdTieneCajaRep_Cat" name="chkIdTieneCajaRep_Cat" value="1" checked="" class="tdCent"/><label for="chkIdTieneCajaRep_Cat">TIENE CAJA</label>
                    </div>                    
                    <div  id="divPD52"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20">(*)SIT. CONEXI&Oacute;N AGUA </div>
                        <input type="text"  id="txtIdSitAguaRep_Cat" name="txtIdSitAguaRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescSitAguaRep_Cat" name="txtDescSitAguaRep_Cat" readonly />                        
                    </div>
                    <div id="divPD61"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20">(*)ORIGEN CONEX. AGUA </div>
                        <input type="text"  id="txtIdOrigenConexionAguaRep_Cat" name="txtIdOrigenConexionAguaRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescOrigenConexionAguaRep_Cat" name="txtDescOrigenConexionAguaRep_Cat" readonly />
                    </div>
                    <div  id="divPD62"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20">(*)ORIGEN CONEX. DESAG&Uuml;E </div>
                        <input type="text"  id="txtIdOrigenConexionDesagueRep_Cat" name="txtIdOrigenConexionDesagueRep_Cat" size="5" class="tdCent"/>
                        <input type="text"  id="txtDescOrigenConexionDesagueRep_Cat" name="txtDescOrigenConexionDesagueRep_Cat" readonly />
                    </div>

                    <div id="divPD71"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20"> (*)MES REGISTRO</div>
                        <input id="txt_id_mesREP_CAT" name="txt_id_mesREP_CAT" size="5" class="tdCent " />
                        <input id="txt_desc_mesREP_CAT" name="txt_desc_mesREP_CAT"  readonly />  
                    </div>
                    <div id="divPD72"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20"> (*)A&Ntilde;O REGISTRO</div>
                        <input id="txt_id_anioREP_CAT" name="txt_id_anioREP_CAT" size="5" class="tdCent " />
                        <input id="txt_desc_anioREP_CAT" name="txt_desc_anioREP_CAT"   readonly />        
                    </div>
                    <div class="divReporteCat inLine" id="divPD73" ><div id="lblSitConexion_Cat" class="inLineBlock tdIzq w20">(*)SITUACIÓN CONEXI&Oacute;N</div>
                        <input type="text" id="txtIdSitConexRep_Cat" name="txtIdSitConexRep_Cat" size="5" class="tdCent" />
                        <input type="text" id="txtDescSitConexRep_Cat" name="txtDescSitConexRep_Cat" readonly/>                        
                    </div>
                    <div id="divPD81"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20"> (*)DI&Aacute;METRO CON. AGUA</div>
                        <input id="txt_id_diametrocoaguaREP_CAT" name="txt_id_diametrocoaguaREP_CAT" size="5" class="tdCent " />
                        <input id="txt_desc_diametrocoaguaREP_CAT" name="txt_desc_diametrocoaguaREP_CAT"   readonly />        
                    </div>                    
                    <div id="divPD82"  class="divReporteCat inLine"><div class="inLineBlock tdIzq w20"> (*)DI&Aacute;METRO CON. DESAG&Uuml;E</div>
                        <input id="txt_id_diametrocodesaREP_CAT" name="txt_id_diametrocodesaREP_CAT" size="5" class="tdCent " />
                        <input id="txt_desc_diametrocodesaREP_CAT" name="txt_desc_diametrocodesaREP_CAT"   readonly />        
                    </div>
                    <p></p>

                </div>
                <div id="divPD231" class="divReporteCat  w90 tdIzq">
                    <table width="95%">
                        <tr><td>  <input type="checkbox" id="chkFecReg_REP_CAT" name="chkFecReg_REP_CAT" /><label for="chkFecReg_REP_CAT">FECHA REGISTRO </label>

                            </td></tr>
                        <tr><td>
                            </td></tr>
                    </table>
                </div>
                <p></p>
                <div id="div_periodo"  class="divReporteCat w80 tdCent">
                    <div class="inLineBlock tdIzq">(*)DESDE : </div>  <input type="Text" id="txt_fechaInicioREP_CAT"  name="txt_fechaInicioREP_CAT" class="tdCent" />
                    <div class="inLineBlock tdIzq">(*)HASTA : </div>  <input type="Text" id="txt_fechaFinREP_CAT"  name="txt_fechaFinREP_CAT" class="tdCent" /><br>
                    <div class="divReporteCat" id="divCajaUsu"><br/><div class="inLineBlock tdIzq" >USUARIO : </div>  <input type="Text" id="txt_usuarioREP_CAT"  name="txt_usuarioREP_CAT" /><br/> <input type="hidden" id="txt_nombUsuarioREP_CAT"  name="txt_nombUsuarioREP_CAT" /></div><br>
                    <div class="divReporteCat" id="divCajaNumInscriLong"><div class="inLineBlock tdIzq" >(*)SUMINISTRO:</div>  <input type="Text" id="txt_numInscripcionLongREP_CAT"  name="txt_numInscripcionLongREP_CAT" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent" maxlength="9" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/> </div><br>
                </div> 
                <div id="div_cambioNombre"  class="divReporteCat w80 tdCent">
                    <div id="divChkSolicitudConfirmacion_Rep_Cat"  class="tdIzq inLine"><input type="checkbox" id="chkSolicitudConfirmacion_Rep_Cat" checked="checked" name="chkSolicitudConfirmacion_Rep_Cat" value="1" onChange="cambiarEtiquetaSolicitudCatRep(this.value)" /><label id="lblSegSolicitud_Rep_Cat">SOLICITUD</label></div><br />
                    <div class="inLineBlock tdIzq"><label id="lblEtiquetaSolicitud">(*)N&#176; 2&#176; SOLICITUD:</label> </div>  <input type="text" id="txt_numeroSolicitudREP_CAT" onkeydown="return permiteOnkeyDown(event, 'num');" name="txt_numeroSolicitudREP_CAT" />
                </div>    
                <div id="div_detallePredioEstado" class="divReporteCat w30 tdIzq">ESTADO DEL PREDIO<br/>
                    <div id="divChkActivo"  class="tdIzq inLine"><input type="checkbox" id="chkActivo_REP_MEd" checked="checked" name="chkActivo_REP_MEd" value="1"/><label for="chkActivo_REP_MEd">PREDIOS REALES</label></div><br />
                    <div id="divChkFactible"  class="tdIzq inLine"><input type="checkbox" id="chkFactible_REP_MEd"  name="chkFactible_REP_MEd" value="0"/><label for="chkFactible_REP_MEd">PREDIOS FACTIBLES</label></div><br />
                    <div id="divChkPotencial"  class="tdIzq inLine "><input type="checkbox" id="chkPotencial_REP_MEd"  name="chkPotencial_REP_MEd" value="0"/><label for="chkPotencial_REP_MEd">PREDIOS POTENCIALES</label></div><br />
                    <div id="divChkAnulado"  class="tdIzq inLine "><input type="checkbox" id="chkAnulado_REP_MEd"  name="chkAnulado_REP_MEd" value="0" /><label for="chkAnulado_REP_MEd">PREDIOS ANULADOS</label></div><br />                 
                </div>
                <div id="divRepFact_Cat" class="divReporteCat  w75 tdCent">
                    <table width="95%">
                        <tr><td> <strong>PERIODO INFERIOR&nbsp;&nbsp;</strong>
                                (*)MES
                                <input id="txt_id_mesRepFactI_Cat" type="text" name="txt_id_mesRepFactI_Cat" class="w5 textUpper " />
                                <input id="txt_desc_mesRepFactI_Cat" type="text" name="txt_desc_mesRepFactI_Cat" class="w20 textUpper " readonly />  
                                (*)AÑO
                                <input id="txt_id_anioRepFactI_Cat" type="text" name="txt_id_anioRepFactI_Cat" class="w5 textUpper " />
                                <input id="txt_desc_anioRepFactI_Cat" type="text" name="txt_desc_anioRepFactI_Cat" class="w20 textUpper " readonly />                                        
                            </td>
                        </tr>
                        <tr><td> <strong>PERIODO SUPERIOR&nbsp;&nbsp;</strong>
                                (*)MES
                                <input id="txt_id_mesRepFactS_Cat" type="text" name="txt_id_mesRepFactS_Cat" class="w5 textUpper " />
                                <input id="txt_desc_mesRepFactS_Cat" type="text" name="txt_desc_mesRepFactS_Cat" class="w20 textUpper " readonly />  
                                (*)AÑO
                                <input id="txt_id_anioRepFactS_Cat" type="text" name="txt_id_anioRepFactS_Cat" class="w5 textUpper " />
                                <input id="txt_desc_anioRepFactS_Cat" type="text" name="txt_desc_anioRepFactS_Cat" class="w20 textUpper " readonly /> 
                            </td>
                        </tr>                        
                    </table>
                </div>
                <div id="div_tipoPredioEstado" class="divReporteCat w90 tdIzq">TIPO DE SUMINISTRO
                    <div id="divChkUniFam"  class="tdIzq inLine "><input type="checkbox" checked="" id="chkUniFam_REP_MEd"  name="chkUniFam_REP_MEd" value="0"/><label for="chkUniFam_REP_MEd">UNIFAMILIAR</label></div>&nbsp;
                    <div id="divChkMultiFam"  class="tdIzq inLine "><input type="checkbox" checked="" id="chkMultiFam_REP_MEd"  name="chkMultiFam_REP_MEd" value="1" /><label for="chkMultiFam_REP_MEd">MULTIFAMILIAR</label></div>                 
                </div>
                <div id="divRepSumRutaLectura_Cat" class="divReporteCat  w90 tdCent">
                    (*)N&Uacute;MERO DE RUTA DE LECTURA  :
                    <input type="text" id="txt_numRutaLecturaREP_CAT" name="txt_numRutaLecturaREP_CAT" maxlength="10" size="5"  class="tdCent" />
                    <input type="text" id="txt_descRutaLecturaREP_CAT" name="txt_descRutaLecturaREP_CAT" maxlength="10" size="20" readonly />               
                </div>
                <div id ="div_tipoDocumento"  class="divReporteCat inLine"> <div class="inLineBlock w15 tdIzq">(*)TIPO DOCUMENTO  </div>          

                    <input type="text" id="txtIdTipoDocRep_Cat" name="txtIdTipoDocRep_Cat" class="tdCent w5 textUppert" />
                    <input type="text" id="txtDescTipoDocRep_Cat" name="txtDescTipoDocRep_Cat" class="tdCent w20" readonly />
                    &nbsp;&nbsp; (*) N&deg; DOCUMENTO
                    <input type="text" id="txtNroDoc_Cat" name="txtNroDoc_Cat" class="tdCent W85 textUppert" onkeydown="return permiteOnkeyDown(event, 'num')"  maxlength="15" placeholder="B&Uacute;SQ. AVANZ. CON F3" />

                </div>
                <div id="divConexionADCat" class="divReporteCat inLine">
                    <input type="checkbox" id="chkConexCortada_Cat" name="chkConexCortada_Cat" /><label for="chkConexCortada_Cat">CONEXIONES CORTADAS</label>
                </div>
                <div id="divRepConexNuevasInst_Cat" class="divReporteCat cssConexNuevasInst  w75 tdCent">
                    <table width="95%">
                        <tr><td>(*)MES
                                <input type="text" id="txt_id_mesRepConexNuevasInst_Cat" name="txt_id_mesRepConexNuevasInst_Cat" class="w5 textUpper " />
                                <input type="text" id="txt_desc_mesRepConexNuevasInst_Cat" name="txt_desc_mesRepConexNuevasInst_Cat" class="w20 textUpper " readonly />  
                                (*)AÑO
                                <input type="text" id="txt_id_anioRepConexNuevasInst_Cat" name="txt_id_anioRepConexNuevasInst_Cat" class="w5 textUpper " />
                                <input type="text" id="txt_desc_anioRepConexNuevasInst_Cat" name="txt_desc_anioRepConexNuevasInst_Cat" class="w20 textUpper " readonly />
                            </td>
                        </tr>                     
                    </table>
                </div>
                <div id="divRepHistoricoSolicitudes_Cat" class="divReporteCat  w75 tdCent">
                    <table width="95%">
                        <tr>
                            <td>(*)MES <input type="text" id="txt_id_mesRepHistoricoSolicitudes_Cat" name="txt_id_mesRepHistoricoSolicitudes_Cat" size="5" class="textUpper " autofocus /><input type="text" id="txt_desc_mesRepHistoricoSolicitudes_Cat" name="txt_desc_mesRepHistoricoSolicitudes_Cat" size="15" class="textUpper " readonly /></td>
                            <td>(*)AÑO <input type="text" id="txt_id_anioRepHistoricoSolicitudes_Cat" name="txt_id_anioRepHistoricoSolicitudes_Cat" size="5" class="textUpper " autofocus /><input type="text" id="txt_desc_anioRepHistoricoSolicitudes_Cat" name="txt_desc_anioRepHistoricoSolicitudes_Cat" size="15" class="textUpper " readonly /></td>
                        </tr>
                        <tr>
                            <td>(*)PROVINCIA <input type="text"  id="txtIdProvinciaHistoricoSolicitudes_Cat" name="txtIdProvinciaHistoricoSolicitudes_Cat" size="5" class="tdCent"/><input type="text"  id="txtDescProvinciaHistoricoSolicitudes_Cat" name="txtDescProvinciaHistoricoSolicitudes_Cat" size="15" class="tdCent" readonly/></td>
                            <td>(*)DISTRITO <input type="text"  id="txtIdDistritoHistoricoSolicitudes_Cat" name="txtIdDistritoHistoricoSolicitudes_Cat" size="5" class="tdCent"/><input type="text"  id="txtDescDistritoHistoricoSolicitudes_Cat" name="txtDescDistritoHistoricoSolicitudes_Cat" size="15" class="tdCent" readonly/></td>
                        </tr>
                    </table>
                </div>
                <div id="divRepHistoricoOperaciones_Cat" class="divReporteCat  w75 tdCent">
                    <table width="95%" cellspacing="5">
                        <tr>
                            <td colspan="2">
                                <label for="txt_id_operacionRepHistoricoOperaciones_Cat">(*) REPORTE DE OPERACI&Oacute;N</label>
                                <input type="text" id="txt_id_operacionRepHistoricoOperaciones_Cat" name="txt_id_operacionRepHistoricoOperaciones_Cat" size="3" class="textUpper tdCent" autofocus />
                                <input type="text" id="txt_desc_operacionRepHistoricoOperaciones_Cat" name="txt_desc_operacionRepHistoricoOperaciones_Cat" size="35" class="textUpper " readonly />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txt_id_mesRepHistoricoOperaciones_Cat">(*) MES</label>
                                <input type="text" id="txt_id_mesRepHistoricoOperaciones_Cat" name="txt_id_mesRepHistoricoOperaciones_Cat" size="5" class="textUpper tdCent" autofocus />
                                <input type="text" id="txt_desc_mesRepHistoricoOperaciones_Cat" name="txt_desc_mesRepHistoricoOperaciones_Cat" size="15" class="textUpper " readonly />
                            </td>
                            <td>
                                <label for="txt_id_anioRepHistoricoOperaciones_Cat">(*) AÑO</label> 
                                <input type="text" id="txt_id_anioRepHistoricoOperaciones_Cat" name="txt_id_anioRepHistoricoOperaciones_Cat" size="5" class="textUpper tdCent" autofocus />
                                <input type="text" id="txt_desc_anioRepHistoricoOperaciones_Cat" name="txt_desc_anioRepHistoricoOperaciones_Cat" size="15" class="textUpper " readonly />
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <label for="txtIdProvinciaRepHistoricoOperaciones_Cat">(*) PROVINCIA</label>
                                <input type="text"  id="txtIdProvinciaRepHistoricoOperaciones_Cat" name="txtIdProvinciaRepHistoricoOperaciones_Cat" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescProvinciaRepHistoricoOperaciones_Cat" name="txtDescProvinciaRepHistoricoOperaciones_Cat" size="15" class="tdCent" readonly/>
                            </td>
                            <td>
                                <label for="txtIdDistritoRepHistoricoOperaciones_Cat">(*) DISTRITO</label> 
                                <input type="text"  id="txtIdDistritoRepHistoricoOperaciones_Cat" name="txtIdDistritoRepHistoricoOperaciones_Cat" size="5" class="tdCent"/>
                                <input type="text"  id="txtDescDistritoRepHistoricoOperaciones_Cat" name="txtDescDistritoRepHistoricoOperaciones_Cat" size="15" class="tdCent" readonly/>
                            </td>
                        </tr>
                    </table>
                </div>
                <div id="div_Rep_Excel" class="divPD_CheckExcel divReporteCat">
                    <input type="checkbox" id="chkExcel_cat" name="chkExcel_cat" value="0" /><label for="chkExcel_cat">Exportar en excel</label>
                </div>
                <div id="div_Rep_Cat_Word" class="divPD_CheckWordCat divReporteCat">
                    <input type="checkbox" id="chkWord_cat" name="chkWord_cat" value="0" class="tdMid"/><label for="chkWord_cat" class="tdMid">Exportar en Word</label>
                </div>
                <br/>
                <div id="divRepServicios_Cat" class="divReporteCat w75 tdCent">
                    <table width="95%">
                        <tr><td>(*)SERVICIO
                                <input type="text" id="txtIdServicioISSRep_Cat" name="txtIdServicioISSRep_Cat" class="w5 textUpper " />
                                <input type="text" id="txtDescServicioISSRep_Cat" name="txtDescServicioISSRep_Cat" class="w50 textUpper " readonly />  
                            </td>
                        </tr>                     
                    </table>
                </div>
                <div align="center">
                    <table width="85%" >
                        <tr>
                            <td align="right" >
                                <button type="button" id="btnGenerarREP_CAT" name="btnGenerarREP_CAT"  disabled onclick="return generarReporteCatastro();" > GENERAR REPORTE</button>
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
    var listaTipoServicio = ${listaTipoServicio};
    var listaOperaciones_Reporte_Catastro = ${listaOperaciones};
    var listaSoloProvincias = listaProvincias.slice(); //Slice() crea una nueva referencia para el array
    listaSoloProvincias.splice(0, listaSoloProvincias[0].descripcion == "EMPRESA" ? 1 : 0);
    $(document).ready(function () {
    var mydataReportesCatastro = [
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_01')">
    {
    num: "1",
            id: "1",
            invdate: "Ficha Catastral",
            name: "<input  type=radio id=b1REP_CAT name=bREP_CAT value='1' onclick='habilitar_CAT()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_02')">
    {
    num: "2",
            id: "2",
            invdate: "Ficha Catastral en Blanco",
            name: "<input type=radio id=b2REP_CAT name=bREP_CAT value='2'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_03')">
    {
    num: "3",
            id: "3",
            invdate: "Resumen de Estado del Predio y Tipo de Servicio",
            name: "<input  type=radio id=b3REP_CAT name=bREP_CAT value='3' onclick='habilitar_CAT()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_04')">
    {
    num: "4",
            id: "4",
            invdate: "Unidades de Uso Por CATEGOR&Iacute;A",
            name: "<input   type=radio id=b4REP_CAT name=bREP_CAT value='4' onclick='habilitar_CAT()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_05')">
    {
    num: "5",
            id: "5",
            invdate: "Suministros Por Caracter&Iacute;sticas ",
            name: "<input  type=radio id=b5REP_CAT name=bREP_CAT value='5' onclick='habilitar_CAT()' />"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_06')">
    {
    num: "6",
            id: "6",
            invdate: "Suministros Por Categor&iacute;as",
            name: "<input type=radio id=b6REP_CAT name=bREP_CAT value='6' onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_07')">
    {
    num: "7",
            id: "7",
            invdate: "Reporte Conexiones de Agua Por Di&aacute;metro",
            name: "<input type=radio id=b7REP_CAT name=bREP_CAT value='7'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_08')">
    {
    num: "8",
            id: "8",
            invdate: "Cambio de Datos",
            name: "<input type=radio id=b8REP_CAT name=bREP_CAT value='8'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_09')">
    {
    num: "9",
            id: "9",
            invdate: "Suministros por Ciclo ",
            name: "<input type=radio id=b9REP_CAT name=bREP_CAT value='9'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_10')">
    {
    num: "10",
            id: "10",
            invdate: "Suministros por Material Caja ",
            name: "<input type=radio id=b10REP_CAT name=bREP_CAT value='10'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_11')">
    {
    num: "11",
            id: "11",
            invdate: "Suministros Anulados ",
            name: "<input type=radio id=b11REP_CAT name=bREP_CAT value='11'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_12')">
    {
    num: "12",
            id: "12",
            invdate: "Padr\xf3n de suministros por c\xf3digo catastral",
            name: "<input type=radio id=b12REP_CAT name=bREP_CAT value='12'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_13')">
    {
    num: "13",
            id: "13",
            invdate: "Cambio de Datos al Suministro",
            name: "<input type=radio id=b13REP_CAT name=bREP_CAT value='13'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_14')">
    {
    num: "14",
            id: "14",
            invdate: "Predios Por Estado",
            name: "<input type=radio id=b14REP_CAT name=bREP_CAT value='14'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_15')">
    {
    num: "15",
            id: "15",
            invdate: "Estado de factibilidad por solicitud",
            name: "<input type=radio id=b15REP_CAT name=bREP_CAT value='15'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_16')">
    {
    num: "16",
            id: "16",
            invdate: "Suministros para Descuentos por Planilla",
            name: "<input type=radio id=b16REP_CAT name=bREP_CAT value='16'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_17')">
    {
    num: "17",
            id: "17",
            invdate: "Factibilidades Negativas",
            name: "<input type=radio id=b17REP_CAT name=bREP_CAT value='17'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_18')">
    {
    num: "18",
            id: "18",
            invdate: "Factibilidades Anuladas",
            name: "<input type=radio id=b18REP_CAT name=bREP_CAT value='18'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_19')">
    {
    num: "19",
            id: "19",
            invdate: "Suministros por Usuario",
            name: "<input type=radio id=b19REP_CAT name=bREP_CAT value='19'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_20')">
    {
    num: "20",
            id: "20",
            invdate: "Detalle de Suministros",
            name: "<input type=radio id=b20REP_CAT name=bREP_CAT value='20'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_21')">
    {
    num: "21",
            id: "21",
            invdate: "Padron de Conexiones con Deuda",
            name: "<input type=radio id=b21REP_CAT name=bREP_CAT value='21'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_22')">
    {
    num: "22",
            id: "22",
            invdate: "Conexiones Vegetativas",
            name: "<input type=radio id=b22REP_CAT name=bREP_CAT value='22'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_23')">
    {
    num: "23",
            id: "23",
            invdate: "Conexiones Endogenas",
            name: "<input type=radio id=b23REP_CAT name=bREP_CAT value='23'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_24')">
    {
    num: "24",
            id: "24",
            invdate: "Reporte Resumen de Situaci\xf3n de Conexiones ",
            name: "<input type=radio id=b24REP_CAT name=bREP_CAT value='24'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_25')">
    {
    num: "25",
            id: "25",
            invdate: "Reporte de Informaci\xf3n de Conexiones Nuevas Instaladas",
            name: "<input type=radio id=b25REP_CAT name=bREP_CAT value='25'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_26')">
    {
    num: "26",
            id: "26",
            invdate: "Reporte de Solicitudes de Servicios por Localidad - Periodo - Servicio",
            name: "<input type=radio id=b26REP_CAT name=bREP_CAT value='26'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_27')">
    {
    num: "27",
            id: "27",
            invdate: "Reporte de Horario de Distribuci\xf3n del Servicio de Agua por Zona",
            name: "<input type=radio id=b27REP_CAT name=bREP_CAT value='27'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_28')">
    {
    num: "28",
            id: "28",
            invdate: "Reporte de Horarios de Suministros por sectores operacionales y zonas",
            name: "<input type=radio id=b28REP_CAT name=bREP_CAT value='28'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_29')">
    {
    num: "29",
            id: "29",
            invdate: "Hist&oacute;rico de solicitudes de acceso a los servicios - EXCEL",
            name: "<input type=radio id=b29REP_CAT name=bREP_CAT value='29'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_30')">
    {
    num: "30",
            id: "30",
            invdate: "REPORTE HIST&Oacute;RICO POR OPERACIONES DE CATASTRO",
            name: "<input type=radio id=b30REP_CAT name=bREP_CAT value='30'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_31')">
    {
    num: "31",
            id: "31",
            invdate: "FACTIBILIDADES",
            name: "<input type=radio id=b31REP_CAT name=bREP_CAT value='31'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_32')">
    {
    num: "32",
            id: "32",
            invdate: "SUMINISTROS CON VMA",
            name: "<input type=radio id=b32REP_CAT name=bREP_CAT value='32'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_33')">
    {
    num: "33",
            id: "33",
            invdate: "FICHAS CATASTRALES REGISTRADAS POR FECHA",
            name: "<input type=radio id=b33REP_CAT name=bREP_CAT value='33'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_34')">
    {
    num: "34",
            id: "34",
            invdate: "CONSUMOS DE AGUA POR OFICINAS",
            name: "<input type=radio id=b34REP_CAT name=bREP_CAT value='34'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_35')">
    {
    num: "35",
            id: "35",
            invdate: "INFORME DE TIPO Y UNIDADES DE USO POR USUARIO",
            name: "<input type=radio id=b35REP_CAT name=bREP_CAT value='35'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_36')">
    {
    num: "36",
            id: "36",
            invdate: "SUMINISTROS SUBSIDIADOS",
            name: "<input type=radio id=b36REP_CAT name=bREP_CAT value='36'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_CAT_REPORTE_37')">
    {
    num: "37",
            id: "37",
            invdate: "CAMBIO DE TITULAR",
            name: "<input type=radio id=b37REP_CAT name=bREP_CAT value='37'  onclick='habilitar_CAT()'/>"
    },
    </security:authorize>
    ];
    after_ready_cat_reportes(${listaEstadoPredio},${listaTipoSuministro},${listaSituacionAgua},${listaAnio},${listaMes},${listaOrigenConexionFisica}, '${fechaActual.getFecha()}',
    ${listaTipoDocumento},${listaSituacionDatComp},${listaCategorias},${listaDiametroCoagua},${listaDiametroCodesa},${listaServicios},${listaTipoSolicitudFactibilidad}, mydataReportesCatastro);
    inicializar_cat_reportes();
    });
</script>
