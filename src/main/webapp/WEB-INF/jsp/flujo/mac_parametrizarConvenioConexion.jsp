<%-- 
    Document   : mac_confirmarSolicitudServicio
    Created on : 16/08/2013, 11:18:22 AM
    Author     : pjatoche
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadrePCC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PARAMETRIZAR CONVENIO CONEXI&Oacute;N</p>
            <div class="tdCent h30px">
                <label for="txtContratoPCC_Mac">N&Uacute;MERO DE CONTRATO &nbsp;</label>
                <input  type="text" id="txtContratoPCC_Mac" name="txtContratoPCC_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="40" class="tdCent" maxlength="15" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button  type="button" id="btnBuscarPCC_Mac" name="btnBuscarPCC_Mac" >BUSCAR</button>
            </div>
            <hr/>
            <div id="mensajePCC_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE CONTRATO</span>
            </div>
            <hr/> 
            <div>
                <table class="w90 tdCent" cellspacing="3">
                    <thead>
                        <tr>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w15"></th>
                            <th class="w45"></th>
                        </tr>
                    </thead>
                    <tr>
                        <td class="tdIzq">N&uacute;m. contrato</td>
                        <td class="tdIzq"><span id="txtNumContratoPCC_Mac" class="tdIzq txtLabel" ></span></td>
<!--                        <td class="tdIzq">Fecha</td>
                        <td class="tdIzq"><span id="txtFechaPCC_Mac" class="tdIzq txtLabel" ></span></td>-->
                    </tr>
                    <tr>
                        <td class="tdIzq">Nombre del solicitante</td>
                        <td class="tdIzq" colspan="3"><span id="txtNombrePCC_Mac" class="txtLabel" ></span></td>                    
                    </tr>
                </table>
            </div>
            <br/>
            <div class="tdCent">
                <input type="checkbox" id="rdoInicialPCC_Mac" />
                <label for="rdoInicialPCC_Mac">INICIAL</label>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <input type="checkbox" id="rdoCuotasPCC_Mac" />
                <label for="rdoCuotasPCC_Mac">CUOTAS</label>
            </div>
            <br/>
            <div>
                <button id="btnNuevoPCC_Mac">NUEVO</button>           
                <button id="btnAceptaPCC_Mac">AUTORIZAR</button>           
                <button id="btnCerrarPCC_Mac">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoPCC_Mac" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmaParametrosPCC_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
</div>
<script type="text/javascript">
    $("#btnNuevoPCC_Mac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoPCC_Mac").val(), 'recargar', '#divPadrePCC_Mac');
    });
    $(document).ready(function(){          
        var listas = {          
        }        
        inicializar_mac_parametrizarConvenioConexion();
    });
</script>