<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="divPadreLC_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CORTAR/ACTIVAR FACTURACI&Oacute;N</p>
            <div class="h30px">
                SUMINISTRO &nbsp;
                <input type="text" id="txtNumInscripcionAAF_Cob" name="txtNumInscripcionAAF_Cob" maxlength="10" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarAAF_Cob" name="btnBuscarAAF_Cob" title="BUSQUE SUMINISTRO "  >BUSCAR</button>
            </div>
            <hr /><div class="mensaje">
                <span id="mensajeAAF_Cob" class="lbinfo">INGRESE SUMINISTRO</span>   
            </div>
            <hr />
            <table class="w90 tdCent" cellspacing="3">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNumInscripAAF_Cob" name="txtNumInscripAAF_Cob" disabled /></td>
                    <td class="tdIzq">Cod. catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCatAAF_Cob" name="txtCodCatAAF_Cob" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td><input type="text" class="txtLabel" id="txtNombreAAF_Cob" name="txtNombreAAF_Cob" disabled/></td>
                    <td class="tdIzq">Facturaci&oacute;n</td>
                    <td><div class="tdIzq" id="txtTipoFacturacionAAF_Cob"></div></td>
                </tr>
                <tr>
                    <td class="tdIzq">Tipo de Suministro</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtTipoSuministroAAF_Cob" name="txtTipoSuministroAAF_Cob" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n Predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirAAF_Cob" name="txtDirAAF_Cob" disabled /></td>
                </tr>              
            </table>
            <div class="mensaje">
                <span id="mensajeMFPAAF_Cob" class="lbinfo"></span>
            </div>
            <div class="tdCent w80">
                <div class="w40 tdIzq inLine tdTop"><label for="" class="lblBold">OBSERVACIONES:&ensp;&ensp;&ensp;</label></div>
                <div class="w60 tdDer inLine">
                    <textarea id="txtObservacionesAAF_Cob" name="txtObservacionesAAF_Cob" class="textUpper" cols="55" rows="3" maxlength="200" title="INDIQUE EL MOTIVO DE CORTAR O ACTIVAR FACTURACI&Oacute;N"></textarea>
                </div>
            </div>
            <br/>
            <table class="w40 tdCent" cellspacing="3" class="tdDer">                
                <tr>
                    <td colspan="4">
                        <button type="button" id="btnAnulaFacturacio0nAAF_Cob" name="btnAnulaFacturacio0nAAF_Cob" ><span class="ui-button-text"> CORTAR/ACTIVAR FACTURACI&Oacute;N</span>
                        </button>                        
                    </td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmarAnularFacturacionAAF_Cob">
</div>
<script type="text/javascript">
    $(document).ready(function(){
        //'${fechaActual.getFecha()}'
        after_ready_anular_facturacion();
    });
    
</script>
