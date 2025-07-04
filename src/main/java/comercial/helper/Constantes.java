/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package comercial.helper;

/**
 *
 * @author Pk
 */
public class Constantes {
    //CORREOS
    public static final String CORREO_SISGECO = "sisgecoepsgrausa@gmail.com";
    public static final String CONTRASENIA_CORREO_SISGECO = "itkobdwnkqjuulop";
    public static final String CORREO_TEST_PK = "denyls@hotmail.com";
    //===============================SOLICITUD DE CONVENIO
    //MENSAJES DE A VALIDAR SUMINISTRO
    public static final String MENSAJE_GET_INDICAR_DEBE_REGISTRARSE_CONVENIO_DU = "A TRAVÉS DE NUESTRA PÁGINA INSTITUCIONAL";
    public static final String MENSAJE_SET_INDICAR_DEBE_REGISTRARSE_CONVENIO_DU = "<a href='https://epsgrau.pe/webpage/oficinavirtual/fraccionamiento/'>AQUI</a>";
    public static final String MENSAJE_SET_INDICAR_CARTERA_SUMINISTRO_NO_PERMITE_ESA_CANTIDAD_RECIBOS = "SUMINISTRO NO PUEDE HACER CONVENIO SOLO CON ";
    public static final String MENSAJE_NO_COINCIDENCIA_NOMBRE_TITULAR_INGRESADO_CON_REGISTRADO_SISTEMA = "NOMBRE DE TITULAR DEL SUMINISTRO INGRESADO NO COINCIDE CON EL REGISTRADO EN EL SISTEMA";    
    //MENSAJES AL CONFIRMAR CORREO
    public static final String MENSAJE_TOKEN_NO_ENCONTRADO = "TOKEN DE AFILIACIÓN NO ENCONTRADO";
    public static final String MENSAJE_ENLACE_YA_CONFIRMADO = "YA SE CONFIRMÁ ANTERIORMENTE CON ESTE ENLACE.";
    public static final String MENSAJE_EXPIRACION_TIEMPO_CONFIRMACION = "YA EXPIRÓ EL TIEMPO DE ESPERA PARA LA CONFIRMACIÓN.";
    public static final String MENSAJE_ESTADO_SOLICITUD_INCORRECTO = "EL ESTADO DE LA SOLICITUD NO PERMITE CONFIRMAR: ";
    //NO SE CONFIRMA CORREO
    public static final String SOLICITANTE_NO_CONFIRMO_POR_CORREO_SOLICITUD = "EL SOLICITANTE NO CONFIRMÓ POR CORREO EL REGISTRO DE LA SOLICITUD";
    public static final String OBSERVACION_SOLICITUD_CONVENIO = "EN EL LAPSO DE 24 HORAS HÁBILES LE INFORMAREMOS A SU DIRECCION ELECTRÓNICA SI SU SOLICITUD HA SIDO ACEPTADA O DENEGADA.";
    //CODIGOS PARA CORREO
    public static final String CODIGO_PARA_CORREO_SOLICITUD_CONVENIO = "SC";    
    //PLANTILLAS
    public static final String PLANTILLA_MENSAJE = "mensaje";
    //===============================PROBLEMAS
    public static final String PLANTILLA_RESPUESTA_PROBLEMA = "respuesta-problema";
    public static final String PLANTILLA_CONFIRMACION_ATENCION_PROBLEMA = "confirmacion-atencion-problema";
    public static final String PLANTILLA_CONFIRMACION_ATENCION_PROBLEMA_EMAIL = "confirmacion-atencion-problema_email";
    public static final String PLANTILLA_CONFIRMACION_ATENCION_PROBLEMA_OBSERVACION = "confirmacion-atencion-problema_observacion";
    //CODIGOS PARA CORREO    
    public static final String PR_CODIGO_PARA_CORREO = "PR";
    public static final String PR_NOMBRE_ARCHIVO_ENVIAR_CORREO = "PROBLEMA Nro ";
    public static final String PR_TITULO_EMAIL_SOLICITANTE = "REGISTRO DE PROBLEMA Nro ";
    public static final String PR_TITULO_EMAIL_SOLICITANTE_2 = "NOTIFICACIÓN DE SOLICITUD DE PROBLEMA ";
    public static final String PR_TITULO_EMAIL_SOLICITANTE_FORMATO1 = "(FORMATO 1) Nro "; 
    public static final String PR_TITULO_EMAIL_SOLICITANTE_ANEXO6 = "(ANEXO 6) Nro "; 
    public static final String PR_MENSAJE_CUERPO_EMAIL_INICIO = "Estimado(a) usuario(a) mediante el presente procedemos a notificarle el ";
    public static final String PR_MENSAJE_CUERPO_EMAIL_REGISTRO = "SE REGISTRÓ EL PROBLEMA Nro ";    
    public static final String PR_MENSAJE_CUERPO_EMAIL_REGISTRO_2 = "registro de su solicitud de problema ";
    public static final String PR_MENSAJE_CUERPO_EMAIL_TIPOLOGIA = " por la tipología ";
    public static final String PR_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ = "Se le ha enviado la copia del problema como archivo adjunto.";
    public static final String PR_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ_2 = ", de la cual se adjunta copia digital.";
    public static final String PR_MENSAJE_CUERPO_EMAIL_PLAZO_CONFORMIDAD = "Asimismo, le solicitamos que nos responda el presente dando conformidad a la recepción de la indicada solicitud en el lapso de tres (3) días hábiles, caso contrario daremos por bien notificada la misma.";    
    //MENSAJES AL RESPONDER CLIENTE EMAIL DE ATENCION    
    public static final String PR_MENSAJE_ENLACE_CONFORMIDAD_YA_USADO = "YA SE USO ANTERIORMENTE ESTE ENLACE PARA INDICAR SU CONFORMIDAD.";
    public static final String PR_MENSAJE_ENLACE_INCONFORMIDAD_YA_USADO = "YA SE USO ANTERIORMENTE ESTE ENLACE PARA INDICAR SU INCONFORMIDAD.";
    public static final String PR_MENSAJE_YA_RESPONDIO_ATENCION_INDICANDO_CONFORMIDAD = "USTED YA RESPONDIÓ LA ATENCION DE ESTE PROBLEMA INDICANDO QUE ESTA CONFORME.";
    public static final String PR_MENSAJE_YA_RESPONDIO_ATENCION_INDICANDO_INCONFORMIDAD = "USTED YA RESPONDIÓ LA ATENCIÓN DE ESTE PROBLEMA INDICANDO QUE ESTA INCONFORME.";
    public static final String PR_TITULO_EMAIL_CONFIRMACION = "CONFIRMACIÓN DE ATENCIÓN DE PROBLEMA Nro ";
    public static final String PR_TITULO_EMAIL_CONFIRMACION_2 = "NOTIFICACIÓN DE LA ATENCIÓN Y/O SOLUCIÓN DE LA SOLICITUD DE PROBLEMA ";
    public static final String PR_OBSERVACION_SUPERA_NUM_MAX_CARACTERES_PERMITIDOS = "LA OBERVACION INGRESADA SUPERA EL NUMERO MÁXIMO DE CARACTERES PERMITIDOS";
    //===============================RECLAMOS SISGECO Y OFICINA VIRTUAL
    public static final String OBSERVACION_SOLICITUD_RECLAMO = "EN EL LAPSO DE 24 HORAS HÁBILES LE NOTIFICAREMOS EL FORMATO 2 DEL RECLAMO, UNA VEZ CONFIRMADO QUE LA SOLICITUD NO PRESENTA INCONSISTENCIAS O FALTANTES. CASO CONTRARIO NOS COMUNICAREMOS USTED PARA LA CORRESPONDIENTE SUBSANACIÓN.";
    public static final String PLANTILLA_RESPUESTA_REGISTRO_RECLAMO = "respuesta-registro-reclamo";
    public static final String RR_CODIGO_PARA_CORREO = "RR";    
    public static final String RR_MENSAJE_CUERPO_EMAIL_REGISTRO = "SE REGISTRÓ EL RECLAMO Nro ";
    public static final String RR_MENSAJE_CUERPO_EMAIL_REGISTRO_2 = "NOTIFICACIÓN ELECTRÓNICA DE SOLICITUD DE RECLAMO Nro ";
    public static final String RR_MENSAJE_CUERPO_EMAIL_SOLICITUD = "A PARTIR DE LA SOLICITUD Nro ";    
    public static final String RR_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ = "Se le ha enviado la copia del reclamo como archivo adjunto.";
    public static final String PLANTILLA_RESPUESTA_FINALIZACION_RECLAMO = "respuesta-finalizacion-reclamo"; // FINALIZACION RECLAMO
    public static final String FR_MENSAJE_CUERPO_EMAIL_REGISTRO = "SE REGISTRÓ LA FINALIZACIÓN DEL RECLAMO Nro "; // FINALIZACION RECLAMO
    public static final String PLANTILLA_CONFIRMACION_EMAIL_RECLAMO = "respuesta-confirmacion_email_reclamo";
    //===============================RECURSO DE RECONSIDERACION SISGECO Y OFICINA VIRTUAL    
    public static final String PLANTILLA_RESPUESTA_REGISTRO_RECURSO_RECONSIDERACION = "respuesta-registro-recurso-reconsideracion";
    public static final String RRR_CODIGO_PARA_CORREO = "RRR"; // REGISTRO DE RECURSO DE RECONSIDERACION    
    public static final String RRR_MENSAJE_CUERPO_EMAIL_REGISTRO = "SE REGISTRÓ EL RECURSO DE RECONSIDERACIÓN Nro ";        
    public static final String RRR_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ = "Se le ha enviado la copia del recurso de reconsideracion (Formato 8) como archivo adjunto.";            
    //===============================FACTIBILIDAD
    public static final String OBSERVACION_SOLICITUD_FACTIBILIDAD = "EN EL LAPSO DE 72 HORAS HÁBILES LE INFORMAREMOS A SU DIRECCION ELECTRÓNICA SI SU SOLICITUD HA SIDO ACEPTADA O DENEGADA.";
    //===============================IMPUGNACION
    public static final String OBSERVACION_SOLICITUD_IMPUGNACION = "EN EL LAPSO DE 24 HORAS HÁBILES LE NOTIFICAREMOS EL FORMATO 8 o 9, SEGÚN CORRESPONDA, UNA VEZ CONFIRMADO QUE LA SOLICITUD NO PRESENTA INCONSISTENCIAS O FALTANTES. CASO CONTRARIO NOS COMUNICAREMOS USTED PARA LA CORRESPONDIENTE SUBSANACIÓN.";
    //===============================QUEJA
    public static final String PLANTILLA_RESPUESTA_REGISTRO_QUEJA = "respuesta-registro-queja";            
    public static final String QU_CODIGO_PARA_CORREO = "QU";
    public static final String QU_NOMBRE_ARCHIVO_ENVIAR_CORREO = "QUEJA Nro ";
    public static final String QU_TITULO_EMAIL_SOLICITANTE = "REGISTRO DE QUEJA Nro ";
    public static final String QU_MENSAJE_CUERPO_EMAIL_REGISTRO = "SE REGISTRÓ LA QUEJA Nro ";
    public static final String QU_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ = "Se le ha enviado la copia de la queja como archivo adjunto.";
    //===============================QUEJA
    public static final String IN_MENSAJE_CUERPO_EMAIL_REGISTRO = "Se ha reportado la incidencia Nro ";
    public static final String IN_MENSAJE_CUERPO_EMAIL_TIPO = " de tipo ";
    public static final String PLANTILLA_RESPUESTA_REGISTRO_INCIDENCIA = "respuesta-registro-incidencia";
    public static final String IN_CODIGO_PARA_CORREO = "IN";
    public static final String IN_TITULO_EMAIL_SOLICITANTE = "REPORTE DE INCIDENCIA  Nro ";
    //===============================ACTA DE NEGOCIACION
    public static final String PLANTILLA_RESPUESTA_REGISTRO_ACTA_NEGOCIACION = "respuesta-registro-acta-negociacion";
    public static final String AN_MENSAJE_CUERPO_EMAIL_REGISTRO = "SE REGISTRÓ EL ACTA DE NEGOCIACIÓN Nro ";
    public static final String OBSERVACION_SOLICITUD_SERVICIO_WEB = "EN EL LAPSO DE 24 HORAS HÁBILES LE NOTIFICAREMOS, UNA VEZ CONFIRMADO QUE LA SOLICITUD NO PRESENTA INCONSISTENCIAS O FALTANTES. CASO CONTRARIO NOS COMUNICAREMOS USTED PARA LA CORRESPONDIENTE SUBSANACIÓN.";
    //public static final String AN_MENSAJE_CUERPO_EMAIL_COPIA_DOC_ADJ = "Se le ha enviado la copia del acta de negociacion como archivo adjunto.";
    //===============================TIKCET DE PAGO
    public static final String TITULO_TICKET = "TICKET DE PAGO";
    public static final String NOMBRE_EMPRESA = "EPS GRAU  S.A.";
    public static final String RUC_EMPRESA = "RUC: 20102762925";
    public static final int NUM_COLUMNAS_PAPEL = 40;
    public static final String SANGRIA_REIBOS_CABECERA = "     ";
    public static final String SANGRIA_REIBOS_DETALLE = "  ";
    public static final String SANGRIA_REIBOS_DETALLE_IMPORTE = "      ";  
    public static final String SANGRIA_REIBOS_TOTALES = "             ";     
    public static final String DISPOSICION_MINISTERIO_VIVIENDA = "POR DISPOSICIÓN (MINISTERIO DE VIVIENDA)";
    public static final String EXITO = "ÉXITO";
    
