<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div>
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">DEVOLUCION DE NOTA DE COBRANZA</p>                        
                <div>
                    N° SOLICITUD&nbsp;
                    <input type="text" id="txtNumSolicitudDNC_Fac" name="txtNumSolicitudDNC_Fac" onkeydown="return permiteOnkeyDown(event, 'num')" size="20" class="tdCent" maxlength="15" />
                    &nbsp;
                    <input type="button" id="btnBuscarSolicitudDNC_Fac" name="btnBuscarSolicitudDNC_Fac" value="BUSCAR" />
                </div>
                <br/>
                <div>                    
                    N° NOTA DE COBRANZA&nbsp;
                    <input type="text" id="txtNumNotaCobranzaDNC_Fac" name="txtNumNotaCobranzaDNC_Fac"  value="" maxlength="15"  size="20" class="tdCent"/>
                    &nbsp;
                    <button type="button" id="btnVerificarNotaCobranzaDNC_Fac" name="btnVerificarNotaCobranzaDNC_Fac" >VERIFICAR</button>
                    <br/><br/>
                    <button type="button" id="btnGenerarDevolucionDNC_Fac" name="btnGenerarDevolucionDNC_Fac" >GENERAR DEVOLUCION</button>
                </div>
            <br/>                        
            <br/>            
            <hr><div id="mensajeDNC_Fac" class="mensaje "><span class="lbinfo">INDIQUE EL NÚMERO DE NOTA DE COBRANZA POR ANTICIPO PARA HACER LA DEVOLUCIÓN</span></div><hr>
            <br/>
            <div id="divDatosDNC_Fac">
                <table width="90%" align="center">
                    <thead>
                        <tr><th class="w15"></th><th class="w20"></th>
                            <th class="w15"></th><th class="w15"></th>
                            <th class="w15"></th><th class="w25"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>N&deg; Nota Cobranza </td><td> <label id="lblNotaCobranzaDNC_Fac" class="txtLabel clDatNotaCobranza" /></td>
                            <td>Total</td><td> <label id="lblTotalDNC_Fac" class="txtLabel clDatNotaCobranza"/></td>                            
                            <td>Fecha Emision </td><td class="tdIzq"> <label id="lblFechaEmisionDNC_Fac" class="txtLabel lblBold clDatNotaCobranza"/></td>
                        </tr>
                        <tr>
                            <td >Cliente </td>
                            <td colspan="3">
                                <label id="lblClienteDNC_Fac" class="txtLabel clDatNotaCobranza" />
                            </td>
                            <td>Suministro </td><td> <label id="lblNumInscripcionDNC_Fac" class="txtLabel clDatNotaCobranza"/></td>                            
                        </tr>
                        <tr>
                            <td>Direcci&oacute;n cliente</td>
                            <td colspan="3">
                                <label  id="lblDireccionDNC_Fac" class="txtLabel clDatNotaCobranza" />
                            </td>
                        </tr>
                        <tr>
                            <td>Servicio solicitado</td>
                            <td colspan="3">
                                <label  id="lblServicioSolicitadoDNC_Fac" class="txtLabel clDatNotaCobranza" />
                            </td>                            
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>
<input type="hidden" id="hddFlagSolicitudDevolucionPago" name="hddFlagSolicitudDevolucionPago" />
<div id="dialog-ConfirmarDevolucionNotaCobranzaDNC_Fac"></div>
<script type="text/javascript">
    $(document).ready(function() {        
        inicializar_fac_devolucionNotaCobranza();    
    });
</script>