<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">NOTIFICAR POTENCIALES UND</p>
        <hr />
        <div id="mensajeNPU_VMA" class="mensaje">
            <span class="lbinfo">SELECCIÓN DE POTENCIALES A NOTIFICAR</span>
        </div>
        <hr>
        <br>
        <div>
            <div style="width: 50%" class="tdIzq tdMid">
                <input type="radio" name="miRadioTipoBusquedaNPU_VMA" checked id="rbtRadioParametrosNPU_VMA" value="2"/>
                <label for="rbtRadioParametrosNPU_VMA"> B&Uacute;SQUEDA GENERAL</label>
                <input type="radio" name="miRadioTipoBusquedaNPU_VMA" id="rbtRadioSuministroNPU_VMA" value="1"/> 
                <label for="rbtRadioSuministroNPU_VMA"> B&Uacute;SQUEDA POR SUMINISTRO</label>
            </div>
        </div>
        <div id="divTipoBusquedaGeneralNPU_VMA">
            <table width="80%" align="center" cellspacing="6">
                <tbody>                                                          
                    <tr>
                        <td class="tdCent">
                            (*) PROVINCIA <br>
                            <input type="text" name="txtIdProvinciaNPU_VMA" id="txtIdProvinciaNPU_VMA" maxlength="2" size="2" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                            <input type="text" name="txtDescProvinciaNPU_VMA" id="txtDescProvinciaNPU_VMA" maxlength="15" size="15" class="txtBusquedadGeneral textUpper" readonly />
                        </td>
                        <td class="tdCent">
                            (*) DISTRITO <br>
                            <input type="text" name="txtIdDistritoNPU_VMA" id="txtIdDistritoNPU_VMA" maxlength="2" size="2" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                            <input type="text" name="txtDescDistritoNPU_VMA" id="txtDescDistritoNPU_VMA" maxlength="15" size="15" class="textUpper txtBusquedadGeneral" readonly/>
                        </td>
                        <td class="tdCent">
                            (*) CATEGOR&Iacute;A <br>
                            <input type="text" name="txtIdCategoriaNPU_VMA" id="txtIdCategoriaNPU_VMA" maxlength="2" size="2" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                            <input type="text" name="txtDescCategoriaNPU_VMA" id="txtDescCategoriaNPU_VMA"  class="tdCent txtBusquedadGeneral" size="15"  readonly />                                        
                        </td>
                        <td rowspan="2">
                            <button type="button" name="btn_BuscarGeneralNPU_VMA" id="btn_BuscarGeneralNPU_VMA" align="right"  tabindex="5">BUSCAR</button>  
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2" class="tdCent">
                            (*) CIIU (CLASIFICACI&Oacute;N INDUSTRIAL INTERN. UNIFORME)<br>
                            <input type="text" name="txtIdCIIUNPU_VMA" id="txtIdCIIUNPU_VMA" maxlength="5" size="3" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                            <input type="text" name="txtDescCIIUNPU_VMA" id="txtDescCIIUNPU_VMA" maxlength="15" size="40" class="textUpper txtBusquedadGeneral" readonly/>
                        </td>
                        <td class="tdCent">
                            (*) ESTADO <br>
                            <input type="text" name="txtIdEstadoUsuarioPotecialNPU_VMA" id="txtIdEstadoUsuarioPotecialNPU_VMA" maxlength="2" size="2" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')"  tabindex="3"/>
                            <input type="text" name="txtdescEstadoUsuarioPotecialNPU_VMA" id="txtdescEstadoUsuarioPotecialNPU_VMA"  class="tdCent txtBusquedadGeneral" size="15"  readonly />                                        
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>
        <div id="divTipoBusquedaSuministroNPU_VMA">
            <table width="60%" align="center">
                <tbody>                                                          
                    <tr>
                        <td>
                            (*) N&Uacute;M. INSCRIPCI&Oacute;N <input type="text" name="txtNumInscripcionNPU_VMA" id="txtNumInscripcionNPU_VMA" maxlength="8" size="15" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="1" />
                        </td>     
                        <td>
                            <button type="button" name="btn_BuscarPorSuministroNPU_VMA" id="btn_BuscarPorSuministroNPU_VMA" align="right"  tabindex="5">BUSCAR</button>  
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>



        <div>
            <table id="tblUsuariosNotificarPotencialesNPU_VMA"></table>
            <div id="pTblUsuariosNotificarPotencialesNPU_VMA"></div>
        </div>
        <br>  
        <br/>
        <br/>

        <div id="divTiponNotificarSuministroNPU_VMA">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR NOTIFICACION</p>
            <hr/><div class="mensaje" id="mensajeNotificadoNPU_VMA"><span class="lbinfo"></span></div><hr/>                       
            <br/>                    
            <table style="width: 60%">
                <thead>
                <th style="width: 10%"></th>
                <th style="width: 10%"></th>
                <th style="width: 5%"></th>
                <th style="width: 10%"></th>
                <th style="width: 20%"></th>

                </thead>
                <tr>
                    <td>Suministro :</td>
                    <td><label id="txtSuministroNPU_VMA" name="txtSuministroNPU_VMA" class="txtNotificar"></label></td>
                    <td></td>
                    <td>Titular :</td>
                    <td><label id="txtTitularNPU_VMA" name="txtTitularNPU_VMA" class="txtNotificar"></label></td>

                </tr>
                <tr>
                    <input type="hidden" id="txtIdCorrUsuarioPotencialNPU_VMA" class="tdCent txtNotificar" name="txtIdCorrUsuarioPotencialNPU_VMA" hidden="true">

                    <td>Fecha de Notificación(*)</td>
                    <td ><input type="text" id="txtFechaNotificacionNPU_VMA" class="w100 tdCent txtNotificar" name="txtFechaNotificacionNPU_VMAs" readonly="" ></td>
                    <td></td>
                    <td>Carta(*)</td>
                    <td><input type="text" id="txtCartaNPU_VMA" class="w100 txtNotificar" name="txtCartaNPU_VMA" ></td>
                </tr>
                <tr >
                    <td>Notificado por(*)</td>
                    <td colspan="4"><input type="text" id="txtNotificadoNPU_VMA" class="w100 txtNotificar" name="txtNotificadoNPU_VMA" ></td>

                </tr>
            </table>
            <br/>
            <div>
                <button type="button" id="btnNotificarPotencialesNPU_VMA" name="btnNotificarPotencialesNPU_VMA">GUARDAR</button>
                <button type="button" id="btnCancelarPotencialesNPU_VMA" name="btnCancelarPotencialesNPU_VMA">CANCELAR</button>           
            </div>

        </div>
    </div>




    <input type="hidden" id="txtHFlujoNPU_VMA" name="txtHFlujoNPU_VMA" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
    </div>

    <div id="dialog-ConfirmaNotificarPotencialesNPU_VMA">
    </div>

    <script type="text/javascript">

        $(document).ready(function () {
            inicializar_vma_notificarPotencialesUND(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito},${listaCategorias},${listaCIIU},${listaEstadoUsuariosPotencialesUND});
        });
        var fechaActual = '${fechaActual.getFecha()}';
</script>
