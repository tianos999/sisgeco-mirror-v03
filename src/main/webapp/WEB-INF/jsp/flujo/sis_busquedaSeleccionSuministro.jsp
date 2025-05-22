<%-- 
    Document   : sis_busquedaSeleccionSuministro
    Created on : 03/08/2013, 04:38:43 AM
    Author     : pjatoche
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
                        <input type="radio" name="miRadiotipoBSS_Sis" value="0"  checked id="rbtNumInscripcionBSS_Sis"/> <label for="rbtNumInscripcionBSS_Sis"> SUMINISTRO</label>
                        <input type="radio" name="miRadiotipoBSS_Sis" value="1"  id="rbtCodCatastralBSS_Sis"/><label for="rbtCodCatastralBSS_Sis"> C&Oacute;DIGO CATASTRAL</label>
                        <input type="radio" name="miRadiotipoBSS_Sis" value="2" id="rbtDireccBSS_Sis"/><label for="rbtDireccBSS_Sis">NOMBRE-DIRECCI&Oacute;N</label>
                        <input type="radio" name="miRadiotipoBSS_Sis" value="3" id="rbtDocumentoBSS_Sis"/><label for="rbtDocumentoBSS_Sis">N&Uacute;MERO DOCUMENTO</label>
                        <input type="radio" name="miRadiotipoBSS_Sis" value="4" id="rbtGrupoBSS_Sis"/><label for="rbtGrupoBSS_Sis">GRUPO</label>
                    </td>
                    <td class="tdDer">
                        <input type="checkbox" id="chkAnuladoBSS_Sis"/><label for="chkAnuladoBSS_Sis">ANULADOS</label>        
                    </td>
                </tr>
            </tbody>
        </table>

    </div>
    <hr/>
    <div id="mensajeBusquedaSuministroBSS_Sis" class="mensaje">
        <span class="lbinfo">INGRESE SUMINISTRO</span>
    </div>
    <hr/>
    <div class="tdCent w100">
        <div id="div_1_BusquedaSuministroBSS_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumPredioBSS_Sis">
                <tr>
                    <td colspan="2" class="tdCent">SUMINISTRO &nbsp;
                        <input type="text" id="txt_numInscripcionBSS_Sis" name="txt_numInscripcionBSS_Sis" title="Ingrese n&uacute;mero de Insripci&oacute;n" class="txtNADM tdCent class_div1BSS_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:20%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div id="div_2_BusquedaSuministroBSS_Sis">
            <table class="tdCent w100"  id="tablaCodCastralBSS_Sis">
                <tbody>                    
                    <tr>
                        <td class="tdCent w20"><label for="txt_idProvinciaBSS_Sis">(*)PROVINCIA</label></td>
                        <td class="tdCent w20"><label for="txt_idDistritoBSS_Sis">(*)DISTRITO</label></td>
                        <td class="tdCent w20"><label for="txt_idSectorBSS_Sis">(*)SECTOR</label></td>
                        <td class="tdCent w20"><label for="txt_idManzanaBSS_Sis">(*)MANZANA</label></td>
                        <td class="tdCent w10"><label for="txt_idLoteBSS_Sis">LOTE</label></td>
                        <td class="tdCent w10"><label for="txt_idSubLoteBSS_Sis">SUBLOTE</label></td>                        
                    </tr>

                    <tr>
                        <td class="tdCent">
                            <input type="text" id="txt_idProvinciaBSS_Sis" name="txt_idProvinciaBSS_Sis" size="3" maxlength="3" class="tdCent " onkeydown="return permiteOnkeyDown(event, 'num_car')"/> 
                            <input type="text" id="txt_descProvinciaBSS_Sis" name="txt_descProvinciaBSS_Sis" size="11" class="tdCent" readonly/>
                        </td>
                        <td class="tdCent">
                            <input type="text" id="txt_idDistritoBSS_Sis" name="txt_idDistritoBSS_Sis" size="3" maxlength="3" onkeypress="return (event, 'num_car')" class="tdCent "/>  
                            <input type="text" id="txt_descDistritoBSS_Sis" name="txt_descDistritoBSS_Sis" size="11"  readonly  class="tdCent"  />
                        </td>
                        <td class="tdCent">
                            <input type="text" id="txt_idSectorBSS_Sis" name="txt_idSectorBSS_Sis" size="3" maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2BSS_Sis"/> 
                            <input type="text" id="txt_descSectorBSS_Sis" name="txt_descSectorBSS_Sis" size="11"  class="tdCent class_div2BSS_Sis" readonly />
                        </td>
                        <td class="tdCent">
                            <input type="text" id="txt_idManzanaBSS_Sis" name="txt_idManzanaBSS_Sis" size="3" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2BSS_Sis"/>
                            <input type="text" id="txt_descManzanaBSS_Sis" name="txt_descManzanaBSS_Sis" size="11"  class="tdCent class_div2BSS_Sis" readonly/>
                        </td>
                        <td class="tdCent">
                            <input type="text" id="txt_idLoteBSS_Sis" name="txt_idLoteBSS_Sis" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2BSS_Sis"/> 
                        </td>
                        <td class="tdCent">
                            <input type="text" id="txt_idSubLoteBSS_Sis" name="txt_idSubLoteBSS_Sis" size="4" maxlength="4" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent class_div2BSS_Sis"/>
                        </td>
                        <td></td>
                    </tr>                    
                </tbody>
            </table>
        </div>
        <div id="div_3_BusquedaSuministroBSS_Sis">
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
                        <td colspan="6">
                            <table align="center" cellspacing="5">
                                <tr>
                                    <td>
                                        <div id="div_ProvinciaBSS_Sis">PROVINCIA<br/>
                                            <input type="text"  id="txtIdProvinciaBusquedaNombreDireccionBSS_Sis" name="txtIdProvinciaBusquedaNombreDireccionBSS_Sis" size="5" class="tdCent class_div3BSS_Sis"/>
                                            <input type="text"  id="txtDescProvinciaBusquedaNombreDireccionBSS_Sis" name="txtDescProvinciaBusquedaNombreDireccionBSS_Sis" size="15" class="class_div3BSS_Sis" readonly />
                                        </div>
                                    </td>
                                    <td>
                                        <div id="div_DistritoBSS_Sis">DISTRITO<br/>
                                            <input type="text"  id="txtIdDistritoBusquedaNombreDireccionBSS_Sis" name="txtIdDistritoBusquedaNombreDireccionBSS_Sis" size="5" class="tdCent class_div3BSS_Sis"/>
                                            <input type="text"  id="txtDescDistritoBusquedaNombreDireccionBSS_Sis" name="txtDescDistritoBusquedaNombreDireccionBSS_Sis" size="15"  class="class_div3BSS_Sis" readonly/>
                                        </div>
                                    </td>
                                </tr>
                            </table>
                        </td>
                        
                    </tr>
                        
                    <tr>
                        <td class="tdCent" colspan="6">
                            APELLIDO-NOMBRE&nbsp;&nbsp;
                            <input type="text" id="txtNombreBSS_Sis" size="35" maxlength="35" name="txtNombreBSS_Sis" class="textUpper class_div3BSS_Sis" />
                            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
                            DIRECCI&Oacute;N&nbsp;&nbsp;
                            <input type="text" id="txtDireccionBSS_Sis" size="35" maxlength="35"  name="txtDireccionBSS_Sis" class="textUpper class_div3BSS_Sis" />
                        </td>                         
                    </tr>
                </tbody>
            </table>
        </div>
        <div id="div_4_BusquedaSuministroBSS_Sis">
            <table width="95%" align="center" cellspacing="5" id="tablaNumDocumentoBSS_Sis">
                <tr>
                    <td colspan="2" class="tdCent">TIPO DOCUMENTO &nbsp;
                        <input type="text" id="txt_TipoDocumentoBSS_Sis" name="txt_TipoDocumentoBSS_Sis" title="Ingrese Tipo de Documento" class="tdCent class_div4BSS_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:7%;text-transform: uppercase;"/>
                        <input type="text" id="txt_TipoDocumentoDescBSS_Sis" disabled name="txt_TipoDocumentoDescBSS_Sis" class="tdCent class_div4BSS_Sis" style="width:22%;text-transform: uppercase;"/>
