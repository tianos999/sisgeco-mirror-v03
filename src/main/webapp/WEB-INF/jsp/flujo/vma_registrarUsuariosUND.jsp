<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<div id="divPadreMED_CL" class="toggler">
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all">REGISTRO DE USUARIOS UND</p>
        <hr />
        <div id="mensajeRU_VMA" class="mensaje">
            <span class="lbinfo">SELECCIÓN DE USUARIOS UND</span>
        </div>
        <hr>
        <br>
        <div>
            <div style="width: 50%" class="tdIzq tdMid">
                <input type="radio" name="miRadioTipoBusquedaRU_VMA" checked id="rbtRadioParametrosRU_VMA" value="2"/>
                <label for="rbtRadioParametrosRU_VMA"> B&Uacute;SQUEDA GENERAL</label>
                <input type="radio" name="miRadioTipoBusquedaRU_VMA" id="rbtRadioSuministroRU_VMA" value="1"/> 
                <label for="rbtRadioSuministroRU_VMA"> B&Uacute;SQUEDA POR SUMINISTRO</label>
            </div>
        </div>
        <div id="divTipoBusquedaGeneralRU_VMA">
            <table width="80%" align="center" cellspacing="6">
                <tbody>                                                          
                    <tr>
                        <td class="tdCent">
                            (*) PROVINCIA <br>
                            <input type="text" name="txtIdProvinciaRU_VMA" id="txtIdProvinciaRU_VMA" maxlength="2" size="2" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="1" />
                            <input type="text" name="txtDescProvinciaRU_VMA" id="txtDescProvinciaRU_VMA" maxlength="15" size="15" class="txtBusquedadGeneral textUpper" readonly />
                        </td>
                        <td class="tdCent">
                            (*) DISTRITO <br>
                            <input type="text" name="txtIdDistritoRU_VMA" id="txtIdDistritoRU_VMA" maxlength="2" size="2" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="2"/>
                            <input type="text" name="txtDescDistritoRU_VMA" id="txtDescDistritoRU_VMA" maxlength="15" size="15" class="textUpper txtBusquedadGeneral" readonly/>
                        </td>
                        <td rowspan="2">
                            <button type="button" name="btn_BuscarGeneralRU_VMA" id="btn_BuscarGeneralRU_VMA" align="right"  tabindex="5">BUSCAR</button>  
                        </td>
                    </tr>
                    <tr>
                        <td colspan="2" class="tdCent">
                            (*) CIIU (CLASIFICACI&Oacute;N INDUSTRIAL INTERN. UNIFORME)<br>
                            <input type="text" name="txtIdCIIURU_VMA" id="txtIdCIIURU_VMA" maxlength="5" size="3" class="tdCent txtBusquedadGeneral" onkeydown="return permiteOnkeyDown(event, 'num_car')" tabindex="4" />
                            <input type="text" name="txtDescCIIURU_VMA" id="txtDescCIIURU_VMA" maxlength="15" size="40" class="textUpper txtBusquedadGeneral" readonly/>
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>
        <div id="divTipoBusquedaSuministroRU_VMA">
            <table width="60%" align="center">
                <tbody>                                                          
                    <tr>
                        <td>
                            (*) N&Uacute;M. INSCRIPCI&Oacute;N <input type="text" name="txtNumInscripcionRU_VMA" id="txtNumInscripcionRU_VMA" maxlength="8" size="15" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num')" tabindex="1" />
                        </td>     
                        <td>
                            <button type="button" name="btn_BuscarPorSuministroRU_VMA" id="btn_BuscarPorSuministroRU_VMA" align="right"  tabindex="5">BUSCAR</button>  
                        </td>
                    </tr>
                </tbody>
            </table>    
        </div>



        <div>
            <table id="tblRegistrarUsuariosUndRU_VMA"></table>
            <div id="pTbRegistrarUsuariosUndRU_VMA"></div>
        </div>
        <div>
            <br>
            <button type="button" id="btnRegistrarUsuariosUndRU_VMA" name="btnRegistrarUsuariosUndRU_VMA">GUARDAR</button>
            <button type="button" id="btnNuevoRU_VMA" name="btnNuevoRU_VMA">NUEVO</button>           
        </div>
        <br>  
        <br/>
        <br/>
    </div>




    <input type="hidden" id="txtHFlujoRU_VMA" name="txtHFlujoRU_VMA" value="<c:out value="${flowExecutionUrl}"></c:out>"/>
    </div>

    <div id="dialog-ConfirmarRegistrarUsuarioUndRU_VMA">
    </div>

    <script type="text/javascript">

        $(document).ready(function () {
            inicializar_vma_RegistrarUsuarioUND(${listaProvinciasUsuario},${usuarioProvincia}, ${usuarioDistrito},${listaCIIU});
        });
        var fechaActual = '${fechaActual.getFecha()}';
</script>
