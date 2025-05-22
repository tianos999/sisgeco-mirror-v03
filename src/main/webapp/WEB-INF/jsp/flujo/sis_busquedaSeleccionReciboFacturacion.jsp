<%-- 
    Document   : sis_busquedaSeleccionReciboFacturacion
    Created on : 14/11/2013, 11:25:38 AM
    Author     : test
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
                        <input type="radio" name="miRadiotipoBSRF_Sis" value="0"  checked id="rbtNumInscripcionBSRF_Sis"/> <label for="rbtNumInscripcionBSRF_Sis"> SUMINISTRO</label>
                        <input type="radio" name="miRadiotipoBSRF_Sis" value="1" id="rbtCodCatastralBSRF_Sis"/><label for="rbtCodCatastralBSRF_Sis">C&Oacute;DIGO CATASTRAL</label>
                        <input type="radio" name="miRadiotipoBSRF_Sis" value="2" id="rbtDireccBSRF_Sis"/><label for="rbtDireccBSRF_Sis">NOMBRE-DIRECCI&Oacute;N</label>
                        <input type="radio" name="miRadiotipoBSRF_Sis" value="3"  id="rbtDocumentoBSRF_Sis"/><label for="rbtDocumentoBSRF_Sis">N&Uacute;MERO DOCUMENTO</label>
                        <input type="radio" name="miRadiotipoBSRF_Sis" value="4"  id="rbtGrupoBSRF_Sis"/><label for="rbtGrupoBSRF_Sis">GRUPO</label>
                    </td>
                    <td class="tdDer">

                        <input type="checkbox" id="chkAnuladoBSRF_Sis"/><label for="chkAnuladoBSRF_Sis">ANULADOS</label>        
                    </td>
                </tr>
            </tbody>
        </table>

    </div>
    <hr/>
    <div id="mensajeBusquedaReciboFacturacionBSRF_Sis" class="mensaje">
        <span class="lbinfo">INGRESE SUMINISTRO</span>
    </div>
    <hr/>
    <div class="tdCent w100">
        <div id="div_1_BusquedaReciboFacturacionBSRF_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumInscripcionBSRF_Sis">
                <tr>
                    <td class="tdCent">
                        SUMINISTRO &nbsp;
                        <input type="text" id="txt_numInscripcionBSRF_Sis" name="txt_numInscripcionBSRF_Sis" title="Ingrese N&uacute;mero de Insripci&oacute;n" class="tdCent class_div1BSRF_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="11" style="width:25%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div id="div_2_BusquedaReciboFacturacionBSRF_Sis">
            <table class="tdCent w100"  id="tablaCodCastralBSRF_Sis">
                <tbody>                    
                    <tr>
                        <td class="tdCent w20"><label for="txt_idProvinciaBSRF_Sis">(*)PROVINCIA</label></td>
                        <td class="tdCent w20"><label for="txt_idDistritoBSRF_Sis">(*)DISTRITO</label></td>
                        <td class="tdCent w20"><label for="txt_idSectorBSRF_Sis">(*)SECTOR</label></td>
                        <td class="tdCent w20"><label for="txt_idManzanaBSRF_Sis">(*)MANZANA</label></td>
                        <td class="tdCent w10"><label for="txt_idLoteBSRF_Sis">LOTE</label></td>
                        <td class="tdCent w10"><label for="txt_idSubLoteBSRF_Sis">SUBLOTE</label></td>                        
                    </tr>

                    <tr>
                        <td class="tdCent">
                            <input type="text" id="txt_idProvinciaBSRF_Sis" name="txt_idProvinciaBSRF_Sis" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car')"/> 
                            <input type="text" id="txt_descProvinciaBSRF_Sis" name="txt_descProvinciaBSRF_Sis" size="11" class="tdCent" readonly/></td>
                        <td class="tdCent">
                            <input type="text" id="txt_idDistritoBSRF_Sis" name="txt_idDistritoBSRF_Sis" size="3" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent "/>  
                            <input type="text" id="txt_descDistritoBSRF_Sis" name="txt_descDistritoBSRF_Sis" size="11"  readonly  class="tdCent"  /></td>
                        <td class="tdCent">
                            <input type="text" id="txt_idSectorBSRF_Sis" name="txt_idSectorBSRF_Sis" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2BSRF_Sis"/> 
                            <input type="text" id="txt_descSectorBSRF_Sis" name="txt_descSectorBSRF_Sis" size="11"  class="tdCent class_div2BSRF_Sis" readonly />
                        </td>
                        <td class="tdCent">
                            <input type="text" id="txt_idManzanaBSRF_Sis" name="txt_idManzanaBSRF_Sis" size="3" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2BSRF_Sis"/>
                            <input type="text" id="txt_descManzanaBSRF_Sis" name="txt_descManzanaBSRF_Sis" size="11"  class="tdCent class_div2BSRF_Sis" readonly/></td>
                        <td class="tdCent">
                            <input type="text" id="txt_idLoteBSRF_Sis" name="txt_idLoteBSRF_Sis" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2BSRF_Sis"/> 
                        </td>
                        <td class="tdCent">
                            <input type="text" id="txt_idSubLoteBSRF_Sis" name="txt_idSubLoteBSRF_Sis" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2BSRF_Sis"/>
                        </td>
                        <td></td>
                    </tr>                    
                </tbody>
            </table>
        </div>
        <div id="div_3_BusquedaReciboFacturacionBSRF_Sis">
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
                            <input type="text" id="txtNombreBSRF_Sis" size="35" maxlength="35" name="txtNombreBSRF_Sis" class="textUpper class_div3BSRF_Sis" />
                            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                            DIRECCI&Oacute;N&nbsp;&nbsp;
                            <input type="text" id="txtDireccionBSRF_Sis" size="35" maxlength="35"  name="txtDireccionBSRF_Sis" class="textUpper class_div3BSRF_Sis" />
                        </td>                         
                    </tr>
                </tbody>
            </table>
        </div>
        <div id="div_4_BusquedaReciboFacturacionBSRF_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumDocumentoBSRF_Sis">
                <tr>
                    <td colspan="2" class="tdCent">TIPO DOCUMENTO &nbsp;
                        <input type="text" id="txt_TipoDocumentoBSRF_Sis" name="txt_TipoDocumentoBSRF_Sis" title="Ingrese Tipo de Documento" class="tdCent class_div4BSRF_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:7%;text-transform: uppercase;"/>
                        <input type="text" id="txt_TipoDocumentoDescBSRF_Sis" disabled name="txt_TipoDocumentoDescBSRF_Sis" class="tdCent class_div4BSRF_Sis" style="width:22%;text-transform: uppercase;"/>