    public static String getRRMensajeCuerpoEmail(Long numeroSolicitudReclamo){
        return "Se le informa que después de la verificación de la información que nos envió en la solicitud Nro " + numeroSolicitudReclamo + " se ha admitido y registrado su reclamo. ";
    }
    
    public static String getRRMensajeCuerpoEmail2(Long idCorrReclamo, String desTipologia){
        return "Estimado(a) usuario(a) mediante el presente procedemos a notificarle el registro de su solicitud de reclamo Nro " + idCorrReclamo + " por la tipología " + desTipologia + " Se le adjunta en el correo una copia digital." ;
    }
    
    public static String getANMensajeCuerpoEmail(String docummentoNegociado){
        return "Mediante el presente se le notifica en archivo adjunto lo indicado en el asunto de esta comunicación. Dicha acta corresponde al procedimiento de atención del " + docummentoNegociado + ". Finalmente, le solicitamos que en el lapso de dos días hábiles nos confirme la recepción del presente. Atentamente.";
    }
    
    public static String getFRMensajeCuerpoEmail(Long idCorrReclamo, String tipologiaReclamo, String tipologiaaReclamo){
        return "Mediante el presente se le notifica la finalización por plazo vencido para presentar impugnación del proceso del reclamo Nro " + idCorrReclamo + " interpuesto el dia "  + tipologiaaReclamo + " de tipología " + tipologiaReclamo;
    }
    
    public static String getRRRMensajeCuerpoEmail2(Long idCorrRecursoReconsideracion, Long idCorrReclamo, String desTipologia){
        return "Estimado(a) usuario(a) mediante el presente procedemos a notificarle el registro de su recurso de reconsideracion Nro "  + idCorrRecursoReconsideracion + " del reclamo Nro " + idCorrReclamo + " por la tipología " + desTipologia + " Se le adjunta en el correo una copia digital." ;
    }
}
