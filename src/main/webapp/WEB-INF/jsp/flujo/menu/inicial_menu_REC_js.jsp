<%-- 
    Document   : inicial_menu_MAC
    Created on : 25/06/2014, 04:58:57 PM
    Author     : USUARIO
--%>

<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@taglib prefix="security" uri="http://www.springframework.org/security/tags" %>
<!DOCTYPE html>
<security:authorize access="hasAuthority('PERFIL_REC')">
    <security:authorize access="hasAnyAuthority('PERFIL_REC_CONSULTA_CIERRE_CAJAS')">
        <script src="resources/js/jsp/rec_cierres_Realizados.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_RECFAC','PERFIL_REC_RECFACPAG')">
        <script src="resources/js/jsp/rec_PagarReciboFacturacion.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_RECFAC','PERFIL_REC_RECFACPAG')">
        <script src="resources/js/jsp/rec_PagarRecibosFacturacionSuministro.js?1.0.91" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_SANEA','PERFIL_REC_SANEAPAGO')">
        <script src="resources/js/jsp/rec_PagarReciboSaneamiento.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_PROC_ARCHI_REC_BANC')">
        <script src="resources/js/jsp/fac_cargarArchivoFacturacionBancos.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_RECCOLPAG','PERFIL_REC_RECCOL')">
        <script src="resources/js/jsp/rec_PagarReciboColateral.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_RECFACCHE_DEPRECATED','PERFIL_REC_RECFACCHEPAG_DEPRECATED')">
        <script src="resources/js/jsp/rec_PagarReciboFacturacionCheque.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_NOT','PERFIL_REC_NOTPAG')">
        <script src="resources/js/jsp/rec_PagarReciboNota.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_PAG_DOB','PERFIL_REC_RECPAGDOBPAG')">
        <script src="resources/js/jsp/rec_PagosDobles.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_PAG_ANT','PERFIL_REC_RECANTPAG')">
        <script src="resources/js/jsp/rec_pagarAnticipo.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_PAGACTA','PERFIL_REC_PAGACTAPAG')">
        <script src="resources/js/jsp/rec_pagoACuenta.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_PAGAR_COMPROB_ELECTR')">
        <script src="resources/js/jsp/rec_pagarComprobanteElectronico.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_APLICACION_SALDO_FAVOR_MASIVO')">
        <script src="resources/js/jsp/rec_aplicacionSaldoFavorMasivo.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_AUTORIZAR_ANULACION_PAGOS')">
        <script src="resources/js/jsp/rec_autorizarAnulacionTicketPago.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_ANULAR_PAGOS')">
        <script src="resources/js/jsp/rec_anularTicketPago.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_LIQDIA','PERFIL_REC_LIQDIAEJE')">
        <script src="resources/js/jsp/rec_liquidicacion_diaria.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_REP')">
        <script src="resources/js/jsp/rec_reportes.js?1.0.9" type="text/javascript"></script>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_ADMCIE')">
        <security:authorize access="hasAuthority('PERFIL_REC_CIEDIACAJ')">
            <script src="resources/js/jsp/rec_cierreCajaDiariaPorCajero.js?1.0.9" type="text/javascript"></script>                
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_CIEDIAOFI')">
            <script src="resources/js/jsp/rec_cierreCajaDiariaPorOficina.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_CIECAJAUT')">
            <script src="resources/js/jsp/rec_cierreCajaRecaudadorAutorizado.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_CIESUPAUT')">
            <script src="resources/js/jsp/rec_cierreCajaSupervisorAutorizado.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_MANTAB')">
        <security:authorize access="hasAuthority('PERFIL_REC_MANOFIREC')">
            <script src="resources/js/jsp/rec_mantenimiento_oficinas_recaudadoras_detalle.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/rec_mantenimiento_oficinas_recaudadoras.js?1.0.9" type="text/javascript"></script>  
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_MANCARS')">
            <script src="resources/js/jsp/rec_mantenimientoCars.js?1.0.9" type="text/javascript"></script>  
            <script src="resources/js/jsp/rec_mantenimientoCarsDetalle.js?1.0.9" type="text/javascript"></script>  
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_MANREC')">
            <script src="resources/js/jsp/rec_mantenimientoRecaudadores.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/rec_mantenimientoRecaudadoresDetalle.js?1.0.9" type="text/javascript"></script> 
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_MANSUP')">
            <script src="resources/js/jsp/rec_mantenimientoSupervisores.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/rec_mantenimientoSupervisoresDetalle.js?1.0.9" type="text/javascript"></script> 
        </security:authorize>        
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_AUTORIZAR_PAGO_ESPECIAL_RECIBOS')">
            <script src="resources/js/jsp/rec_autorizarPagoEspecialRecibos.js?1.0.9" type="text/javascript"></script>        
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_GENARCBCO')">
            <script src="resources/js/jsp/rec_generarArchivoBanco.js?1.0.9" type="text/javascript"></script>        
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_IMPRIMIR_DUPLICADOS')">
            <script src="resources/js/jsp/rec_duplicados.js?1.0.9" type="text/javascript"></script>        
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_DEPOSITOS')">
        <security:authorize access="hasAuthority('PERFIL_REC_GENCODDEP')">
            <script src="resources/js/jsp/rec_consultarDepositosPendientes.js?1.0.9" type="text/javascript"></script>
            <script src="resources/js/jsp/rec_generarCodigoDeposito.js?1.0.9" type="text/javascript"></script>                    
        </security:authorize>            
        <security:authorize access="hasAuthority('PERFIL_REC_MARASIRECDEP')">
            <script src="resources/js/jsp/rec_marcarAsignarRecaudacionDep.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>            
        <security:authorize access="hasAuthority('PERFIL_REC_GENREMDEP')">
            <script src="resources/js/jsp/rec_generarRemitoDeposito.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>            
        <security:authorize access="hasAuthority('PERFIL_REC_REGVOU')">
            <script src="resources/js/jsp/rec_registrarVoucherInicial.js?1.0.9" type="text/javascript"></script>        
            <script src="resources/js/jsp/rec_registrarVouchers.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>            
        <security:authorize access="hasAnyAuthority('PERFIL_REC_CONVOUDEP', 'PERFIL_REC_CORVOUDEP')">
            <script src="resources/js/jsp/rec_confirmarVoucher.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>            
        <security:authorize access="hasAuthority('PERFIL_REC_CONTICDEPREC')">
            <script src="resources/js/jsp/rec_consTicketDepositoRec.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_TICPAG')">
        <security:authorize access="hasAuthority('PERFIL_REC_CORTIPPAG')">
            <script src="resources/js/jsp/rec_corregirTipoPago.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>            
        <security:authorize access="hasAuthority('PERFIL_REC_VERTICKETPAGO')">
            <script src="resources/js/jsp/rec_verTicketPago.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_CAMBIARRECAUDADORTICKETPAGO')">
            <script src="resources/js/jsp/rec_cambiarRecaudadorTicketPago.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>    
    </security:authorize>
    <security:authorize access="hasAuthority('PERFIL_REC_PAG_DIG')">
        <security:authorize access="hasAuthority('PERFIL_REC_MOD_AFILIACION_DEBITO_AUTOMATICO')">
            <script src="resources/js/jsp/rec_modificarAfiliacionDebitoAutomatico.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>            
        <security:authorize access="hasAuthority('PERFIL_REC_VER_PEDIDO_PAGO_WEB')">
            <script src="resources/js/jsp/rec_verPedidoPagoWeb.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_VER_PEDIDO_PAGO_QR')">
            <script src="resources/js/jsp/rec_verPedidoPagoQR.js?1.0.9" type="text/javascript"></script>        
        </security:authorize>
    </security:authorize>
    <security:authorize access="hasAnyAuthority('PERFIL_REC_ADMREAPCAJA')">
        <security:authorize access="hasAuthority('PERFIL_REC_REAPCAJARECAUDADOR')">
            <script src="resources/js/jsp/rec_reaperturaCajaDeCajero.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
        <security:authorize access="hasAuthority('PERFIL_REC_REAPCAJAAUT')">
            <script src="resources/js/jsp/rec_reaperturaCajaRecaudadorAutorizado.js?1.0.9" type="text/javascript"></script>
        </security:authorize>
    </security:authorize>
</security:authorize>