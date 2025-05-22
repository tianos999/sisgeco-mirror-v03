<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="cambiarTitularSuministroPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CAMBIAR TITULAR SUMINISTRO DE CORRE.PRO-DIS A DNI/RUC</p>                        
            <div class="tdCent h30px">
                <label for="txtNumInscripcionSumiUsuarioCTS_Cat">SUMINISTRO</label>
                <input id="txtNumInscripcionSumiUsuarioCTS_Cat" name="txtNumInscripcionSumiUsuarioCTS_Cat" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarSuminCTS_Cat" name="btnBuscarSuminCTS_Cat">Buscar</button>
            </div>
            <hr><div id="mensaSumiUsuarioCTS_Cat" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table  class="w90 tdCent" cellspacing="5">
                <thead>
                    <tr><th class="w15"><th class="w30"></th><th class="w15"></th><th class="w35"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td class="tdIzq">NRO. SUMINISTRO</td>
                        <td><input type="text" class="txtLabel dsCTS_Cat" id="txtNumInscripcionCTS_Cat" name="txtNumInscripcionCTS_Cat" disabled/></td>
                        <td class="tdIzq">COD. CATASTRAL</td>
                        <td><input type="text" class="txtLabel dsCTS_Cat" id="txtCodCatCTS_Cat" name="txtCodCatCTS_Cat" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">DOC. TITULAR</td>
                        <td><input type="text" class="txtLabel dsCTS_Cat" id="txtDocumentoTitularCTS_Cat" name="txtDocumentoTitularCTS_Cat" disabled/></td>
                        <td class="tdIzq">NOMBRE TITULAR</td>
                        <td><input type="text" class="txtLabel dsCTS_Cat" id="txtNombreTitularCTS_Cat" name="txtNombreTitularCTS_Cat" disabled/></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">DIRECC.PREDIO</td>
                        <td colspan="3"><input type="text" class="txtLabel dsCTS_Cat" id="txtDirCTS_Cat" name="txtDirCTS_Cat" disabled /></td>
                    </tr>
                </tbody>
            </table>
            <br />
            <div align="left" class="w90"> <b>DATOS DEL NUEVO TITULAR</b><hr ></div>
            <br/>
            <input type="hidden" id="txtNumUsuarioCTS_Cat" name="txtNumUsuarioCTS_Cat" class="dsCTS_Cat" />
            <input type="hidden" id="txtIdProvinciaCTS_Cat" name="txtIdProvinciaCTS_Cat" class="dsCTS_Cat" />
            <input type="hidden" id="txtIdDistritoCTS_Cat" name="txtIdDistritoCTS_Cat" class="dsCTS_Cat" />
            <div>

                <table  class="w92" cellspacing="5">
                    <thead>
                        <tr>
                        <tr><th class="w20"></th><th class="w25"></th><th class="w10"></th><th class="w25"></th><th class="w20"></th></tr>               
                        </tr>
                    </thead>
                    <tbody>
                        <tr> <td  >(*)TIPO .DOC</td>
                            <td><input type="text"  id="txtIdTipoDocuActuCTS_Cat" name="txtIdTipoDocuActuCTS_Cat"  maxlength="3"  class="w25 tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                <input type="text"  id="txtDescTipoDocuActuCTS_Cat" name="txtDescTipoDocuActuCTS_Cat"  readonly  class="w65"/>                 
                            </td>
                            <td>(*)NUM. DOC.  </td>
                            <td><input type="text" id="txtBuscaClienteCTS_Cat" name="txtBuscaClienteCTS_Cat" size="25" maxlength="15" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent dataClienteCTS_cat"/></td>
                            <td><button type="button" id="btnBuscarClienteCTS_Cat" name="btnBuscarClienteCTS_Cat">Buscar cliente</button>
                                <button type="button" id="btnNuevoClienteCTS_Cat" name="btnNuevoClienteCTS_Cat">Nuevo cliente</button></td>
                        </tr>
                        <tr>
                            <td><label for="txtNombreRegRespCTS_Cat">(*)NOMBRE COMPLETO</label></td>
                            <td colspan="4"><input type="text" id="txtNombreRegRespCTS_Cat" name="txtNombreRegRespCTS_Cat"  class="w95 textUpper dataClienteCTS_cat"  maxlength="50" readonly onkeypress="return permite(event, 'num_car')" /></td>                                    
                        </tr>
                        <tr>
                            <td > <label for="txtDirCorrRegRespCTS_Cat">(*)DIRECCI&Oacute;N</label></td>
                            <td colspan="4"><input type="text" id="txtDirCorrRegRespCTS_Cat" name="txtDirCorrRegRespCTS_Cat"  class="w95 textUpper dataClienteCTS_cat" readonly /></td>
                        </tr>                                  
                        <tr>                                        
                            <td colspan="4"><br/><span class="lbinfo">(*) CAMPOS OBLIGATORIOS</span></td>
                        </tr>
                    </tbody>
                </table>

            </div>
            <div>
                <button id="btnNuevoSumiUsuarioCTS_Cat">NUEVO</button>
                <button id="btnGuardarNuevoTitularCTS_Cat">GUARDAR TITULAR</button>
            </div>
        </div>
    </div>
</div>
<input type="hidden" id="idFlujoCTS_Cat" value="${flowExecutionUrl}">

<div id="dialog-registrarCTS_Cat">
</div>
<div id="dialog-nuevoCTS_Cat">
</div>
<script type="text/javascript">
    inicializar_cat_cambiarTitularSuministro();
    $(document).ready(function () {
        after_ready_cat_cambiarTitularSuministro(${listaTipoDocu});
    });
</script>