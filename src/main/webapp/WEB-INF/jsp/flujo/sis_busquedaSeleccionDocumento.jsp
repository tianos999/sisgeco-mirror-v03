<%-- 
    Document   : sis_busquedaSeleccionDocumento
    Created on : 03/08/2013, 04:38:43 AM
    Author     : pjatoche
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="ui-corner-all">
    <div class="displayNone">
        <!--    <div>-->
        <input type="hidden" id="txtHTipoDocBusqBSD_Sis_Sol"/>
        <input type="radio" id="rbTipoDocBSD_Sis_Sol" name="rbTipoDocBSD_Sis" value="1" checked/>
        <label for="rbTipoDocBSD_Sis_Sol">SOLICITUDES</label>
        <input type="radio" id="rbTipoDocBSD_Sis_Pro" name="rbTipoDocBSD_Sis" value="2" checked/>
        <label for="rbTipoDocBSD_Sis_Sol">PROBLEMAS</label>
        <input type="radio" id="rbTipoDocBSD_Sis_Rec" name="rbTipoDocBSD_Sis" value="3" checked/>
        <label for="rbTipoDocBSD_Sis_Sol">RECLAMOS</label>
        <input type="radio" id="rbTipoDocBSD_Sis_Neg" name="rbTipoDocBSD_Sis" value="4" checked/>
        <label for="rbTipoDocBSD_Sis_Sol">NEGOCIACI&Oacute;N</label>
        <input type="radio" id="rbTipoDocBSD_Sis_RR" name="rbTipoDocBSD_Sis" value="5" checked/>
        <label for="rbTipoDocBSD_Sis_Sol">RECONSIDERACI&Oacute;N</label>
        <input type="radio" id="rbTipoDocBSD_Sis_Ape" name="rbTipoDocBSD_Sis" value="6" checked/>
        <label for="rbTipoDocBSD_Sis_Sol">APELACI&Oacute;N</label>
        <input type="radio" id="rbTipoDocBSD_Sis_Apl" name="rbTipoDocBSD_Sis" value="7" checked/>
        <label for="rbTipoDocBSD_Sis_Sol">APLICACI&Oacute;N</label>

    </div>
    <div class="w100">      
        <table class="w100">
            <thead>
                <tr>
                    <th></th>
                    <th></th>
                </tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq">                        
                        <input type="radio" name="miRadiotipoBSD_Sis" value="2" id="rbtDocumentoBSD_Sis" checked/> 
                        <label for="rbtDocumentoBSD_Sis" id="lblDocumentoBSD_Sis">POR DOCUMENTO</label>
                        <input type="radio" name="miRadiotipoBSD_Sis" value="1" id="rbtSolicitanteBSD_Sis"/> 
                        <label for="rbtSolicitanteBSD_Sis"  id="lblSolicitanteBSD_Sis">POR SOLICITANTE</label>
                        <input type="radio" name="miRadiotipoBSD_Sis" value="3" id="rbtFechasBSD_Sis"/> 
                        <label for="rbtFechasBSD_Sis"  id="lblFechasBSD_Sis">POR FECHAS</label>                        
                    </td>
                    <td class="tdDer">
                        <input type="checkbox" id="chkAnuladoBSD_Sis"/><label for="chkAnuladoBSD_Sis">ANULADOS</label>        
                    </td>
                </tr>
            </tbody>
        </table>
    </div>
    <hr/>
    <div id="mensajeBSD_Sis" class="mensaje">
        <span class="lbinfo"></span>
    </div>
    <hr/>
    <br/>
    <div class="tdCent w100">
        <div id="div_1_BSD_Sis" class="tdCent">
            TIPO DOCUMENTO &nbsp;
            <input type="text" id="txt_TipoDocumentoBSD_Sis" size="3" title="Ingrese Tipo de Documento" class="textUpper tdCent" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9"/>
            <input type="text" id="txt_TipoDocumentoDescBSD_Sis" size="25" class="textUpper tdCent" disabled />
            &nbsp;&nbsp;&nbsp;
            N&deg; DOCUMENTO &nbsp;
            <input type="text" id="txt_NumeroDocumentoBSD_Sis" size="28" title="Ingrese N&uacute;mero de Documento" class="textUpper tdCent" onkeydown="return permiteOnkeyDown(event,'num')"/>
        </div>
        <div id="div_2_BSD_Sis">
            APELLIDO-NOMBRE&nbsp;&nbsp;&nbsp;<input id="txtNombreBSD_Sis" class="textUpper" type="text" name="txtNombreBSD_Sis" maxlength="35" size="35"/>
        </div>
        <div id="div_3_BSD_Sis" class="tdCent">
            DESDE : <input type="text" id="txtFechaInicioBSD_Sis" size="23" class="tdCent" readonly />
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
            HASTA :  <input type="text" id="txtFechaFinBSD_Sis" size="23" class="tdCent" readonly/><br>                    
        </div>
        <div align="center" class="marg5">
            <button type="button" id="btnBuscarBSD_Sis">BUSCAR</button>
        </div>
    </div>
    <div>
        <table id='listBSD_Sis'></table>
        <div id='plistBSD_Sis'></div>
    </div>   

    <input type="hidden" id="txtHIdInputSelBSD_Sis"/>
    <input type="hidden" id="txtHIdBtnBSD_Sis"/>
    <input type="hidden" id="txtHIdSigBSD_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSD_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">    
    $(document).ready(function(){
        inicializar_sis_busquedaSeleccionDocumento(${listaTipoDocumentoCliente}, '${fechaActual.getFecha()}');        
    }); 
</script>