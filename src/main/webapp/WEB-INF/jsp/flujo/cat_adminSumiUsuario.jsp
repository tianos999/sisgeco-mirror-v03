<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="adminSumiUsuarioPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR RESPONSABLES DE SUMINISTRO</p>                        
            <div class="tdCent h30px">
                <label for="txtNumInscripcionSumiUsuario">SUMINISTRO</label>
                <input id="txtNumInscripcionSumiUsuario" name="txtNumInscripcionSumiUsuario" title="Ingrese Suministro" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="8" size="40" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarSuminASU_Cat" name="btnBuscarSuminASU_Cat">Buscar</button>
            </div>
            <hr><div id="mensaSumiUsuario" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table  class="w90 tdCent">
                <thead>
                    <tr><th class="w15"><th class="w30"></th><th class="w15"></th><th class="w35"></th></tr>
                </thead>
                <tbody>
                    <tr>
                        <td class="tdIzq">Nro Suministro</td>
                        <td><input type="text" class="txtLabel dsASU_Cat" id="txtNumInscripcionASU_Cat" name="txtNumInscripcionASU_Cat" disabled/></td>
                        <td class="tdIzq">Cod. catastral</td>
                        <td><input type="text" class="txtLabel dsASU_Cat" id="txtCodCatASU_Cat" name="txtCodCatASU_Cat" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">Cliente</td>
                        <td colspan="3"><input type="text" class="txtLabel dsASU_Cat" id="txtNombreASU_Cat" name="txtNombreASU_Cat" disabled/></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">Direcci&oacute;n del predio</td>
                        <td colspan="3"><input type="text" class="txtLabel dsASU_Cat" id="txtDirASU_Cat" name="txtDirASU_Cat" disabled /></td>
                    </tr>
                </tbody>
            </table>
            <p class="titulo1 ui-widget-header ui-corner-all">RESPONSABLES DEL SUMININSTRO</p>
            <form id="formSumiUsuario" method="post" action="#">
                <div  id="tabla_SumiUsuarioASU_Cat" align="center">
                </div>
                <security:authorize access="hasAuthority('PERFIL_CAT_REGRESSUM')">
                    <br/>
                    <div align="right" class="w95">
                        <button type="button" id="btnNuevoSumiUsuario" name="btnNuevoSumiUsuario">NUEVO</button>
                    </div>
                    <br/>
                </security:authorize>
            </form>
            <input type="hidden" name="id_flujo_AdminSumiTitular" id="id_flujo_AdminSumiTitular" value="${flowExecutionUrl}" />
            <input type="hidden" id="txtCantidadSumiUsuario" name="txtCantidadSumiUsuario"/>
            <input type="hidden" id="txtIdProvinciaASU_Cat" name="txtIdProvinciaASU_Cat" />
            <input type="hidden" id="txtDescProvinciaASU_Cat" name="txtDescProvinciaASU_Cat" />
            <input type="hidden" id="txtIdDistritoASU_Cat" name="txtIdDistritoASU_Cat" />
            <input type="hidden" id="txtDescDistritoASU_Cat" name="txtDescDistritoASU_Cat" />
        </div>
    </div>
</div>

<script type="text/javascript">
    inicializar_cat_adminSumiUsuario();
    $(document).ready(function(){
        after_ready_cat_adminSumiUsuario('${numInscripcionPreBuscar}');
    });
</script>