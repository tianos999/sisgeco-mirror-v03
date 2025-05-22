<%-- 
    Document   : facelec_generarAchivosRecibosServicioPublicoSunat
    Created on : 23-ene-2020, 15:18:17
    Author     : Angel Andres Gutierrez Palacios
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@taglib prefix="form" uri="http://www.springframework.org/tags/form"%>
<div id="generarArchivosReciboServicioPublicoSunatPadre">
    <div class="toggler">
        <div id="effect" class="ui-widget-content ui-corner-all">
            <p class="titulo1 ui-widget-header ui-corner-all">GENERAR ARCHIVOS DE RECIBOS DE SERVICIO PÚBLICO SUNAT</p>    
            <hr/>
            <div id="msjErrorGARSPSUNAT_FACELEC" class="h15px"></div>
            <hr/>
            <div>
                <table class="w100" cellspacing="7">
                    <thead>
                        <tr>
                            <th width="15%"></th>
                            <th width="25%"></th>
                            <th width="15%"></th>
                            <th width="25%"></th>
                            <th width="15%"></th>
                            <th width="25%"></th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>TIPO DE ENV&Iacute;O</td>
                            <td>
                                <select id="select_TipoEnvioGARSPSUNAT_FACELEC">
                                    <option value="1">ENV&Iacute;O DE COMPROBANTES</option>
                                    <option value="2">COMUNICACI&Oacute;N DE BAJA</option>
                                </select>
                            </td>
                            <td>TIPO DE COMPROBANTE</td>
                            <td>
                                <select id="select_TipoComprobanteGARSPSUNAT_FACELEC" onchange="seleccionar_TipoComprobanteGARSPSUNAT_FACELEC();">
                                    <option value="1">RECIBOS DE PENSIONES</option>
                                    <option value="2">RECIBOS COLATERALES</option>
                                    <option value="3">NOTAS</option>
                                    <option value="4">NOTAS NO ELECTR&Oacute;NICAS</option>
                                </select>
                            </td>
                            <td class="filtrosTipoBusquedaGARSPSUNAT_FACELEC">TIPO DE B&Uacute;SQUEDA</td>
                            <td class="filtrosTipoBusquedaGARSPSUNAT_FACELEC">
                                <select id="select_TipoBusquedaGARSPSUNAT_FACELEC" onchange="seleccionar_TipoBusquedaGARSPSUNAT_FACELEC();">
                                    <option value="1">POR PERIODO</option>
                                    <option value="2">POR FECHA DE EMISIÓN</option>
                                </select>
                            </td>
                        </tr>
                        <tr class="filtrosFechaEmisionGARSPSUNAT_FACELEC">
                            <td>(*) FECHA EMISIÓN</td>
                            <td>
                                <input id="txt_FechaEmisionGARSPSUNAT_FACELEC" type="text" readonly="" />
                            </td>
                        </tr>
                        <tr class="filtrosFechaGARSPSUNAT_FACELEC">
                            <td>(*) FECHA INICIO</td>
                            <td>
                                <input id="txt_FechaInicioGARSPSUNAT_FACELEC" type="text" readonly="" />
                            </td>
                        </tr>
                        <tr class="filtrosPeriodoGARSPSUNAT_FACELEC">
                            <td>(*) MES</td>
                            <td>
                                <input type="text" id="txt_id_mes_GARSPSUNAT_FACELEC" name="txt_id_mes_GARSPSUNAT_FACELEC" size="5" class="textUpper tdCent" />
                                <input type="text" id="txt_desc_mes_GARSPSUNAT_FACELEC" name="txt_desc_mes_GARSPSUNAT_FACELEC"  class="w50 textUpper " readonly/>  
                            </td>
                            <td>(*) AÑO</td>
                            <td>
                                <input type="text" id="txt_id_anio_GARSPSUNAT_FACELEC" name="txt_id_anio_GARSPSUNAT_FACELEC" size="5" class="textUpper tdCent" />
                                <input type="text" id="txt_desc_anio_GARSPSUNAT_FACELEC" name="txt_desc_anio_GARSPSUNAT_FACELEC" class="w50 textUpper " readonly/>                                        
                            </td>
                        </tr>
                    </tbody>                    
                </table>                
            </div>
            <div>
                <table class="w100" cellspacing="7">
                    <tbody>
                        <tr>
                            <td class="tdDer w25">

                            </td>
                            <td class="tdDer w25">

                            </td>
                            <td class="tdDer w25">
                                <button id="btnGenerarGARSPSUNAT_FACELEC">GENERAR ARCHIVOS</button>
                            </td>
                            <td class="tdDer">
                                <button id="btnDescargarGARSPSUNAT_FACELEC">DESCARGAR ARCHIVOS</button>
                            </td>
                        </tr>
                    </tbody>                    
                </table>  
            </div>
        </div>
    </div>
</div>
<script type="text/javascript">
    $(document).ready(function () {
        after_ready_facelec_generarAchivosRecibosServicioPublicoSunat(${listaAnio},${listaMes});
    });
    inicializar_facelec_generarAchivosRecibosServicioPublicoSunat();
</script>