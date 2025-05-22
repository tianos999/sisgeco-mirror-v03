<%-- 
    Document   : mac_consultarColateral
    Created on : Nov 15, 2013, 4:04:57 PM
    Author     : christian
--%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divPadreCRC_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR RECIBOS COLATERALES</p>        
            <div class="tdCent h30px">
                <div id="div_opc_BusquedaColateralCRC_Mac" class="floatleft tdDer w45">
                    <input type="radio" name="miRadioConsColateralCRC_Mac" checked id="rbtRadioNumRecicboCRC_Mac" value="1"/>
                    <label for="rbtRadioNumRecicboCRC_Mac"> N&deg; RECIBO</label>
                    <input type="radio" name="miRadioConsColateralCRC_Mac" id="rbtRadioSolicitudCRC_Mac" value="2"/> 
                    <label for="rbtRadioSolicitudCRC_Mac"> SOLICITUD</label>
                    <input type="radio" name="miRadioConsColateralCRC_Mac"  id="rbtRadioClienteCRC_Mac" value="3"/> 
                    <label for="rbtRadioClienteCRC_Mac"> CLIENTE</label>
                </div>   
                <div id="div_1_BusquedaColateralCRC_Mac" class="floatleft">
                    &emsp;&emsp;N&deg; RECIBO
                    <input id="txtNumReciboCRC_Mac" name="txtNumReciboCRC_Mac" title="N&ordm; RECIBO" size="20" class="tdCent textUpper" onkeydown="return permiteOnkeyDown(event,'num_car');" placeholder="0000-00000000-00"/>
                </div>
                <div id="div_2_BusquedaColateralCRC_Mac" class="floatleft">
                    &emsp;&emsp;&emsp;N&deg; SOLICITUD
                    <input id="txtNumSolicitudCRC_Mac" name="txtNumSolicitudCRC_Mac" title="N&ordm; SOLICITUD" size="20" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" maxlength="15" placeholder="B&Uacute;SQ. AVANZ. CON F3"/>
                </div>                
                <div id="div_3_BusquedaColateralCRC_Mac" class="floatleft">
                    &emsp;&emsp;&emsp;TIPO DOC.
                    <input type="text" id="txtIdTipoDocCRC_Mac" name="txtIdTipoDocCRC_Mac" class="tdCent textUpper" size="4" />
                    <input type="text" id="txtDescTipoDocCRC_Mac" name="txtDescTipoDocCRC_Mac"  class="textUpper" readonly size="18"/>
                    N&deg; DOC.
                    <input type="text" id="txtNumDocCRC_Mac" name="txtNumDocCRC_Mac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="15" size="15" placeholder="B&Uacute;SQ. AVANZ. CON F3"/>
                </div>               
                <div class="floatleft">
                    &emsp;<button type="button" id="btnBuscarCRC_Mac" name="btnBuscarCRC_Mac"  title="BUSCAR COLATERAL">BUSCAR</button>
                </div>                
            </div>
            <br/>
            <hr/>        
            <div id="mensajeCRC_Mac" class="mensaje">
                <span class="lbinfo">INGRESE N&Uacute;MERO DE RECIBO COLATERAL</span>
            </div>            
            <hr/> 
            <br />
            <div id="tablaColateralesCRC_Mac" >
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_mac_consultarColateral(${listaTipoDocSolicitante});        
</script>