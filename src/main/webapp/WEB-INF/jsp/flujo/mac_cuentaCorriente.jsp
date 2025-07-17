<%-- 
    Document   : mac_cuentaCorriente
    Created on : 2012, 08:30:57 AM
    Author     : pablojesus
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<div id="divPadreCC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">cuenta Corriente</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionCC_Mac" name="txtNumInscripcionCC_Mac" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarCC_Mac" name="btnBuscarCC_Mac" title="BUSQUE SUMINISTRO">BUSCAR</button>
                <button type="button" id="btnBuscarAvanzadaCC_Mac" name="btnBuscarAvanzadaCC_Mac" title="BUSQ. AVANZ.">BUSQ. AVANZ.</button>
            </div>
            <hr>
            <div id="mensajeCC_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr>

            <div id="divDatosCC_Mac">
                <table class="w95">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w20"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th> 
                        </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td  class="tdIzq">Suministro</td>
                            <td>
                                <label id="txtNumInscripcion2CC_Mac" class="txtLabel"></label> 
                                &ensp;&ensp;
                                <div id="ctacteVerMapa" class="tdIzq w5 inLine lblBold"></div>
                            </td>
                            <td class="tdIzq">C&oacute;digo Catastral</td>
                            <td>
                                <label id="txtCodCatCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">N&uacute;mero de Contrato</td>
                            <td >
                                <label id="txtNumContratoCC_Mac" class="txtLabel"></label>
                            </td>
                        </tr>                        
                        <tr>
                            <td class="tdIzq">Tipo Servicio</td>
                            <td>
                                <label id="txtTipoServicioCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Servicio Activo</td>
                            <td>
                                <label id="txtEstadoCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Estado Suministro</td>
                            <td>
                                <label id="txtSituacionCC_Mac" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Nombre Cliente</td>
                            <td colspan="3">
                                <label id="txtNombreCC_Mac" class="txtLabel"></label>                                
                            </td>
                            <td class="tdIzq">Volumen promedio</td>
                            <td >
                                <label id="txtVolPromCC_Mac" class="txtLabel"></label>                                
                            </td>
                            <!--                            <td class="tdIzq">N&uacute;mero Documento</td>
                                                        <td>
                                                            <input type="text"  class="txtLabel" id="txtDocumentoCC_Mac" name="txtDocumentoCC_Mac"  disabled    />
                                                        </td>-->
                        </tr>
                        <tr id="trEstablecimientoCC_Mac">
                            <td class="tdIzq">Establecimiento</td>
                            <td colspan="3">
                                <label id="txtEstablecimientoCC_Mac" class="txtLabel"></label>                                
                            </td>                            
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="3">
                                <label id="txtDireccionCC_Mac" class="txtLabel"></label>                                
                            </td>
                            <td class="tdIzq">Estado Facturaci&oacute;n</td>
                            <td >
                                <label id="txtEstadoFacturacionCC_Mac" class="txtLabel"></label>
                            </td>
                            <!--
                            <td class="tdIzq">Saldo a favor</td>
                            <td>
                                <label id="txtSaldoFavorCC_Mac" class="txtLabel"></label>                                
                            </td>
                            -->
                        </tr>
                        <tr>
                            <td class="tdIzq">Estado Toma Lectura</td>
                            <td >
                                <label id="txtEstadoTomaLecturaCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Estado Conex. Agua</td>
                            <td>
                                <label id="txtSituConeAguaCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Estado Conex. Desag.</td>
                            <td >
                                <label id="txtSituConeDesaCC_Mac" class="txtLabel"></label>
                            </td>
                            <!--
                            <td class="tdIzq">Estado Facturaci&oacute;n</td>
                            <td >
                                <label id="txtEstadoFacturacionCC_Mac" class="txtLabel"></label>
                            </td>
                            -->
                        </tr>
                        <tr>
                            <td class="tdIzq">Medidor</td>
                            <td >
                                <label id="txtNumMedidorCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Categor&iacute;a</td>
                            <td >
                                <label id="txtCategoriasCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Estado Predio</td>
                            <td >
                                <label id="txtEstadoPredioCC_Mac" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>                            
                            <td class="tdIzq">Tipo Suministro</td>
                            <td >
                                <label id="txtTipoSuministroCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Ciclo</td>
                            <td>
                                <label id="txtCicloCC_Mac" class="txtLabel"></label>
                            </td>
                            <td  class="tdIzq classTDSuministroPrincipalCC_Mac">Suministro Principal</td>
                            <td class="classTDSuministroPrincipalCC_Mac">
                                <label id="txtNumInscripcionPadre2CC_Mac" class="txtLabel"></label> 
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Meses Deuda</td>
                            <td>
                                <label id="txtMesesDeudaSuministroCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Grupo</td>
                            <td>
                                <label id="txtGrupoSuministroCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">En Consumo Atribuible</td>
                            <td>
                                <label id="txtEnConsumoAtribuibleCC_Mac" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Estrato Socioecon&oacute;mico</td>
                            <td>
                                <label id="txtTipoEstratoSocioEconomicoSuministroCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Suministro Subsidiado</td>
                            <td>
                                <label id="txtSuministroSubsidiadoCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Fecha Vigencia Subsidio</td>
                            <td>
                                <label id="txtFechaVigenciaSubsidioCC_Mac" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">N&uacute;mero de Factibilidad</td>
                            <td>
                                <label id="txtNumeroFactibilidadCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Predio habitado</td>
                            <td>
                                <label id="txtPredioHabitadoCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq" style="color: red">En Proyecto OTASS</td>
                            <td>
                                <label id="txtEnProyectoOTASSCC_Mac" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Instituci&oacute;n Educativa</td>
                            <td>
                                <label id="txtInstitucionEducativaCC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq" style="color: red; font-weight: bold">Facturaci&oacute;n VMA</td>
                            <td>
                                <label id="txtFacturacionVMACC_Mac" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq"></td>
                            <td>
                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>            
            <div>
                <table id="listCC_Mac"></table>
                <div id="pListCC_Mac"></div>
            </div>
            <br>
            <div id="divMontosCC_Mac">
                <table class="centro w100" >
                    <thead>
                        <tr>
                            <th class="w20"><u>NEGOCIABLES</u></th>
                            <th></th>
                            <th class="w20"><u>NO NEGOCIABLES</u></th>
                            <th></th>                            
                            <th class="w20"><u>CONVENIOS</u></th>
                            <th></th>
                            <th class="w20"><u>SANEAMIENTO</u></th>
                            <th></th>
                            <th class="w20"><u>RESP. DE PAGO</u></th>
                            <th></th>
                            <th class="w20"><u>CARGOS A FACTURAR</u></th>         
                    </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdCent  tdTop">
                                <table class="centro w100">
                                    <thead>
                                        <tr>
                                            <th class="w55"></th>
                                            <th class="w5"></th>
                                            <th class="w40"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq">PENSIONES</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMPensionesCC_Mac"></label></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">NOTAS</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMNotasCC_Mac"></label></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">CUOTAS FACT</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMCuotasFactCC_Mac"></label></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">N. COBRANZA</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMNotasCobranzaCC_Mac"></label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">FACT. ELEC.</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMFacturasBoletasElectronicasCC_Mac"></label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">NOTAS ELEC.</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMNotasElectronicasCC_Mac"></label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td></td>
                                            <td><hr></td>
                                        </tr>                                        
                                        <tr>
                                            <td class="tdIzq">TOTAL</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMNegoCC_Mac"></label></td>
                                        </tr>                                        
                                    </tbody>
                                </table>
                            </td>
                            <td style="border-right: 2px solid skyblue;" rowspan="6"></td>
                            <td class="tdCent  tdTop">
                                <table class="centro w100">
                                    <thead>
                                        <tr>
                                            <th class="w55"></th>
                                            <th class="w5"></th>
                                            <th class="w40"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq">JUDICIALES</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMJudicialesCC_Mac"></label></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">EN RECLAMO</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMReclamoCC_Mac"></label></td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td></td>
                                            <td>
                                                <hr>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">TOTAL</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMNoNegoCC_Mac"></label></td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                            <td style="border-right: 2px solid skyblue;" rowspan="6"></td>
                            <td class="tdCent  tdTop">
                                <table class="centro w100">
                                    <thead>
                                        <tr>
                                            <th class="w55"></th>
                                            <th class="w5"></th>
                                            <th class="w40"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq">CONV. CONEX</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMConvConexionCC_Mac"></label></td>                                            
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">CONV. DEUDA</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMConvDeudaCC_Mac"></label></td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">CONV. D.U.</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMConvDecretoCC_Mac"></label></td>
                                        </tr>
                                        <tr>
                                            <td></td>
                                            <td></td>
                                            <td><hr></td>
                                        </tr>                                        
                                        <tr>
                                            <td class="tdIzq">TOTAL</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMConvPend_Mac"></label></td>
                                        </tr>                                        
                                    </tbody>
                                </table>
                            </td>
                            <td style="border-right: 2px solid skyblue;" rowspan="6"></td>
                            <td class="tdCent  tdTop">
                                <table class="centro w100">
                                    <thead>
                                        <tr>
                                            <th class="w55"></th>
                                            <th class="w5"></th>
                                            <th class="w40"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq">TOTAL</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMSaneamientoCC_Mac"></label>
                                            </td>
                                        </tr>                                       
                                    </tbody>
                                </table>
                            </td>
                            <td style="border-right: 2px solid skyblue;" rowspan="6"></td>
                            <td class="tdCent  tdTop">
                                <table class="centro w100">
                                    <thead>
                                        <tr>
                                            <th class="w55"></th>
                                            <th class="w5"></th>
                                            <th class="w40"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq">TOTAL</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMResponsabilidadPagoCC_Mac"></label>
                                            </td>
                                        </tr>                                       
                                    </tbody>
                                </table>
                            </td>
                            <td style="border-right: 2px solid skyblue;" rowspan="6"></td>
                            <td class="tdCent  tdTop">
                                <table class="centro w100">
                                    <thead>
                                        <tr>
                                            <th class="w55"></th>
                                            <th class="w5"></th>
                                            <th class="w40"></th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <tr>
                                            <td class="tdIzq">TOTAL</td>
                                            <td>:</td>
                                            <td class="tdDer"><label id="lblMCargosFactCC_Mac"></label></td>
                                        </tr>                                        
                                    </tbody>
                                </table>
                            </td>
                        </tr>                    
                    </tbody>
                </table>
            </div>
            <br/>
            <fieldset class="fstGrupoBotones">
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_DETALLE')">
                    <button type="button" id="btnVerDetalleCC_Mac" style="margin-bottom: 0.8em">DETALLE</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_CUENTA_CORRIENTE')">    
                    <button type="button" id="btnVerCtaCteCC_Mac" style="margin-bottom: 0.8em">CTA. CORRIENTE</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_CUENTA_CORRIENTE_EXCEL')">    
                    <button type="button" id="btnVerCtaCteCCExcel_Mac" style="margin-bottom: 0.8em">CTA. CTE. EXCEL</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_CRONOGRAMA_PAGOS')">
                    <button type="button" id="btnVerCroPagConvCC_Mac" style="margin-bottom: 0.8em">CRON. PAGOS</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_MAC_FACTCARGSUMCCTE')">
                    <button type="button" id="btnFacturarCargosCC_Mac" style="margin-bottom: 0.8em">FACT. CARGOS</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_COMPORTAMIENTO_COMERCIAL')">
                    <button type="button" id="btnVerCompComerCC_Mac" style="margin-bottom: 0.8em">COMP. COMERC.</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_FICHA_CATASTRAL')">
                    <button type="button" id="btnVerFichaCatCC_Mac" style="margin-bottom: 0.8em">FIC. CATASTRAL</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_CONTRATO')">
                    <button type="button" id="btnVerContratoCC_Mac" style="margin-bottom: 0.8em">CONTRATO</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_LECT')">
                    <button type="button" id="btnVerHistLectCC_Mac" style="margin-bottom: 0.8em">HIST. LECT.</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_CONSU')">
                    <button type="button" id="btnVerHistFactCC_Mac" style="margin-bottom: 0.8em">HIST. CONS.</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_REFACT')">
                    <button type="button" id="btnVerHistReFactCC_Mac" style="margin-bottom: 0.8em">HIST. REFACT.</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_CORT_REAPERTU')">
                    <button type="button" id="btnVerHistCortesReaperturasCC_Mac" style="margin-bottom: 0.8em">HIST. CORTES/REAP.</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_MEDIDORES')">
                    <button type="button" id="btnVerHistMedidoresCC_Mac" style="margin-bottom: 0.8em">HIST. MEDIDORES.</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_OCUR_FACTU')">
                    <button type="button" id="btnVerHistOcurrenciasFacturacionCC_Mac" style="margin-bottom: 0.8em">HIST. OCUR. FACT.</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_RECLAMOS')">
                    <button type="button" id="btnVerHistRecCC_Mac" style="margin-bottom: 0.8em">HIST. RECL.</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_MAC_IMPTICCTACTE')">
                    <button type="button" id="btnImprimirTicketCC_Mac" style="margin-bottom: 0.8em">TICKET</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_ACCIONES')">
                    <button type="button" id="btnVerHistAccionesCC_Mac" style="margin-bottom: 0.8em" title="HIST&Oacute;RICO DE ACCIONES DEL CAS">HIST. ACCIONES</button>
                </security:authorize>  
                <security:authorize access="hasAuthority('PERFIL_SIS_CTA_CTE_HIST_PROG_CORTE')">
                    <button type="button" id="btnVerHistProgCortesCC_Mac" style="margin-bottom: 0.8em" title="HIST&Oacute;RICO DE PROGRAMAS DE CORTE">HIST. PROG. CORTE</button>
                </security:authorize>
                <security:authorize access="hasAuthority('PERFIL_MAC_IMP_FORMATO2')">
                    <button type="button" id="btnImprimirFormato2CC_Mac" style="margin-bottom: 0.8em" title="FORM&Aacute;ATO 2">FORMATO 2</button>
                </security:authorize>  
                <button type="button" id="btnCerrarCC_Mac" style="margin-bottom: 0.8em">CERRAR</button>    
            </fieldset>
        </div>
        <input type="hidden" id="idFlujoCC_Mac" value="${flowExecutionUrl}">
        <input type="hidden"  id="txtNumInscripCC_Mac" name="txtNumInscripCC_Mac" />
        <input type="hidden"  id="txtIdProvCC_Mac" name="txtIdProvCC_Mac" />
        <input type="hidden"  id="txtIdDistCC_Mac" name="txtIdDistCC_Mac" />
    </div>       
    <div id="dialog-cerrarCC_Mac"></div>
    <div id="dialog-graficoCC_Mac"></div>
    <div id="dialog-recaudacionCC_Mac"></div>
    <div id="dialog-confirmaFacturarCargosCC_Mac"><div class="mensaje centro"><label id="msjConfirmaFacturarCargosCC_Mac" class="lbinfo"></label></div></div>
    <div id="dialog-facturarCargosCC_Mac">
        <div class="mensaje centro"><label id="msjFacturarCargosCC_Mac"></label></div>        
        <table class='centro' style="width: 645px">
            <thead>
                <tr>
                    <th class="w30"></th>
                    <th class="w30"></th>
                    <th class="w35"></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td>
                        <span class="lbinfo">Cargos seleccionados:</span>
                        <label class="lbinfo" id="lblCantSelFacturarCargosCC_Mac">0</label>
                    </td>
                    <td>
                        <span class="lbinfo">Monto: </span>
                        <label class="lbinfo" id="lblMontoFacturarCargosCC_Mac">0.00</label>
                    </td>
                    <td class="tdDer">
                        <input type="checkbox" id="chkFacturarCargosCC_Mac"/>
                        <label for="chkFacturarCargosCC_Mac">Facturar todos los cargos</label>
                    </td>
                </tr>
                <tr>
                    <td colspan="3"></td>
                </tr>
                <tr>
                    <td colspan="3">
                        <div align="center">
                            <table id="listCargosPorFacturarCC_Mac" align="left"></table>
                            <div id="plistCargosPorFacturarCC_Mac" align="left"></div>
                        </div>
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <div id="dialog-opcRepHistRecCC_Mac" style="padding-left: 30px">
        <input type="checkbox" id="radSoloReclamosCC_Mac" value="1" name="radSoloReclamosCC_Mac"/><label for="radSoloReclamosCC_Mac">S&Oacute;LO RECLAMOS</label><br/>
        <input type="checkbox" id="radSoloReconsideracionesCC_Mac" value="2" name="radSoloReconsideracionesCC_Mac"/><label for="radSoloReconsideracionesCC_Mac">S&Oacute;LO RECONSIDERACIONES</label><br/>
        <input type="checkbox" id="radSoloApelacionesCC_Mac" value="3" name="radSoloApelacionesCC_Mac"/><label for="radSoloApelacionesCC_Mac">S&Oacute;LO APELACIONES</label><br/>
        <input type="checkbox" id="radTodasOpcionesCC_Mac" value="-1" name="radTodasOpcionesCC_Mac"/><label for="radTodasOpcionesCC_Mac">TODOS</label><br/>
    </div>
    <div id="dialog-opcRepMediosProbatorios_Mac" style="padding-left: 30px">
        <div id="mensajeRepAgrupados_Mac" class="mensaje "></div>
        <input type="checkbox" id="radCuentaCorrienteCC_Mac"  name="radCuentaCorrienteCC_Mac"/><label for="CorrienteCC_Mac">CUENTA CORRIENTE</label><br/>
        <input type="checkbox" id="radComportamientoComercialCC_Mac"  name="radComportamientoComercialCC_Mac"/><label for="ComercialCC_Mac">COMPORTAMIENTO COMERCIAL</label><br/>
        <input type="checkbox" id="radFichaCatastralCC_Mac"  name="radFichaCatastralCC_Mac"/><label for="CatastralCC_Mac">FICHA CATASTRAL</label><br/>
        <input type="checkbox" id="radHistoLecturasCC_Mac"  name="radHistoLecturasCC_Mac"/><label for="HistoLecturasCC_Mac">HIST&Oacute;RICO DE LECTURAS</label><br/>
        <input type="checkbox" id="radHistoConsumosCC_Mac"  name="radHistoConsumosCC_Mac"/><label for="HistoConsumosCC_Mac">HIST&Oacute;RICO DE CONSUMOS</label><br/>
        <input type="checkbox" id="radHistoRefacturacionesCC_Mac"  name="radHistoRefacturacionesCC_Mac"/><label for="HistoRefacturacionesCC_Mac">HIST&Oacute;RICO DE REFACTURACIONES</label><br/>
        <input type="checkbox" id="radHistoCortesReaperturaCC_Mac"  name="radHistoCortesReaperturaCC_Mac"/><label for="HistoCortesReaperturaCC_Mac">HIST&Oacute;RICO DE CORTES Y REAPERTURAS</label><br/>
        <input type="checkbox" id="radHistoMedidoresCC_Mac"  name="radHistoMedidoresCC_Mac"/><label for="HistoMedidoresCC_Mac">HIST&Oacute;RICO DE MEDIDORES</label><br/>
        <input type="checkbox" id="radHistoReclamosCC_Mac"  name="radHistoReclamosCC_Mac"/><label for="HistoReclamosCC_Mac">HIST&Oacute;RICO DE RECLAMOS</label><br/>
        <input type="checkbox" id="radHistoAccionesCC_Mac" name="radHistoAccionesCC_Mac"/><label for="HistoAccionesCC_Mac">HIST&Oacute;RICO DE ACCIONES</label><br/>
        <input type="checkbox" id="radHistoLecturasConsumosCC_Mac" name="radHistoLecturasConsumosCC_Mac"/><label for="HistoLecturasConsumosCC_Mac">HIST&Oacute;RICO DE LECTURAS Y CONSUMOS</label><br/>
        <br>
            <center>
                 <button type="button" id="btnImprime" style="margin-bottom: 0.8em">IMPRIMIR</button>
            </center>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_mac_cuentaCorriente();
    });
</script>
