<%-- 
    Document   : sis_busquedaSeleccionReciboColateral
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
                        <input type="radio" name="miRadiotipoBSRC_Sis" value="0"  checked id="rbtNumSolicitudBSRC_Sis"/> <label for="rbtNumSolicitudBSRC_Sis">N&deg; SOLICITUD</label>
                        <input type="radio" name="miRadiotipoBSRC_Sis" value="1"  id="rbtNumInscripcionBSRC_Sis"/> <label for="rbtNumInscripcionBSRC_Sis">SUMINISTRO</label>
                        <input type="radio" name="miRadiotipoBSRC_Sis" value="2" id="rbtDocumentoBSRC_Sis"/><label for="rbtDocumentoBSRC_Sis">N&Uacute;MERO DOCUMENTO</label>
                        <input type="radio" name="miRadiotipoBSRC_Sis" value="3" id="rbtApellNombBSRC_Sis"/><label for="rbtApellNombBSRC_Sis">APELLIDOS-NOMBRES</label>
                        <input type="radio" name="miRadiotipoBSRC_Sis" value="4"  id="rbtDireccBSRC_Sis"/><label for="rbtDireccBSRC_Sis">DIRECCI&Oacute;N</label>
                    </td>
                    <td class="tdDer">
                        <input type="checkbox" id="chkAnuladoBSRC_Sis"/><label for="chkAnuladoBSRC_Sis">ANULADOS</label>        
                    </td>
                </tr>
            </tbody>
        </table>

    </div>
    <hr/>
    <div id="mensajeBusquedaReciboColateralBSRC_Sis" class="mensaje">
        <span class="lbinfo">INGRESE N&Uacute;MERO DE SOLICITUD</span>
    </div>
    <hr/>
    <div class="tdCent w100">
        <div id="div_1_BusquedaReciboColateralBSRC_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumSolicitudBSRC_Sis">
                <tr>
                    <td class="tdCent">
                        N&deg; SOLICITUD &nbsp;
                        <input type="text" id="txt_numSolicitudBSRC_Sis" name="txt_numSolicitudBSRC_Sis" title="Ingrese N&uacute;mero de Solicitud" class="tdCent class_div1BSRC_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="11" style="width:25%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div id="div_2_BusquedaReciboColateralBSRC_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumInscripcionBSRC_Sis">
                <tr>
                    <td class="tdCent">
                        SUMINISTRO &nbsp;
                        <input type="text" id="txt_numInscripcionBSRC_Sis" name="txt_numInscripcionBSRC_Sis" title="Ingrese Suministro" class="tdCent class_div2BSRC_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="11" style="width:25%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div id="div_3_BusquedaReciboColateralBSRC_Sis">
            <table class="tdCent w100"  id="tablaNumDocumentoBSRC_Sis" cellspacing="5">
                <tbody>                    
                    <tr>
                        <td class="tdCent">
                            TIPO DOCUMENTO &nbsp;
                            <input type="text" id="txt_TipoDocumentoBSRC_Sis" name="txt_TipoDocumentoBSRC_Sis" title="Ingrese Tipo de Documento" class="tdCent class_div3BSRC_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:7%;text-transform: uppercase;"/>
                            <input type="text" id="txt_TipoDocumentoDescBSRC_Sis" disabled name="txt_TipoDocumentoDescBSRC_Sis" class="tdCent class_div3BSRC_Sis" style="width:25%;text-transform: uppercase;"/>
                            &nbsp;&nbsp;&nbsp;N&deg; DOCUMENTO &nbsp;
                            <input type="text" id="txt_NumeroDocumentoBSRC_Sis" name="txt_NumeroDocumentoBSRC_Sis" title="Ingrese N&uacute;mero de Documento" class="tdCent class_div3BSRC_Sis" onkeydown="return permiteOnkeyDown(event,'num')" style="width:25%;text-transform: uppercase;"/>
                        </td>
                    </tr>                
                </tbody>
            </table>
        </div>
        <div id="div_4_BusquedaReciboColateralBSRC_Sis">
            <table cellspacing="5" align="center" class="tdCent w100" id="tablaApellNombBSRC_Sis">
                <tbody>
                    <tr>
                        <td class="tdCent">
                            APELLIDOS-NOMBRES&nbsp;
                            <input type="text" id="txtNombreBSRC_Sis" size="50" maxlength="35" name="txtNombreBSRC_Sis" class="textUpper class_div4BSRC_Sis" />
                        </td>                         
                    </tr>
                </tbody>
            </table>
        </div>
        <div id="div_5_BusquedaReciboColateralBSRC_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaDireccionBSRC_Sis">
                <tr>
                    <td colspan="2" class="tdCent">
                        DIRECCI&Oacute;N&nbsp;
                        <input type="text" id="txtDireccionBSRC_Sis" size="50" maxlength="35"  name="txtDireccionBSRC_Sis" class="textUpper class_div5BSRC_Sis" />
                    </td>                    
                </tr>
            </table>
        </div>
        <div align="center">
            <button type="button" id="btn_buscarReciboColateralBSRC_Sis" name="btn_buscarReciboColateralBSRC_Sis">BUSCAR</button>
        </div>
    </div>   
    <br/>
    <div id="id_tabla_ReciboColateralBSRC_Sis" ></div>   
    <input type="hidden" id="txtHIdInputSelBSRC_Sis"/>
    <input type="hidden" id="txtHSerieRecColBSRC_Sis"/>
    <input type="hidden" id="txtHNumeroRecColBSRC_Sis"/>
    <input type="hidden" id="txtHVerificacionRecColBSRC_Sis"/>
    <input type="hidden" id="txtHIdBtnBSRC_Sis"/>
    <input type="hidden" id="txtHIdSigBSRC_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSRC_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">
    function getListaTipoDocumentoBSRC_Sis(){return ${listaTipoDocumentoCliente};}    
    $(document).ready(function(){
        inicializar_sis_busquedaSeleccionReciboColateral();
    }); 
</script>
