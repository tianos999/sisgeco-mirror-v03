<%-- 
    Document   : fac_duplicadoReciboFacturacion
    Created on : 28/05/2015, 10:27:38 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<div id="divPadreDRF_Fac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DUPLICADO RECIBO FACTURACI&Oacute;N</p>

            <hr/>
            <div id="mensajeDRF_Fac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO Y ELIJA PERIODO</span>
            </div>
            <hr/>
            <br/>
            <div>
                <table class="w100" align="center">
                    <thead>
                        <tr>
                            <th></th>                            
                        </tr>
                    </thead><tbody>                                                          
                        <tr>
                            <td align='center'>
                                (*)PERIODO:&nbsp;&nbsp;
                                MES
                                <input type="text" id="txtMesDRF_Fac" name="txtMesDRF_Fac" maxlength="3" size="3" />
                                A&Ntilde;O
                                <input type="text" id="txtAnioDRF_Fac" name="txtAnioDRF_Fac" maxlength="4" size="4"/>
                            </td>                            
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div class="center w100">  
                <table border="0" width="40%" cellspacing="5"  align="center">                 
                    <thead>
                        <tr>
                            <th width="5%"></th><th width="20%"></th><th width="15%"></th><th width="50%"></th><th width="10%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td></td>
                            <td>(*)SUMINISTRO</td>
                            <td colspan="2">
                                <input type="text" id="txtNumInscripcionDRF_Fac" class="tdCent" name="txtNumInscripcionDRF_Fac" value="" size="22" maxlength="12" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                            </td>
                            <td>
                                <button type="button" id="btnBuscarAvanzadaDRF_Fac" name="btnBuscarAvanzadaDRF_Fac" title="BUSQ. AVANZ.">BUSQ. AVANZ.</button>
                            </td>
                        </tr>
                        <tr>
                            <td></td>
                            <td><label for="txtIdMotivoImpresionDuplicadoDRF_Fac">(*)MOTIVO</label></td>                        
                            <td>
                                <input type="text" id="txtIdMotivoImpresionDuplicadoDRF_Fac" name="txtIdMotivoImpresionDuplicadoDRF_Fac" maxlength="4"  class="textUpper w100 tdCent" tabindex="1"/>
                            </td>    
                            <td>
                                <input type="text" id="txtDescMotivoImpresionDuplicadoDRF_Fac" name="txtDescMotivoImpresionDuplicadoDRF_Fac"  readonly class="textUpper w100 " />
                            </td> 
                            <td></td>
                        </tr>
                        <tr> 
                            <td colspan="5"> &nbsp;</td>
                        </tr>    
                        <tr>
                            <td colspan="5" align="center">
                                <button type="button" id="btnImprimirDRF_Fac" name="btnImprimirDRF_Fac">IMPRIMIR DUPLICADO</button>
                            </td>
                        </tr>          
                    </tbody>
                </table>
            </div>
            <br/>
        </div>
        <input type="hidden" name="idFlujoDRF_Fac" id="idFlujoDRF_Fac" value="${flowExecutionUrl}" />
        <input type="hidden" id="txtHPeriodoDRF_Fac" name="txtHPeriodoDRF_Fac" />
    </div>
</div>
<script type="text/javascript">        
    $(document).ready(function() {
        var objPeriodo = {
            periodo:{ 
                mes : ${periodoActual.tbPeriodoPK.idPeriodoMes},
                anio : ${periodoActual.tbPeriodoPK.idPeriodoAnio}
            },
            listaMes : JSON.parse('${listaMes}'),
            listaAnio: JSON.parse('${listaAnio}'),
            listaTipoMotivoImpresion: JSON.parse('${listaTipoMotivoImpresionDuplicado}')
        };
        inicializar_fac_duplicadoReciboFacturacion(objPeriodo);              
    });    
</script>