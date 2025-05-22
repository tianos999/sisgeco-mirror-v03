<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divAPT_Cat">
    <div id="mensajeAPT_Cat" class="h20px"></div>
    <div align="left"><strong>DATOS B&Aacute;SICOS DEL TITULAR</strong></div><hr/>
    <form id="formAPT_Cat">
        <table class="w100 tdCent">        
            <thead>
                <tr><th class="w10"></th><th class="w5"></th><th class="w20"></th><th class="w10"></th><th class="w20"></th><th class="w10"></th><th class="w20"></th></tr>
            </thead>
            <tbody>
                <tr>
                    <td class="tdIzq">TIPO DOC.(*)</td>
                    <td><input type="text" id="txtIdTipoDocAPT_Cat" name="txtIdTipoDocAPT_Cat" class="w90 textUpper clDocCliAPT" value="<c:out value="${predioTitular.idTipoDocumentoT}" default=""></c:out>" ></td>
                    <td><input type="text" id="txtDescTipoDocAPT_Cat" name="txtDescTipoDocAPT_Cat"  class="w100 textUpper clDocCliAPT" readonly></td>
                    <td class="tdDer">NUM. DOC.(*)</td>
                    <td><input type="text" id="txtDocAPT_Cat" name="txtDocAPT_Cat" class="w100 clDocCliAPT" onkeydown="return permiteOnkeyDown(event, 'num');" value="<c:out value="${predioTitular.idCliente}" default=""></c:out>"></td>
                    <td align="center" colspan="2"><button type="button" id="btnBuscarClienteAPT_Cat" name="btnBuscarClienteAPT_Cat" class="w60">BUSCAR</button></td>
                </tr>                                
                <tr>
                    <td class="tdIzq">NOMBRES(*)</td>
                    <td colspan="2"><input type="text" id="txtNombresAPT_Cat" name="txtNombresAPT_Cat" maxlength="80" class="w100 textUpper clDatCliAPT" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:if test="${predioTitular ne null and predioTitular.idTipoDocumentoT ne '2'}"> <c:out value="${predioTitular.nombre}" default=""></c:out></c:if>"></td>
                    <td class="tdDer">APE. PAT.(*)</td>
                    <td><input type="text" id="txtApePatAPT_Cat" name="txtApePatAPT_Cat" maxlength="30" class="w100 textUpper clDatCliAPT" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:out value="${predioTitular.apellidoPaterno}" default=""></c:out>"></td>
                    <td class="tdDer">APE. MAT.(*)</td>
                    <td><input type="text" id="txtApeMatAPT_Cat" name="txtApeMatAPT_Cat" maxlength="30" class="w100 textUpper clDatCliAPT" onkeypress="return permiteOnkeyPress(event, 'num_car');" value="<c:out value="${predioTitular.apellidoMaterno}" default=""></c:out>"></td>
                </tr>
                <tr>
                    <td class="tdIzq">RAZ SOCIAL(*)</td>
                    <td colspan="4" class="tdIzq"><input type="text" id="txtRazSocialAPT_Cat" name="txtRazSocialAPT_Cat" maxlength="50" class="w100 textUpper clDatCliAPT"  value="<c:if test="${predioTitular ne null and predioTitular.idTipoDocumentoT eq '2'}"><c:out value="${predioTitular.nombre}" default=""></c:out></c:if>" ></td>
                    <td colspan="2"></td>
                </tr>
                <tr>
                    <td class="tdIzq">PROVINCIA(*)</td>
                    <td class="tdIzq"><input type="text" id="txtIdProvinciaAPT_Cat" name="txtIdProvinciaAPT_Cat" class="w90 textUpper clDatCliAPT" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.idProvincia}" default=""></c:out></c:if>"></td>
                    <td class="tdIzq"><input type="text" id="txtDescProvinciaAPT_Cat" name="txtDescProvinciaAPT_Cat"  class="w70 textUpper clDatCliAPT" readonly value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.provincia}" default=""></c:out></c:if>" readonly ></td>
                    <td class="tdDer">DISTRITO(*)</td>
                    <td class="tdIzq">
                        <input type="text" id="txtIdDistritoAPT_Cat" name="txtIdDistritoAPT_Cat" class="w20 textUpper clDatCliAPT" value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.idDistrito}" default=""></c:out></c:if>" >
                        <input type="text" id="txtDescDistritoAPT_Cat" name="txtDescDistritoAPT_Cat"  class="w70 textUpper clDatCliAPT" readonly value="<c:if test="${predioTitular ne null}"><c:out value="${predioTitular.distrito}" default=""></c:out></c:if>" readonly >
                    </td>                
                </tr>
                <tr>
                    <td class="tdDer" colspan="6"><br/></td>                
                </tr>
                <tr>
                    <td class="tdDer"> <input type="checkbox" id="chkAceptaCambioAPT_Cat" name="chkAceptaCambioAPT_Cat" /> </td>
                    <td class="tdIzq" colspan="5"><label for="chkAceptaCambioAPT_Cat">LOS DOCUMENTOS PRESENTADOS CONFIRMAN LA TITULARIDAD DEL NUEVO TITULAR DEL PREDIO</label></td>                
                </tr>
            </tbody>
        </table>
        <br/>
    </form>
</div>
<script type="text/javascript" >
    inicializar_cat_administrarPredioTitular();
    <c:choose>
        <c:when test="${predioTitular ne null and predioTitular.idTipoDocumentoT ne ''}">
            evento_change_chkAceptaCambioAPT_Cat(true,${predioTitular.idTipoDocumentoT});
        </c:when>
        <c:otherwise>
            evento_change_chkAceptaCambioAPT_Cat(false);
        </c:otherwise>
    </c:choose>
    $(document).ready(function() {
        inicioAPT_Cat(${listaTipoDocSolicitante},${listaProvinciaSF});
        <c:if test="${predioTitular ne null and predioTitular.idTipoDocumentoT ne ''}">
            asignarValorAC("#txtIdTipoDocAPT_Cat", "#txtDescTipoDocAPT_Cat", ${predioTitular.idTipoDocumentoT});
            $("#btnBuscarClienteAPT_Cat").button("option","disabled",true);$(".clDocCliAPT").attr("disabled", true);
        </c:if>
        $("#txtIdTipoDocAPT_Cat").focus();
    });
</script>