
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<div id="divPadreASM_Cal">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">AGREGAR SUMINISTRO A MUESTREO</p>
            <div class="tdCent h30px">
                SUMINISTRO&nbsp;
                <input type="text" id="txtNumInscripcionASM_Cal" name="txtNumInscripcionASM_Cal" onkeydown="return permiteOnkeyDown(event, 'num')" size="25" class="tdCent" maxlength="15" placeholder="BUSQ. AVANZ. F3" />
                &nbsp;
                <button type="button" id="btnBuscarASM_Cal" name="btnBuscarASM_Cal" >BUSCAR</button>
                <br/>
            </div>
            <hr/>
            <div id="mensajeASM_Cal" class="mensaje">
                <span class="lbinfo">INGRESE N° INSCRIPCION</span>
            </div>
            <hr/> 
            <div>
                <table class="w95" cellspacing="3" id="tablaDatosASM_Cal">
                    <thead>
                        <tr>
                            <th class="w20"></th>
                            <th class="w30"></th>
                            <th class="w15"></th>
                            <th class="w35"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td><strong>PROVINCIA: </strong></td>
                            <td>
                                <input  type="text" class="txtLabel" id="txtProvinciaASM_Cal" name="txtProvinciaASM_Cal" disabled />
                            </td>
                            <td><strong>DISTRITO:</strong></td>
                            <td>
                                <input  type="text" class="txtLabel" id="txtDistritoASM_Cal" name="txtDistritoASM_Cal" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td><strong>CLIENTE: </strong></td>
                            <td colspan="3">
                                <input  type="text" class="txtLabel" id="txtNombreClienteASM_Cal" name="txtNombreClienteASM_Cal" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td><strong>DIRECCI&Oacute;N DEL PREDIO: </strong></td>
                            <td colspan="3">
                                <input  type="text" class="txtLabel" id="txtDireccionPredioASM_Cal" name="txtNombreClienteASM_Cal" disabled/>
                            </td>
                        </tr>
                        <tr>
                            <td><strong>CATEGOR&Iacute;A: </strong></td>
                            <td colspan="3">
                                <input type="text" class="txtLabel" id="txtCategoriaASM_Cal" name="txtCategoriaASM_Cal" disabled />
                            </td>
                        </tr>
                        <tr>
                            <td><strong>C&Oacute;DIGO CATASTRAL: </strong></td>
                            <td>
                                <input  type="text" class="txtLabel" id="txtCodCatastralASM_Cal" name="txtCodCatastralASM_Cal" disabled />
                            </td>
                            <td><strong>ESTADO :</strong></td>
                            <td>
                                <input  type="text" class="txtLabel" id="txtHabilitadoASM_Cal" name="txtHabilitadoASM_Cal" disabled />
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
            <br/>
            <table>
                <tr><td><strong>(*) Fecha Inspecci&oacute;n</strong> <input type="text" id="txtFechaInspeccionASM_Cal"></td></tr>
            </table>            
            <br/>
            <div>
                <button id="btnNuevoASM_Cal">NUEVO</button>           
                <button id="btnGuardarASM_Cal">GUARDAR</button>           
                <button id="btnCerrarASM_Cal">CERRAR</button>           
            </div>
        </div>

    </div>   
    <input type="hidden" id="txtHFlujoASM_Cal" value="${flowExecutionUrl}"/>
    <div id="dialog-confirmarASM_Cal" title="MENSAJE DE CONFIRMACI&Oacute;N" class='textUpper'></div>
    <div id="dialog-cancelarASM_Cal"></div>
    <div id="dialog-confirmarNuevoASM_Cal"></div>
</div>
<script type="text/javascript">
    
    $(document).ready(function () {
        inicializar_cal_agregarSuministroMuestreoASM_Cal();
    });
</script>