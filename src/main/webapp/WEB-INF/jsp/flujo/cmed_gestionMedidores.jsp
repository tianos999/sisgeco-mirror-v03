<%-- 
    Document   : cmed_gestionMedidores
    Created on : 15/09/2017, 08:58:29 AM
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divGestionMedidoresGM_CMed">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GESTI&Oacute;N MEDIDORES</p>
            <table align="center">
                <tr>
                    <td class="w20">&ensp;&ensp;&ensp;&ensp;<label class="lblBold" for="txtIdProvinciaGM_CMed">(*)Provincia</label></td>
                    <td class="w20">&ensp;&ensp;&ensp;&ensp;<label class="lblBold" for="txtIdDistritoGM_CMed">(*)Distrito</label></td>
                    <td class="w20">&ensp;&ensp;&ensp;&ensp;<label class="lblBold" for="txtIdSectorGM_CMed">(*)Sector</label></td>                    
                    <td class="w15"></td>                    
                </tr>
                <tr>
                    <td class="tdCent">
                        <input type="text" id="txtIdProvinciaGM_CMed" name="txtIdProvinciaGM_CMed" size="2" class="tdCent"/>
                        <input type="text" id="txtDescProvinciaGM_CMed" name="txtDescProvinciaGM_CMed" size="10" readonly disabled/>
                    </td>
                    <td class="tdCent">
                        <input type="text" id="txtIdDistritoGM_CMed" name="txtIdDistritoGM_CMed" size="2" class="tdCent"/>
                        <input type="text" id="txtDescDistritoGM_CMed" name="txtDescDistritoGM_CMed" size="10" readonly disabled/>
                    </td>
                    <td class="tdCent">
                        <input type="text" id="txtIdSectorGM_CMed" name="txtIdSectorGM_CMed" size="2" class="tdCent"/>
                        <input type="text" id="txtDescSectorGM_CMed" name="txtDescSectorGM_CMed" size="10" readonly disabled/>
                    </td>
                    <td class="tdCent"><button id="btnBuscarGM_CMed" name="btnBuscarGM_CMed" type="button">Buscar</button></td>
                </tr>
            </table>
            <br/>
            <hr><div id="mensajeGM_CMed" class="mensaje"><span class="lbinfo">INGRESE LOS PAR&Aacute;METROS DE B&Uacute;SQUEDA</span></div><hr>           
            <br/>
            <div >
                <table id="tbGestionMedidoresGM_CMed">
                </table>
                <div id="pTbGestionMedidoresGM_CMed"></div>
            </div>
            <br/>
        </div>
    </div>
</div>
<input type="hidden" id="idFlujoGM_CMed" name="idFlujoGM_CMed" value="${flowExecutionUrl}">
<input type="hidden" id="txtHIdProvinciaBusqGM_CMed" name="txtHIdProvinciaBusqGM_CMed" value="${idProvinciaBusq}"/>
<input type="hidden" id="txtHIdDistritoBusqGM_CMed" name="txtHIdDistritoBusqGM_CMed" value="${idDistritoBusq}"/>
<input type="hidden" id="txtHIdSectorBusqGM_CMed" name="txtHIdSectorBusqGM_CMed" value="${idSectorBusq}"/>
<script type="text/javascript">
    var datosGM_CMed = {
        listaProvincias: ${listaProvincias},
        usuarioProvincia: '${usuarioProvincia}',
        usuarioDistrito: '${usuarioDistrito}'
    };
    iniciarGestionMedidores(); 
    $(document).ready(function(){
        afterReadyGestionMedidores();
    });
</script>
