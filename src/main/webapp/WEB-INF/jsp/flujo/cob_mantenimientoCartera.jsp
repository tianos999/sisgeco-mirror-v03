<%-- 
    Document   : mac_mantenimiento_cartera
    Created on : 30/10/2012, 12:28:14 PM
    Author     : test
--%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN" "http://www.w3.org/TR/REC-html40/loose.dtd">
<div id="div_Mant_Tabla_Cartera">
    <div class="toggler" >
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">MANTENIMIENTO DE CARTERA</p>
            <hr/><div class="mensaje" id="mensajeManCar_Cob"><span class="lbinfo">SELECCIONE LA CARTERA</span></div><hr />
            <table class="w100" align="center" >
                <tr>
                    <td align="center">
                        <input type="hidden" name="id_flujo_Mant_Cartera" id="id_flujo_Mant_Cartera" value="${flowExecutionUrl}" />

                        <table class="w85">                
                            <tr align="center">
                                <td><label for="txtIdClaseUU_Cob">(*)CARTERA</label></td>
                                <td ><input type="hidden" id="hddIdCartera_Cob" name="hddIdCartera_Cob" />
                                    <input type="text" id="txtIdCartera_Cob" name="txtIdCartera_Cob" class="tdCent"   style="width:20%" class="textUpper"  maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num_car')"/>
                                    <input type="text"  id="txtDescCartera_Cob" name="txtDescCartera_Cob"  style="width:60% " readonly />
<!--                                    <input type="text"  id="txtClaseCartera_Cob" name="txtClaseCartera_Cob"  style="width:60% " readonly />
                                    <input type="text"  id="txtTipoClaseUU_Cob" name="txtTipoClaseUU_Cob"  style="width:60% " readonly />-->
                                </td>
                                <!--                                <td ><button  type="button" id="btnEliminarAuxCarDet_Cob" name="btnEliminarAuxCarDet_Cob" >ELIMINAR</button></td>-->

                                <td><label for="txtIdClaseUU_Cob">(*)CLASE DE UNIDAD DE USO</label></td>
                                <td>
                                    <input type="text"  id="txtIdClaseUU_Cob" name="txtIdClaseUU_Cob"  maxlength="3" style="width:20% " class="tdCent"  readonly onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                    <input type="text"  id="txtDesClaseUU_Cob" name="txtDesClaseUU_Cob"  style="width:60% " readonly />
                                </td>

                                <td><label for="txtIdTipCartera_Cob">(*)TIPO DE CARTERA   </label></td>
                                <td>
                                    <input type="text"  id="txtIdTipCartera_Cob" name="txtIdTipCartera_Cob"  readonly maxlength="3" style="width:20% " class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                    <input type="text"  id="txtDesTipCartera_Cob" name="txtDesTipCartera_Cob" readonly  style="width:60% "  />
                                </td>
                            </tr>

                        </table>
                        <br/>
                        <table class="w100 tdCent" id="tablaCartera_Cob">
                            <thead>
                                <tr>
                                    <th>idCorrCarteraDetalleAux</th><!--idCorrCarteraDetalleAux-->
                                    <th>idCorrCarteraDetalle</th><!--idCorrCarteraDetalle-->
                                    <th>idCorrCartera</th>
                                    <th>idCorrCategoria</th>
                                    <th>nroRecibosDeuda</th>
                                    <th>cuotaInicialMinima</th>
                                    <th>numeroCuotasMaximo</th>
                                </tr>
                            <thead>
                        </table>                        
                        <br/>
                        <button  type="button" id="btnNuevoCarDet1_Cob" name="btnNuevoCarDet1_Cob" disabled>NUEVO DETALLE</button>

                        <div id="divManCar_Cob">
                            <p class="titulo1 ui-widget-header ui-corner-all">DETALLE DE CARTERA</p>
                            <hr/><div class="mensaje" id="mensajeManCarDet_Cob"><span class="lbinfo"></span></div><hr />
                            <br>
                            <table class="w60">                
                                <tr>
                                    <td >(*)ID CARTERA</td>
                                    <td ><input type="text" id="txtIdCarteraAux_Cob" name="txtIdCarteraAux_Cob" class="txtLabel" style="width:50%" class="textUpper" disabled/></td>
                                </tr>
                                <tr>
                                    <td >(*)ID CARTERA DETALLE</td>
                                    <td ><input type="text" id="txtIdCarteraDetalle_Cob" name="txtIdCarteraDetalle_Cob" class="tdCent" style="width:20%" class="textUpper" readonly maxlength="3" onkeydown="return permiteOnkeyDown(event, 'num')"/></td>
                                </tr>
                                <tr>
                                    <td><label for="txtIdCategoria_Cob">(*)ID CATEGOR&Iacute;A</label></td>
                                    <td>
                                        <input type="text"  id="txtIdCategoria_Cob" name="txtIdCategoria_Cob"  maxlength="3" style="width:20% " class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num_car')" />
                                        <input type="text"  id="txtDesCategoria_Cob" name="txtDesCategoria_Cob"  style="width:50% " readonly />
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)N&deg; DE RECIBOS DEUDA</td>
                                    <td>
                                        <input type="text"  id="txtNumRecDeu_Cob" name="txtNumRecDeu_Cob"  maxlength="3" style="width:20% " class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)CUOTA INICIAL M&Iacute;NIMA</td>
                                    <td>
                                        <input type="text"  id="txtCuoIniMin_Cob" name="txtCuoIniMin_Cob"  maxlength="5" style="width:20% " class="tdCent"  />
                                    </td>
                                </tr>
                                <tr>
                                    <td>(*)N&deg; DE CUOTAS M&Aacute;XIMO</td>
                                    <td>
                                        <input type="text"  id="txtNumCuoMax_Cob" name="txtNumCuoMax_Cob"  maxlength="3" style="width:20% " class="tdCent"  onkeydown="return permiteOnkeyDown(event, 'num')" />
                                    </td>
                                </tr>
                                <tr><td><br/></td></tr>
                                <tr>
                                    <td class="tdCent" colspan="2">
                                        <button  type="button" id="btnNuevoCarDet2_Cob" name="btnNuevoCarDet2_Cob">NUEVO</button>
                                        <button  type="button" id="btnGuardarCarDet_Cob" name="btnGuardarCarDet_Cob">GUARDAR</button>
                                        <button  type="button" id="btnEliminarCarDet_Cob" name="btnEliminarCarDet_Cob" >ELIMINAR</button>
                                    </td>
                                </tr>
                            </table>
                        </div>

                        <div class="w100 tdIzq" id="ptablaCartera_Cob"></div>
                    </td>
                </tr>
                <tr>
                <br/>
                </tr>
                <!--<tr>
                    <td  class="w80 tdCent">
                        <button type="button" class="tdCent" id="btnNuevaCartera_Cob" name="btnNuevaCartera_Cob" >NUEVA CARTERA</button>
                    </td>
                </tr>-->
            </table>
            <br/>
        </div>
    </div>
</div>
<div id="dialog-eliminarCarteraDetalle">
</div>
<div id="dialog-guardarCarteraDetalle">
</div>
<script type="text/javascript">
    inicializar_cob_mantenimientoCartera(JSON.parse('${listaCartera}'),JSON.parse('${listaClaseUU}'),JSON.parse('${listaTipoCartera}'),${listaCategorias});
    $(document).ready(function() {
        after_ready_cob_mantenimientoCartera();
    });
</script>