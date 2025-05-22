<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<div id="divPadreMantInspIE_Mac">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">REGISTRAR INSPECCI&Oacute;N INTERNA/EXTERNA DE RECLAMO</p>
            <div>
                    <!--<input type="radio" id="rdBusquedaXNumReclamoMIIE_Mac" checked="" name="rdTipoBusquedaMIIE_Mac" />-->
                    <label for="rdBusquedaXNumReclamoMIIE_Mac">  RECLAMO</label>                            
<!--                    <input type="radio" id="rdBusquedaXNumReconsideracionMIIE_Mac" name="rdTipoBusquedaMIIE_Mac" />
                    <label for="rdBusquedaXNumReconsideracionMIIE_Mac">RECURSO DE RECONSIDERACI&Oacute;N</label>-->
                    &nbsp;&nbsp;&nbsp;&nbsp;
                    <input type="text" id="txtNroDocumentoMIIE_Mac" maxlength="8" class="tdCent" onkeydown="return permiteOnkeyDown(event,'num');" size="25" placeholder="B&Uacute;SQ. AVANZ. F3"/>
                    &nbsp;&nbsp;<button type="button" id="btnBuscarMIIE_Mac">BUSCAR</button>
            </div>
            <br/>
            <hr/>
            <div id="msjMIIE_Mac" class="mensaje">
                <span class="lbinfo">SELECCIONE UN TIPO DE DOCUMENTO E INGRESE SU C&Oacute;DIGO PARA BUSCAR</span>
            </div>
            <hr/>
            <br/>
            <div id="tabInspMIIE_Mac">
                <ul>
                    <li><a id="t_tabInspInternaMIIE_Mac" href="#tabInspInternaMIIE_Mac">ACTA INSPECCI&Oacute;N INTERNA</a> </li>
                    <li><a id="t_tabInspExternaMIIE_Mac" href="#tabInspExternaMIIE_Mac">ACTA INSPECCI&Oacute;N EXTERNA</a></li>
                </ul>
                
                <div id="tabInspInternaMIIE_Mac">
                    <c:import url="mac_mantenimientoActaInpeccionInterna.jsp"></c:import>
                </div>
                <div id="tabInspExternaMIIE_Mac">
                    <c:import url="mac_mantenimientoActaInpeccionExterna.jsp"></c:import>
                </div>
            </div>
            <div>
                <table class="w100">
                    <tr class="tdCent">
                        <td>
                            <button type="button" id="btnGuardarMIIE_Mac" disabled="">GUARDAR</button>
                        </td>
                    </tr>
                </table>
            </div>

        </div>        
    </div>
</div>
<div id="dialog-ConfirmaGuardarMIIE_Mac" title="MENSAJE DE CONFIRMACI&Oacute;N">
</div>
<input type="hidden" id="hddNroDocumentoMIIE_Mac" />
<input type="hidden" id="hddTipoBusquedaMIIE_Mac" />
<input type="hidden" id="hidFechaHoraInicioAtencionMIIE_Mac">
<datalist id="datalistManzanasMuniMIIE_Mac">
        
</datalist>
<script type="text/javascript">    
    inicializaMIIE_Mac("${fechaActual.getFecha()}",${listaProvincias},${usuarioProvincia},${usuarioDistrito}, ${listaTipoFugaCajaMedidor}, ${listaEstadoSuministroInspeccion}, ${listaTipoAbastecimientoInspeccion},${listaPersonaPresenteTipo}, ${listaTipoEstadoInstalacion},${listaTipoInstalacion},${listaUbicacionMedidor},${listaDiametroMedidor},${listaManzanaMunicipal});
</script>
