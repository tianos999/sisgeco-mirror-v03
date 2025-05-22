<%-- 
    Document   : sis_busquedaSeleccionConvenio
    Created on : 18/10/2013, 12:31:16 PM
    Author     : jacostap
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
                        <input type="radio" name="miRadiotipoBSConv_Sis" value="0"  checked id="rbtNumInscripcionBSConv_Sis"/> <label for="rbtNumInscripcionBSConv_Sis"> SUMINISTRO</label>                        
                        <input type="radio" name="miRadiotipoBSConv_Sis" value="2" id="rbtDireccBSConv_Sis"/><label for="rbtDireccBSConv_Sis">NOMBRE-DIRECCI&Oacute;N</label>
                        <input type="radio" name="miRadiotipoBSConv_Sis" value="3" id="rbtDocumentoBSConv_Sis"/><label for="rbtDocumentoBSConv_Sis">N&Uacute;MERO DOCUMENTO</label>                        
                    </td>
                    <td class="tdDer">
                        <input type="checkbox" id="chkAnuladoBSConv_Sis"/><label for="chkAnuladoBSConv_Sis">ANULADOS</label>        
                    </td>
                </tr>
            </tbody>
        </table>

    </div>
    <hr/>
    <div id="mensajeBusquedaSuministroBSConv_Sis" class="mensaje">
        <span class="lbinfo">INGRESE SUMINISTRO</span>
    </div>
    <hr/>
    <div class="tdCent w100">
        <div id="div_1_BusquedaSuministroBSConv_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumPredioBSConv_Sis">
                <tr>
                    <td colspan="2" class="tdCent">SUMINISTRO &nbsp;
                        <input type="text" id="txt_numInscripcionBSConv_Sis" name="txt_numInscripcionBSConv_Sis" title="Ingrese n&uacute;mero de Insripci&oacute;n" class="txtNADM tdCent class_div1BSConv_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:20%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>

        <div id="div_3_BusquedaSuministroBSConv_Sis">
            <table cellspacing="4" align="center" class="tdCent w100" >
                <thead>
                    <tr>
                        <th class="w10"></th>
                        <th class="w10"></th>
                        <th class="w30"></th>
                        <th class="w10"></th>
                        <th class="w10"></th>
                        <th class="w30"></th>
                    </tr>
                </thead>
                <tbody>
                    <tr>
                        <td class="tdCent" colspan="6">
                            APELLIDO-NOMBRE&nbsp;&nbsp;
                            <input type="text" id="txtNombreBSConv_Sis" size="35" maxlength="35" name="txtNombreBSConv_Sis" class="textUpper class_div3BSConv_Sis" />
                            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                            DIRECCI&Oacute;N&nbsp;&nbsp;
                            <input type="text" id="txtDireccionBSConv_Sis" size="35" maxlength="35"  name="txtDireccionBSConv_Sis" class="textUpper class_div3BSConv_Sis" />
                        </td>                         
                    </tr>
                </tbody>
            </table>
        </div>
        <div id="div_4_BusquedaSuministroBSConv_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumDocumentoBSConv_Sis">
                <tr>
                    <td  class="tdCent">
                        TIPO DOCUMENTO &nbsp;
                        <input type="text" id="txt_TipoDocumentoBSConv_Sis" name="txt_TipoDocumentoBSConv_Sis" title="Ingrese Tipo de Documento" class="tdCent class_div4BSConv_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:6%;text-transform: uppercase;"/>
                        <input type="text" id="txt_TipoDocumentoDescBSConv_Sis" disabled name="txt_TipoDocumentoDescBSConv_Sis" class="tdCent class_div4BSConv_Sis" style="width:23%;text-transform: uppercase;"/>
<!--                    </td>-->
<!--                    <td colspan="2" class="tdCent">-->&nbsp;&nbsp;&nbsp;
                        N&deg; DOCUMENTO &nbsp;
                        <input type="text" id="txt_NumeroDocumentoBSConv_Sis" name="txt_NumeroDocumentoBSConv_Sis" title="Ingrese N&uacute;mero de Docuemento" class="tdCent class_div4BSConv_Sis" onkeydown="return permiteOnkeyDown(event,'num')" style="width:25%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div align="center">
            <button type="button" id="btn_buscarSuministroBSConv_Sis" name="btn_buscarSuministroBSConv_Sis">BUSCAR</button>
        </div>
    </div>   
    <br/>
    <div id="id_tabla_SuministrosBSConv_Sis" ></div>   
    <input type="hidden" id="txtHIdInputSelBSConv_Sis"/>
    <input type="hidden" id="txtHIdBtnBSConv_Sis"/>
    <input type="hidden" id="txtHIdSigBSConv_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSConv_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">
    inicializar_sis_busquedaSeleccionConvenio(${listaProvincias},'${usuarioProvincia}','${usuarioDistrito}',${listaTipoDocumentoCliente});
    $(document).ready(function(){
        after_ready_sis_busquedaSeleccionConvenio();
    }); 
</script>