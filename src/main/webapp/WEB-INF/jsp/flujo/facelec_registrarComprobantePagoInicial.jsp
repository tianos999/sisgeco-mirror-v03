<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="registrarComprobantePagoPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR COMPROBANTE DE PAGO ELECTRONICO</p>  
            <br />
            <div>
                <input type="radio" id="rdoPorPD_RCPE_FACELEC" name="rdoRCPE_FACELEC" class="tdMid" checked="true"/><label for="rdoPorPD_RCPE_FACELEC" class="tdMid" >POR PROVINCIA/DISTRITO</label>
                <input type="radio" id="rdoPorNumSol_RCPE_FACELEC" name="rdoRCPE_FACELEC" class="tdMid" /><label for="rdoPorNumSol_RCPE_FACELEC" class="tdMid" >POR SOLICITUD</label>                
            </div> 
            <br/>
            <hr><div id="msjErrorRCPE_FACELEC" class="mensaje "><span class="lbinfo">INGRESE PROVINCIA Y DISTRITO</span></div><hr>

            <div class="w95" id="divPorPD_RCPE_FACELEC">
                <table width="40%" cellspacing="5"  align="center">  
                    <thead>
                        <tr>
                            <th width="20%"></th>
                            <th width="80%"></th>                                   
                        </tr>
                    </thead>
                    <tbody>                       
                        <tr>
                            <td><label for="txtIdProvinciaRCPE_FACELEC">PROVINCIA</label></td>                        
                            <td><input type="text" id="txtIdProvinciaRCPE_FACELEC" name="txtIdProvinciaRCPE_FACELEC" maxlength="4" size="5" class="textUpper tdCent" />
                                <input type="text" id="txtDescProvinciaRCPE_FACELEC" name="txtDescProvinciaRCPE_FACELEC"  maxlength="8" readonly class="textUpper w60 " /></td> 
                        </tr> 
                        <tr>
                            <td><label for="txtIdDistritoRCPE_FACELEC">DISTRITO</label></td>
                            <td><input type="text" id="txtIdDistritoRCPE_FACELEC" name="txtIdDistritoRCPE_FACELEC"  maxlength="4" size="5" class="textUpper tdCent" />  
                                <input type="text" id="txtDescDistritoRCPE_FACELEC" name="txtDescDistritoRCPE_FACELEC" maxlength="10" readonly=""  class="textUpper w60"/></td>
                        </tr>             
                    </tbody>
                </table>
            </div>
            <div id="divPorNumSol_RCPE_FACELEC" class="w95" >
                <br/>
                <label for="txtNumSolicitudRCPE_FACELEC">N&deg; SOLICITUD</label>
                <input type="text" id="txtNumSolicitudRCPE_FACELEC" name="txtNumSolicitudRCPE_FACELEC" class="tdCent" size="25" maxlength="9" onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQ. AVANZ.: CRTL + 3"/>                 
            </div> 
            <br/>
            <div align="center">
                <button type="button" id="btnSiguienteRCPE_FACELEC" name="btnSiguienteRCPE_FACELEC" tabindex="3">SIGUIENTE</button>
            </div>
            <div>
                <input type="hidden" id="txtHFlujoRCPE_FACELEC" name="txtHFlujoRCPE_FACELEC" value="${flowExecutionUrl}"/>
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">    
    inicializar_facelec_registrarComprobantePagoInicial(${listaProvinciasGenCarg},${usuarioProvincia},${usuarioDistrito});
    $(document).ready(function() {  
        after_ready_facelec_registrarComprobantePagoInicial();
    });
</script>