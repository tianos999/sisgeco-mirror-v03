<%-- 
    Document   : sis_busquedaSeleccionComprobantePago
    Created on : 19-jun-2017, 9:19:14
    Author     : Angel
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="ui-corner-all">
    <hr/>
    <div id="mensajeBusquedaComPagoBCP_Sis" class="mensaje">
        <!-- <span class="lbinfo"></span> -->
    </div>
    <hr/>
    <div class="tdCent w100">
        <div id="div_1_BusquedaComPagoBCP_Sis">
            <table width="100%" align="center" cellspacing="5">
                <tr>
                    <td colspan="2" class="tdIzq">SERIE &nbsp;
                        <input type="text" id="txt_serieBCP_Sis" name="txt_serieBCP_Sis" title="Ingrese serie del comprobante de pago" class="txtNADM tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" maxlength="4" style="width:73%;text-transform: uppercase;"/>
                    </td>
                    <td colspan="2" class="tdIzq">N&Uacute;MERO &nbsp;
                        <input type="text" id="txt_numeroBCP_Sis" name="txt_numeroBCP_Sis" title="Ingrese n&uacute;mero del comprobante de pago" class="txtNADM tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8" style="width:68%;"/>
                    </td>
                    <td colspan="2" class="tdIzq">DOC. CLIENTE &nbsp;
                        <input type="text" id="txt_numDocClienteBCP_Sis" name="txt_numDocClienteBCP_Sis" title="Ingrese n&uacute;mero de documento del cliente" class="txtNADM tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="11" style="width:61%;"/>
                    </td>
                </tr>
                <tr>
                    <td colspan="6" class="tdIzq">CLIENTE &nbsp;
                        <input type="text" id="txt_nombreClienteBCP_Sis" name="txt_nombreClienteBCP_Sis" title="Ingrese nombre del cliente" class="txtNADM tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" style="width:77%;text-transform: uppercase;"/>
                        <button type="button" id="btn_buscarComPagoBCP_Sis" name="btn_buscarComPagoBCP_Sis">BUSCAR</button>
                    </td>
                </tr>
            </table>
        </div>        
    </div>   
    <br/>
    <div id="id_tabla_ComPagoBCP_Sis" ></div>   
    <input type="hidden" id="txtHIdInputSerieSelBCP_Sis"/>
    <input type="hidden" id="txtHIdInputNumeroSelBCP_Sis"/>
    <input type="hidden" id="txtHIdBtnBCP_Sis"/>
    <input type="hidden" id="txtHIdSigBCP_Sis"/>
    <input type="hidden" id="txtHTiposDocBCP_Sis"/>
</div>

<script type="text/javascript">
    inicializar_sis_busquedaSeleccionComprobantePago();
    $(document).ready(function () {
        after_ready_sis_busquedaSeleccionComprobantePago();
    });
</script>
