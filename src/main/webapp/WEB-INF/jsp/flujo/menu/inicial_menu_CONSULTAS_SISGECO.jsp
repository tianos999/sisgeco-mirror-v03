<%-- 
    Document   : inicial_menu_CONSULTAS_SISGECO
    Created on : 12/07/2017, 10:10:31 AM
    Author     : jacostap
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>

<security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO')">
    <li class="clMn">
        <a id="menuConsultas">
            <img class="image_tab" src="resources/imagenes/consultas_100x100.png">CONSULTAS SISGECO
        </a>
        <ul>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_REC_SUMINISTRO')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRecibosxSuministro', this.value);
                        return false;" value='RECIBOS POR SUMINISTRO'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_HIST_SOLICITUDES')">
            <li class="clIMn">
                <!--a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionBusquedaSolicitudes',this.value);return false;" value='B&Uacute;SQUEDA DE SOLICITUDES'></a-->
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionBusquedaSolicitudes', this.value);
                        return false;" value='HIST&Oacute;RICO DE SOLICITUDES'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_SEG_SOLICITUDES')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionRecorridoSolicitud', this.value);
                        return false;" value='SEGUIMIENTO DE SOLICITUDES'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_CONVENIO')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultasConvenio', this.value);
                        return false;" value='CONSULTAR CONVENIO'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_CONV_SUMINISTRO')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarConvenioSuministro', this.value);
                        return false;" value='CONSULTAR CONVENIOS DE SUMINISTRO'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_DEUDA_CLIENTE')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionBuscarDeudaCliente', this.value);
                        return false;" value='DEUDA CLIENTE'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_PREDIOS')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionBuscarSuministroPorPredio', this.value);
                        return false;" value='CONSULTAR PREDIOS'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_SUMINISTROS')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarSuministro', this.value, AREA.CATASTRO);
                        return false;" value='CONSULTAR SUMINISTROS'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_LECT_CONS_PROMEDIO')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarPromedio', this.value);
                        return false;" value='CONSULTAR LECTURAS, CONSUMOS Y PROMEDIO'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_COLATERALES')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarColateral', this.value);
                        return false;" value='CONSULTAR COLATERALES'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_NOTAS')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarNota', this.value);
                        return false;" value='CONSULTAR NOTAS'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_CONCEP_FACTURADOS')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarImportesPreFacturacion', this.value);
                        return false;" value='CONCEPTOS FACTURADOS'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_BUSCAR_SUMINISTRO')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionBusquedaSuministroUnificada', this.value);
                        return false;" value='BUSCAR SUMINISTROS'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_SUMI_IMPED_PERMANENTES')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarSuministroImpedimentoPermanente', this.value);
                        return false;" value='SUMINISTROS CON IMPEDIMENTOS PERMANENTES'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_HIST_CORTE_REAPERT_SUMINISTRO')">
            <li class="clIMn">
                <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarHistoricoCortesReaperturas', this.value);
                        return false;" value='HIST&Oacute;RICO CORTES/REAPERTURAS DE SUMINISTRO'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_CARGOS_SUMINISTRO')">
            <li class="clIMn">
                      <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionCargosPorSuministro', this.value);
                          return false;" value='CARGOS POR SUMINISTRO'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_RECIB_FACTURACION')">
            <li class="clIMn">
                      <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarReciboFacturacion', this.value);
                          return false;" value='RECIBO DE FACTURACI&Oacute;N'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_PERIODO_TAM')">
            <li class="clIMn">
                      <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarPeriodoTAM', this.value);
                          return false;" value='CONSULTAR PERIODOS TAM'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_VMA_DESAGUE_INDUSTRIAL')">
            <li class="clIMn">
                      <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarVmaDesagueIndustrial', this.value);
                          return false;" value='CONSULTAR VMA DE DESAG&Uuml;E INDUSTRIAL'></a>
            </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_SIMULADOR_CALCULO_IMPORTES')">
                <li class="clIMn">
                    <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionSimuladorImportesServiciosSaneamiento', this.value);
                           return false;" value='SIMULADOR C&Aacute;LCULO DE IMPORTES DE SERVICIOS'></a>
                </li>
            </security:authorize>
            <security:authorize access="hasAuthority('PERFIL_CONSULTAS_SISGECO_CRONOGRAMA_FACTURACION')">
            <li class="clIMn">
                      <a><input type='button' class='btnLink txtLabel' onclick="crearTabNuevo('accionConsultarCronogramaFacturacion', this.value);
                          return false;" value='CONSULTAR CRONOGRAMA DE FACTURACI&Oacute;N'></a>
            </li>
            </security:authorize>
        </ul>
    </li>
</security:authorize>