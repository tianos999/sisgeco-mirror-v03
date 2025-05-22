<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="miDivAdminClienteRucEstablecimiento">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR ESTABLECIMIENTO DE SUMINISTRO</p>
            <table align="center" class="w100"><tr><td>                     
                        <div align="center">
                            N&deg; DE SUMINISTRO &nbsp;
                            <input id="txt_suministroACRE_Cat" name="txt_suministroACRE_Cat" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="10" size="20" placeholder="B&Uacute;SQ. AVANZ. F3"/>                        
                            <button type="button" id="btn_buscarRazonSocial_ACRE_Cat" name="btn_buscarRazonSocial_ACRE_Cat">BUSCAR</button>
                        </div>
                    </td>
                </tr>  
            </table>           
            <hr/><div id="mensajeACRE_Cat" class="mensaje"><span class="lbinfo">INGRESE N&Uacute;MERO DE SUMINISTRO</span></div> <hr/>
            <br />
            <table class="w95" cellspacing="3">
                <thead>
                    <tr>
                        <th class="w20"></th>
                        <th class="w30"></th>
                        <th class="w10"></th>
                        <th class="w40"></th>
                    </tr>
                </thead>
                <tbody>
                    <!--                    <tr>
                                            <td><strong>PROVINCIA: </strong></td>
                                            <td>
                                                <input  type="text" class="txtLabel" id="txtProvinciaACRE_Cat" name="txtProvinciaACRE_Cat" disabled />
                                            </td>
                                            <td><strong>DISTRITO:</strong></td>
                                            <td>
                                                <input  type="text" class="txtLabel" id="txtDistritoACRE_Cat" name="txtDistritoACRE_Cat" disabled />
                                            </td>
                                        </tr>-->
                    <tr>
                        <td><strong>SUMINISTRO: </strong></td>
                        <td><input type="hidden" id="hddIdCRE_Cat" />
                            <input type="text" class="txtLabel" id="txtSuministroACRE_Cat" name="txtSuministroACRE_Cat" disabled />
                        </td>
                        <td><strong>RUC: </strong></td>
                        <td>
                            <input type="text" class="txtLabel" id="txtRucACRE_Cat" name="txtRucACRE_Cat" disabled />
                        </td>
                    </tr>
                    <!--                    <tr>
                                            <td><strong>CLIENTE: </strong></td>
                                            <td colspan="3">
                                                <input  type="text" class="txtLabel" id="txtNombreClienteACRE_Cat" name="txtNombreClienteACRE_Cat" disabled />
                                            </td>
                                        </tr>-->
                    <tr>
                        <td><strong>DIRECCI&Oacute;N DEL PREDIO: </strong></td>
                        <td colspan="3">
                            <input type="text" class="txtLabel" id="txtDireccionPredioACRE_Cat" name="txtNombreClienteACRE_Cat" disabled/>
                        </td>
                    </tr>
                    <tr>
                        <td><strong>CATEGOR&Iacute;A: </strong></td>
                        <td colspan="3">
                            <input type="text" class="txtLabel" id="txtCategoriaACRE_Cat" name="txtCategoriaACRE_Cat" disabled />
                        </td>
                    </tr>
                    <tr>
                        <td><strong>C&Oacute;DIGO CATASTRAL: </strong></td>
                        <td>
                            <input  type="text" class="txtLabel" id="txtCodCatastralACRE_Cat" name="txtCodCatastralACRE_Cat" disabled />
                        </td>
                        <td><strong>ESTADO :</strong></td>
                        <td>
                            <input type="text" class="txtLabel" id="txtHabilitadoACRE_Cat" name="txtHabilitadoACRE_Cat" disabled />
                        </td>
                    </tr>
                    <tr>
                        <td><strong>ESTABLECIMIENTO: <!--RAZ&Oacute;N SOCIAL:</strong>--></td>
                        <td colspan="3"><input type="text" id="txtRazonSocialACRE_Cat" size="90" maxlength="90" disabled class="textUpper"/></td>
                    </tr>
                </tbody>
            </table>
            <table>
                <tr>
                    <td><button type="button" id="btnGuardarRazonSocial_ACRE_Cat" name="btnGuardarRazonSocial_ACRE_Cat">GUARDAR ESTABLECIMIENTO</button></td>
                </tr>
            </table>
        </div>
    </div>
    <div id="dialog-confirmarGuardarACRE_Cat" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
</div>
<script type="text/javascript">
    inicializar_cat_administrarClienteRucEstablecimiento_ACRE_Cat();
    $(document).ready(function () {
        after_ready_ACRE_Cat();
    });
</script>
