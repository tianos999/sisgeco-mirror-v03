<%-- 
    Document   : mac_parametrizarConvenioPorDeuda
    Created on : Jan 15, 2014, 10:33:34 AM
    Author     : christian
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadrePCPD_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">PARAMETRIZAR CONVENIO POR DEUDA</p>
            <div class="tdCent h30px">
                <label for="txtNumInscripcionPCPD_Mac">SUMINISTRO</label>
                <input  type="text" id="txtNumInscripcionPCPD_Mac" name="txtNumInscripcionPCPD_Mac" onkeydown="return permiteOnkeyDown(event, 'num')" size="40" class="tdCent" maxlength="15" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button  type="button" id="btnBuscarPCPD_Mac" name="btnBuscarPCPD_Mac" >BUSCAR</button>
            </div>
            <hr/>
            <div id="mensajePCPD_Mac" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO</span>
            </div>
            <hr/> 
            <div>
                <table class="w75 tdCent" cellspacing="3">
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w80"></th>
                        </tr>
                    </thead>
                    <tr>
                        <td class="tdIzq">SUMINISTRO</td>
                        <td class="tdIzq"><input type="text" id="txtInscripcionPCPD_Mac" name="txtInscripcionPCPD_Mac" class="tdIzq txtLabel" disabled/></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">NOMBRE TITULAR</td>
                        <td class="tdIzq"><input type="text" id="txtTitularSuministroPCPD_Mac" name="txtTitularSuministroPCPD_Mac" class="tdIzq txtLabel" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">TIPO SUMINISTRO</td>
                        <td class="tdIzq"><input type="text" id="txtTipoSuministroPCPD_Mac" name="txtTipoSuministroPCPD_Mac" class="tdIzq txtLabel" disabled /></td>
                    </tr>                    
                </table>
            </div>
            <br/>
            <div class="tdCent">
                <input type="checkbox" id="rdoInicialPCPD_Mac" />
                <label for="rdoInicialPCPD_Mac">INICIAL</label>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <input type="checkbox" id="rdoCuotasPCPD_Mac" />
                <label for="rdoCuotasPCPD_Mac">CUOTAS</label>
                &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                <input type="checkbox" id="rdoUnReciboPCPD_Mac" />
                <label for="rdoUnReciboPCPD_Mac">CON UN RECIBO</label>
            </div>
            <br/>
            <div>
                <button id="btnNuevoPCPD_Mac">NUEVO</button>           
                <button id="btnAceptaPCPD_Mac">AUTORIZAR</button>           
                <button id="btnCerrarPCPD_Mac">CERRAR</button>           
            </div>
        </div>
        
    </div>   
    <input type="hidden" id="txtHFlujoPCPD_Mac" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmaParametrosPCPD_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-CancelarPCPD_Mac"></div>
</div>
<script type="text/javascript">
    $("#btnNuevoPCPD_Mac").click(function(){
        cargaDinamicoComercial($("#txtHFlujoPCPD_Mac").val(), 'recargar', '#divPadrePCPD_Mac');
    });
    $(document).ready(function(){            
        inicializar_mac_parametrizarConvenioPorDeuda();
    });
</script>