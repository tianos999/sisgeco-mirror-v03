<%-- 
    Document   : mac_consultarNota
    Created on : Nov 21, 2013, 8:10:36 AM
    Author     : christian
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreCNP_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR NOTAS</p>        
            <div class="tdCent h30px">
                <div id="div_opc_BusquedaNotaCNP_Mac" class="floatleft tdDer w45">
                    <input type="radio" name="miRadioConsNotaCNP_Mac" checked id="rbtRadioNumRecicboCNP_Mac" value="1"/>
                    <label for="rbtRadioNumRecicboCNP_Mac"> N&deg; NOTA</label>
                    <input type="radio" name="miRadioConsNotaCNP_Mac" id="rbtRadioSolicitudCNP_Mac" value="2"/> 
                    <label for="rbtRadioSolicitudCNP_Mac"> SOLICITUD</label>
                    <input type="radio" name="miRadioConsNotaCNP_Mac"  id="rbtRadioClienteCNP_Mac" value="3"/> 
                    <label for="rbtRadioClienteCNP_Mac"> CLIENTE</label>
                </div>   
                <div id="div_1_BusquedaNotaCNP_Mac" class="floatleft">
                    &emsp;&emsp;N&deg; NOTA
                    <input id="txtNumNotaCNP_Mac" name="txtNumNotaCNP_Mac" title="N&ordm; NOTA" size="20" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num_car');" placeholder="0000-00000000-00"/>
                </div>
                <div id="div_2_BusquedaNotaCNP_Mac" class="floatleft">
                    &emsp;&emsp;&emsp;N&deg; SOLICITUD
                    <input id="txtNumSolicitudCNP_Mac" name="txtNumSolicitudCNP_Mac" title="N&ordm; SOLICITUD" size="20" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="15" placeholder="B&Uacute;SQ. AVANZ. CON F3"/>
                </div>                
                <div id="div_3_BusquedaNotaCNP_Mac" class="floatleft">
                    &emsp;&emsp;&emsp;TIPO DOC.
                    <input type="text" id="txtIdTipoDocCNP_Mac" name="txtIdTipoDocCNP_Mac" class="tdCent textUpper" size="4" />
                    <input type="text" id="txtDescTipoDocCNP_Mac" name="txtDescTipoDocCNP_Mac"  class="textUpper" readonly  size="18"/>
                    N&deg; DOC.
                    <input type="text" id="txtNumDocCNP_Mac" name="txtNumDocCNP_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" size="15" placeholder="B&Uacute;SQ. AVANZ. CON F3"/>
                </div>               
                <div class="floatleft">
                    &emsp;<button type="button" id="btnBuscarCNP_Mac" name="btnBuscarCNP_Mac"  title="BUSCAR NOTA">BUSCAR</button>
                </div>                
            </div>
            <hr/>        
            <div id="mensajeCNP_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE NOTA</span>
            </div>            
            <hr/> 
            <br />
            <div id="tablaNotasCNP_Mac" >
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_consultarNota(${listaTipoDocSolicitante});        
</script>