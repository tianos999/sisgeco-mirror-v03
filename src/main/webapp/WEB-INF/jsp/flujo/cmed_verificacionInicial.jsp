<%-- 
    Document   : cmed_verificacionInicial.jsp
    Created on : Jul 11, 2019, 8:53:59 AM
    Author     : LuisGabriel
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions"%>
<a name="inicio"></a>
<div id="divPadreCVI_CM">
    <form id="f1CVI_CM" name="f1CVI_CM">
        <div class="toggler">
            <div id="effect" class="ui-widget-content ui-corner-all">
                <p class="titulo1 ui-widget-header ui-corner-all">VERIFICACI&Oacute;N INICIAL</p>     
                <div>
                    <table class="w100" cellspacing="3">
                        <tr>
                            <td class="tdCent">C&Oacute;DIGO DEL MEDIDOR &nbsp;
                                <input type="text" id="txtCodMedidorCVI_CM" title="INGRESAR C&Oacute:DIGO DE MEDIDOR" name="txtCodMedidorCVI_CM" onkeydown="return permiteOnkeyDown(event, 'num_car_guion');" maxlength="20" size="40" class="tdCent tdMid"/>
                                <button type="button" id="btnBuscarCVI_CM" name="btnBuscarCVI_CM"  title="BUSCAR MEDIDOR" >BUSCAR</button>
                                <!--                                <button type="button" id="btnBusqAvanzadaCVI_CM"  name="btnBusqAvanzadaCVI_CM" title="IR A BUSQUEDA AVANZADA">B&Uacute;SQUEDA AVANZADA</button></td>-->
                        </tr>
                    </table>
                </div>
                <div >  
                    <hr/><div id="id_msg_CVI_CM" class=" mensaje" ><span class="lbinfo">INGRESE C&Oacute;DIGO MEDIDOR. LA CANTIDAD M&Iacute;NIMA DE D&Iacute;GITOS DEL C&Oacute;DIGO DEL MEDIDOR ES 4</span></div><hr/>
                    <table  align="center" class="w100">
                        <thead>
                            <tr><td class="w2"><td style="width: 18%"></td><td class="w35"></td><td class="w15"></td><td class="w30"></td></tr>
                        </thead>
                        <tbody>
                            <tr><td colspan="5" align="rigth"><b>DATOS GENERALES</b><hr></td></tr>
                            <tr>
                                <td></td>
                                <td>MEDIDOR</td>
                                <td><input type="text" id="lblIdMedidorCVI_CM"  class="txtLabel tdMid" name="lblIdMedidorCVI_CM" disabled /><input type="hidden" id="hddIdVerificacionInicialCVI_CM" name="hddIdVerificacionInicialCVI_CM" /></td>
                                <td>C&Oacute;DIGO REGISTRO</td>
                                <td><input  type="text" id="txtCodigoRegistroCVI_CM" name="txtCodigoRegistroCVI_CM"  /> </td>
                            </tr>
                            <tr>
                                <td></td>
                                <td>TIPO CERTIFICADO</td>
                                <td>
                                    <input type="text" id="txtIdTipoCertificadoCVI_CM" name="txtIdTipoCertificadoCVI_CM" size="5" class="tdCent" readonly />
                                    <input type="text" id="txtDescTipoCertificadoCVI_CM" name="txtDescTipoCertificadoCVI_CM" size="18" readonly />                                </td>
                                <td>N&deg; CERTIFICADO</td>
                                <td><input type="text" id="txtNumCertificadoCVI_CM" name="txtNumCertificadoCVI_CM" /> </td>
                            </tr>

                        </tbody>                        
                    </table>
                    <table width="100%" align="center" cellspacing="3">
                        <thead>
                            <tr><td class="w2"><td style="width: 18%"></td><td class="w35"></td><td class="w15"></td><td class="w30"></td></tr>
                        </thead>
                        <tbody>                        
                            <tr><td colspan="5" align="rigth">&nbsp;</td></tr>
                            <tr><td colspan="5" align="rigth"><b>DATOS DEL SOLICITANTE</b><hr></td></tr>
                            <tr>
                                <td></td>
                                <td>RAZ&Oacute;N SOCIAL</td>
                                <td  class="titulo1"><input type="text" id="txtRazonSocialCVI_CM" name="txtRazonSocialCVI_CM" size="55" class="textUpper"/></td>
                                <td>FECHA EMISI&Oacute;N</td>
                                <td  class="titulo1"><input type="text" id="txtFechaEmisionCVI_CM" name="txtFechaEmisionCVI_CM" class="tdCent"/></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td>DIRECCI&Oacute;N</td>
                                <td  class="titulo1"><input type="text" id="txtDireccionCVI_CM" name="txtDireccionCVI_CM" size="55" class="textUpper"/></td>
                                <td>N&deg; EXPEDIENTE</td>
                                <td  class="titulo1"><input type="text" id="txtNumeroExpedienteCVI_CM" name="txtNumeroExpedienteCVI_CM" /></td>
                            </tr>
                            <tr><td colspan="5" align="rigth">&nbsp;</td></tr>
                            <tr><td colspan="5" align="rigth"><b>DATOS DEL MEDIDOR VERIFICADO</b><hr></td></tr>
                            <tr>
                                <td></td>
                                <td >(*) MARCA</td>
                                <td class="textUpper">
                                    <input type="text" id="txtIdMarcaCVI_CM" name="txtIdMarcaCVI_CM" size="5" class="tdCent" readonly />
                                    <input type="text" id="txtDescMarcaCVI_CM" name="txtDescMarcaCVI_CM" size="18"  readonly />
                                </td>
                                <td>(*) DI&Aacute;METRO (mm)</td>
                                <td>
                                    <input type="text" id="txtIdDiametroNominalCVI_CM" name="txtIdDiametroNominalCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescDiametroNominalCVI_CM" name="txtDescDiametroNominalCVI_CM" size="18"  readonly />
                                </td>
                            </tr>
                            <tr >
                                <td></td>
                                <td>(*) MODELO</td>
                                <td class="textUpper">
                                    <input type="text" id="txtIdModeloCVI_CM" name="txtIdModeloCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescModeloCVI_CM" name="txtDescModeloCVI_CM" size="18"  readonly />
                                </td>
                                <td valign="top">(*) CAUDAL Q3</td>
                                <td>
                                    <input type="text" id="txtIdCaudalCVI_CM" name="txtIdCaudalCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescCaudalCVI_CM" name="txtDescCaudalCVI_CM" size="18"  readonly />
                                </td>
                            </tr>
                            <tr >
                                <td></td>
                                <td>(*) N&Uacute;MERO DE SERIE</td>
                                <td><input type="text" id="txtNumeroSerieCVI_CM" name="txtNumeroSerieCVI_CM" class="tdCent tdMid" readonly /></td>
                                <td  valign="top">(*) ALCANCE (Q3/Q1)</td>
                                <td><input type="text" id="txtIdAlcanceCVI_CM" name="txtIdAlcanceCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescAlcanceCVI_CM" name="txtDescAlcanceCVI_CM" size="18"  readonly /></td>
                                </td>
                            </tr>
                            <tr>
                                <td></td>
                                <td >(*) FABRICANTE</td>
                                <td class="textUpper">
                                    <input type="text" id="txtIdFabricanteCVI_CM" name="txtIdFabricanteCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescFabricanteCVI_CM" name="txtDescFabricanteCVI_CM" size="18"  readonly />
                                </td>
                                <td>(*) TIPO CHORRO</td>
                                <td>
                                    <input type="text" id="txtIdTipoChorroCVI_CM" name="txtIdTipoChorroCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescTipoChorroCVI_CM" name="txtDescTipoChorroCVI_CM" size="18"  readonly />
                                </td>
                            </tr>
                            <tr>
                                <td></td>
                                <td >(*) PA&Iacute;S PROCEDENCIA</td>
                                <td class="textUpper">
                                    <input type="text" id="txtIdPaisProcedenciaCVI_CM" name="txtIdPaisProcedenciaCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescPaisProcedenciaCVI_CM" name="txtDescPaisProcedenciaCVI_CM" size="18"  readonly />
                                </td>
                                <td>(*) PMA [bar]</td>
                                <td><input type="text" id="txtPMACVI_CM" name="txtPMACVI_CM" readonly class="tdCent" /></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td >(*) A&Ntilde;O DE FABRICACI&Oacute;N</td>
                                <td class="textUpper">
                                    <input type="text" id="txtIdAnioCVI_CM" name="txtIdAnioCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescAnioCVI_CM" name="txtDescAnioCVI_CM" size="18"  readonly />
                                </td>
                                <td>(*) TMA [&deg;C]</td>
                                <td><input type="text" id="txtTMACVI_CM" name="txtTMACVI_CM" readonly class="tdCent" /></td>
                            </tr>
                            <tr>
                                <td></td>
                                <td >(*) CERTIFICADO DE APROB. DE MOD. O CERT. HOMOL.</td>
                                <td class="textUpper">
                                    <input type="text" id="txtIdCertificadoCVI_CM" name="txtIdCertificadoCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescCertificadoCVI_CM" name="txtDescCertificadoCVI_CM" size="18"  readonly />
                                </td>
                                <td>(*) CLASE DE SENSIBILIDAD DEL PERFIL DE FLUJO</td>
                                <td>
                                    <input type="text" id="txtIdClaseCVI_CM" name="txtIdClaseCVI_CM" size="5" class="tdCent" maxlength="10" readonly />
                                    <input type="text" id="txtDescClaseCVI_CM" name="txtDescClaseCVI_CM" size="18"  readonly />
                                </td>
                            </tr>
                            <tr><td colspan="5" align="rigth">&nbsp;</td></tr>
                            <tr><td colspan="5" align="rigth"><b>LUGAR DE VERIFICACI&Oacute;N</b><hr></td></tr>
                            <tr>
                                <td></td>
                                <td>(*) DIRECCI&Oacute;N</td><td colspan="3"><input type="text" id="txtLugarVerificacionCVI_CM" name="txtLugarVerificacionCVI_CM" size="100" class="textUpper"/></td>
                            </tr>
                            <tr><td colspan="5" align="rigth">&nbsp;</td></tr>
                            <tr><td colspan="5" align="rigth"><b>RESULTADOS</b><hr></td></tr>
                            <tr>
                                <td></td>
                                <td colspan="2">(*) RESULTADOS SEGUN LA NMP 005: <input type="text" id="txtNmpCVI_CM" name="txtNmpCVI_CM" /></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr><td></td><td colspan="4" align="rigth"><b>ENSAYO DE PRESI&Oacute;N EST&Aacute;TICA</b></td></tr>
                            <tr>
                                <td colspan="5">
                                    <table width="100%" align="center" cellspacing="3">
                                        <thead>
                                            <tr><td class="w10"><td class="w10"></td><td class="w10"></td><td class="w20"></td><td class="w20"></td><td class="w20"></td></tr>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td class="tdCent">FECHA DE ENSAYO</td>
                                                <td class="tdCent">PRESI&Oacute;N [BAR]</td>
                                                <td class="tdCent">TIEMPO [MIN]</td>
                                                <td class="tdCent">RESULTADO</td>
                                                <td class="tdCent">REQUISITO</td>
                                                <td class="tdCent">CONCLUSI&Oacute;N</td>
                                            </tr>
                                            <tr>
                                                <td class="tdCent"><input id="txtFechaEPE_CVI_CM" name="txtFechaEPE_CVI_CM" type="text" size="10" class="tdCent" /></td>
                                                <td class="tdCent"><input id="txtPresionEPE_CVI_CM" name="txtPresionEPE_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtTiempoEPE_CVI_CM" name="txtTiempoEPE_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtResultadoEPE_CVI_CM" name="txtResultadoEPE_CVI_CM" type="text" size="30" class="tdCent textUpper"/></td>
                                                <td class="tdCent"><input id="txtRequisitoEPE_CVI_CM" name="txtRequisitoEPE_CVI_CM" type="text" size="30" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtConclusionEPE_CVI_CM" name="txtConclusionEPE_CVI_CM" type="text" size="30" class="tdCent textUpper"/></td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </td>
                            </tr>
                            <tr><td></td><td colspan="4" align="rigth"><b>ENSAYO DE ERRORES DE INDICACI&Oacute;N</b></td></tr>
                            <tr>
                                <td></td>
                                <td colspan="2">(*) FECHA DE ENSAYO <input type="text" id="txtFechaEEI_CVI_CM" name="txtFechaEEI_CVI_CM" class="tdCent" /></td>
                                <td></td>
                                <td></td>
                            </tr>
                            <tr>
                                <td colspan="5">
                                    <table width="100%" align="center" cellspacing="3">
                                        <thead>
                                            <tr><td class="w12"><td class="w12"></td><td class="w12"></td><td class="w12"></td><td class="w12"></td><td class="w12"><td class="w12"><td class="w16"></td></tr>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td class="tdCent">CAUDAL DE ENSAYO [L/h]</td>
                                                <td class="tdCent">PRESI&Oacute;N ENTRADA [bar]</td>
                                                <td class="tdCent">PRESI&Oacute;N SALIDA [bar]</td>
                                                <td class="tdCent">TEMPERATURA AGUA [&deg;C]</td>
                                                <td class="tdCent">VOLUMEN AGUA [L]</td>
                                                <td class="tdCent">ERROR [%]</td>
                                                <td class="tdCent">REQUISITO(*) EMP(%)</td>
                                                <td class="tdCent">CONCLUSI&Oacute;N</td>
                                            </tr>
                                            <tr>
                                                <td class="tdCent"><input id="txtCaudal1_CVI_CM" name="txtCaudal1_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"  /></td>
                                                <td class="tdCent"><input id="txtPresionEntrada1_CVI_CM" name="txtPresionEntrada1_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"  /></td>
                                                <td class="tdCent"><input id="txtPresionSalida1_CVI_CM" name="txtPresionSalida1_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"  /></td>
                                                <td class="tdCent"><input id="txtTemperaturaAgua1_CVI_CM" name="txtTemperaturaAgua1_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtVolumenAgua1_CVI_CM" name="txtVolumenAgua1_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtError1_CVI_CM" name="txtError1_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtRequisito1_CVI_CM" name="txtRequisito1_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtConclusion1_CVI_CM" name="txtConclusion1_CVI_CM" type="text" size="20" class="tdCent textUpper"/></td>
                                            </tr>
                                            <tr>
                                                <td class="tdCent"><input id="txtCaudal2_CVI_CM" name="txtCaudal2_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"  /></td>
                                                <td class="tdCent"><input id="txtPresionEntrada2_CVI_CM" name="txtPresionEntrada2_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"  /></td>
                                                <td class="tdCent"><input id="txtPresionSalida2_CVI_CM" name="txtPresionSalida2_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"  /></td>
                                                <td class="tdCent"><input id="txtTemperaturaAgua2_CVI_CM" name="txtTemperaturaAgua2_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtVolumenAgua2_CVI_CM" name="txtVolumenAgua2_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtError2_CVI_CM" name="txtError2_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtRequisito2_CVI_CM" name="txtRequisito2_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtConclusion2_CVI_CM" name="txtConclusion2_CVI_CM" type="text" size="20" class="tdCent textUpper"/></td>
                                            </tr>
                                            <tr>
                                                <td class="tdCent"><input id="txtCaudal3_CVI_CM" name="txtCaudal3_CVI_CM" type="text" size="10" class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtPresionEntrada3_CVI_CM" name="txtPresionEntrada3_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');"  /></td>
                                                <td class="tdCent"><input id="txtPresionSalida3_CVI_CM" name="txtPresionSalida3_CVI_CM" type="text" size="10" class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtTemperaturaAgua3_CVI_CM" name="txtTemperaturaAgua3_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtVolumenAgua3_CVI_CM" name="txtVolumenAgua3_CVI_CM" type="text" size="10" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtError3_CVI_CM" name="txtError3_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtRequisito3_CVI_CM" name="txtRequisito3_CVI_CM" type="text" size="10" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                                                <td class="tdCent"><input id="txtConclusion3_CVI_CM" name="txtConclusion3_CVI_CM" type="text" size="20" class="tdCent textUpper"/></td>
                                            </tr>
                                            <tr><td colspan="8">(*) Si todos los errores dentro del alcance de medición del medidor de agua tienen el mismo signo, por lo menos uno de los errores debe ser inferior a la mitad del EMP(Error Máximo Permisible)</td></tr>
                                        </tbody>
                                    </table>
                                </td>
                            </tr>
                            <tr><td></td><td colspan="4" align="rigth"><b>CONCLUSI&Oacute;N DE LA VERIFICACI&Oacute;N</b></td></tr>
                            <tr>
                                <td></td>
                                <td>(*) CONCLUSI&Oacute;N </td>
                                <td colspan="3"><input type="text" id="txtConclusionCVI_CM" name="txtConclusionCVI_CM" size="100" class="textUpper"/></td>
                            </tr>
                            <tr><td></td><td colspan="4" align="rigth"><b>TRAZABILIDAD</b></td></tr>
                            <tr>
                                <td colspan="5">
                                    <table width="100%" align="center" cellspacing="3">
                                        <thead>
                                            <tr><td class="w30"><td class="w30"></td><td class="w30"></td></tr>
                                        </thead>
                                        <tbody>
                                            <tr>
                                                <td class="tdCent">IDENTIFICACI&Oacute;N DE LOS EQUIPOS</td>
                                                <td class="tdCent">DOCUMENTOS DE CALIBRACI&Oacute;N (DM)</td>
                                                <td class="tdCent">FECHA DE CALIBRACI&Oacute;N</td>
                                            </tr>
                                            <tr>
                                                <td class="tdCent"><input id="txtIdentificacionEquipos1_CVI_CM" name="txtIdentificacionEquipos1_CVI_CM" type="text" size="45" class="tdCent textUpper"  /></td>
                                                <td class="tdCent"><input id="txtDocumentosCalibracion1_CVI_CM" name="txtDocumentosCalibracion1_CVI_CM" type="text" size="45" class="tdCent textUpper" /></td>
                                                <td class="tdCent"><input id="txtFechaCalibracion1_CVI_CM" name="txtFechaCalibracion1_CVI_CM" type="text" size="45" class="tdCent textUpper" /></td>
                                            </tr>
                                            <tr>
                                                <td class="tdCent"><input id="txtIdentificacionEquipos2_CVI_CM" name="txtIdentificacionEquipos2_CVI_CM" type="text" size="45" class="tdCent textUpper" /></td>
                                                <td class="tdCent"><input id="txtDocumentosCalibracion2_CVI_CM" name="txtDocumentosCalibracion2_CVI_CM" type="text" size="45" class="tdCent textUpper" /></td>
                                                <td class="tdCent"><input id="txtFechaCalibracion2_CVI_CM" name="txtFechaCalibracion2_CVI_CM" type="text" size="45" class="tdCent textUpper" /></td>
                                            </tr>
                                        </tbody>
                                    </table>
                                </td>
                            </tr>
                            <tr><td colspan="5" align="rigth">&nbsp;</td></tr>
                            <tr><td colspan="5" align="rigth"><b>OBSERVACIONES</b><hr></td></tr>
                            <tr>
                                <td></td>
                                <td>(*) OBSERVACIONES</td><td colspan="3">
                                    <textarea id="txtObservacionesCVI_CM" rows="2" cols="100" class="textUpper"></textarea>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                    <br/>
                    <!--<label id="msjReporteActaContrastacion"></label>-->
                    <br/>
                    <table border="0" align="center" width="100%">
                        <tbody>
                            <tr >
                                <td class="tdCent">
                                    <button type="button" id="btnGuardarCVI_CM" name="btnGuardarCVI_CM" title="Guardar Prueba de Contrastaci&oacute;n" >GUARDAR</button>
                                    <button type="button" id="btnImprimirCVI_CM" name="btnImprimirCVI_CM"  title="Imprimir Acta de Contrastaci&oacute;n" >IMPRIMIR</button>
                                    <button type="button" id="btnCancelarCVI_CM" name="btnCancelarCVI_CM"  title="Cerrar Prueba Contrastaci&oacute;n Masivo" >CERRAR</button>
                                </td>
                            </tr>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>

    </form>
