<%-- 
    Document   : Param
    Created on : 03/06/2014, 09:03:52 AM
    Author     : root
--%>

<%@page import="servicio.ServicioParametros"%>
<%@page import="comercial.helper.Parametro"%>
<%@page contentType="text/html" pageEncoding="windows-1252"%>
<%@include file="param_general.jsp" %>
<%@taglib uri="http://htmlcompressor.googlecode.com/taglib/compressor" prefix="compress" %>
<compress:html compressJavaScript="true" jsCompressor="yui" >
    <script id="ParamXXX" lang="javascript" type="text/javascript"  >
        var TAMANO_MAXIMO_IMAGEN_FIRMA_DIGITAL = 500;

        var TIPOUSO = {
            DOMESTICO: "<%out.print(Parametro.IdTipoUso_DOMESTICO.getVal());%>",
            COMERCIAL: "<%out.print(Parametro.IdTipoUso_COMERCIAL.getVal());%>",
            INDUSTRIAL: "<%out.print(Parametro.IdTipoUso_INDUSTRIAL.getVal());%>",
            ESTATAL: "<%out.print(Parametro.IdTipoUso_ESTATAL.getVal());%>",
            SOCIAL: "<%out.print(Parametro.IdTipoUso_SOCIAL.getVal());%>",
            TEMPORAL: "<%out.print(Parametro.IdTipoUso_TEMPORAL.getVal());%>",
            PILETA: "<%out.print(Parametro.IdTipoUso_PILETA_PUBLICA.getVal());%>"
        };

        var TIPO_COMPLEMENTO_SOLICITUD = {
            SOLICITANTE: "<%out.print(Parametro.IdTipoComplementoSolicitudT_SOLICITANTE.getVal());%>",
            REPRESENTANTE: "<%out.print(Parametro.IdTipoComplementoSolicitudT_REPRESENTANTE.getVal());%>",
            PREDIO: "<%out.print(Parametro.IdTipoComplementoSolicitudT_PREDIO.getVal());%>"
        };

        var CATEGORIA = {
            DOMESTICA_1: "<%out.print(Parametro.IdCategoria_DOMESTICA_I.getVal());%>",
            DOMESTICA_2: "<%out.print(Parametro.IdCategoria_DOMESTICA_II.getVal());%>",
            COMERCIAL: "<%out.print(Parametro.IdCategoria_COMERCIAL.getVal());%>",
            INDUSTRIAL: "<%out.print(Parametro.IdCategoria_INDUSTRIAL.getVal());%>",
            ESTATAL: "<%out.print(Parametro.IdCategoria_ESTATAL.getVal());%>",
            SOCIAL: "<%out.print(Parametro.IdCategoria_SOCIAL.getVal());%>"
        };

        var TIPOEDIFICACION = {
            UNIFAMILIAR: "<%out.print(Parametro.IdTipoEdificacion_UNIFAMILIAR.getVal());%>",
            MULTIFAMILIAR: "<%out.print(Parametro.IdTipoEdificacion_MULTIFAMILIAR.getVal());%>",
            CONJUNTO_HABITACIONAL: "<%out.print(Parametro.IdTipoEdificacion_CONJUNTO_HABITACIONAL.getVal());%>",
            LOCAL_UNICO: "<%out.print(Parametro.IdTipoEdificacion_LOCAL_UNICO.getVal());%>",
            MULTILOCAL: "<%out.print(Parametro.IdTipoEdificacion_MULTILOCAL.getVal());%>",
            UNICA: "<%out.print(Parametro.IdTipoEdificacion_UNICA.getVal());%>"
        };

        var TIPOMAPRE = {
            PARACAMBIOKIT: "<%out.print(Parametro.IdTipoMAPRE_PARACAMBIOKIT.getVal());%>",
            DESCARTADOPORDESGASTE: "<%out.print(Parametro.IdTipoMAPRE_DESCARTADOPORDESGASTE.getVal());%>"
        };

        var TIPORESULTADOPRUEBACONTRASTACION = {
            APROBADO: "<%out.print(Parametro.IdResultadoContrastacionT_APROBADO.getVal());%>",
            SUBREGISTRA: "<%out.print(Parametro.IdResultadoContrastacionT_SUBREGISTRA.getVal());%>",
            SOBREREGISTRA: "<%out.print(Parametro.IdResultadoContrastacionT_SOBREREGISTRA.getVal());%>"
        };

        var TIPOSERVICIO = {
            AGUA_DESAGUE: "<%out.print(Parametro.IdTipoServicioT_AGUA_Y_DESAGUE.getVal());%>",
            AGUA: "<%out.print(Parametro.IdTipoServicioT_AGUA.getVal());%>",
            DESAGUE: "<%out.print(Parametro.IdTipoServicioT_DESAGUE.getVal());%>",
            SIN_SERVICIO: "<%out.print(Parametro.IdTipoServicioT_SIN_SERVICIO.getVal());%>"
        };

        var TIPOSUMINISTRO = {
            UNIFAMILIAR: "<%out.print(Parametro.IdTipoSuministroT_UNIFAMILIAR.getVal());%>",
            MULTIFAMILIAR_PRINCIPAL: "<%out.print(Parametro.IdTipoSuministroT_MULTIFAMILIAR_PRINCIPAL.getVal());%>",
            MULTIFAMILIAR_AREA_COMUN: "<%out.print(Parametro.IdTipoSuministroT_MULTIFAMILIAR_AREA_COMUN.getVal());%>",
            MULTIFAMILIAR_SECUNDARIA: "<%out.print(Parametro.IdTipoSuministroT_MULTIFAMILIAR_SECUNDARIA.getVal());%>"
        };

        var MATERIALES_CONEXION = {
            TUBERIA: "<%out.print(Parametro.IdMaterialConexion_TUBERIA.getVal());%>",
            CEMENTO: "<%out.print(Parametro.IdMaterialConexion_CEMENTO.getVal());%>",
            ARENA_GRUESA: "<%out.print(Parametro.IdMaterialConexion_ARENA_GRUESA.getVal());%>",
            CACHIMBA: "<%out.print(Parametro.IdMaterialConexion_CACHIMBA.getVal());%>",
            PIEDRA_CHANCADA: "<%out.print(Parametro.IdMaterialConexion_PIEDRA_CHANCADA.getVal());%>",
            ALAMBRE: "<%out.print(Parametro.IdMaterialConexion_ALAMBRE.getVal());%>",
            ABRAZADERA: "<%out.print(Parametro.IdMaterialConexion_ABRAZADERA.getVal());%>",
            LLAVE_CORPORATION: "<%out.print(Parametro.IdMaterialConexion_LLAVE_CORPORATION.getVal());%>",
            MEDIDOR: "<%out.print(Parametro.IdMaterialConexion_MEDIDOR.getVal());%>",
            MARCO_TAPA: "<%out.print(Parametro.IdMaterialConexion_MARCO_TAPA.getVal());%>",
            CAJA_MEDIDOR: "<%out.print(Parametro.IdMaterialConexion_CAJA_MEDIDOR.getVal());%>",
            RACOR: "<%out.print(Parametro.IdMaterialConexion_RACOR.getVal());%>",
            UPR: "<%out.print(Parametro.IdMaterialConexion_UPR.getVal());%>",
            UNIONES_MIXTAS: "<%out.print(Parametro.IdMaterialConexion_UNIONES_MIXTAS.getVal());%>",
            LLAVE_PASO: "<%out.print(Parametro.IdMaterialConexion_LLAVE_PASO.getVal());%>",
            CINTA_TEFLON: "<%out.print(Parametro.IdMaterialConexion_CINTA_TEFLON.getVal());%>",
            PEGAMENTO: "<%out.print(Parametro.IdMaterialConexion_PEGAMENTO.getVal());%>",
            CODO_90: "<%out.print(Parametro.IdMaterialConexion_CODO_90.getVal());%>",
            ANILLOS: "<%out.print(Parametro.IdMaterialConexion_ANILLOS.getVal());%>",
            CAJA_REGISTRO: "<%out.print(Parametro.IdMaterialConexion_CAJA_REGISTRO.getVal());%>",
            YESO: "<%out.print(Parametro.IdMaterialConexion_YESO.getVal());%>"
        };

        var NUMEROCARACTERESMINIMOBUSQ = 3;
        var NUMERODIASMAXIMOPARAPRESENTARAPELACION = "<%out.print(Parametro.NumDiasMaximoParaPresentarRecursoApelacion.getVal());%>";
        var NUMERODIASMAXIMOPARAPRESENTARRECONSIDERACION = "<%out.print(Parametro.NumDiasMaximoParaPresentarRecursoReconsideracion.getVal());%>";
        var NUMERODIASMAXIMOPARANOTIFICARRESOLUCION = "<%out.print(Parametro.NumDiasMaximoParaNotificarResolucion.getVal());%>";


        var TIPO_DOC_BED = {
            SOLICITUD: 1,
            PROBLEMA: 2,
            RECLAMO: 3,
            NEGOCIACION: 4,
            RECONSIDERACION: 5,
            APELACION: 6,
            APLICACION: 7,
            QUEJA: 8
        };

        var TIPO_SOLICITANTE = {
            TITULAR: "<%out.print(Parametro.IdTipoSolicitanteT_TITULAR.getVal());%>",
            REPRESENTANTE: "<%out.print(Parametro.IdTipoSolicitanteT_REPRESENTANTE.getVal());%>"
        };

        var TIPO_DIALOGO = {
            DIALOG_SUMINISTRO: 1,
            DIALOG_DOCUMENTO: 2,
            DIALOG_CONTRATO: 3,
            DIALOG_CLIENTE: 4,
            DIALOG_OFICIO_RPTA: 5,
            DIALOG_CONVENIO: 6,
            DIALOG_RECIBO_FACTURACION: 7,
            DIALOG_RECIBO_COLATERAL: 8,
            DIALOG_NOTA_PAGO: 9,
            DIALOG_ACCION_CON_IMPEDIMENTO_SUMINISTRO: 10,
            DIALOG_VISOR_RECIBO_FACTURACION: 11,
            DIALOG_VISOR_NOTA: 12,
            DIALOG_COMPROBANTE_PAGO: 13,
            DIALOG_GESTION_COBRANZA: 14,
            DIALOG_VISOR_NOTA_COBRANZA: 15,
            DIALOG_VISOR_CONVENIO: 16
        };

        var TIPO_BUSQUEDA = {
            INCRIPCION: 1,
            NUM_CATASTRAL: 2,
            NOMBRE_DIRECCION: 3,
            NUM_DOCUMENTO: 4,
            GRUPO: 5,
            APELLIDOS_NOMBRES: 6,
            DIRECCION: 7,
            NUM_SOLICITUD: 8
        };

        var DOCUMENTOS_ADJUNTOS = {
            MODELO_CONTRATO: 1,
            PRESUPUESTO_CONEXION_AGUA: 2,
            PRESUPUESTO_CONEXION_DESAGUE: 3,
            SOLICITUD_ROTURA_PAVIMENTO: 4,
            CERTIFICADO_FACTIBILIDAD: 5,
            FACTIBILIDAD: 6
        };

        var TIPO_DATO = {
            STRING: <%out.print(Parametro.TipoDato_STRING.getVal());%>,
            INTEGER: <%out.print(Parametro.TipoDato_INTEGER.getVal());%>,
            LONG: <%out.print(Parametro.TipoDato_LONG.getVal());%>,
            BOOLEAN: <%out.print(Parametro.TipoDato_BOOLEAN.getVal());%>,
            DATE: <%out.print(Parametro.TipoDato_DATE.getVal());%>,
            BIGDECIMAL: <%out.print(Parametro.TipoDato_BIGDECIMAL.getVal());%>
        };
        var TIPODIAMETRO = {
            DIAMETRO_MEDIA_PULGADA: "1",
            DIAMETRO_TRES_CUARTOS_PULGADA: "2",
            DIAMETRO_UNA_PULGADA: "3",
            DIAMETRO_UNA_Y_MEDIA_PULGADA: "4",
            DIAMETRO_DOS_PULGADAS: "5"
        };
        var NORMACAUDALCONTRASTACION = {
            NORMA_005_3_2011: "1",
            NORMA_005_3_1996: "2"
        };
        var QPERMANENTE = {
            NORMA_005_3_2011_MEDIA_PULGADA: 1600,
            NORMA_005_3_1996_MEDIA_PULGADA: 1500,
            NORMA_005_3_1996_TRES_CUARTOS_PULGADA: 2500,
            NORMA_005_3_1996_UNA_PULGADA: 3500
        };
        var QTRANSICION = {
            NORMA_005_3_2011_MEDIA_PULGADA: 40,
            NORMA_005_3_1996_MEDIA_PULGADA: 120,
            NORMA_005_3_1996_TRES_CUARTOS_PULGADA: 200,
            NORMA_005_3_1996_UNA_PULGADA: 280
        };
        var QMINIMO = {
            NORMA_005_3_2011_MEDIA_PULGADA: 25,
            NORMA_005_3_1996_MEDIA_PULGADA: 30,
            NORMA_005_3_1996_TRES_CUARTOS_PULGADA: 50,
            NORMA_005_3_1996_UNA_PULGADA: 70
        };

        var SERVICIOS = {
            ROTURA_REPOSICON_PAVIMENTO_ASFALTICO:<%out.print(Parametro.SERVICIO_RoturaReposicionPavimentoAsfaltico.getVal());%>,
            ROTURA_REPOSICON_PAVIMENTO_CONCRETO:<%out.print(Parametro.SERVICIO_RoturaReposicionPavimentoConcreto.getVal());%>,
            ROTURA_REPOSICON_PAVIMENTO_MIXTO_ASFALTO_CONCRETO:<%out.print(Parametro.SERVICIO_RoturaReposicionPavimentoMixto.getVal());%>,
            ROTURA_REPOSICON_VEREDAS_CONCRETO:<%out.print(Parametro.SERVICIO_RoturaReposicionPavimentoVeredaConcreto.getVal());%>,
            ROTURA_REPOSICON_SARDINEL:<%out.print(Parametro.SERVICIO_RoturaReposicionPavimentoSardinel.getVal());%>,
            ROTURA_PAVIMENTO_ASFALTICO:<%out.print(Parametro.SERVICIO_RoturaPavimentoAsfaltico.getVal());%>,
            ROTURA_PAVIMENTO_CONCRETO:<%out.print(Parametro.SERVICIO_RoturaPavimentoConcreto.getVal());%>,
            ROTURA_PAVIMENTO_MIXTO_ASFALTO_CONCRETO:<%out.print(Parametro.SERVICIO_RoturaPavimentoMixto.getVal());%>,
            ROTURA_VEREDAS_CONCRETO:<%out.print(Parametro.SERVICIO_RoturaPavimentoVeredaConcreto.getVal());%>,
            ROTURA_SARDINEL:<%out.print(Parametro.SERVICIO_RoturaPavimentoSardinel.getVal());%>,
            VENTA_BASES:<%out.print(Parametro.SERVICIO_VENTA_BASES.getVal());%>,
            DENUNCIA_POR_ROBO_MEDIDOR_AGUA: <% out.print(Parametro.SERVICIO_DENUNCIA_ROBO_MEDIDOR_AGUA.getVal());%>,
            SOLICITUD_VERIFICACION_POSTERIOR: <% out.print(Parametro.SERVICIO_SolicitudVerificacionPosterior.getVal());%>,
            FACT_AGUA: "<% out.print(Parametro.SERVICIO_FactibilidadAgua.getVal());%>",
            FACT_AGUA_1a3UU: "<% out.print(Parametro.SERVICIO_FactibilidadAgua1a3UnidadesUso.getVal());%>",
            FACT_AGUA_4a100UU: "<% out.print(Parametro.SERVICIO_FactibilidadAgua4a100UnidadesUso.getVal());%>",
            FACT_AGUA_101a500UU: "<% out.print(Parametro.SERVICIO_FactibilidadAgua101a500UnidadesUso.getVal());%>",
            FACT_AGUA_500aMasUU: "<% out.print(Parametro.SERVICIO_FactibilidadAgua500amasUnidadesUso.getVal());%>",
            FACT_DESA: "<% out.print(Parametro.SERVICIO_FactibilidadDesague.getVal());%>",
            FACT_DESA_1a3UU: "<% out.print(Parametro.SERVICIO_FactibilidadDesague1a3UnidadesUso.getVal());%>",
            FACT_DESA_4a100UU: "<% out.print(Parametro.SERVICIO_FactibilidadDesague4a100UnidadesUso.getVal());%>",
            FACT_DESA_101a500UU: "<% out.print(Parametro.SERVICIO_FactibilidadDesague101a500UnidadesUso.getVal());%>",
            FACT_DESA_500aMasUU: "<% out.print(Parametro.SERVICIO_FactibilidadDesague500amasUnidadesUso.getVal());%>",
            APERTURA_AGUA: "<% out.print(Parametro.SERVICIO_APERTURA_AGUA.getVal());%>",
            APERTURA_ALCANTARILLADO: "<% out.print(Parametro.SERVICIO_APERTURA_ALCANTARILLADO.getVal());%>",
            RECUPERO_CONSUMO_INDEBIDO_AGUA: "<% out.print(Parametro.SERVICIO_RecuperoConsumoIndebidoAgua.getVal());%>",
            CONSUMO_AGUA_NO_FACTURADO: "<% out.print(Parametro.SERVICIO_CosumoAguaNoFacturado.getVal());%>",
            SERVICIO_CIERRE_SIMPLE_CONEXION_AGUA_POTABLE: "<% out.print(Parametro.SERVICIO_CierreConexionDomiciliariaAguaPotable.getVal());%>",
            SERVICIO_REAPERTURA_CONEXION_AGUA_POTABLE: "<% out.print(Parametro.SERVICIO_ReaperturaConexionDomiciliariaAguaPotable.getVal());%>",
            SERVICIO_CIERRE_DRASTICO_CONEXION_AGUA_POTABLE: "<% out.print(Parametro.SERVICIO_CierreRetiroMedioMetroConexionDomiciliariaAguaPotable.getVal());%>",
            SERVICIO_REAPERTURA_DRASTICO_CONEXION_AGUA_POTABLE: "<% out.print(Parametro.SERVICIO_ReaperturaReposicionMedioMetroTuberiaAguaPotable.getVal());%>",
            DERECHO_INSCRIPCION: "<%out.print(Parametro.SERVICIO_DerechoInscripcion.getVal());%>",
            DERECHO_INSCRIPCION_CONEXIONES_MASIVAS: "<%out.print(Parametro.SERVICIO_DerechoInscripcionConexionesMasivas.getVal());%>",
            REAPERTURA_CONEXIONES_NUEVOS_USUARIOS: "<%out.print(Parametro.SERVICIO_ReaperturaConexionesNuevosClientes.getVal());%>",
            REAPERTURA_CIERRE_SIMPLE_AGUA_NUEVOS_USUARIOS: "<%out.print(Parametro.SERVICIO_ReaperturaCierreSimpleAguaNuevosClientes.getVal());%>",
            INCORPORACION_NUEVO_CLIENTE_PARA_SERVICIO_AGUA: "<%out.print(Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAgua.getVal());%>",
            INCORPORACION_NUEVO_CLIENTE_PARA_SERVICIO_AGUA_PROYECTO: "<%out.print(Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAguaProyecto.getVal());%>",
            INCORPORACION_NUEVO_CLIENTE_PARA_SERVICIO_ALCANTARILLADO: "<%out.print(Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAlcantarillado.getVal());%>",
            INCORPORACION_NUEVO_CLIENTE_PARA_SERVICIO_ALCANTARILLADO_PROYECTO: "<%out.print(Parametro.SERVICIO_IncorporacionNuevoClienteParaServicioAlcantarilladoProyecto.getVal());%>",
            APERTURA_SERVICIO_AGUA_CONEXIONES_MASIVAS: "<%out.print(Parametro.SERVICIO_AperturaDelServicioDeAguaDeConexionesMasivas.getVal());%>",
            APERTURA_SERVICIO_DESAGUE_CONEXIONES_MASIVAS: "<%out.print(Parametro.SERVICIO_AperturaDelServicioDeAlcantarilladoDeConexionesMasivas.getVal());%>",
            ACCESORIOS_CONEXIONES_MASIVAS: "<%out.print(Parametro.SERVICIO_AccesoriosConexionesMasivas.getVal());%>",
            CONEXION_ENDOGENA_AGUA: "<%out.print(Parametro.SERVICIO_ConexionEndogenaAgua.getVal());%>",
            CONEXION_ENDOGENA_DESAGUE: "<%out.print(Parametro.SERVICIO_ConexionEndogenaDesague.getVal());%>",
            INCORPORACION_CONEXION_MASIVA: "<%out.print(Parametro.SERVICIO_IncorporacionConexionMasiva.getVal());%>",
            INCORPORACION_SERVICIO_AGUA: "<%out.print(Parametro.SERVICIO_IncorporacionServicioAgua.getVal());%>",
            INCORPORACION_SERVICIO_AGUA_CONEXIONES_MASIVAS: "<%out.print(Parametro.SERVICIO_IncorporacionServicioAguaConexionesMasiva.getVal());%>",
            INCORPORACION_SERVICIO_ALCANTARILLADO: "<%out.print(Parametro.SERVICIO_IncorporacionServicioAlcantarillado.getVal());%>",
            INCORPORACION_SERVICIO_ALCANTARILLADO_CONEXIONES_MASIVAS: "<%out.print(Parametro.SERVICIO_IncorporacionServicioAlcantarilladoConexionesMasiva.getVal());%>",
            RECUPERO_USUARIOS_NOTIFICADOS: "<%out.print(Parametro.SERVICIO_RecuperoUsuariosNotificados.getVal());%>",
            LUCRO_CESANTE: "<%out.print(Parametro.SERVICIO_LucroCesante.getVal());%>",
            REAPERTURA_SIMPLE_CONEXION_AGUA: "<%out.print(Parametro.SERVICIO_ReaperturaSimpleConexionAgua.getVal());%>"
        };

        var TIPO_MUESTREO = {
            TOMA_LECTURAS: 1,
            REPARTO_RECIBOS: 2

        };
        var MODALIDAD_PAGO_RECUPERO = {
            DEFAULT: "<% out.print(Parametro.IdModalidadPagoRecupero_NO_DECISION.getVal());%>",
            GENER_COLAT: "<% out.print(Parametro.IdModalidadPagoRecupero_GENER_COLAT.getVal());%>",
            CARGO_PROX_FACT: "<% out.print(Parametro.IdModalidadPagoRecupero_CARG_PROX_FACT.getVal());%>"
        };

        var TIPO_CLASE_ACTIVIDAD = {
            ACTIVIDAD: "<% out.print(Parametro.IdClaseActividadServ_ACTIVIDAD.getVal());%>",
            COLATERAL: "<% out.print(Parametro.IdClaseActividadServ_COLATERAL.getVal());%>",
            CON_COSTO: "<% out.print(Parametro.IdClaseActividadServ_CON_COSTO.getVal());%>",
            SIN_COSTO: "<% out.print(Parametro.IdClaseActividadServ_SIN_COSTO.getVal());%>"
        };

        var TIPO_CLIENTE = {
            CLIENTE: "<% out.print(Parametro.idTipoClienteT_CLIENTE.getVal());%>",
            CLIENTE_Y_NO_CLIENTE: "<% out.print(Parametro.idTipoClienteT_CLIENTE_Y_NO_CLIENTE.getVal());%>",
            NO_CLIENTE: "<% out.print(Parametro.idTipoClienteT_NO_CLIENTE.getVal());%>"
        };

        var TIPO_TERRENO = {
            TERRENO_NORMAL: "<%out.print(Parametro.idTipoTerreno_NORMAL.getVal());%>",
            TERRENO_SEMIROCOSO: "<%out.print(Parametro.idTipoTerreno_SEMIROCOSO.getVal());%>",
            TERRENO_ROCOSO: "<%out.print(Parametro.idTipoTerreno_ROCOSO.getVal());%>"

        };

        var TIPO_DOCUMENTO = {
            DNI: "<%out.print(Parametro.IdTipoDocumentoT_DNI.getVal());%>",
            RUC: "<%out.print(Parametro.IdTipoDocumentoT_RUC.getVal());%>",
            CARNET_EXTRANJERIA: "<%out.print(Parametro.IdTipoDocumentoT_CARNET_EXTRANJERIA.getVal());%>",
            CORRE_PRO_DIS: "<%out.print(Parametro.IdTipoDocumentoT_CORRE_PRO_DIS.getVal());%>"
        };

        var TIPO_ANEXO_CTACTE = {
            NOTA: "<%out.print(Parametro.IdAnexoCtaCte_NOTA.getVal());%>",
            FACTURACION: "<%out.print(Parametro.IdAnexoCtaCte_FACTURACION.getVal());%>",
            COLATERAL: "<%out.print(Parametro.IdAnexoCtaCte_COLATERAL.getVal());%>",
            CONVENIO: "<%out.print(Parametro.IdAnexoCtaCte_CONVENIO.getVal());%>",
            NCOB: "<%out.print(Parametro.IdAnexoCtaCte_NOTA_COBRANZA.getVal());%>",
            CELECTR: "<%out.print(Parametro.IdAnexoCtaCte_COMPROBANTE_ELECTRONICO.getVal());%>"
        };

        var DA_Mac = {
            PART_REG_INSC_PROPD: 1,
            CERT_BUSQ_CATAST_RP: 2,
            COP_ESC_PUB_CONT_CV: 3,
            COP_CERT_CONS_MUNIC: 4,
            DNI: 5,
            PODER_FIRMA_LEGAL: 6,
            CERT_VIGEN_RP: 7,
            PART_REG_PRESID_JP: 8,
            ACTA_ELECC_REPR_50: 9,
            PLAN_CROQ_PREDIO: 10,
            PLAN_INST_SAN_INT: 11,
            RES_SIS_EVAC_AR: 12,
            PLAN_DIS_SAL_ALCAN: 13,
            SOLICITUD_A_EPS: 20
        };


        /*var TIPO_RECLAMO_PROBLEMA = {
         REFERIDO_A_VMA: '55'
         };*/

        var TIPO_RECLAMO_VMA = {
            FACTOR_AJUSTE: "<%out.print(Parametro.idTipoReclamoVMA_FACTOR_AJUSTE.getInt());%>",
            FACTOR_AJUSTE_IMPORTE_FACTURADO: "<%out.print(Parametro.idTipoReclamoVMA_FACTOR_AJUSTE_IMPORTE_FACTURADO.getInt());%>",
            SOLICITUD_DECLARACION: "<%out.print(Parametro.idTipoReclamoVMA_SOLICITUD_DECLARACION_JURADA.getInt());%>",
            COSTOS_PRUEBA_INOPINADA_ANALISIS_OTRO_GASTO: "<%out.print(Parametro.idTipoReclamoVMA_COSTOS_PRUEBA_INOPINADA_ANALISIS_OTRO_GASTO.getInt());%>",
            VMA_RECLAMO_COMERCIAL_RELATIVO_FACTURACION: "<%out.print(Parametro.idTipoReclamoVMA_VMA_RECLAMO_COMERCIAL_RELATIVO_FACTURACION.getInt());%>"
        };

        var TIPO_MODELO_CARTA = {
            CAMBIO_CATEGORIA: "<%out.print(Parametro.idModeloCartaUsuario_CAMBIO_CATEGORIA.getVal());%>",
            MANIPULACION_MEDIDOR: "<%out.print(Parametro.idModeloCartaUsuario_MANIPULACION_MEDIDOR.getVal());%>",
            VANDALIZACION_MEDIDOR: "<%out.print(Parametro.idModeloCartaUsuario_VANDALIZACION_MEDIDOR.getVal());%>",
            SUSTRACCION_MEDIDOR: "<%out.print(Parametro.idModeloCartaUsuario_SUSTRACCION_MEDIDOR.getVal());%>",
            MANIPULACION_MEDIDOR_2DA_VEZ: "<%out.print(Parametro.idModeloCartaUsuario_MANIPULACION_MEDIDOR_2DA_VEZ.getVal());%>",
            VANDALIZACION_MEDIDOR_2DA_VEZ: "<%out.print(Parametro.idModeloCartaUsuario_VANDALIZACION_MEDIDOR_2DA_VEZ.getVal());%>",
            SUSTRACCION_MEDIDOR_2DA_VEZ: "<%out.print(Parametro.idModeloCartaUsuario_SUSTRACCION_MEDIDOR_2DA_VEZ.getVal());%>",
            APERSONARSE_REINGRESO_RECLAMO: "<%out.print(Parametro.idModeloCartaUsuario_APERSONARSE_REINGRESO_RECLAMO.getVal());%>",
            INGRESO_RECLAMO: "<%out.print(Parametro.idModeloCartaUsuario_INGRESO_RECLAMO.getVal());%>",
            REPROGRAMACION_AUDIENCIA_PARTES: "<%out.print(Parametro.idModeloCartaUsuario_REPROGRAMACION_AUDIENCIA_PARTES.getVal());%>",
            REPROGRAMACION_INSPECCIONES: "<%out.print(Parametro.idModeloCartaUsuario_REPROGRAMACION_INSPECCIONES.getVal());%>",
            RESULTADO_INSPECCION_INOPINADA: "<%out.print(Parametro.idModeloCartaUsuario_RESULTADO_INSPECCION_INOPINADA.getVal());%>",
            OBSERVACION_ESTADO_CONEXIONES: "<%out.print(Parametro.idModeloCartaUsuario_OBSERVACION_ESTADO_CONEXIONES.getVal());%>",
            OBSERVACION_USO_SERVICIOS: "<%out.print(Parametro.idModeloCartaUsuario_OBSERVACION_USO_SERVICIOS.getVal());%>"
        };

        var FORMATO_ARCHIVO_BANCOS = {
            TXT: 'TXT',
            CDX: 'CDX',
            DBF: 'DBF'
        };

        var TIPO_CONVENIO = {
            POR_DEUDA: "<%out.print(Parametro.IdTipoConvenio_POR_DEUDA.getVal());%>",
            CONEXION_AGUA: "<%out.print(Parametro.IdTipoConvenio_POR_CONEXION_AGUA.getVal());%>",
            CONEXION_DESAGUE: "<%out.print(Parametro.IdTipoConvenio_POR_CONEXION_DESAGUE.getVal());%>",
            CONEXION_AGUA_DESAGUE: "<%out.print(Parametro.IdTipoConvenio_POR_CONEXION_AGUA_DESAGUE.getVal());%>",
            POR_ENCARGATURA: "<%out.print(Parametro.IdTipoConvenio_POR_ENCARGATURA.getVal());%>",
            POR_DECRETO_URGENCIA: "<%out.print(Parametro.IdTipoConvenio_POR_DECRETO_URGENCIA_036_2020.getVal());%>"
        };

        var SERVICIO_PARAMETROS = {
            IGV: "<%out.print(0.18);%>"
        };

        var TIPO_DOCUMENTO_PAGO = {
            RECIBO_FACTURACION: "<%out.print(Parametro.IdTipoDocumentoPago_RF.getVal());%>",
            RECIBO_COLATERAL: "<%out.print(Parametro.IdTipoDocumentoPago_RC.getVal());%>",
            NOTA: "<%out.print(Parametro.IdTipoDocumentoPago_NOTA.getVal());%>",
            NOTA_COBRANZA: "<%out.print(Parametro.IdTipoDocumentoPago_NOTA_COBRANZA.getVal());%>",
            COMPROBANTE_ELECTRONICO: "<%out.print(Parametro.IdTipoDocumentoPago_COMPROBANTE_ELECTRONICO.getVal());%>"
        };

        var TIPO_PAGO_RECIBO = {
            DINERO_EN_EFECTIVO: "<%out.print(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getVal());%>",
            CHEQUE: "<%out.print(Parametro.idTipoPagoRecibo_CHEQUE.getVal());%>",
            TARJETA_DESCONOCIDA: "<%out.print(Parametro.idTipoPagoRecibo_TARJETA_DESCONOCIDA.getVal());%>",
            TRANSFERENCIA_ELECTRONICA: "<%out.print(Parametro.idTipoPagoRecibo_TRANSFERENCIA_ELECTRONICA.getVal());%>",
            CARS: "<%out.print(Parametro.idTipoPagoRecibo_CARS.getVal());%>",
            TARJETA_VISA: "<%out.print(Parametro.idTipoPagoRecibo_TARJETA_VISA.getVal());%>",
            TARJETA_MASTERCARD: "<%out.print(Parametro.idTipoPagoRecibo_TARJETA_MASTERCARD.getVal());%>",
            PAGO_MIXTO: "<%out.print(Parametro.idTipoPagoRecibo_PAGO_MIXTO.getVal());%>",
            RED_DIGITAL: "<%out.print(Parametro.idTipoPagoRecibo_RED_DIGITAL.getVal());%>"
        };

        var DESC_TIPO_PAGO_RECIBO = {
            DINERO_EN_EFECTIVO: "<%out.print(Parametro.idTipoPagoRecibo_DINERO_EN_EFECTIVO.getDescripcion());%>"
        };

        var TIPOBUSQUEDAEMPRESARIAL = {
            EMPRESA: "<%out.print(Parametro.IdTipoEmpresa.getVal());%>",
            ZONAL: "<%out.print(Parametro.IdTipoZonal.getVal());%>",
            LOCALIDAD: "<%out.print(Parametro.IdTipoLocalidad.getVal());%>",
            PROVINCIA: "<%out.print(Parametro.IdTipoProvincia.getVal());%>"
        };

        var ORIGEN_CONEXION_FISICA = {
            VEGETATIVA_SOLICITUD_DE_USUARIO: "<%out.print(Parametro.idOrigenConexionFisica_VEGETATIVA_SOLICITUD_DE_USUARIO.getVal());%>",
            VEGETATIVA_SERVICIO_DE_TERCEROS: "<%out.print(Parametro.idOrigenConexionFisica_VEGETATIVA_SERVICIO_DE_TERCEROS.getVal());%>",
            VEGETATIVA_PROYECTO: "<%out.print(Parametro.idOrigenConexionFisica_VEGETATIVA_PROYECTO.getVal());%>",
            ENDOGENA: "<%out.print(Parametro.idOrigenConexionFisica_ENDOGENA.getVal());%>",
            ILEGAL: "<%out.print(Parametro.idOrigenConexionFisica_ILEGAL.getVal());%>"
        };

        var ANEXO_DOCUMENTO = {
            PREDIO: "<%out.print(Parametro.IdAnexo_PREDIO.getVal()); %>",
            FACTIBILIDAD: "<%out.print(Parametro.IdAnexo_FACTIBILIDAD.getVal()); %>",
            SUMINISTRO: "<%out.print(Parametro.IdAnexo_SUMINISTRO.getVal()); %>",
            CONTRATO: "<%out.print(Parametro.IdAnexo_CONTRATO.getVal()); %>",
            SOLICITUD_FACTIBILIDAD: "<%out.print(Parametro.IdAnexo_SOLICITUD_FACTIBILIDAD.getVal()); %>",
            SOLICITUD_GENERACION_CONTRATO: "<%out.print(Parametro.IdAnexo_SOLICITUD_GENERACION_CONTRATO.getVal()); %>",
            SOLICITUD_GENERAL: "<%out.print(Parametro.IdAnexo_SOLICITUD_GENERAL.getVal()); %>",
            CONVENIO: "<%out.print(Parametro.IdAnexo_CONVENIO.getVal()); %>",
            SUMINISTRO_RUTA_REPARTO: "<%out.print(Parametro.IdAnexo_SUMINISTRO_RUTA_REPARTO.getVal()); %>",
            SUMINISTRO_RUTA_LECTURA: "<%out.print(Parametro.IdAnexo_SUMINISTRO_RUTA_LECTURA.getVal()); %>",
            RECLAMO: "<%out.print(Parametro.IdAnexo_RECLAMO.getVal()); %>",
            PROBLEMA: "<%out.print(Parametro.IdAnexo_PROBLEMA.getVal()); %>",
            NEGOCIACION: "<%out.print(Parametro.IdAnexo_NEGOCIACION.getVal()); %>",
            RECURSO_RECONSIDERACION: "<%out.print(Parametro.IdAnexo_RECURSO_RECONSIDERACION.getVal()); %>",
            RECURSO_APELACION: "<%out.print(Parametro.IdAnexo_RECURSO_APELACION.getVal()); %>",
            RESOLUCION: "<%out.print(Parametro.IdAnexo_RESOLUCION.getVal()); %>",
            RESOLUCION_SUNASS: "<%out.print(Parametro.IdAnexo_RESOLUCION_SUNASS.getVal()); %>",
            MANTENIMIENTO_INSPECCION_INTERNA: "<%out.print(Parametro.IdAnexo_MANTENIMIENTO_INSPECCION_INTERNA.getVal()); %>",
            MANTENIMIENTO_INSPECCION_EXTERNA: "<%out.print(Parametro.IdAnexo_MANTENIMIENTO_INSPECCION_EXTERNA.getVal()); %>",
            INFORME_TECNICO_OPERACIONAL: "<%out.print(Parametro.IdAnexo_INFORME_TECNICO_OPERACIONAL.getVal()); %>"
        };

        var ESTADO_SOLICITUD = {
            RECEPCIONADO: "<%out.print(Parametro.IdEstadoAtencionSolicitudT_RECEPCIONADO.getVal());%>",
            EN_ATENCION: "<%out.print(Parametro.IdEstadoAtencionSolicitudT_EN_ATENCION.getVal());%>",
            ATENDIDO: "<%out.print(Parametro.IdEstadoAtencionSolicitudT_ATENDIDO.getVal());%>",
            ANULADO: "<%out.print(Parametro.IdEstadoAtencionSolicitudT_ANULADO.getVal());%>",
            ESPERA_DOCUMENTOS: "<%out.print(Parametro.IdEstadoAtencionSolicitudT_ESPERA_DOCUMENTOS.getVal());%>"
        };

        var TIPO_NOTA_GENERADA = {
            CREDITO: "<%out.print(Parametro.IdTipoNotaGeneradaT_CREDITO.getInt());%>",
            DEBITO: "<%out.print(Parametro.IdTipoNotaGeneradaT_DEBITO.getInt());%>",
            COBRANZA: "<%out.print(Parametro.IdTipoNotaGeneradaT_COBRANZA.getInt());%>"
        };

        var CONCEPTOS = {
            CUOTA_CONVENIO: "<%out.print(Parametro.IdConcepto_CuotaConvenio.getInt());%>",
            FONAVI: "<%out.print(Parametro.IdConcepto_FONAVI.getInt());%>",
            REDONDEO: "<%out.print(Parametro.IdConcepto_REDONDEO.getInt());%>",
            IGV: "<%out.print(Parametro.IdConcepto_IGV.getInt());%>",
            TOTAL: "<%out.print(Parametro.IdConcepto_TOTAL.getInt());%>",
            DIFERENCIA: "<%out.print(Parametro.IdConcepto_DIFERENCIA.getInt());%>",
            CUOTA_FRACCIONAMIENTO: "<%out.print(Parametro.IdConcepto_CuotaFraccionamientoDU.getInt());%>",
            DESCUENTOS_POR_MORA_CALCULADA: "<%out.print(Parametro.IdConcepto_DESCUENTOS_POR_MORA_CALCULADA.getInt());%>",
            DESCUENTOS_POR_MORA_INCLUIDA: "<%out.print(Parametro.IdConcepto_DESCUENTOS_POR_MORA_INCLUIDA.getInt());%>",
            INTERES_POR_MORA_CALCULADA: "<%out.print(Parametro.IdConcepto_INTERES_POR_MORA_CALCULADA.getInt());%>",
            INTERES_POR_MORA_INCLUIDA: "<%out.print(Parametro.IdConcepto_INTERES_POR_MORA_INCLUIDA.getInt());%>"
        };

        var TIPO_RECUPERO_DIRECTO = {
            SERVICIO_AGUA_SIN_AUTORIZACION: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_SERVICIO_AGUA_SIN_AUTORIZACION.getVal());%>,
            SERVICIO_DESAGUE_SIN_AUTORIZACION: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_SERVICIO_DESAGUE_SIN_AUTORIZACION.getVal());%>,
            BY_PASS: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_BY_PASS.getVal());%>,
            CONEXION_PARALELA: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_CONEXION_PARALELA.getVal());%>,
            CONEXION_NO_AUTORIZADA_AGUA: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_CONEXION_NO_AUTORIZADA_AGUA.getVal());%>,
            CONEXION_NO_AUTORIZADA_DESAGUE: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_CONEXION_NO_AUTORIZADA_DESAGUE.getVal());%>,
            CIERRE_SERVICIO_AGUA: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_CIERRE_SERVICIO_AGUA.getVal());%>,
            CIERRE_SERVICIO_DESAGUE: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_CIERRE_SERVICIO_DESAGUE.getVal());%>,
            LEVANTAMIENTO_CONEXION_NO_AUTORIZADA_AGUA: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_LEVANTAMIENTO_CONEXION_NO_AUTORIZADA_AGUA.getVal());%>,
            LEVANTAMIENTO_CONEXION_NO_AUTORIZADA_DESAGUE: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_LEVANTAMIENTO_CONEXION_NO_AUTORIZADA_DESAGUE.getVal());%>,
            AUTO_REAPERTURA_AGUA: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_AUTO_REAPERTURA_AGUA.getVal());%>,
            AUTO_REAPERTURA_DESAGUE: <%out.print(Parametro.idRecuperoDirectoHechoObservadoT_AUTO_REAPERTURA_DESAGUE.getVal());%>
        };
        var TIPOCHEQUETRANSFERENCIA = {
            CHEQUE: "<%out.print(Parametro.idTipoChequeTransferenciaT_CHEQUE.getVal());%>",
            TRANSFERENCIA: "<%out.print(Parametro.idTipoChequeTransferenciaT_TRANSFERENCIA.getVal());%>"
        };
        var MOMENTO = {
            FACTURACION: "<%out.print(Parametro.idMomento_FACTURACION_ASIENTOS_CONTABLES.getVal());%>",
            COBRANZA: "<%out.print(Parametro.idMomento_COBRANZA_ASIENTOS_CONTABLES.getVal());%>",
            NOTA_DEBITO: "<%out.print(Parametro.idMomento_ND_ASIENTOS_CONTABLES.getVal());%>",
            NOTA_CREDITO: "<%out.print(Parametro.idMomento_NC_ASIENTOS_CONTABLES.getVal());%>",
            COLATERAL: "<%out.print(Parametro.idMomento_COLATERAL_ASIENTOS_CONTABLES.getVal());%>",
            CONVENIO: "<%out.print(Parametro.idMomento_CONVENIO_ASIENTOS_CONTABLES.getVal());%>",
            ANTICIPO: "<%out.print(Parametro.idMomento_ANTICIPO_ASIENTOS_CONTABLES.getVal());%>",
            DEVOLUCION: "<%out.print(Parametro.idMomento_DEVOLUCION_ASIENTOS_CONTABLES.getVal());%>",
            FACTURA_ELECTRONICA: "<%out.print(Parametro.idMomento_FACT_ELECTRONICA_ASIENTOS_CONTABLES.getVal());%>",
            NOTA_DEBIDO_ELECTRONICA: "<%out.print(Parametro.idMomento_ND_ELECTRONICA_ASIENTOS_CONTABLES.getVal());%>",
            NOTA_CREDITO_ELECTRONICA: "<%out.print(Parametro.idMomento_NC_ELECTRONICA_ASIENTOS_CONTABLES.getVal());%>",
            BOLETA_VENTA_ELECTRONICA: "<%out.print(Parametro.idMomento_BV_ELECTRONICA_ASIENTOS_CONTABLES.getVal());%>",
            FACTURACION_PER_ANT: "<%out.print(Parametro.idMomento_FACTURACION_DE_PERIODO_ANTERIOR.getVal());%>"
        };
        <%-- VERIFICAR CON Parametro.java ANTIGUA CLASIFICACION--%>
        var TIPO_PROBLEMA_RECLAMO = {
            COMERCIAL_PARTICULAR_NRF: "<%out.print(Parametro.IdTipoProblemaReclamo_COMERCIAL_PARTICULAR_NRF.getInt());%>",
            COMERCIAL_RF: "<%out.print(Parametro.IdTipoProblemaReclamo_COMERCIAL_RF.getInt());%>",
            OPERACIONAL_PARTICULAR: "<%out.print(Parametro.IdTipoProblemaReclamo_OPERACIONALPARTICULAR.getInt());%>",
            OPERACIONAL_GENERAL: "<%out.print(Parametro.IdTipoProblemaReclamo_OPERACIONALGENERAL.getInt());%>",
            COMERCIAL_GENERAL_NRF: "<%out.print(Parametro.IdTipoProblemaReclamo_COMERCIAL_GENERAL_NRF.getInt());%>",
            RELATIVO_VMA: "<%out.print(Parametro.IdTipoProblemaReclamo_RELATIVO_VMA.getInt());%>"
        };

        <%-- NUEVA CLASIFICACION--%>
        var TIPO_RECLAMO = {
            PARTICULAR_COMERCIAL_NRF: "<%out.print(Parametro.IdTipoReclamo_PARTICULAR_COMERCIAL_NRF.getInt());%>",
            PARTICULAR_COMERCIAL_RF: "<%out.print(Parametro.IdTipoReclamo_PARTICULAR_COMERCIAL_RF.getInt());%>",
            PARTICULAR_OPERACIONAL: "<%out.print(Parametro.IdTipoReclamo_PARTICULAR_OPERACIONAL.getInt());%>",
            PARTICULAR_RELATIVO_VMA: "<%out.print(Parametro.IdTipoReclamo_PARTICULAR_RELATIVO_VMA.getInt());%>"
        };

        var TIPO_PROBLEMA = {
            PARTICULAR_OPERACIONAL: "<%out.print(Parametro.IdTipoProblema_PARTICULAR_OPERACIONAL.getInt());%>",
            PARTICULAR_COMERCIAL_NRF: "<%out.print(Parametro.IdTipoProblema_PARTICULAR_COMERCIAL_NRF.getInt());%>",
            GENERAL_OPERACIONAL: "<%out.print(Parametro.IdTipoProblema_GENERAL_OPERACIONAL.getInt());%>",
            GENERAL_COMERCIAL_NRF: "<%out.print(Parametro.IdTipoProblema_GENERAL_COMERCIAL_NRF.getInt());%>",
            GENERAL_COMERCIAL_RF: "<%out.print(Parametro.IdTipoProblema_GENERAL_COMERCIAL_RF.getInt());%>"
        };

        var TIPO_RESPONSABLE = {
            PROPIETARIO: "<%out.print(Parametro.IdTipoResponsableT_PROPIETARIO.getVal());%>",
            INQUILINO: "<%out.print(Parametro.IdTipoResponsableT_INQUILINO.getVal());%>",
            MUNICIPAL: "<%out.print(Parametro.IdTipoResponsableT_MUNICIPAL.getVal());%>",
            DEPARTAMENTAL: "<%out.print(Parametro.IdTipoResponsableT_DEPARTAMENTAL.getVal());%>",
            REGIONAL: "<%out.print(Parametro.IdTipoResponsableT_REGIONAL.getVal());%>",
            NACIONAL: "<%out.print(Parametro.IdTipoResponsableT_NACIONAL.getVal());%>",
            ENCARGADO_MORAR: "<%out.print(Parametro.IdTipoResponsableT_ENCARGADO_MORAR.getVal());%>",
            PROP_TEMPORAL: "<%out.print(Parametro.IdTipoResponsableT_PROP_TEMPORAL.getVal());%>",
            NO_TIENE: "<%out.print(Parametro.IdTipoResponsableT_NO_TIENE.getVal());%>",
            DESCONOCIDO: "<%out.print(Parametro.IdTipoResponsableT_DESCONOCIDO.getVal());%>"
        };

        var SITUACION_CONEXION = {
            ACTIVA: "<%out.print(Parametro.IdSituacionConexion_ACTIVA.getVal());%>",
            CORTADA: "<%out.print(Parametro.IdSituacionConexion_CORTADA.getVal());%>",
            CLAUSURADA: "<%out.print(Parametro.IdSituacionConexion_CLAUSURADA.getVal());%>",
            LEVANTADA: "<%out.print(Parametro.IdSituacionConexion_LEVANTADA.getVal());%>",
            SIN_CONEXION: "<%out.print(Parametro.IdSituacionConexion_SIN_CONEXION.getVal());%>"
        };
        var ID_TIPO_RECLAMO_PROBLEMA = {
            CONSUMO_MEDIDO: "<%out.print(Parametro.idTipoReclamoProblema_CONSUMO_MEDIDO.getInt());%>",
            ASIGNACION_CONSUMO: "<%out.print(Parametro.idTipoReclamoProblema_ASIGNACION_CONSUMO.getInt());%>",
            CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR: "<%out.print(Parametro.idTipoReclamoProblema_CONSUMO_ATRIBUIBLE_USUARIO_ANTERIOR.getInt());%>",
            NEGATIVA_INJUSTIFICADA_FRACCIONAMIENTO: "<%out.print(Parametro.idTipoReclamoProblema_NEGATIVA_INJUSTIFICADA_FRACCIONAMIENTO.getInt());%>"
        };
        var ID_SUBTIPO_FACTURACION = {
            CONSUMO_MEDIDO: "<%out.print(Parametro.idSubTipoFacturacion_CONSUMO_MEDIDO.getInt());%>",
            CONSUMO_PROMEDIO: "<%out.print(Parametro.idSubTipoFacturacion_CONSUMO_PROMEDIO.getInt());%>",
            ASIGNACION_CONSUMO: "<%out.print(Parametro.idSubTipoFacturacion_ASIGNACION_CONSUMO.getInt());%>"
        };

        var RECLAMO_PROBLEMA = {
            RECLAMO: "<%out.print(Parametro.ReclamoProblema_RECLAMO.getInt());%>",
            PROBLEMA: "<%out.print(Parametro.ReclamoProblema_PROBLEMA.getInt());%>",
            RECLAMO_TODOS: "<%out.print(Parametro.ReclamoProblema_RECLAMO_TODOS.getInt());%>",
            PROBLEMA_TODOS: "<%out.print(Parametro.ReclamoProblema_PROBLEMA_TODOS.getInt());%>"
        };

        var ID_TIPO_PREDIO = {
            REAL: "<%out.print(Parametro.IdEstadoPredioT_REAL.getVal());%>",
            FACTIBLE: "<%out.print(Parametro.IdEstadoPredioT_FACTIBLE.getVal());%>",
            POTENCIAL: "<%out.print(Parametro.IdEstadoPredioT_POTENCIAL.getVal());%>",
            ANULADO: "<%out.print(Parametro.IdEstadoPredioT_ANULADA.getVal());%>"
        };

        var ESTADO_VOUCHER = {
            SIN_CONFIRMAR: "<%out.print(Parametro.idEstadoVoucherT_SIN_CONFIRMAR.getVal());%>",
            CONFIRMADO: "<%out.print(Parametro.idEstadoVoucherT_CONFIRMADO.getVal());%>"
        };

        var ESTADO_PREDIO = {
            REAL: "<%out.print(Parametro.IdEstadoPredioT_REAL.getVal());%>",
            FACTIBLE: "<%out.print(Parametro.IdEstadoPredioT_FACTIBLE.getVal());%>",
            POTENCIAL: "<%out.print(Parametro.IdEstadoPredioT_POTENCIAL.getVal());%>",
            ANULADO: "<%out.print(Parametro.IdEstadoPredioT_ANULADA.getVal());%>"
        };

        var ID_TIPO_CONOCIMIENTO_PROBLEMA = {
            CLIENTE: "<%out.print(Parametro.idTipoConocimietoProblema_CLIENTE.getVal());%>",
            NO_CLIENTE: "<%out.print(Parametro.idTipoConocimietoProblema_NO_CLIENTE.getVal());%>",
            MEDIO_COMUNICACION: "<%out.print(Parametro.idTipoConocimietoProblema_MEDIO_COMUNICACION.getVal());%>",
            CORREO_ELECTRONICO: "<%out.print(Parametro.idTipoConocimietoProblema_CORREO_ELECTRONICO.getVal());%>",
            OTRO: "<%out.print(Parametro.idTipoConocimietoProblema_OTRO.getVal());%>"
        };

        var ID_TIPO_DIAS = {
            DIAS_HABILES: "<%out.print(Parametro.IdTipoDiasT1_DIAS_HABILES.getVal());%>",
            DIAS_CALENDARIO: "<%out.print(Parametro.IdTipoDiasT1_DIAS_CALENDARIO.getVal());%>",
            HORAS: "<%out.print(Parametro.IdTipoDiasT1_HORAS.getVal());%>",
            INMEDIATO: "<%out.print(Parametro.IdTipoDiasT1_INMEDIATO.getVal());%>"
        };

        var ID_PRIORIDAD_ATENCION = {
            NORMAL: "<%out.print(Parametro.idPrioridadProblema_NORMAL.getVal());%>",
            URGENTE: "<%out.print(Parametro.idPrioridadProblema_URGENTE.getVal());%>",
            MUYURGENTE: "<%out.print(Parametro.idPrioridadProblema_MUYURGENTE.getVal());%>"
        };

        var TIPO_MEDIO_DESPACHO = {
            CISTERNA_PARTICULAR: "<%out.print(Parametro.IdTipoMedioDespachoT_CISTERNA_PARTICULAR.getVal());%>",
            CISTERNA_EPS: "<%out.print(Parametro.IdTipoMedioDespachoT_CISTERNA_EPS.getVal());%>",
            CILINDROS: "<%out.print(Parametro.IdTipoMedioDespachoT_CILINDROS.getVal());%>"
        };


        var PARAMETRO_EDITAR_NEGOCIACION = {
            RESOLUCION: "<%out.print(Parametro.parametroEditarNegociacion_RESOLUCION.getVal());%>",
            ACTA: "<%out.print(Parametro.parametroEditarNegociacion_ACTA.getVal());%>",
            RECIBOS: "<%out.print(Parametro.parametroEditarNegociacion_RECIBO.getVal());%>"
        };

        var TIPO_OPERACION_NEGOCIACION = {
            REGISTRO: "<%out.print(Parametro.idTipoOperacionNegociacion_REGISTRO.getVal());%>",
            EDICION: "<%out.print(Parametro.idTipoOperacionNegociacion_EDICION.getVal());%>"
        };

        var TIPO_SOLICITANTE_CONVENIO = {
            TITULAR: "<%out.print(Parametro.IdTipoSolicitanteConvenio_TITULAR.getVal());%>",
            INQUILINO: "<%out.print(Parametro.IdTipoSolicitanteConvenio_INQUILINO.getVal());%>",
            USUARIO_EFECTIVO_SERVICIO: "<%out.print(Parametro.IdTipoSolicitanteConvenio_USUARIO_EFECTIVO_SERVICIO.getVal());%>",
            REPRESENTANTE: "<%out.print(Parametro.IdTipoSolicitanteConvenio_REPRESENTANTE.getVal());%>",
            OTRO: "<%out.print(Parametro.IdTipoSolicitanteConvenio_OTRO.getVal());%>"
        };

        var TIPO_FILIACION = {
            ESPOSO: "<%out.print(Parametro.idTipoFiliacion_ESPOSO.getVal());%>",
            HIJO: "<%out.print(Parametro.idTipoFiliacion_HIJO.getVal());%>",
            PADRE: "<%out.print(Parametro.idTipoFiliacion_PADRE.getVal());%>",
            MADRE: "<%out.print(Parametro.idTipoFiliacion_MADRE.getVal());%>",
            OTROS: "<%out.print(Parametro.idTipoFiliacion_OTROS.getVal());%>"
        };

        var COLOR_MENSAJE = {
            SIMPLE: 0,
            AZUL: 1,
            VERDE: 2,
            ROJO: 3,
            GRANATE: 4
        };

        var TIPO_ENTREGA_NOTIFICACION = {
            PERSONAL: "<%out.print(Parametro.idTipoEntregaNotificacion_PERSONAL.getVal());%>",
            TERCERO: "<%out.print(Parametro.idTipoEntregaNotificacion_TERCERO.getVal());%>",
            BAJO_PUERTA: "<%out.print(Parametro.idTipoEntregaNotificacion_BAJO_PUERTA.getVal());%>",
            SIN_NOTIFICAR: "<%out.print(Parametro.idTipoEntregaNotificacion_SIN_NOTIFICAR.getVal());%>",
            EMAIL: "<%out.print(Parametro.idTipoEntregaNotificacion_EMAIL.getVal());%>"
        };
        var TIPO_VOLUMEN_PROMEDIO = {
            PROMEDIO_AUTOMATICO: "<%out.print(Parametro.idTipoVolumen_AUTOMATICO.getVal());%>",
            PROMEDIO_ASIGNADO: "<%out.print(Parametro.idTipoVolumen_ASIGNADO.getVal());%>"
        };
        var MEDIO_PAGO = {
            VENTANILLA: "<%out.print(Parametro.idMedioPagoT_VENTANILLA.getVal());%>",
            APLICACION_SALDO_FAVOR: "<%out.print(Parametro.idMedioPagoT_APLICACION_SALDO_FAVOR.getVal());%>",
            BANCO: "<%out.print(Parametro.idMedioPagoT_BANCO.getVal());%>",
            WEB: "<%out.print(Parametro.idMedioPagoT_WEB.getVal());%>"
        };

        var TIPO_SOLICITANTE_RECLAMO = {
            TITULAR_CONEXION: "<%out.print(Parametro.IdTipoSolicitanteReclamo_TITULAR_CONEXION.getVal());%>",
            PROPIETARIO_PREDIO: "<%out.print(Parametro.IdTipoSolicitanteReclamo_PROPIETARIO_PREDIO.getVal());%>",
            USUARIO_EFECTIVO_SERVICIO: "<%out.print(Parametro.IdTipoSolicitanteReclamo_USUARIO_EFECTIVO_SERVICIO.getVal());%>",
            REPRESENTANTE_LEGAL: "<%out.print(Parametro.IdTipoSolicitanteReclamo_REPRESENTANTE_LEGAL.getVal());%>",
            OTROS: "<%out.print(Parametro.IdTipoSolicitanteReclamo_OTROS.getVal());%>"
        };

        var DOCUMENTO_NOTIFICAR = {
            RESOLUCION_NEGOCIACION_RECLAMO: "<%out.print(Parametro.idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECLAMO.getVal());%>",
            RESOLUCION_NEGOCIACION_RECONSIDERACION: "<%out.print(Parametro.idTipoDocumentoNotificar_RESOLUCION_NEGOCIACION_RECONSIDERACION.getVal());%>",
            INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO: "<%out.print(Parametro.idTipoDocumentoNotificar_INSPECCION_INTERNA_EXTERNA_CONSUMO_ATIPICO.getVal());%>",
            REPARACION_FUGA_CONSUMO_ATIPICO: "<%out.print(Parametro.idTipoDocumentoNotificar_REPARACION_FUGA_CONSUMO_ATIPICO.getVal());%>",
            CUADRO_ANALITICO: "<%out.print(Parametro.idTipoDocumentoNotificar_CUADRO_ANALITICO.getVal());%>",
            RESPUESTA_SOLICITUD_FACTIBILIDAD: "<%out.print(Parametro.idTipoDocumentoNotificar_RESPUESTA_SOLICITUD_FACTIBILIDAD.getVal());%>",
            ENTREGA_RECIBO: "<%out.print(Parametro.idTipoDocumentoNotificar_ENTREGA_RECIBO.getVal());%>",
            CARTA_CLIENTE: "<%out.print(Parametro.idTipoDocumentoNotificar_CARTA_CLIENTE.getVal());%>"
        };

        var TIPO_CONEXION_ESPECIAL = {
            COMERCIAL: "<%out.print(Parametro.idTipoConexionEspecial_COMERCIAL.getVal());%>",
            PROPIEDAD_HORIZONTAL: "<%out.print(Parametro.idTipoConexionEspecial_PROPIEDAD_HORIZONTAL.getVal());%>",
            INDEPENDIZACION_CON_LEY_27157: "<%out.print(Parametro.idTipoConexionEspecial_INDEPENDIZACION_CON_LEY_27157.getVal());%>",
            INDEPENDIZACION_SIN_LEY_27157: "<%out.print(Parametro.idTipoConexionEspecial_INDEPENDIZACION_SIN_LEY_27157.getVal());%>",
            DOS_CONEXIONES_O_MAS: "<%out.print(Parametro.idTipoConexionEspecial_DOS_CONEXIONES_O_MAS.getVal());%>",
            ACUMULACION_PREDIO: "<%out.print(Parametro.idTipoConexionEspecial_ACUMULACION_PREDIO.getVal());%>",
            AMPLIACION_DE_DIAMETRO: "<%out.print(Parametro.idTipoConexionEspecial_AMPLIACION_DE_DIAMETRO.getVal());%>",
            REUBICACION_DE_CONEXIONES: "<%out.print(Parametro.idTipoConexionEspecial_REUBICACION_DE_CONEXIONES.getVal());%>",
            PILETAS_PUBLICAS: "<%out.print(Parametro.idTipoConexionEspecial_PILETAS_PUBLICAS.getVal());%>",
            PARA_SERVICIOS_TEMPORALES: "<%out.print(Parametro.idTipoConexionEspecial_PARA_SERVICIOS_TEMPORALES.getVal());%>",
            NUEVAS_HABILITACIONES_URBANAS: "<%out.print(Parametro.idTipoConexionEspecial_NUEVAS_HABILITACIONES_URBANAS.getVal());%>"
        };

        var CODIGO_ACCION_ATENCION_PROBLEMA = {
            REGISTRAR_CONFORMIDAD: "<%out.print(Parametro.codigoAccionAtencionProblema_REGISTRAR_CONFORMIDAD.getInt());%>",
            ENVIAR_NOTIFICACION_EMAIL: "<%out.print(Parametro.codigoAccionAtencionProblema_ENVIAR_NOTIFICACION_EMAIL.getInt());%>"
        };

        var ESTADO_USUARIO_POTENCIAL_VMA = {
            INGRESADO: "<%out.print(Parametro.idEstadoUsuaPotencialT_INGRESADO.getVal());%>",
            NOTIFICADO: "<%out.print(Parametro.idEstadoUsuaPotencialT_NOTIFICADO.getVal());%>",
            INSPECCIONADO: "<%out.print(Parametro.idEstadoUsuaPotencialT_INSPECCIONADO.getVal());%>",
            UND_REGISTRADO: "<%out.print(Parametro.idEstadoUsuaPotencialT_UND_REGISTRADO.getVal());%>",
            MONITOREADO: "<%out.print(Parametro.idEstadoUsuaPotencialT_MONITOREADO.getVal());%>"
        };

        var ESTADO_DESAGUE_INDUSTRIAL_VMA = {
            PENDIENTE: "<%out.print(Parametro.IdEstadoDesagueIndustrialInspeccionT_PENDIENTE.getVal());%>",
            FACTURADA: "<%out.print(Parametro.IdEstadoDesagueIndustrialInspeccionT_FACTURADA.getVal());%>",
            NO_AFECTO: "<%out.print(Parametro.IdEstadoDesagueIndustrialInspeccionT_NOAFECTOAFACTURACION.getVal());%>",
            STAND_BY: "<%out.print(Parametro.IdEstadoDesagueIndustrialInspeccionT_STANDBY.getVal());%>",
            TERMINADO: "<%out.print(Parametro.IdEstadoDesagueIndustrialInspeccionT_TERMINADA.getVal());%>"
        };

        var PARAMETROS_UND_GENERAL = {
            ANEXO2_POTENCIAL_DE_HIDROGENO: "<%out.print(Parametro.idAnexo02_POTENCIAL_DE_HIDROGENO.getVal());%>",
            ANEXO2_TEMPERATURA: "<%out.print(Parametro.idAnexo02_TEMPERATURA.getVal());%>"
        };
        
        var ESTADO_PADRON_DESABASTECIMIENTOS = {
            CARGADO: "<%out.print(Parametro.idEstadoPadronDesabastecimientoT_CARGADO.getVal());%>",
            PROCESADO: "<%out.print(Parametro.idEstadoPadronDesabastecimientoT_PROCESADO.getVal());%>",
            ANULADO: "<%out.print(Parametro.idEstadoPadronDesabastecimientoT_ANULADO.getVal());%>"
        };
        
        var TIPO_SOLICITANTE_AFILIAR_RECIBO_DIGITAL = {
            TITULAR: "<%out.print(Parametro.idTipoSolicitanteReciboDigital_TITULAR.getVal());%>",
            REPRESENTANTE: "<%out.print(Parametro.idTipoSolicitanteReciboDigital_REPRESENTANTE_LEGAL.getVal());%>",
            OTROS: "<%out.print(Parametro.idTipoSolicitanteReciboDigital_OTROS.getVal());%>"
        };
        
        
        var TIPO_PLATAFORMA = {
            SISGECO: "<%out.print(Parametro.idTipoPlataformaT_SISGECO.getVal());%>",
            PAGINA_WEB: "<%out.print(Parametro.idTipoPlataformaT_PAGINA_WEB.getVal());%>",
            APP: "<%out.print(Parametro.idTipoPlataformaT_APP.getVal());%>"
        };
        
    </script>
</compress:html>
