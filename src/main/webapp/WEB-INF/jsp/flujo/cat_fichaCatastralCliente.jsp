<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="toCliente" value="${datosFicha.toCliente}"/>
<form >
    <table class="w100" cellspacing="5">
        <thead>
            <tr><th class="w10"></th><th class="w25"></th><th class="w10"></th><th class="w25"></th><th class="w10"></th><th class="w20"></th></tr>               
        </thead>
        <tbody>
            <tr><td colspan="6"><div><b>DATOS DEL TITULAR DEL SUMINISTRO</b><hr /></div></td></tr>
            <tr><td></td></tr>
            <tr>
                <td class="tdIzq"><label for="txtIdTipoDocTitularRFCC_Cat">(*)T. DOC.</label></td>
                <td><input type="text" id="txtIdTipoDocTitularRFCC_Cat" name="txtIdTipoDocTitularRFCC_Cat" class="w10 textUpper  tdCent rstTitularBusqRFCC_Cat" disabled value="${toCliente.idTipoDocT}" />
                    <input type="text" id="txtDescTipoDocTitularRFCC_Cat" name="txtDescTipoDocTitularRFCC_Cat"  class="w80 textUpper rstTitularBusqRFCC_Cat" readonly /></td>
                <td class="tdIzq"> <label for="txtDocTitularRFCC_Cat">(*)N&deg; DOC.</label></td>
                <td><input type="text" id="txtDocTitularRFCC_Cat" name="txtDocTitularRFCC_Cat" class="w95 tdCent rstTitularBusqRFCC_Cat" onkeydown="return permiteOnkeyDown(event, 'num')" disabled maxlength="8" value="<c:out value="${toCliente.idCliente}"></c:out>"/> </td>
                <td class="tdIzq" ><button type="button" id="btnBuscarTitularRFCC_Cat" name="btnBuscarTitularRFCC_Cat" value="NUEVO">NUEVO</button></td>
                <td class="tdCent" ><input type="checkbox" id="chkCorregirNombresRFCC_Cat" name="chkCorregirNombresRFCC_Cat" value="0" class="tdMid"/><label for="chkCorregirNombresRFCC_Cat" class="tdMid">CORREGIR DATOS</label></td>
            </tr>                                
            <tr class="trClienteNaturalRFCC_Cat" >
                <td><label for="txtNombreTitularRFCC_Cat">(*)NOMBRES</label> </td>
                <td ><input type="text" id="txtNombreTitularRFCC_Cat" name="txtNombreTitularRFCC_Cat" class="w95 textUpper rstTitularRFCC_Cat" onkeydown="return permiteOnkeyDown(event, 'car')" disabled value="<c:out value="${toCliente.nombres}"></c:out>"/></td>
                <td class="tdIzq"> <label for="txtApPaternoTitularRFCC_Cat">(*)APE. PAT.</label> </td>
                <td><input type="text" id="txtApPaternoTitularRFCC_Cat" name="txtApPaternoTitularRFCC_Cat"  class="w95 textUpper rstTitularRFCC_Cat" onkeydown="return permiteOnkeyDown(event, 'car')" disabled value="<c:out value="${toCliente.apellidoPaterno}"></c:out>"/> </td>
                <td class="tdIzq"> <label for="txtApMaternoTitularRFCC_Cat">(*)APE. MAT.</label>  </td>
                <td><input type="text" id="txtApMaternoTitularRFCC_Cat" name="txtApMaternoTitularRFCC_Cat" class="w100 textUpper rstTitularRFCC_Cat" onkeydown="return permiteOnkeyDown(event, 'car')" disabled value="<c:out value="${toCliente.apellidoMaterno}"></c:out>"/> </td>
            </tr>
            <tr class="trClienteRUCRFCC_Cat">
                <td class="tdIzq"><label for="txtRazSocialTitularRFCC_Cat">(*)RAZ. SOCIAL</label></td>
                <td colspan="3" class="tdIzq"><input type="text" id="txtRazSocialTitularRFCC_Cat" name="txtRazSocialTitularRFCC_Cat" maxlength="50" style="width:98%" class="textUpper rstTitularRFCC_Cat"  value="<c:out value="${toCliente.razonSocial}"></c:out>" disabled/>  </td>
                <td colspan="2"></td>
            </tr>
            <tr>
                <td class="tdIzq"><label for="txtTelefonoTitularRFCC_Cat">TELF. FIJO</label></td>
                <td class="tdIzq"><input type="text" id="txtTelefonoTitularRFCC_Cat" name="txtTelefonoTitularRFCC_Cat" maxlength="12" class="w95" value="${toCliente.telefono}" onkeydown="return permiteOnkeyDown(event, 'num')"/> </td>
                <td class="tdIzq"><label for="txtCelularTitularRFCC_Cat">CELULAR</label> </td>
                <td class="tdIzq"> <input type="text" id="txtCelularTitularRFCC_Cat" name="txtCelularTitularRFCC_Cat" maxlength="12" class="w95" value="${toCliente.celular}" onkeydown="return permiteOnkeyDown(event, 'num')"/> </td>
            </tr>
            <tr>
                <td><label for="txtIdTipoResponsableRFCC_Cat">(*)T.RESPONS.</label></td>
                <td > <input type="text" id="txtIdTipoResponsableRFCC_Cat" name="txtIdTipoResponsableRFCC_Cat"   class="textUpper tdCent w10" value="${toCliente.idTipoResponsableT}"/>
                    <input type="text" id="txtDescTipoResponsableRFCC_Cat" name="txtDescTipoResponsableRFCC_Cat" class="textUpper w80" disabled readonly/></td>
                <td><label for="">CORREO</label></td>
                <td colspan="2"><input type="text" id="txtEmailClienteRFCC_Cat" name="txtEmailClienteRFCC_Cat" class="w80" value="${toCliente.email}"/></td>
                <td><label id="lblMsjeEmailRFCC_Cat" class="lbFracaso"></label></td>
            </tr>
        </tbody>
    </table>
</form>    