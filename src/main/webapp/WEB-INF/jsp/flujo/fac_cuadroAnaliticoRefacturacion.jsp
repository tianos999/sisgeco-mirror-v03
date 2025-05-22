<%@page contentType="text/html" pageEncoding="windows-1252"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="fac_cuadroAnaliticoRefacturacion">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">                            
            <p class="titulo1 ui-widget-header ui-corner-all" id="tituloPrincipalRS_Fac">CUADRO ANAL&Iacute;TICO DE REFACTURACI&Oacute;N</p>
            <hr>
            <div  id="mensajeCAR_Fac" class="lbinfo mensaje tdMid"> COMPLETAR DATOS OBLIGATORIOS </div>
            <hr>
            <br/>
            <div>
                BUSCAR POR&nbsp;&nbsp;&nbsp; 
                <input type="radio" id="chkPorNumReclamoCAR_Fac" name="chkTipoBusquedaCAR_Fac" checked /><label for="chkPorNumReclamoCAR_Fac" > RECLAMO</label>
                &nbsp;&nbsp;&nbsp;&nbsp; <input type="radio" id="chkPorRecibosCAR_Fac" name="chkTipoBusquedaCAR_Fac" /><label for="chkPorRecibosCAR_Fac"> RECIBOS</label>
            </div>
            <br/>
            <div id="divPorNumReclamoCAR_Fac">
                Reclamo N° &nbsp;&nbsp;<input type="text" id="txtNumReclamoCAR_Fac" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" />
                <button id="btnBuscarRecibosByReclamoCAR_Fac" type="button">BUSCAR RECIBOS</button>
                <br/>
                <br/>
                <br/>
            </div>
            <div id="divPorRecibosCAR_Fac">
                <table align="center" class="w40">    
                    <thead>
                        <tr>
                            <th class="w20">MES</th><th class="w30">A&Ntilde;O</th><th class="w25">SUMINISTRO</th><th class="w20"></th> 
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td class="tdCent"><input id="txtMesCAR_Fac" type="text" size="3" maxlength="2" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                            <td class="tdCent"><input id="txtAnioCAR_Fac" type="text" size="6" maxlength="4" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" /></td>
                    <input type="hidden" id="txtPeriodoCAR_Fac"/>
                    <td class="tdCent"><input id="txtSuministroCAR_Fac" type="text" size="15" maxlength="10" class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="F3 B&Uacute;SQ. AVANZ." /></td>
                    <td class="tdCent"><button id="btnAgregarReciboCAR_Fac" type="button">AGREGAR</button></td>
                    </tr>
                    </tbody>
                </table> 
                <br/>
            </div>
            <div id="tablaCAR_Fac" class="w95"></div>
            <br/>
            <br/>
            <button type="button" id="btnLimpiarCamposCAR_Fac" name="btnLimpiarCamposCAR_Fac">LIMPIAR</button>
            <button type="button" id="btnVerCuadroAnaliticoCAR_Fac" name="btnVerCuadroAnaliticoCAR_Fac">VER CUADRO ANAL&Iacute;TICO</button>
            <input type="checkbox" id="chkExcelCAR_Fac" name="chkExcelCAR_Fac" value="0" class="tdMid"/> <label for="chkExcelCAR_Fac" class="tdMid">Exportar en excel</label>

        </div>
    </div>
</div>
<div id="dialog-ConfirmaNuevoCAR_Fac"></div>
<script type="text/javascript">
    $(document).ready(function () {
        inicializar_cuadro_analitico_refacturacion_CAR_Fac(${listaMes},${listaAnio});
    });
</script>