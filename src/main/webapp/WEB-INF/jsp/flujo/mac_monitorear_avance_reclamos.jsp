<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<div id="divPadreMAR_Mac" class="toggler" >
    <div id="effect" class="ui-widget-content ui-corner-all">
        <p class="titulo1 ui-widget-header ui-corner-all" id="tituloCabeceraMAR_Mac">DOCUMENTOS DE RECLAMOS EN EL &Aacute;REA DE ${area.descripcion}</p>
        <div>
            <table>
                <tr class="tdCent">
                    <td colspan="8">
                        <input type="radio" name="rdosReclamoMAR_Mac" id="rdoProblemaMAR_Mac" checked="checked"/>
                        <label for="rdoProblemaMAR_Mac">PROBLEMA</label>
                        <input type="radio" name="rdosReclamoMAR_Mac" id="rdoReclamoMAR_Mac" />
                        <label for="rdoReclamoMAR_Mac">RECLAMO</label>
                        <input type="radio" name="rdosReclamoMAR_Mac" id="rdoReconsideracionMAR_Mac" />
                        <label for="rdoReconsideracionMAR_Mac">RECONSIDERACI&Oacute;N</label>
                        <input type="radio" name="rdosReclamoMAR_Mac" id="rdoApelacionMAR_Mac" />
                        <label for="rdoApelacionMAR_Mac">APELACI&Oacute;N</label>
                        &emsp;&emsp;&emsp;DOCUMENTO
                        <input id="txtNumMAR_Mac" type="text" maxlength="13" size="15" class="tdCent" onkeydown="return permiteOnkeyDown(event, 'num');" placeholder="B&Uacute;SQ.AVANZ.F3"/>
                        <button type="button" id="btnBuscarMAR_Mac" >BUSCAR</button>
                    </td>
                </tr>
                <tr>
                    <td class="tdCent">(*) PROVINCIA</td>
                    <td class="tdCent">(*) DISTRITO</td>
                    <td class="tdCent">DESDE</td>
                    <td class="tdCent">HASTA</td>
                    <td class="tdCent" id="idEstadoProblema">ESTADO</td>
                    <td colspan="3"><input type="checkbox" id="chkBuscarTodasAreasMAR_MAc" name="chkBuscarTodasAreasMAR_MAc"/><label for="chkBuscarTodasAreasMAR_MAc"> TODAS LAS &Aacute;REAS</label></td>
                </tr>
                <tr>
                    <td>
                        <input type="text"  id="txtIdProvincia_MAR_Mac" name="txtIdProvincia_MAR_Mac" size="1" class="tdCent"/>
                        <input type="text"  id="txtDescProvincia_MAR_Mac" name="txtDescProvincia_MAR_Mac" size="11" readonly />
                    </td>
                    <td>
                        <input type="text"  id="txtIdDistrito_MAR_Mac" name="txtIdDistrito_MAR_Mac" size="1" class="tdCent"/>
                        <input type="text"  id="txtDescDistrito_MAR_Mac" name="txtDescDistrito_MAR_Mac" size="15" readonly />
                    </td>
                    <td>
                        <input type="text" id="txtFechaInicial_MAR_Mac" size="10">
                    </td>
                    <td>
                        <input type="text" id="txtFechaFinal_MAR_Mac" size="10">
                    </td>
                    <td colspan="3" id="idEstadoProblema2">         
                        <input type="text"  id="txtIdEstadoAtencionProb_Mar_Mac" name="txtIdEstadoAtencionProb_Mar_Mac" size="1" class="tdCent"/>                                
                        <input type="text"  id="txtDescEstadoAtencionProb_Mar_Mac" name="txtDescEstadoAtencionProb_Mar_Mac" size="15" readonly /> 
                    </td>
                    <td>
                        <button type="button" id="btnBuscarTodosMAR_Mac" >BUSCAR DOCUMENTOS</button>
                    </td>
                </tr>
            </table>
        </div>
        <br/>
        <hr/>
        <div id="mensajeMAR_Mac" class="mensaje">
            <span class="lbinfo">SELECCIONE UN TIPO DE DOCUMENTO E INGRESE SU C&Oacute;DIGO PARA BUSCAR O INGRESE PAR&Aacute;METROS DE B&uacute;SQUEDA</span>            
        </div>
        <hr/>
        <br>
        <table id="listDocsPen_Mac">            
        </table>
        <div id="plistDocsPen_Mac" align="left">
        </div>
        <br>
        <table>
            <tr>
                <td class="tdDer"><button type="button" id="btnImprimirMAR_Mac">Generar Reporte</button> <input type="checkbox" id="chkExcelMAR_Mac" name="chkExcelMAR_Mac" value="0" class="tdMid"/> <label for="chkExcelMAR_Mac" class="tdMid">Exportar en excel</label> </td>
            </tr>
        </table>
        <input type="hidden" id="txtHFlujoMAR_Mac" name="txtHFlujoMAR_Mac" value="${flowExecutionUrl}"/>
        <input type="hidden" id="txtHIdAreaMAR_Mac" name="txtHIdAreaMAR_Mac" value="${idArea}"/>                        
        <input type="hidden" id="txtHNumDocMAR_Mac" name="txtHNumDocMAR_Mac" value="${numDoc}"/>
        <input type="hidden" id="txtHTipDocMAR_Mac" name="txtHTipDocMAR_Mac" value="${tipDoc}"/>
        <input type="hidden" id="txtHTodosMAR_Mac" name="txtHTodosMAR_Mac" value="${todos}"/>

        <input type="hidden" id="txtHIdProvinciaMAR_Mac" name="txtHIdProvinciaMAR_Mac" value="${idProvincia}"/>
        <input type="hidden" id="txtHdescProvinciaMAR_Mac" name="txtHdescProvinciaMAR_Mac" value="${descProvincia}"/>
        <input type="hidden" id="txtHIdDistritoMAR_Mac" name="txtHIdDistritoMAR_Mac" value="${idDistrito}"/>
        <input type="hidden" id="txtHdescDistritoMAR_Mac" name="txtHdescDistritoMAR_Mac" value="${descDistrito}"/>
        <input type="hidden" id="txtHfechaInicialMAR_Mac" name="txtHfechaInicialMAR_Mac" value="${fechaInicial}"/>
        <input type="hidden" id="txtHfechaFinalMAR_Mac" name="txtHfechaFinalMAR_Mac" value="${fechaFinal}"/>

    </div>
</div>
<script type="text/javascript">
    var listaProvincias =${listaProvincias};
    var listaEstadoProblema =${listaEstadoProblema};
    var usuarioProvincia = ${usuarioProvincia};
    var usuarioDistrito = ${usuarioDistrito};

    $(document).ready(function () {
        inicializar_mac_monitorear_avance_reclamos(${idArea});
    });
</script>