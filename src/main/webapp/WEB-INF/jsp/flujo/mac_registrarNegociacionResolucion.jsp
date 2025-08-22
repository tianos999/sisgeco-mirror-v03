<%-- 
    Document   : mac_registrarNegociacionResolucion
    Created on : 21/08/2013, 04:19:29 PM
    Author     : test
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html>

<table class="w100" cellspacing="5">
    <thead>
        <tr>
            <th class="w15"></th>
            <th class="w85"></th>
        </tr>
    </thead>
    <tbody>
        <br>
        <input type="checkbox" id="chkCargarDatosResolucionAnteriorRes_Mac" name="chkCargarDatosResolucionAnteriorRes_Mac"><label for="chkCargarDatosResolucionAnteriorRes_Mac">CARGAR RESOLUCION ANTERIOR</label>                        
        <br>
        <br>
        <tr>
            <td class="logo" align="center">
                <img src="<%= request.getContextPath()%>/resources/imagenes/logoeps.png" width="64" height="48"/><br/>
<!--                Jr. Zelaya La Arena S/N Urb. Santa Ana - Piura <br/>-->
                RUC: 20102762925
            </td>
            <td align="center">
                <table>
                    <tr><td><strong>RESOLUCION DE LA ZONAL ${usuarioDescProvincia} N&deg; EPS-SEDACUSCO S.A.</strong></td></tr>
                <tr><td><hr/></td></tr>
                <tr><td>${usuarioDescDistrito}, ${fechaActual.getFechaDescrita()}</td></tr>
                
                </table>
            </td>
        </tr>
        <tr><td><br/></td></tr>
        <tr>
            <td align="center" colspan="2" >
                <table class="w100">
                    <tr>
                        <td class="w13 tdIzq"><label>Parte Accionante</label></td>
                        <td class="w65 tdIzq"><input id="txtSolicitanteNegRes_Mac" class="txtLabel" style="color: black" disabled type="text"  /></td>
                    </tr>
                    <tr>
                        <td class="w13 tdIzq"><label>Empresa Prestadora</label></td>
                        <td class="w65 tdIzq"><input id="txtEmpPrestadoraNegRes_Mac" class="txtLabel" style="color: black" disabled type="text"  /></td>
                    </tr>
                    <tr>
                        <td class="w13 tdIzq"><label>Fecha de Reclamo</label></td>
                        <td class="w65 tdIzq"><input id="txtFecReclamoNegRes_Mac" class="txtLabel" style="color: black" disabled type="text"  /></td>
                    </tr>
                    <tr >
                        <td class="w13 tdIzq"><label>Direcci&oacute;n de Conexi&oacute;n</label></td>
                        <td class="w65 tdIzq"><input id="txtDireccionConexionNegRes_Mac" class="txtLabel" style="color: black" disabled type="text"  /></td>
                    </tr>
                    <tr>
                        <td class="w13 tdIzq"><label>Suministro</label></td>
                        <td class="w65 tdIzq"><input id="txtNumInscripcionNegRes_Mac" class="txtLabel" style="color: black" disabled type="text"  /></td>
                    </tr>
                    <tr>
                        <td class="w13 tdIzq"><label>Direcci&oacute;n a Notificar</label></td>
                        <td class="w65 tdIzq"><input id="txtDireccionProcesalNegRes_Mac" class="txtLabel" style="color: black" disabled type="text"  /></td>
                    </tr>
                </table>
            </td>
        </tr>
        <tr><td><br/></td></tr>
        <tr>
            <td class="tdTop" colspan="2">(*)VISTO</td>
        </tr>
        <tr>
            <td colspan="2">
                <textarea id="txtVistoNegRes_Mac" style="width: 95%" class="clTxtResolucion" rows="3" onkeydown="return permiteOnkeyDown(event, 'num_car_guion_coma')"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop" colspan="2">(*)MATERIA CONTROVERTIDA</td>
        </tr>
        <tr>
            <td colspan="2">
                <textarea id="txtConsideracionNegRes_Mac" style="width: 95%" class="clTxtResolucion" rows="3" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop" colspan="2">(*)ANÁLISIS</td>
        </tr>
        <tr>
            <td colspan="2">
                <textarea id="txtAnalisisNegRes_Mac" style="width: 95%" class="clTxtResolucion" rows="17" onkeydown="return permiteOnkeyDown(event, 'all')"></textarea>
            </td>
        </tr>
        
        <!--<tr><td><br/></td></tr>
        <tr>
            <td colspan="2">
                Con la visación del Jefe del Proceso de Atencion al Cliente: 
            </td>
        </tr--> 
        
        <tr>
            <td class="tdTop">SE RESUELVE:</td>
        </tr>
        <tr>
            <td colspan="2">
                <textarea id="txtResuelveNegRes_Mac" style="width: 95%" class="clTxtResolucion" rows="10" onkeydown="return permiteOnkeyDown(event, 'num_car_guion_coma')"></textarea>
            </td>
        </tr>
            <!--<td align="left">                
                <table class="tdCent">
                    <tr><td><br/></td></tr>
                    <tr>
                        <td align="left">Articulo</td>
                        <td align="left" colspan="2"><input type="text" id="txtArticuloNegRes_Mac" size="5" name="txtArticuloNegRes_Mac" onkeydown="return permiteOnkeyDown(event, 'num')"/></td>
                    </tr>
                    <tr>
                        <td align="left" class="tdTop">Descripci&oacute;n</td>
                        <td align="left"><textArea type="text" class="textUpper" id="txtDescNegRes_Mac" name="txtArticuloNegRes_Mac" rows="5" style="width: 312%" onkeydown="return permiteOnkeyDown(event, 'all')"/></textArea>                        
                    </tr>
                    <tr>
                        <td></td>
                        <td align="left">
                            <button id="btnAddNegRes_Mac" name="btnAddNegRes_Mac">
                                <span>Agregar</span>
                            </button>
                        </td>
                    </tr>
                </table>
            </td>
        </tr>-->
        
        <!--tr>
            <td class="tdTop" colspan="2">(*)ARTICULO PRIMERO: </td>
        </tr>
        <tr>
            <td colspan="2">
                <textarea id="txtArtPrimeroNegRes_Mac" style="width: 99%" class="textUpper" rows="3" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></textarea>
            </td>
        </tr>
        <tr>
            <td class="tdTop"colspan="2">(*)ARTICULO SEGUNDO: </td>
        </tr>
        <tr>
            <td colspan="2">
                <textarea id="txtArtSegundoNegRes_Mac" style="width: 99%" class="textUpper" rows="3" onkeydown="return permiteOnkeyDown(event, 'num_car_guion')"></textarea>
            </td>
        </tr-->        
        <!--tr><td align="center">
                
            </td>
        </tr-->
        <!--<tr>
            <td colspan="2" class="tdCent"><table id="tablaResolucionNegociacion"></table></td>
        </tr>-->
        <tr><td><br/></td></tr>
    </tbody>
</table>
<script type="text/javascript" >
    cargar();
</script>