<!--                    </td>-->
<!--                    <td colspan="2" class="tdCent">-->
                        &nbsp;&nbsp;&nbsp;N&deg; DOCUMENTO &nbsp;
                        <input type="text" id="txt_NumeroDocumentoBSRF_Sis" name="txt_NumeroDocumentoBSRF_Sis" title="Ingrese N&uacute;mero de Docuemento" class="tdCent class_div4BSRF_Sis" onkeydown="return permiteOnkeyDown(event,'num')" style="width:23%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div id="div_5_BusquedaReciboFacturacionBSRF_Sis">
            <table width="95%" align="center" cellspacing="5">
                <tr>
                    <td colspan="2" class="tdCent">GRUPO &nbsp;
                        <input type="text" id="txt_IdGrupoBSRF_Sis" name="txt_IdGrupoBSRF_Sis" class="txtNADM tdCent class_div5BSRF_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:10%;text-transform: uppercase;"/>
                        <input type="text" id="txt_DescGrupoBSRF_Sis" disabled name="txt_DescGrupoBSRF_Sis" class="txtNADM tdCent class_div5BSRF_Sis" style="width:30%;text-transform: uppercase;"/>
                    </td>                          
                </tr>
            </table>
        </div>  
        <div align="center">
            <button type="button" id="btn_buscarReciboFacturacionBSRF_Sis" name="btn_buscarReciboFacturacionBSRF_Sis" class="tdMid">BUSCAR</button>
                                   <input type="checkbox" id="chkSoloPendientesBSRF_Sis" class="tdMid" /><label for="chkSoloPendientesBSRF_Sis" class="tdMid" >SOLO RECIBOS PENDIENTES</label>        
        </div>
    </div>   
    <br/>
    <div id="divTablasBusqAvanzBSRF_Sis"></div>    
    <div id="id_tabla_SuministrosBSRF_Sis" ></div>   
    <div id="id_tabla_ReciboFacturacionBSRF_Sis" ></div>   
    <input type="hidden" id="txtHIdInputSelBSRF_Sis"/>
    <input type="hidden" id="txtHSerieRecFacBSRF_Sis"/>
    <input type="hidden" id="txtHNumeroRecFacBSRF_Sis"/>
    <input type="hidden" id="txtHVerificacionRecFacBSRF_Sis"/>
    <input type="hidden" id="txtHIdBtnBSRF_Sis"/>
    <input type="hidden" id="txtHIdSigBSRF_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSRF_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">
    function getListaProvinciasBSRF_Sis(){return ${listaProvincias};}    
    function getListaTipoDocumentoBSRF_Sis(){return ${listaTipoDocumentoCliente};}        
    function getListaGruposBSRF_Sis(){return ${listaGrupos};}    
    function getUsuarioProvinciaBSRF_Sis(){return '${usuarioProvincia}';}    
    function getUsuarioDistritoBSRF_Sis(){return '${usuarioDistrito}';}    
    $(document).ready(function(){
        inicializar_sis_busquedaSeleccionReciboFacturacion();
    }); 
</script>
