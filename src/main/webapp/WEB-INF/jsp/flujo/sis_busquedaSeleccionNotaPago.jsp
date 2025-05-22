<%-- 
    Document   : sis_busquedaSeleccionNotaPago
    Created on : 11/04/2014, 04:12:04 PM
    Author     : cpulachev
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<div class="ui-corner-all">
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
                        <input type="radio" name="miRadiotipoBSNP_Sis" value="0"  checked id="rbtNumSolicitudBSNP_Sis"/> <label for="rbtNumSolicitudBSNP_Sis">N&deg; SOLICITUD</label>
                        <input type="radio" name="miRadiotipoBSNP_Sis" value="0"  id="rbtNumInscripcionBSNP_Sis"/> <label for="rbtNumInscripcionBSNP_Sis">SUMINISTRO</label>
                        <input type="radio" name="miRadiotipoBSNP_Sis" value="1" id="rbtDocumentoBSNP_Sis"/><label for="rbtDocumentoBSNP_Sis">N&Uacute;MERO DOCUMENTO</label>
                        <input type="radio" name="miRadiotipoBSNP_Sis" value="2" id="rbtApellNombBSNP_Sis"/><label for="rbtApellNombBSNP_Sis">APELLIDOS-NOMBRES</label>
                        <input type="radio" name="miRadiotipoBSNP_Sis" value="3"  id="rbtDireccBSNP_Sis"/><label for="rbtDireccBSNP_Sis">DIRECCI&Oacute;N</label>
                    </td>
                    <td class="tdDer">
                        <input type="checkbox" id="chkAnuladoBSNP_Sis"/><label for="chkAnuladoBSNP_Sis">ANULADOS</label>        
                    </td>
                </tr>
            </tbody>
        </table>

    </div>
    <hr/>
    <div id="mensajeBusquedaNotaPagoBSNP_Sis" class="mensaje">
        <span class="lbinfo">INGRESE N&Uacute;MERO DE SOLICITUD</span>
    </div>
    <hr/>
    <div class="tdCent w100">
        <div id="div_1_BusquedaNotaPagoBSNP_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumSolicitudBSNP_Sis">
                <tr>
                    <td class="tdCent">
                        N&deg; SOLICITUD &nbsp;
                        <input type="text" id="txt_numSolicitudBSNP_Sis" name="txt_numSolicitudBSNP_Sis" title="Ingrese N&uacute;mero de Solicitud" class="tdCent class_div1BSNP_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="11" style="width:25%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div id="div_2_BusquedaNotaPagoBSNP_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumInscripcionBSNP_Sis">
                <tr>
                    <td class="tdCent">
                        SUMINISTRO &nbsp;
                        <input type="text" id="txt_numInscripcionBSNP_Sis" name="txt_numInscripcionBSNP_Sis" title="Ingrese Suministro" class="tdCent class_div2BSNP_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="11" style="width:25%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div id="div_3_BusquedaNotaPagoBSNP_Sis">
            <table class="tdCent w100"  id="tablaNumDocumentoBSNP_Sis" cellspacing="5">
                <tbody>                    
                    <tr>
                        <td class="tdCent">
                            TIPO DOCUMENTO &nbsp;
                            <input type="text" id="txt_TipoDocumentoBSNP_Sis" name="txt_TipoDocumentoBSNP_Sis" title="Ingrese Tipo de Documento" class="tdCent class_div3BSNP_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:7%;text-transform: uppercase;"/>
                            <input type="text" id="txt_TipoDocumentoDescBSNP_Sis" disabled name="txt_TipoDocumentoDescBSNP_Sis" class="tdCent class_div3BSNP_Sis" style="width:25%;text-transform: uppercase;"/>
                            &nbsp;&nbsp;&nbsp;N&deg; DOCUMENTO &nbsp;
                            <input type="text" id="txt_NumeroDocumentoBSNP_Sis" name="txt_NumeroDocumentoBSNP_Sis" title="Ingrese N&uacute;mero de Documento" class="tdCent class_div4BSNP_Sis" onkeydown="return permiteOnkeyDown(event,'num')" style="width:25%;text-transform: uppercase;"/>
                        </td>
                    </tr>                
                </tbody>
            </table>
        </div>
        <div id="div_4_BusquedaNotaPagoBSNP_Sis">
            <table cellspacing="5" align="center" class="tdCent w100" id="tablaApellNombBSNP_Sis">
                <tbody>
                    <tr>
                        <td class="tdCent">
                            APELLIDOS-NOMBRES&nbsp;
                            <input type="text" id="txtNombreBSNP_Sis" size="50" maxlength="35" name="txtNombreBSNP_Sis" class="textUpper class_div4BSNP_Sis" />
                        </td>                         
                    </tr>
                </tbody>
            </table>
        </div>
        <div id="div_5_BusquedaNotaPagoBSNP_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaDireccionBSNP_Sis">
                <tr>
                    <td colspan="2" class="tdCent">
                        DIRECCI&Oacute;N&nbsp;
                        <input type="text" id="txtDireccionBSNP_Sis" size="50" maxlength="35"  name="txtDireccionBSNP_Sis" class="textUpper class_div5BSNP_Sis" />
                    </td>                    
                </tr>
            </table>
        </div>
        <div align="center">
            <button type="button" id="btn_buscarNotaPagoBSNP_Sis" name="btn_buscarNotaPagoBSNP_Sis">BUSCAR</button>
        </div>
    </div>   
    <br/>
    <div id="id_tabla_NotaPagoBSNP_Sis" ></div>   
    <input type="hidden" id="txtHIdInputSelBSNP_Sis"/>
    <input type="hidden" id="txtHSerieNotPagBSNP_Sis"/>
    <input type="hidden" id="txtHNumeroNotPagBSNP_Sis"/>
    <input type="hidden" id="txtHVerificacionNotPagBSNP_Sis"/>
    <input type="hidden" id="txtHIdBtnBSNP_Sis"/>
    <input type="hidden" id="txtHIdSigBSNP_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSNP_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">
    function getListaTipoDocumentoBSNP_Sis(){return ${listaTipoDocumentoCliente};}    
    $(document).ready(function(){
        inicializar_sis_busquedaSeleccionNotaPago();
    }); 
</script>