</div>
<input type="hidden" name="id_flujo_CVI_CM" id="id_flujo_CVI_CM" value="${flowExecutionUrl}" /><!--
<input type="hidden" name="id_tipoMovi_CVI_CM" id="id_tipoMovi_CVI_CM" value="${tipMoviMeMov}"/>
--><input id='idDiametroMedMov_CVI_CM' type="hidden" />
<div  id="dialog-guardarVerificacionInicial_CVI_CM" title="Guardar Prueba de Contrastacón"></div>
<div id="dialog-cerrar_GCVI_CM"></div>
<script type="text/javascript">
    inicia_cmed_pruebaContrastacionMasivo_CVI_CM();
    $(document).ready(function () {
        bloqueaContenedor($("#div1CVI_CM"));
        cargaListasVistaVerificacionInicialCVI_CM(
    ${listaTipoCertificadoMedidor},
    ${listaTipoFabricanteMedidor},
    ${listaProcedencia},
    ${listaAnio},
    ${listaDiametro},
    ${listaCapacidadMedidor},
    ${listaTipoAlcanceMedidor},
    ${listaTipoMedidor},
    ${listaTipoSensibilidadMedidor}
        );
//        ejecutarAccionChangeComponente("#txtFechaCVI_CM", function(){$("#txtHoraInicioCVI_CM").focus();});
        $("#txtCodMedidorCVI_CM").focus();
    });
</script>