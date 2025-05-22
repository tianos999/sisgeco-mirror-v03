<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="divPadreLC_Cob">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">CORTAR/ACTIVAR TOMA DE LECTURA</p>
            <div class="h30px">
                SUMINISTRO &nbsp;
                <input type="text" id="txtNumInscripcionCATL_Cob" name="txtNumInscripcionCATL_Cob" maxlength="10" size="40"  class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')"  placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>
                <button type="button" id="btnBuscarCATL_Cob" name="btnBuscarCATL_Cob" title="BUSQUE SUMINISTRO "  >BUSCAR</button>
            </div>
            <hr /><div class="mensaje">
                <span id="mensajeCATL_Cob" class="lbinfo">INGRESE SUMINISTRO</span>   
            </div>
            <hr />
            <table class="w90 tdCent" cellspacing="3">
                <thead>
                    <tr><th class="w15"></th><th class="w30"></th> <th class="w15"></th><th class="w30"></tr>
                </thead>
                <tr>
                    <td class="tdIzq">Suministro</td>
                    <td><input type="text" class="txtLabel" id="txtNumInscripCATL_Cob" name="txtNumInscripCATL_Cob" disabled /></td>
                    <td class="tdIzq">Cod. catastral</td>
                    <td><input type="text" class="txtLabel" id="txtCodCatCATL_Cob" name="txtCodCatCATL_Cob" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Cliente</td>
                    <td><input type="text" class="txtLabel" id="txtNombreCATL_Cob" name="txtNombreCATL_Cob" disabled/></td>
                    <td class="tdIzq">Toma de Lectura</td>
                    <td><div class="tdIzq" id="txtTipoFacturacionCATL_Cob"></div></td>
                </tr>
                <tr>
                    <td class="tdIzq">Tipo de Suministro</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtTipoSuministroCATL_Cob" name="txtTipoSuministroCATL_Cob" disabled /></td>
                </tr>
                <tr>
                    <td class="tdIzq">Direcci&oacute;n Predio</td>
                    <td colspan="3"><input type="text" class="txtLabel" id="txtDirCATL_Cob" name="txtDirCATL_Cob" disabled /></td>
                </tr>              
            </table>
            <div class="mensaje">
                <span id="mensajeMFPCATL_Cob" class="lbinfo"></span>
            </div>    
            <div class="tdCent w80">
                <div class="w40 tdIzq inLine tdTop"><label id="desc_lblMotivoCATL_Cob" class="lblBold">(*) MOTIVO</label></div>&ensp;&ensp;
                <div class="w60 tdDer inLine">
                    <textarea id="txtMotivoCATL_Cob" name="txtMotivoCATL_Cob" class="textUpper" cols="60" rows="1" maxlength="200" title="INDIQUE EL MOTIVO DE CORTAR O ACTIVAR TOMA DE LECTURA" ></textarea>
                </div>
            </div>
            <table class="w40 tdCent" cellspacing="3" class="tdDer">                
                <tr>
                    <td colspan="4">
                        <button type="button" id="btnCortarActivarTomaLecturaCATL_Cob" name="btnCortarActivarTomaLecturaCATL_Cob" ><span class="ui-button-text"> CORTAR/ACTIVAR TOMA DE LECTURA</span>
                        </button>                        
                    </td>
                </tr>
            </table>
        </div>
    </div>
</div>
<div id="dialog-ConfirmarCATL_Cob">
</div>
<script type="text/javascript">
    $(document).ready(function(){
        //'${fechaActual.getFecha()}'
        after_ready_cortar_anular_toma_lectura();
    });
    
</script>