<!--                    </td>-->
<!--                    <td colspan="2" class="tdCent">-->
                        &nbsp;&nbsp;&nbsp;N&deg; DOCUMENTO &nbsp;
                        <input type="text" id="txt_NumeroDocumentoBSS_Sis" name="txt_NumeroDocumentoBSS_Sis" title="Ingrese N&uacute;mero de Docuemento" class="tdCent class_div4BSS_Sis" onkeydown="return permiteOnkeyDown(event,'num')" style="width:23%;text-transform: uppercase;"/>
                    </td>
                </tr>
            </table>
        </div>
        <div id="div_5_BusquedaSuministroBSS_Sis">
            <table width="95%" align="center" cellspacing="5">
                <tr>
                    <td colspan="2" class="tdCent">GRUPO &nbsp;
                        <input type="text" id="txt_IdGrupoBSS_Sis" name="txt_IdGrupoBSS_Sis" class="txtNADM tdCent class_div5BSS_Sis" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" style="width:10%;text-transform: uppercase;"/>
                        <input type="text" id="txt_DescGrupoBSS_Sis" disabled name="txt_DescGrupoBSS_Sis" class="txtNADM tdCent class_div5BSS_Sis" style="width:30%;text-transform: uppercase;"/>
                    </td>                          
                </tr>
            </table>
        </div>        
        <div align="center">
            <button type="button" id="btn_buscarSuministroBSS_Sis" name="btn_buscarSuministroBSS_Sis">BUSCAR</button>
        </div>
    </div>   
    <br/>
    <div id="id_tabla_SuministrosBSS_Sis" ></div>   
    <input type="hidden" id="txtHIdInputSelBSS_Sis"/>
    <input type="hidden" id="txtHIdBtnBSS_Sis"/>
    <input type="hidden" id="txtHIdSigBSS_Sis"/>
    <input type="hidden" id="txtHIdUltimoCheckBSS_Sis"/> <!-- almacena el valor de la ultima opcion checkada -->
</div>

<script type="text/javascript">
    inicializar_sis_busquedaSeleccionSuministro(${listaProvincias},'${usuarioProvincia}','${usuarioDistrito}',${listaTipoDocumentoCliente},${listaGrupos},${listaProvinciasEmpresa});
    $(document).ready(function(){
        after_ready_sis_busquedaSeleccionSuministro();
    }); 
</script>