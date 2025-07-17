<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div class="demo">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">Administrar Precintos de Medidores</p>
            <input type="hidden" name="id_flujo_MP" id="id_flujo_MP" value="${flowExecutionUrl}" />
            <p></p>
            <hr><div class="mensaje" id="mensa"><span class="lbinfo">COMPLETAR DATOS OBLIGATORIOS</span></div><hr>
            <table border="0" width="60%" align="center" style="margin-top:5px" >
                <tbody>
                    <tr><td  height="25" colspan="2" align="center"></td></tr>
                    <tr>
                        <td>(*)COD. MEDIDOR</td>
                        <td>
                            <div class="txtLabel">
                                <label class="txtLabel">${idMe}</label>
                                <input id='lblCodMedi' type="hidden" value="${idMe}" />
                            </div>
                        </td>
                    </tr>
                    <tr>
                        <td>(*)COD. PRECINTO</td>
                        <td><input type="text" id="txtCodPrec_MP" name="txtCodPrec_MP" class="txtNADM" value="${nro_precinto}" maxlength="20" /></td>
                    </tr>
                    <tr>
                        <td>(*)FECHA </td>
                        <td><input type="text" id="txtFecha_MP" name="txtFecha_MP" size="10" maxlength="10" class="txtNADM" value="${fech_insta}" /></td>
                    </tr>
                    <tr>
                        <td>(*)MOTIVO DE CAMBIO</td>
                        <td>
                            <textarea id="txaOpinion_MP" name="txaOpinion_MP" rows="4" cols="35" maxlength="200" class="textUpper" onkeypress="return permite(event,'num_car');" />${motivo}</textarea>
                        </td>
                    </tr>
                </tbody>
            </table>
            <br />
            <table border="0" width="60%" align="center">
                <tr>
                    <td align="center">
                        <security:authorize access="hasAuthority('PERFIL_CM_MODMED')">
                            <button type="button" id="btnGuardar_MP" name="btnGuardar_MP" title="GUARDAR PRECINTO">GUARDAR</button>
                            <button type="button" id="btnEliminar_MP" name="btnEliminar_MP"  title="ELIMINAR PRECINTO">ELIMINAR</button>                    
                        </security:authorize>
                        <button type="button" id="btnCancelar_MP" name="btnCancelar_MP"  title ="CANCELAR">REGRESAR</button>
                    </td>   
                </tr>
                <input type="hidden" id="op" name="op" value="${actua}"/>
            </table>
            <br/><br/><br/>
        </div>
    </div>
</div>
<div id="dialog-guardarPrecintoMP_Cmed"></div>
<div id="dialog-eliminarPrecintoMP_Cmed"></div>
<script type="text/javascript">  
    inicia_cmed_medidorPrecinto('${fechaActual.getFecha()}');
    cargarMiPrecinto('${MiPrecinto}');    
    $(document).ready(function(){
        $("#txtCodPrec_MP").focus();
    });
</script>
