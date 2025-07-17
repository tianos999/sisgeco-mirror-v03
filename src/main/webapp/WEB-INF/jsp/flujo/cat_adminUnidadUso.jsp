<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="accionActualizarSumiUsuario">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ADMINISTRAR UNIDADES DE USO</p>

            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionBusquedaAUU_Cat" name="txtNumInscripcionBusquedaAUU_Cat" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num')" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarAUU_Cat" name="btnBuscarAUU_Cat" title="BUSQUE SUMINISTRO ">BUSCAR</button>
            </div>
            <hr><div id="mensajeAUU_Cat" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <table class="w90 tdCent" >
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th><th class="w15"></th><th class="w30"></th></tr>
                </thead>
                <tbody> 
                    <tr>
                        <td class="tdIzq">Suministro</td>
                        <td><input type="text" class="txtLabel rstAdminUU_Cat" id="txtNumInscripcionAUU_Cat" name="txtNumInscripcionAUU_Cat" disabled/>
                            <input type="hidden"  id="txtTipoSuministroAUU_Cat" name="txtTipoSuministroAUU_Cat" />
                        </td>

                        <td class="tdIzq">Cod. catastral</td>
                        <td><input type="text" class="txtLabel rstAdminUU_Cat" id="txtCodCatAUU_Cat" name="txtCodCatAUU_Cat" disabled /></td>
                    </tr>
                    <tr>
                        <td class="tdIzq">Cliente</td>
                        <td colspan="3"><input type="text" class="txtLabel rstAdminUU_Cat" id="txtNombreAUU_Cat" name="txtNombreAUU_Cat" disabled/></td>
                    </tr>
                    <tr>                       
                        <td class="tdIzq">Direcci&oacute;n del predio</td>
                        <td colspan="3"><input type="text" class="txtLabel rstAdminUU_Cat" id="txtDirAUU_Cat" name="txtDirAUU_Cat" disabled /></td>
                    </tr>
                </tbody>
            </table>
            <p class="titulo1 ui-widget-header ui-corner-all">UNIDADES DE USO</p>
            <div  id="tablaUnidadUsoAUU_Cat" align="center">
            </div>
            <security:authorize access="hasAuthority('PERFIL_CAT_REGUNI')">
                <br>
                <div align="right" class="w95">
                    <button type="button" id="btnNuevoAUU_Cat" name="btnNuevoAUU_Cat" onclick="registrarAUU_Cat();return false;">Nuevo</button>
                </div>                           
                <br>
            </security:authorize>
        </div>
        <div>
            <input type="hidden"  id="idFlujo_AUU_Cat" name="idFlujo_AUU_Cat" value="${flowExecutionUrl}"  />
        </div>
    </div>
</div>
<script type="text/javascript">
    inicializar_cat_adminUnidadUso();
    $(document).ready(function(){
        after_ready_cat_adminUnidadUso('${numInscripcion}');
    });    
</script>