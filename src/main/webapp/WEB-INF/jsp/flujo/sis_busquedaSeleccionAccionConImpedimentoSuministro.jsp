<%-- 
    Document   : sis_busquedaSeleccionAccionConImpedimentoSuministro
    Created on : 18/06/2014, 10:09:56 AM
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
                        <input type="radio" name="miRadiotipoBSAIS_Sis" value="0"  checked id="rbtNumInscripcionBSAIS_Sis"/> <label for="rbtNumInscripcionBSAIS_Sis"> SUMINISTRO</label>
                        <input type="radio" name="miRadiotipoBSAIS_Sis" value="2" id="rbtDireccBSAIS_Sis"/><label for="rbtDireccBSAIS_Sis">NOMBRE</label>
                        <input type="radio" name="miRadiotipoBSAIS_Sis" value="3" id="rbtDocumentoBSAIS_Sis"/><label for="rbtDocumentoBSAIS_Sis">N&Uacute;MERO DOCUMENTO</label>
                    </td>
                    <td class="tdDer">
                        <input type="checkbox" id="chkAnuladoBSAIS_Sis"/><label for="chkAnuladoBSAIS_Sis">ANULADOS</label>        
                    </td>
                </tr>
            </tbody>
        </table>

    </div>
    <hr/>
    <div id="mensajeBusquedaSuministroBSAIS_Sis" class="mensaje">
        <span class="lbinfo">INGRESE SUMINISTRO</span>
    </div>
    <hr/>
    <div class="tdCent w100">
        <div id="div_1_BusquedaSuministroBSAIS_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumPredioBSAIS_Sis">
                <tr>
                    <td colspan="2" class="tdCent">SUMINISTRO &nbsp;
                        <input type="text" id="txt_numInscripcionBSAIS_Sis" name="txt_numInscripcionBSAIS_Sis" title="Ingrese n&uacute;mero de Insripci&oacute;n" class="txtNADM tdCent class_div1BSAIS_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:20%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        
        <div id="div_3_BusquedaSuministroBSAIS_Sis">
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
                            <input type="text" id="txtNombreBSAIS_Sis" size="35" maxlength="35" name="txtNombreBSAIS_Sis" class="textUpper class_div3BSAIS_Sis" />
                        </td>                         
                    </tr>
                </tbody>
            </table>
        </div>
        <div id="div_4_BusquedaSuministroBSAIS_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumDocumentoBSAIS_Sis">
                <tr>
                    <td colspan="2" class="tdCent">TIPO DOCUMENTO &nbsp;
                        <input type="text" id="txt_TipoDocumentoBSAIS_Sis" name="txt_TipoDocumentoBSAIS_Sis" title="Ingrese Tipo de Documento" class="tdCent class_div4BSAIS_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:7%;text-transform: uppercase;"/>
                        <input type="text" id="txt_TipoDocumentoDescBSAIS_Sis" disabled name="txt_TipoDocumentoDescBSAIS_Sis" class="tdCent class_div4BSAIS_Sis" style="width:22%;text-transform: uppercase;"/>
<!--                    </td>-->
<!--                    <td colspan="2" class="tdCent">-->
                        &nbsp;&nbsp;&nbsp;N&deg; DOCUMENTO &nbsp;
                        <input type="text" id="txt_NumeroDocumentoBSAIS_Sis" name="txt_NumeroDocumentoBSAIS_Sis" title="Ingrese N&uacute;mero de Docuemento" class="tdCent class_div4BSAIS_Sis" onkeydown="return permiteOnkeyDown(event,'num')" style="width:23%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div align="center">
            <button type="button" id="btn_buscarSuministroBSAIS_Sis" name="btn_buscarSuministroBSAIS_Sis">BUSCAR</button>
        </div>
    </div>   
    <br/>
    <div id="id_tabla_SuministrosBSAIS_Sis" ></div>   
    <input type="hidden" id="txtHIdInputSelBSAIS_Sis"/>
    <input type="hidden" id="txtHIdBtnBSAIS_Sis"/>
    <input type="hidden" id="txtHIdSigBSAIS_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSAIS_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">
    inicializar_sis_busquedaSeleccionAccionConImpedimentoSuministro(${listaTipoDocumentoCliente});
    $(document).ready(function(){
        after_ready_sis_busquedaSeleccionSuministroBSAIS_Sis();
    }); 
</script>