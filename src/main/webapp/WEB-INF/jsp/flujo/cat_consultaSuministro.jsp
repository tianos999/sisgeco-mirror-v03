<%@page contentType="text/html" pageEncoding="UTF-8"%>
<div id="consultarSumiPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CONSULTAR SUMINISTRO</p>                        
            <div class="tdCent h30px">
                <label for="txtNumInscripcionConsultaSumi">SUMINISTRO</label>
                <input id="txtNumInscripcionConsultaSumi" name="txtNumInscripcionConsultaSumi" class="tdCent" title="Ingrese Suministro"  onkeydown="return permiteOnkeyDown(event,'num')" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarConsultaSumin" name="btnBuscarConsultaSumin" >BUSCAR </button>
            </div>
            <hr><div id="mensaConsultaSumi" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <p></p>
            <table border="0" width="95%" cellspacing="5">
                <thead>
                    <tr><th width="10%"><th width="20%"></th><th width="70%"></th></tr>
                </thead>
                <tbody>
                    <tr><td colspan="3"><b>DETALLE DEL SUMINISTRO</b><hr></td></tr>
                    <tr><td></td><td>SUMINISTRO</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtNumInscripcionConsultaSU_Cat" name="txtNumInscripcionConsultaSU_Cat" disabled/></td>
                    </tr>
                    <tr><td></td>
                        <td>TIPO SUMINISTRO</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtTipoSumiConsultaSU_Cat" name="txtTipoSumiConsultaSU_Cat" disabled /></td>
                    </tr>
                    <tr><td></td>
                        <td>ESTADO SUMINISTRO</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtEstadoConsultaSU_Cat" name="txtEstadoConsultaSU_Cat" disabled /></td>
                    </tr>
                    <tr><td></td>
                        <td>TIPO DE SERVICIO</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtTipoServConsultaSU_Cat" name="txtTipoServConsultaSU_Cat" disabled /></td>
                    </tr>
                    <tr><td></td>
                        <td>COD. CATASTRAL</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtCodCatConsultaSU_Cat" name="txtCodCatConsultaSU_Cat" disabled /></td>
                    </tr>
                    <tr><td></td>
                        <td>CLIENTE</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtNombreConsultaSU_Cat" name="txtNombreConsultaSU_Cat" disabled/></td>
                    </tr>
                    <tr><td></td>
                        <td>DIRECCI&Oacute;N DEL PREDIO</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtDirConsultaSU_Cat" name="txtDirConsultaSU_Cat" disabled /></td>
                    </tr>
                    <tr><td></td>
                        <td>CATEGOR&Iacute;A</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtCategoriaConsultaSU_Cat" name="txtCategoriaConsultaSU_Cat" disabled /></td>
                    </tr>
                    <tr id="trSuministroPrincipalSU_Cat"><td></td>
                        <td>SUMINISTRO PRINCIPAL</td>
                        <td><input type="text" class="txtLabel dsConsuSU_Cat" id="txtNumInscripcionPrincipalConsultaSU_Cat" name="txtNumInscripcionPrincipalConsultaSU_Cat" disabled/></td>
                    </tr>
                </tbody>
            </table>
            <br/>   
            <div align="left" class="w95"> <b>SUMINISTROS DEPENDIENTES</b><hr></div>
            <br/>
            <form id="formSumiUsuario" method="post" action="#">
                <div id="mensaTablaConsultaSumi">                    
                </div>
                <div  id="tabla_ConsultaSumi_Cat" align="center">
                </div>
                <br/>                
                <br/>
            </form>
            <table width="100%" cellspacing="5" id="tablaDetalleSumiDependiente" >
                <tbody>                    
                    <tr>
                        <td align="center">
                            <div align="left"> <strong>DATOS SUMINISTRO DEPENDIENTE</strong></div>
                            <hr>
                            <table width="95%" cellspacing="5">                                
                                <thead>
                                    <tr>
                                        <th width="10%"></th><th width="20%"></th>  <th width="35%"></th><th width="25%"></th>
                                    </tr>
                                </thead>
                                <tbody>
                                    <tr><td></td>
                                        <td > <label for="txtNumSumiSumiDepe_Cat">N&deg; SUMINISTRO</label></td>
                                        <td colspan="2"><input type="text" id="txtNumSumiSumiDepe_Cat" style="width: 100%;" class="textUpper toEditAcSU_Cat" align="left" readonly> </td>                                        
                                    </tr>
                                    <tr><td></td>
                                        <td ><label for="txtCodCatasSumiDepe_Cat">COD. CATASTRAL</label></td>
                                        <td colspan="2"><input type="text" id="txtCodCatasSumiDepe_Cat" style="width: 100%;" class="textUpper toEditAcSU_Cat" align="left" readonly></td>                                        
                                    </tr>
                                    <tr><td></td>
                                        <td ><label for="txtNombreTituSumiDepe_Cat">NOMBRE DEL TITULAR</label></td>
                                        <td colspan="2"> <input type="text" id="txtNombreTituSumiDepe_Cat" name="txtNombreTituSumiDepe_Cat" style="width: 100%;"  class="textUpper toEditAcSU_Cat"  maxlength="50" readonly /> </td>                                    
                                    </tr>
                                    <tr><td></td>
                                        <td ><label for="txtDireTituSumiDepe_Cat">DIRECCI&Oacute;N</label></td>
                                        <td colspan="2"> <textarea id="txtDireTituSumiDepe_Cat" name="txtDireTituSumiDepe_Cat" style="width: 100%;"  class="textUpper toEditAcSU_Cat"  cols="" rows="" readonly /></td>                                    
                                    </tr>
                                    <tr><td></td>
                                        <td ><label>TIPO SUMINISTRO</label></td>
                                        <td  colspan="2">                                            
                                            <input type="text"  id="txtIdTipoSumiDepeMostrar" name="txtIdTipoSumiDepeMostrar"  maxlength="3" class="w10 tdCent" readonly/>
                                            <input type="text"  id="txtDescTipoSumiDepeMostrar" name="txtDescTipoSumiDepeMostrar"  readonly  style="width: 75%;" class="w20"/>                 
                                        </td>
                                    </tr>                                    
                                    <tr><td></td>
                                        <td ><label>CATEGOR&Iacute;A</label></td>
                                        <td  colspan="2">                                            
                                            <input type="text"  id="txtCategoriaSumiDepeMostrar" name="txtCategoriaSumiDepeMostrar"  readonly  style="width: 100%;" class="w20"/>                 
                                        </td>
                                    </tr>                                    
                                </tbody>                                
                            </table>
                        </td>
                    </tr>
                    <tr><td><input type="hidden" name="id_flujo_UpdateSumiTitular" id="id_flujo_UpdateSumiTitular" value="${flowExecutionUrl}" />
                            <input type="hidden" name="id_flujo_ConsultaSumi" id="id_flujo_ConsultaSumi" value="${flowExecutionUrl}" />
                        </td></tr>
                </tbody>
            </table>
            <br/><br/><br/>
            <input type="hidden" id="txtCantidadConsultaSumi" name="txtCantidadConsultaSumi"/>
            <input type="hidden" id="txtIdProvinciaConsultaSU_Cat" name="txtIdProvinciaConsultaSU_Cat" />
            <input type="hidden" id="txtDescProvinciaConsultaSU_Cat" name="txtDescProvinciaConsultaSU_Cat" />
            <input type="hidden" id="txtIdDistritoConsultaSU_Cat" name="txtIdDistritoConsultaSU_Cat" />
            <input type="hidden" id="txtDescDistritoConsultaSU_Cat" name="txtDescDistritoConsultaSU_Cat" />                        
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_consultaSuministro(${listaTipoSuministro});
    $(document).ready(function(){        
        after_ready_cat_consultaSuministro();
    });
</script>