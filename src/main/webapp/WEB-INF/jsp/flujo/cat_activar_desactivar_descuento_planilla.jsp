<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divAActivaDesactivaDescuentoPlanillaACDP_Cat">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">ACTIVAR/DESACTIVAR DESCUENTO EN PLANILLA</p>        
            <div class="tdCent">
                <table class="tdCent w90">
                    <tr>

                        <td colspan="2">
                            <input type="radio" name="miRadioRecFac" value="0"  checked id="rbtNumInscripcionACDP_Cat" /><label for="rbtNumInscripcionACDP_Cat">POR SUMINISTRO</label>
                        </td>

                        <td colspan="2">
                            <input type="radio" name="miRadioRecFac" value="0"  id="rbtDniClienteACDP_Cat" /><label for="rbtDniClienteACDP_Cat">POR DNI DEL TRABAJADOR</label>
                        </td>                      

                        <td colspan="2">
                            <input type="radio" name="miRadioRecFac" value="0"  id="rbtNombreClienteACDP_Cat" /><label for="rbtNombreClienteACDP_Cat">POR NOMBRE DEL TRABAJADOR</label>
                        </td>                      
                    </tr>
                    <tr>
                        <td align="right">
                            (*)SUMINISTRO
                        </td>
                        <td>
                            <input type="text" id="txtNumInscripcionACDP_Cat" name="txtNumInscripcionACDP_Cat" size="15" maxlength="18"  class=" tdCent" tabindex="1" onkeydown="return permiteOnkeyDown(event,'num')" placeholder="B&Uacute;SQ. AVANZ. F3"/>                            
                        </td>

                        <td align="right">
                            (*)DNI         
                        </td>
                        <td>
                            <input type="text" id="txtDNIACDP_Cat" name="txtDNIACDP_Cat" size="12" maxlength="8"  class="tdCent" tabindex="2" onkeydown="return permiteOnkeyDown(event,'num')"/>                            
                        </td>

                        <td align="right">
                            (*)NOMBRE         
                        </td>
                        <td>
                            <input type="text" id="txtNOMBREACDP_Cat" name="txtNOMBREACDP_Cat" size="30"   class="tdCent textUpper" tabindex="3" />                            
                        </td>
                        <td>
                            <button type="button" id="btnBuscarSuministroTrabajadorACDP_Cat" name="btnBuscarSuministroTrabajadorACDP_Cat"  title="BUSQUE SUMINISTRO Y TRABAJADOR">BUSCAR</button>
                        </td> 

                    </tr>                    
                </table>
                <br/>
            </div>
            <hr/>        
            <div id="mensajeACDP_Cat" class="mensaje">
                <span class="lbinfo">INGRESE SUMINISTRO &Oacute; DNI DEL TRABAJADOR</span>
            </div>            
            <hr/> 
            <br/>
            <br/>            
            <div id="id_tabla_SuministroActivaDesactivaDescuentoPlanillaACDP_Cat" >

            </div>            
            <br/>
            <br/>
            <!--            <div align="right">
                            <button id="btnActivarDescuentoPlanillaACDP_Cat" >ACTIVAR</button>&nbsp;&nbsp;
                            <button id="btnDesactivarDescuentoPlanillaACDP_Cat" >DESACTIVAR</button>
                        </div>-->
            <div id="div_buscarTrabajadorAsignar">
                <table class="tdIzq w50 h80px" >
                    <tr><td colspan="3">
                            <span class="lbinfo">DESCUENTO EN PLANILLA ASOCIADO A:</span>
                        </td>
                    </tr>
                    <tr>
                        <td width="20%">(*) DNI TRABAJADOR</td>
                        <td width="30%" colspan="2">                               
                            <input type="text" id="txtDniTrabajadorACDP_Cat" size="15" maxlength="8" onkeydown="return permiteOnkeyDown(event, 'num')" class="tdCent"  >                            
                            <button type="button" id="btnBuscarTrabajadorACDP_Cat">Buscar</button> 
                        </td>                     
                    </tr>
                    <tr>
                        <td width="20%">(*) NOMBRE TRABAJADOR</td>
                        <td colspan="2" width="30%">
                            <label id="txtNombresTrabajadorACDP_Cat" class="txtLabel"></label>
                        </td>
                    </tr>
                    <tr>
                        <td width="20%">(*) SUMINISTRO</td>
                        <td colspan="2" width="30%">
                            <label id="txtNumInscripcionTrabajadorACDP_Cat" class="txtLabel"></label>
                        </td>
                    </tr>
                    <tr>
                        <td colspan="3" class="tdCent"> 
                            <button id="btnActivarDescuentoPlanillaACDP_Cat" >ACTIVAR DESCUENTO</button>&nbsp;&nbsp;
                            <button id="btnDesactivarDescuentoPlanillaACDP_Cat" >DESACTIVAR DESCUENTO</button>
                        </td>
                    </tr>
                </table>
            </div>
            <input type="hidden" id="idFlujoACDP_Cat" value="${flowExecutionUrl}">
            <input type="hidden" id="txtIdProvinciaUsuarioACDP_Cat" name="txtIdProvinciaUsuarioACDP_Cat" value="${usuarioProvincia}"/>
            <input type="hidden" id="txtIdDistritoUsuarioACDP_Cat" name="txtIdDistritoUsuarioACDP_Cat" value="${usuarioDistrito}"/>
        </div>
    </div>
    <div id="dialog_confirmaActivacion_Descuento_Planilla">

    </div>
    <div id="dialog_confirmaDesactivacion_Descuento_Planilla">

    </div>
</div>
<script type="text/javascript">
    inicializa_cat_activar_desactivar_descuento_planilla();
    $(document).ready(function(){
        after_ready_cat_activar_desactivar_descuento_planilla();
    });
</script>