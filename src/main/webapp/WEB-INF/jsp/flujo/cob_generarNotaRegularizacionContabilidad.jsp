<%-- 
    Document   : cob_generarNotaRegularizacionContabilidad
    Created on : 15/03/2018, 10:22:27 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>

<div id="divPadreGNRC_COB">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Generar Nota Regularizaci&oacute;n Contabilidad</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionGNRC_COB" name="txtNumInscripcionGNRC_COB" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarGNRC_COB" name="btnBuscarGNRC_COB" title="BUSQUE SUMINISTRO">BUSCAR</button>
            </div>
            <hr>
            <div id="mensajeGNRC_COB" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr>

            <div id="divDatosGNRC_COB">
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
                                <label id="txtNumInscripcion2GNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">C&oacute;digo Catastral</td>
                            <td>
                                <label id="txtCodCatGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">N&uacute;mero de Contrato</td>
                            <td >
                                <label id="txtNumContratoGNRC_COB" class="txtLabel"></label>
                            </td>
                        </tr>                        
                        <tr>
                            <td class="tdIzq">Tipo Servicio</td>
                            <td>
                                <label id="txtTipoServicioGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Servicio Activo</td>
                            <td>
                                <label id="txtEstadoGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Estado Suministro</td>
                            <td>
                                <label id="txtSituacionGNRC_COB" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Nombre Cliente</td>
                            <td colspan="3">
                                <label id="txtNombreGNRC_COB" class="txtLabel"></label>                                
                            </td>
                            <td class="tdIzq">Volumen promedio</td>
                            <td >
                                <label id="txtVolPromGNRC_COB" class="txtLabel"></label>                                
                            </td>
                            <!--                            <td class="tdIzq">N&uacute;mero Documento</td>
                                                        <td>
                                                            <input type="text"  class="txtLabel" id="txtDocumentoGNRC_COB" name="txtDocumentoGNRC_COB"  disabled    />
                                                        </td>-->
                        </tr>
                        <tr id="trEstablecimientoGNRC_COB">
                            <td class="tdIzq">Establecimiento</td>
                            <td colspan="3">
                                <label id="txtEstablecimientoGNRC_COB" class="txtLabel"></label>                                
                            </td>                            
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="3">
                                <label id="txtDireccionGNRC_COB" class="txtLabel"></label>                                
                            </td>
                            <td class="tdIzq">Estado Facturaci&oacute;n</td>
                            <td >
                                <label id="txtEstadoFacturacionGNRC_COB" class="txtLabel"></label>
                            </td>
                            <!--
                            <td class="tdIzq">Saldo a favor</td>
                            <td>
                                <label id="txtSaldoFavorGNRC_COB" class="txtLabel"></label>                                
                            </td>
                            -->
                        </tr>
                        <tr>
                            <td class="tdIzq">Estado Toma Lectura</td>
                            <td >
                                <label id="txtEstadoTomaLecturaGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Estado Conex. Agua</td>
                            <td>
                                <label id="txtSituConeAguaGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Estado Conex. Desag.</td>
                            <td >
                                <label id="txtSituConeDesaGNRC_COB" class="txtLabel"></label>
                            </td>
                            <!--
                            <td class="tdIzq">Estado Facturaci&oacute;n</td>
                            <td >
                                <label id="txtEstadoFacturacionGNRC_COB" class="txtLabel"></label>
                            </td>
                            -->
                        </tr>
                        <tr>
                            <td class="tdIzq">Medidor</td>
                            <td >
                                <label id="txtNumMedidorGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Categor&iacute;a</td>
                            <td >
                                <label id="txtCategoriasGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Estado Predio</td>
                            <td >
                                <label id="txtEstadoPredioGNRC_COB" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>                            
                            <td class="tdIzq">Tipo Suministro</td>
                            <td >
                                <label id="txtTipoSuministroGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Ciclo</td>
                            <td>
                                <label id="txtCicloGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td  class="tdIzq classTDSuministroPrincipalGNRC_COB">Suministro Principal</td>
                            <td class="classTDSuministroPrincipalGNRC_COB">
                                <label id="txtNumInscripcionPadre2GNRC_COB" class="txtLabel"></label> 
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Meses Deuda</td>
                            <td>
                                <label id="txtMesesDeudaSuministroGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Grupo</td>
                            <td>
                                <label id="txtGrupoSuministroGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">En Consumo Atribuible</td>
                            <td>
                                <label id="txtEnConsumoAtribuibleGNRC_COB" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Estrato Socioecon&oacute;mico</td>
                            <td>
                                <label id="txtTipoEstratoSocioEconomicoSuministroGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Suministro Subsidiado</td>
                            <td>
                                <label id="txtSuministroSubsidiadoGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Fecha Vigencia Subsidio</td>
                            <td>
                                <label id="txtFechaVigenciaSubsidioGNRC_COB" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">N&uacute;mero de Factibilidad</td>
                            <td>
                                <label id="txtNumeroFactibilidadGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq">Predio habitado</td>
                            <td>
                                <label id="txtPredioHabitadoGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq" style="color: red">En Proyecto OTASS</td>
                            <td>
                                <label id="txtEnProyectoOTASSGNRC_COB" class="txtLabel"></label>
                            </td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Instituci&oacute;n Educativa</td>
                            <td>
                                <label id="txtInstitucionEducativaGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq" style="color: red; font-weight: bold">Facturaci&oacute;n VMA</td>
                            <td>
                                <label id="txtFacturacionVMAGNRC_COB" class="txtLabel"></label>
                            </td>
                            <td class="tdIzq"></td>
                            <td>
                                
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br>
            <div id="divMontosGNRC_COB">
                <table class="centro w100" >
                    <thead>
                        <tr>
                            <th class="w20">
                    <u>NEGOCIABLES</u>
                    </th>
                    <th ></th>                            
                    <th class="w20">
                    <u>NO NEGOCIABLES</u>
                    </th>
                    <th ></th>                            
                    <th class="w20">
                    <u>CONVENIOS</u>
                    </th>
                    <th ></th>
                    <th class="w20">
                    <u>SANEAMIENTO</u>
                    </th>                            
                    <th ></th>
                    <th class="w20">
                    <u>RESP. DE PAGO</u>
                    </th>                            
                    <th ></th>
                    <th class="w20">
                    <u>CARGOS A FACTURAR</u>
                    </th>                            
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
                                            <td class="tdDer">
                                                <label id="lblMPensionesGNRC_COB"></label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">NOTAS</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMNotasGNRC_COB"></label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">CUOTAS FACT</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMCuotasFactGNRC_COB"></label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">N. COBRANZA</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMNotasCobranzaGNRC_COB"></label>
                                            </td>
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
                                            <td class="tdDer">
                                                <label id="lblMNegoGNRC_COB"></label>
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
                                            <td class="tdIzq">JUDICIALES</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMJudicialesGNRC_COB"></label>
                                            </td>
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">EN RECLAMO</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMReclamoGNRC_COB"></label>
                                            </td>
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
                                            <td class="tdDer">
                                                <label id="lblMNoNegoGNRC_COB"></label>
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
                                            <td class="tdIzq">CONV. CONEX</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMConvConexionGNRC_COB"></label>
                                            </td>                                            
                                        </tr>
                                        <tr>
                                            <td class="tdIzq">CONV. DEUDA</td>
                                            <td>:</td>
                                            <td class="tdDer">
                                                <label id="lblMConvDeudaGNRC_COB"></label>
                                            </td>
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
                                            <td class="tdDer">
                                                <label id="lblMConvGNRC_COB"></label>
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
                                                <label id="lblMSaneamientoGNRC_COB"></label>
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
                                                <label id="lblMResponsabilidadPagoGNRC_COB"></label>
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
                                                <label id="lblMCargosFactGNRC_COB"></label>
                                            </td>
                                        </tr>                                        
                                    </tbody>
                                </table>
                            </td>
                        </tr>                    
                    </tbody>
                </table>
            </div>
            <br/>
            <div class="tdCent h30px">
                <table class="centro w60">
                    <thead>
                        <tr>
                            <th class="w30"></th>
                            <th class="w70"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td  class="tdIzq"><b>SALDO CTA CTE</b></td>
                            <td class="tdIzq">
                                <input id="txtSaldoCtaCteGNRC_COB" name="txtSaldoCtaCteGNRC_COB" title="SALDO CTA CTE" size="20" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td  class="tdIzq"><b>TOTAL DEUDA</b></td>
                            <td class="tdIzq">
                                <input id="txtTotalDeudaGNRC_COB" name="txtTotalDeudaGNRC_COB" title="TOTAL DEUDA" size="20" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" readonly/>
                            </td>
                        </tr>
                        <tr>
                            <td  class="tdIzq"><b>DIFERENCIA(<span style="color:red;">SIN DETALLE</span>)</b></td>
                            <td class="tdIzq">
                                <input id="txtSinDetalleGNRC_COB" name="txtSinDetalleGNRC_COB" title="SIN DETALLE" size="20" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" readonly/>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <br/>
            <br/>
            <br/>
            <br/>
            <br/>
            <fieldset class="fstGrupoBotones">
                <button type="button" id="btnCerrarGNRC_COB" style="margin-bottom: 0.8em">CERRAR</button>
            </fieldset>
        </div>
        <input type="hidden" id="idFlujoGNRC_COB" value="${flowExecutionUrl}">
        <input type="hidden"  id="txtNumInscripGNRC_COB" name="txtNumInscripGNRC_COB" />
        <input type="hidden"  id="txtIdProvGNRC_COB" name="txtIdProvGNRC_COB" />
        <input type="hidden"  id="txtIdDistGNRC_COB" name="txtIdDistGNRC_COB" />
    </div>       
    <div id="dialog-cerrarGNRC_COB"></div>
    <div id="dialog-recaudacionGNRC_COB"></div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_cob_generarNotaRegularizacionContabilidad();
    });
</script>