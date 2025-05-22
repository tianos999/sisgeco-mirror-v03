<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<div id="divAdminSumin_RDINF_VMA">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">RECUPERO DESAG&Uuml;E INDUSTRIAL NO FACTURADO</p>
            <div class="tdCent h30px">
                SUMINISTRO
                <input id="txtNumInscripcionRDINF_VMA" name="txtNumInscripcionRDINF_VMA" title="INGRESE SUMINISTRO" size="40" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" maxlength="9" placeholder="B&Uacute;SQUEDA AVANZADA: CRTL + 3"/>                        
                <button type="button" id="btnBuscarRDINF_VMA" name="btnBuscarRDINF_VMA" title="BUSQUE SUMINISTRO ">BUSCAR</button>
            </div>
            <hr><div id="mensajeRDINF_VMA" class="mensaje "><span class="lbinfo">INGRESE SUMINISTRO</span></div><hr>
            <div id="divDatosRDINF_VMA">
                <table class="w90 tdCent">
                    <thead>
                        <tr> <th class="w15"></th><th class="w15"></th><th class="w15"></th><th class="w20"></th> <th class="w15"></th><th class="w20"></th> </tr>
                    </thead>
                    <tbody> 
                        <tr>
                            <td class="tdIzq">Suministro</td>
                            <td><input type="text" class="txtLabel" id="txtnum_inscripcionRDINF_VMA" name="txtnum_inscripcionRDINF_VMA" disabled/></td>
                            <td class="tdIzq">Cod. catastral</td>
                            <td><input type="text" class="txtLabel" id="txtCodCatRDINF_VMA" name="txtCodCatRDINF_VMA" disabled /></td>
                            <td class="tdIzq">Tipo Suministro</td>
                            <td ><input type="text" class="txtLabel" id="txtTipoSuministroRDINF_VMA" name="txtTipoSuministroRDINF_VMA" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Cliente</td>
                            <td colspan="3"><input type="text" class="txtLabel" id="txtNombreRDINF_VMA" name="txtNombreRDINF_VMA" disabled/></td>
                            <td class="tdIzq">Tipo Servicio</td>
                            <td ><input type="text" class="txtLabel" id="txtTipoServicioRDINF_VMA" name="txtTipoServicioRDINF_VMA" disabled/></td>
                        </tr>
                        <tr>
                            <td class="tdIzq">Direcci&oacute;n predio</td>
                            <td colspan="5"><input type="text" class="txtLabel" id="txtDirRDINF_VMA" name="txtDirRDINF_VMA" disabled /></td>
                        </tr>
                    </tbody> 
                </table>
            </div>
            <br/>
            <div>
                <table cellspacing="3">
                    <thead>
                        
                    </thead>
                    <tbody>
                        <tr>
                            <td>Monto a Recuperar</td>
                            <td><input type="text" id="txtMontoRecuperoRDINF_VMA" name="txtMontoRecuperoRDINF_VMA" disabled size="15" class="tdDer"/></td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <div >
                <button type="button" id="btnGuardarRDINF_VMA" name="btnGuardarRDINF_VMA" title="GUARDAR RECUPERO">GUARDAR</button>
                <button type="button" id="btnCerrarRDINF_VMA" name="btnCerrarRDINF_VMA" title="CERRAR">CERRAR</button>
            </div>
            <br>

        </div>
    </div>
</div>
<div id="dialog-confirmaRecuperoRDINF_VMA" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
<div id="dialog-salirRecuperoRDINF_VMA" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
<script type="text/javascript">
    $(document).ready(function() {
        iniciaRecuperoDesagueIndustrialNoFacturadoRDINF_VMA();
    });
</script>
