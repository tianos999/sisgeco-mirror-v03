var dataReprISSF_Mac;
var existeReprISSF_Mac = false;
var esOficioISSF_Mac = false;
var esSuministroISSF_Mac = false;
var serviciosAceptadosISSF_Mac = false;
var tablaDA_ISSF_Mac = "#tablaDocAdjISSF_Mac";
var pTablaDA_ISSF_Mac = "#ptablaDocAdjISSF_Mac";
var dataOficioServicios_ISSF_Mac;
var txtCantActISSF_Mac = "txtCantColISSF_Mac";
var listaAsientoServicioValidadoLocalISSF_Mac = [];
var arrayTipoUsoPred = [];
var docadjTabla = [];
//var listaDocumentosAdjuntosISSF_Mac = $("#tablaDA_ISSF_Mac").jqGrid("getGridParam","data");
var listaDocumentosAdjuntosISSF_Mac; // = getListaDocumentosAdjuntosISSF_Mac(); 
var TAB_ISSF_Mac = {
    SERVICIOS: 0,
    SOLICITANTE: 1,
    REPRESENTANTE: 2,
    PREDIO: 3,
    COMPLEMENTARIOS: 4,
    DOCUMENTOS_ADJUNTOS: 5
};
//CONSIDERAR QUE LOS DOCUMENTOS ADJUNTOS AQU� SON LOS QUE SE VEN LA OFICINA VIRUAL, SI AGREGA O QUITA ALGUNO DEBEN MODIFICAR EL DE LA OFICINA VIRTUAL
var lista_documentos_adjuntos={
    documento_id_1:1,//Copia simple de la partida registral de inscripci�n de la propiedad del inmueble en la que figure como propietario actual el solicitante
    documento_id_2:2,//Certificado de b�squeda catastral emitido por la oficina de registros p�blicos de su jurisdicci�n y que certifique que el predio no se encuentre inscrito
    documento_id_3:3,//Copia simple de la escritura p�blica del contrato de compra-venta del inmueble en la que figure como propietario actual el solicitante
    documento_id_4:4,//Copia simple del certificado o constancia de posesi�n emitida por la municipalidad
    documento_id_5:5,//Copia simple del Documento Nacional de Identidad
    documento_id_7:7,//Certificado de vigencia de poder expedido por la oficina de Registros P�blicos
    documento_id_9:9,//Acta de eleccion del representante suscrita por m�s del 50% de los propietarios
    documento_id_10:10,//Plano de ubicaci�n o croquis
    documento_id_19:19,//Plano o esquema que muestre por donde pasar�an las tuber�as de agua potable y alcantarillado sanitario 
    documento_id_22:22,//Resumen de sistema de tratamiento y evacuaci�n de las aguas residuales
    documento_id_23:23,//Plano o esquema que se�ale el �rea para:</br>-Ubicaci�n del medidor general</br>-Ubicaci�n del medidor individual</br>-Ubicaci�n de la cistema general, cistemas individuales, equipos de bombeo y linea de descarga respectiva</br>-Ubicaci�n del medidir totalizador: Que mide el consumo total de cada edificio del conjunto habitacional
    documento_id_24:24,//Esquema que muestre el dise�o de las salidas del alcantarillado
    documento_id_25:25,//Descripci�n de la servidumbre pactada o legal, inscrita debidamente en Registros P�blicos
    documento_id_26:26,//Acuerdo del porcentaje del prorrateo  por los consumos de los servicios comunes que asumir� cada unidad de uso individual
    documento_id_27:27,//Constancia expedita por la Junta de Propietarios o por representante del 100% de propietarios, que el solicitante no tiene deuda
    documento_id_28:28,//En caso de no exigir Junta de Propietarios, constancia con la determinaci�n del porcentaje del prorrateo de consumos, la cual podr� ser firmada por el representante elegido por el 100% de los propietarios
    documento_id_29:29,//El propietario o poseedor de la parte del predio por donde ingresa la conexi�n de agua potable o alcantarillado sanitario, ser� el Titular de la Conexi�n existente
    documento_id_30:30,//El propietario o poseedor de la otra parte del predio deber� presentar un solicitud de acceso y factibilidad
    documento_id_31:31,//Constancia de un ingeniero sanitario en la que certifique la viabilidad de la solicitud
    documento_id_32:32,//Solicitud de factibilidad para el retiro de conexiones existentes
    documento_id_33:33,//Copia simple de la partida registral de inscripci�n de la acumulaci�n, si usuario solicia ampliaci�n de di�metro de la conexi�n
    documento_id_34:34,//Solicita de ampliaci�n de di�metro de la conexi�n existente
    documento_id_35:35,//La EPS GRAU S.A determinar� la amplicaci�n del di�metro de la conexi�n domiciliaria, asumiendo el titular de la conexi�n domiciliaria, los costos respectivos
    documento_id_36:36,//Solicitud de reubicacion de conexiones existentes
    documento_id_37:37,//Croquis donde se se�ale la ubicacion actual y el espacio hacia donde se movera la conexi�n
    documento_id_38:38,//Copia de acta de acuerdo para solicitar pileta p�blica y padr�n de socios con nombre, direcci�n, DNI y firma respectiva
    documento_id_39:39,//Plano de ubicaci�n y lotizaci�n
    documento_id_40:40,//Acta de compromiso de pago por parte del responsable de la conexi�n
    documento_id_41:41,//Requerir al usuario la entrega de una garantia
    documento_id_42:42,//Copia del DNI del representante
    documento_id_43:43,//Copia del ticket de pago del servicio colateral correspondiente
    documento_id_44:44,//El presidente presenta copia simple de la partida registral donde conste su nombramiento
    documento_id_45:45,//Memoria descriptiva de instalacion sanitarias internas de agua y desague firmada por ingeniero sanitario colegiado y habilitado
    documento_id_46:46,//Plano de instalaciones sanitarias internas de agua y desag�e, firmada por ingeniero sanitario colegiado y habilitado
    documento_id_47:47,//Resoluci�n de la Autoridad Nacional del Agua que otorga la licencia de uso de agua
    documento_id_48:48,//Memoria descriptiva de los sistemas de agua y desague, firmada por ingeniero sanitario colegiado y habilitado, precisando los vol�menes considerados para el dise�o
    documento_id_49:49,//Plano de instalaciones sanitarias internas (Desag�e), firmado por ingeniero sanitario colegiado y habilitado
    documento_id_50:50,//otros documentos
    documento_id_51:51, //Carta poder simple, donde se deber� establecer expresadamente las facultades que le son conferidas al representante
    documento_id_52:52,//La memoria descriptiva del proyecto de habilitacion urbana
    documento_id_53:53 //Certificado de vigencia de poder emitido por la SUNARP, dode deber� indicarse las facultades que �ste tiene que celebrar contratos a nombre de su representada
};
var clienteEncontrado = false;
function after_ready_mac_ingresSoliciudServicioFact(fecha, listaDocAdj){ 
    listaDocumentosAdjuntosISSF_Mac = listaDocAdj;
    obtenerDatosFaltantesSolicitudISSF_Mac();
    crearComponentesISSF_Mac(fecha);
    iniciarISSF_Mac();
    crearDialogFactura_ISSF();
    $('#div_2_BusquedaSuministroISSF_Mac').hide();
    $('#div_3_BusquedaSolAnteriorISSF_Mac').hide();

    buscaEscogeOficioRespuesta({
        input: '#txtNumContratoISSF_Mac',
        btn: '#btnBuscarXNumContratoISSF_Mac',
        idCorrZonal: "#txtIdCorrZonalISSF_Mac",
        descZonal: "#txtDescZonalISSF_Mac"
    });

    dataReprISSF_Mac = null;
    existeReprISSF_Mac = false;
    esOficioISSF_Mac = false;
    esSuministroISSF_Mac = false;
    adco("#txtmesesPredISSF_Mac",false);
    adco("#txtOtherDescripcionPredISSF_Mac",false);  //text para especificar la situacion del predio
    $("#btnAceptarISSF_Mac").button();
    $("#btnBuscarClienteSoliISSF_Mac").button();
    $("#btnBuscarClienteReprISSF_Mac").button();
    $("#btnImpSolISSF_Mac").button();
    $("#btnImpRcbISSF_Mac").button();
    $("#btnBuscarSuministroISSF_Mac").button();
    $("#btnBuscarSolAnteriorISSF_Mac").button();
    $("#btnNuevoISSF_Mac").button();
    $("#btnSalirISSF_Mac").button();
    $("#btnAddServicioISSF_Mac").button();
    $("#btnAceptarDirSoliISSF_Mac").button();
    $("#btnAceptarDirReprISSF_Mac").button();
    $("#btnAceptarDirPredISSF_Mac").button();
    $("#btnImpSolISSF_Mac").button("option", "disabled", true);
    $("#btnImpRcbISSF_Mac").button("option", "disabled", true);
    $("#btnAsignarTipoUsoPred").button();
    $("#btnDocAdjISSF_Mac").button();
    $("#txtIdServicioISSF_Mac").focus();
    $("#btnBuscarXNumContratoISSF_Mac").button();
    $("#txtNumContratoISSF_Mac").mask("9999-9999", {
        placeholder: "0"
    });
    $(".btnx120e").button();
    estilizaBoton("#btnBuscarXNumContratoISSF_Mac", BTN.BUSCAR);
    estilizaBoton("#btnImpSolISSF_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnImpRcbISSF_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarSuministroISSF_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarSolAnteriorISSF_Mac", BTN.BUSCAR);
    estilizaBoton("#btnNuevoISSF_Mac", BTN.NUEVO);
    estilizaBoton("#btnSalirISSF_Mac", BTN.ATRAS_REGRESAR);
    estilizaBoton("#btnAddServicioISSF_Mac", BTN.AGREGAR);
    estilizaBoton("#btnAceptarISSF_Mac", BTN.GUARDAR);
    estilizaBoton("#btnBuscarClienteSoliISSF_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteReprISSF_Mac", BTN.BUSCAR);
    estilizaBoton("#btnAceptarDirSoliISSF_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirPredISSF_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnDocAdjISSF_Mac", BTN.BUSCAR);
    estilizaBoton(".btnx120e", BTN.ELIMINAR);
    estilizaBoton("#btnAsignarTipoUsoPred", BTN.AGREGAR);    

    saltoSiguiente("#txtCantServicioISSF_Mac", "#btnAddServicioISSF_Mac");
    saltoSiguiente("#txtNombresSoliISSF_Mac", "#txtApePatSoliISSF_Mac", 'car');
    saltoSiguiente("#txtApePatSoliISSF_Mac", "#txtApeMatSoliISSF_Mac", 'car');
    saltoSiguiente("#txtApeMatSoliISSF_Mac", "#txtTelCellSoliISSF_Mac", 'car');
    saltoSiguiente("#txtRazSocialSoliISSF_Mac", "#txtTelCellSoliISSF_Mac", 'car');
    saltoSiguiente("#txtTelCellSoliISSF_Mac", "#txtTelFijoSoliISSF_Mac", 'car');
    saltoSiguiente("#txtTelFijoSoliISSF_Mac", "#txtEmailSolISSF_Mac", 'car');
    saltoSiguiente("#txtEmailSolISSF_Mac", "#txtNumZonaSoliISSF_Mac", null, null, function ()  {
        if (isNotVacio($("#txtEmailSolISSF_Mac").val())) {
            if (!valida_email($("#txtEmailSolISSF_Mac").val())) {
                $("#lblMsjeEmailSolISSF_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailSolISSF_Mac").focus();
                return;
            } else {
                $("#lblMsjeEmailSolISSF_Mac").html("");
            }
        }
    });
    saltoSiguiente("#txtMznSoliISSF_Mac", "#txtLoteSoliISSF_Mac", 'car');
    saltoSiguiente("#txtLoteSoliISSF_Mac", "#txtNumeroSoliISSF_Mac", 'car', null, function() {
        var texto = $('#txtLoteSoliISSF_Mac').val();
        if (texto.length == 1) {
            if (!isNaN(texto)) {
                if (texto > 0) $('#txtLoteSoliISSF_Mac').val('0' + texto);
                else $('#txtLoteSoliISSF_Mac').val('');
            }
        }
    });
    saltoSiguiente("#txtNumeroSoliISSF_Mac", "#txtRefDirSoliISSF_Mac");
    saltoSiguiente("#txtRefDirSoliISSF_Mac", "#btnAceptarDirSoliISSF_Mac", 'car');
    saltoSiguiente("#txtNombresReprISSF_Mac", "#txtApePatReprISSF_Mac", 'car');
    saltoSiguiente("#txtApePatReprISSF_Mac", "#txtApeMatReprISSF_Mac", 'car');
    saltoSiguiente("#txtApeMatReprISSF_Mac", "#txtTelCellReprISSF_Mac", 'car');
    saltoSiguiente("#txtTelCellReprISSF_Mac", "#txtTelFijoReprISSF_Mac", 'car');
    saltoSiguiente("#txtTelFijoReprISSF_Mac", "#txtEmailReprISSF_Mac", 'car');
    saltoSiguiente("#txtEmailReprISSF_Mac", "#txtNumZonaReprISSF_Mac", 'car', null, function() {
        if (isNotVacio($("#txtEmailReprISSF_Mac").val())) {
            if (!valida_email($("#txtEmailReprISSF_Mac").val())) {
                $("#lblMsjeEmailReprISSF_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailReprISSF_Mac").focus();
                return;
            } else $("#lblMsjeEmailReprISSF_Mac").html("");            
        }
    });
    //saltoSiguiente("#txtMznReprISSF_Mac" , "#txtLoteReprISSF_Mac", 'car');
    saltoSiguiente("#txtLoteReprISSF_Mac", "#txtNumeroReprISSF_Mac", 'car');
    saltoSiguiente("#txtNumeroReprISSF_Mac", "#txtRefDirReprISSF_Mac");
    saltoSiguiente("#txtRefDirReprISSF_Mac", "#btnAceptarDirReprISSF_Mac", 'car');
    //saltoSiguiente("#txtMznPredISSF_Mac", "#txtLotePredISSF_Mac");
    saltoSiguiente("#txtLotePredISSF_Mac", "#txtNumeroPredISSF_Mac", null, null, function() {
        var texto = $('#txtLotePredISSF_Mac').val();
        if (texto.length == 1) {
            $('#txtLotePredISSF_Mac').val('0' + texto);
        }
    });
    saltoSiguiente("#txtNumeroPredISSF_Mac", "#txtRefDirPredISSF_Mac");
    saltoSiguiente("#txtRefDirPredISSF_Mac", "#btnAceptarDirPredISSF_Mac");
    saltoSiguiente("#txtNumInscripcionISSF_Mac", "#btnBuscarSuministroISSF_Mac", 'num');
    saltoSiguiente("#txtNumSolAnteriorISSF_Mac", "#btnBuscarSolAnteriorISSF_Mac", 'num');
    saltoSiguiente("#txtNumContratoISSF_Mac", "#txtIdCorrZonalISSF_Mac");
    saltoSiguiente("#txtDesConexionEspecialPredISSF_Mac", "#rdoVigenciaConexionPermanenteISSCT_Mac");
    saltoSiguiente("#txtRefDirPredISSF_Mac", "#btnAceptarDirPredISSF_Mac");
    saltoSiguiente("#btnAceptarDirPredISSF_Mac", "#txtIdServicioSolPredISSF_Mac");
    saltoSiguiente("#txtIdServicioSolPredISSF_Mac", "#txtIdConexionEspecialPredISSF_Mac");
    //    registrarFechasDependientes("txt_fecha_vencimiento_ISSF_Mac",null, null,null ,null, false);

    buscaEscogeSuministro({
        input: "#txtNumInscripcionISSF_Mac",
        btn: "#btnBuscarSuministroISSF_Mac"
    });
    buscaEscogeDocumento({
        input: "#txtNumSolAnteriorISSF_Mac",
        btn: "#btnBuscarSolAnteriorISSF_Mac",
        tipo: TIPO_DOC_BED.SOLICITUD
    });
    $("#rdoVigenciaConexionPermanenteISSCT_Mac").click(function () {   //EN CASO DE QUE SE SELECCIONE PERMANENTE
        $("#txtmesesPredISSF_Mac").val("");
        adco("#txtmesesPredISSF_Mac",false);
    });
    $("#rdoVigenciaConexionTemporalISSCT_Mac").click(function () {   //EN CASO DE QUE SE SELECCIONE PERMANENTE
        adco("#txtmesesPredISSF_Mac",true);
    });
    $("#btnDocAdjISSF_Mac").click(function() {
        console.log("btnDocAdjISSF_Mac.click");
        var docadj = getDocAdjObligatoriosFactISSF_Mac();
        for (var i in docadj) {
            console.log("docadj: " + docadj[i]);
        }
        setObligatoriosDA_Mac_Solicitud_Factibilidad(tablaDA_ISSF_Mac, false, null);
        setObligatoriosDA_Mac_Solicitud_Factibilidad(tablaDA_ISSF_Mac, true, docadj);
    });
    $("#tPredISSF_Mac").click(function () {
        var listaActividades = eval($("#listActividadesISSF_Mac").getGridParam('data'));
        var j = 0;
        for (var i in listaActividades) {//FALTA ANALIZAR AQUI
            if ((listaActividades[i].id == SERVICIOS.FACT_AGUA || listaActividades[i].id == SERVICIOS.FACT_AGUA_1a3UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_4a100UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_101a500UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_500aMasUU) && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) == 0) j++;            
            if ((listaActividades[i].id == SERVICIOS.FACT_DESA || listaActividades[i].id == SERVICIOS.FACT_DESA_1a3UU || listaActividades[i].id == SERVICIOS.FACT_DESA_4a100UU || listaActividades[i].id == SERVICIOS.FACT_DESA_101a500UU || listaActividades[i].id == SERVICIOS.FACT_DESA_500aMasUU) && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) j++;            
        }
        if (j == 2) $("#trMedidorFuente").show();
        else $("#trMedidorFuente").hide();        
    });
    $("#btnSalirISSF_Mac").click(function() { $("#dialog-CancelarISSF_Mac").dialog('open'); });
    $("#btnNuevoISSF_Mac").click(function() { $("#dialog-NuevoISSF_Mac").dialog('open'); });
    $("#btnAceptarISSF_Mac").click(function() { evaluarFormParaRegistrarISSF_Mac(); });
    
    $("#chkUInidadInmoliariaSoliISSF_Mac").click(function() {
        var inm = valch("#chkUInidadInmoliariaSoliISSF_Mac");
        var tipoSol = valch("#chkTipoSoliISSF_Mac");

        if (inm === true) {
            if (tipoSol == false) {
                $("#chkTipoSoliISSF_Mac").click();
                adco("#chkTipoSoliISSF_Mac", false);
            }
        } else {
            if (tipoSol == true) {
                adco("#chkTipoSoliISSF_Mac", true);
                $("#chkTipoSoliISSF_Mac").click();
            }
        }
        if (inm === true) $("#tdJPISSF_Mac").show();
        else {
            $("#tdJPISSF_Mac").hide();
            mdch("#rdoJuntaPropSiISSF_Mac", false);
            mdch("#rdoJuntaPropNoISSF_Mac", false);
        }
    });
    $("#chkTipoSoliISSF_Mac").change(function() { checkCambiaTieneRepresentanteISSF_Mac(); });

    $("#rdoPredioFormalISSF_Mac").click(function() {
        if (valch("#rdoPredioFormalISSF_Mac") === true) {
            $("#rdoPredioFormalSiRPISSF_Mac").show();
            $("#rdoPredioFormalNoRPISSF_Mac").show();
            $("#lblPredioFormalISSF_Mac").show();
            $("#lblPredioFormalSiRPISSF_Mac").show();
            $("#lblPredioFormalNoRPISSF_Mac").show();
            mdch("#rdoPredioFormalSiRPISSF_Mac", false);
            mdch("#rdoPredioFormalNoRPISSF_Mac", false);
        }
    });
    $("#rdoPredioInformalISSF_Mac").click(function() {
        if (valch("#rdoPredioInformalISSF_Mac") === true) {
            $("#rdoPredioFormalSiRPISSF_Mac").hide();
            $("#rdoPredioFormalNoRPISSF_Mac").hide();
            $("#lblPredioFormalISSF_Mac").hide();
            $("#lblPredioFormalSiRPISSF_Mac").hide();
            $("#lblPredioFormalNoRPISSF_Mac").hide();
            mdch("#rdoPredioFormalSiRPISSF_Mac", false);
            mdch("#rdoPredioFormalNoRPISSF_Mac", false);
        }
    });
    $("#chkMismaProvDistSoliISSF_Mac").change(function() { evaluarCambioChkPDSoliISSF_Mac(); });
    $("#chkMismaProvDistReprISSF_Mac").change(function() { evaluarCambioChkPDReprISSF_Mac(); });
    $("#chkMismaProvDistPredISSF_Mac").change(function() { evaluarCambioChkPDPredISSF_Mac(); });
    $("#btnBuscarXNumContratoISSF_Mac").click(function() {
        $("#txtNumContratoISSF_Mac").val($.trim($("#txtNumContratoISSF_Mac").val()));
        var NumOficio = $("#txtNumContratoISSF_Mac").val();
        var oficio_numero = Number(NumOficio.split("-")[0]);
        var oficio_annio = Number(NumOficio.split("-")[1]);
        if (!isNaN(oficio_numero) && !isNaN(oficio_annio) && oficio_numero > 0 && oficio_annio > 0) {
            if ($.trim($("#txtIdCorrZonalISSF_Mac").val()).length == 0) {
                setMensaje("#mensajeISSF_Mac", "FALTA SELECCIONAR ZONAL", 3);
                $("#txtIdCorrZonalISSF_Mac").focus();
            } else $("#dialog-BuscarOficioISSF_Mac").dialog("open");
        } 
        else{
            setMensaje("#mensajeISSF_Mac", "N&Uacute;MERO DE OFICIO INCORRECTO", 3);
            $("#txtNumContratoISSF_Mac").focus();
        }
    });
    $("#btnBuscarSuministroISSF_Mac").click(function() {
        $("#txtNumInscripcionISSF_Mac").val($.trim($("#txtNumInscripcionISSF_Mac").val()));
        if ($("#txtNumInscripcionISSF_Mac").val().length == 0 || !isNumeric($("#txtNumInscripcionISSF_Mac").val())) {
            $("#txtNumInscripcionISSF_Mac").focus();
            setMensaje("#mensajeISSF_Mac", "SOLO N&Uacute;MEROS EN EL CAMPO SUMINISTRO", 3);
            return;
        }
        $("#dialog-BuscarSuministroISSF_Mac").dialog("open");
    });
    $("#btnBuscarSolAnteriorISSF_Mac").click(function() {
        if ($("#txtNumSolAnteriorISSF_Mac").val().length === 0 || !isNumeric($("#txtNumSolAnteriorISSF_Mac").val())) {
            $("#txtNumSolAnteriorISSF_Mac").focus();
            setMensaje("#mensajeISSF_Mac", "Ingrese el N\u00B0 de Solicitud", 3);
            return;
        }
        else $("#dialog-BuscarSolAnteriorISSF_Mac").dialog("open");        
    });
    $("#btnAceptarDirSoliISSF_Mac").click(function() {
        var comp = [{
                id: "#txtNumZonaSoliISSF_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaSoliISSF_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSF_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaSoliISSF_Mac").val(), $("#txtDescZonaSoliISSF_Mac").val(), $("#txtTipoViaSoliISSF_Mac").val(),
                    $("#txtDescViaSoliISSF_Mac").val(), $("#txtMznSoliISSF_Mac").val(), $("#txtLoteSoliISSF_Mac").val(), $("#txtNumeroSoliISSF_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSF_Mac").html("<span class='lbFracaso'>EN SOLICITANTE,  " + rptaDir.error + "</span>");
                $("#txtDirSoliISSF_Mac").val("");
                gotoHead();
            }
            else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSF_Mac").html("");
                    $("#txtDirSoliISSF_Mac").val(rptaDir.dir);
                    if ($("#txtIdProvinciaSoliISSF_Mac").val() == $("#txtHIProvinciaISSF_Mac").val() && $("#txtIdDistritoSoliISSF_Mac").val() == $("#txtHIDistritoISSF_Mac").val()) {
                        $("#chkMismaProvDistPredISSF_Mac").attr("disabled", false);
                    }
                    $("#chkUInidadInmoliariaSoliISSF_Mac").focus();
                }
            }
        }
    });

    $("#btnAceptarDirReprISSF_Mac").click(function() {
        var comp = [{
                id: "#txtNumZonaReprISSF_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaReprISSF_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) $("#mensajeISSF_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN REPRESENTANTE: " + mensaje + "</span>");        
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaReprISSF_Mac").val(), $("#txtDescZonaReprISSF_Mac").val(), $("#txtTipoViaReprISSF_Mac").val(),
                    $("#txtDescViaReprISSF_Mac").val(), $("#txtMznReprISSF_Mac").val(), $("#txtLoteReprISSF_Mac").val(), $("#txtNumeroReprISSF_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSF_Mac").html("<span class='lbFracaso'>REPRESENTANTE:  " + rptaDir.error + "</span>");
                $("#txtDirReprISSF_Mac").val("");
            } else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSF_Mac").html("");
                    $("#txtDirReprISSF_Mac").val(rptaDir.dir);
                }
            }
        }
    });

    $("#btnAceptarDirPredISSF_Mac").click(function() {
        var comp = [{
                id: "#txtNumZonaPredISSF_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaPredISSF_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSF_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: " + mensaje + "</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaPredISSF_Mac").val(), $("#txtDescZonaPredISSF_Mac").val(), $("#txtTipoViaPredISSF_Mac").val(),
                    $("#txtDescViaPredISSF_Mac").val(), $("#txtMznPredISSF_Mac").val(), $("#txtLotePredISSF_Mac").val(), $("#txtNumeroPredISSF_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSF_Mac").html("<span class='lbFracaso'>PREDIO:  " + rptaDir.error + "</span>");
                $("#txtDirPredISSF_Mac").val("");
            } else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSF_Mac").html("");
                    $("#txtDirPredISSF_Mac").val(rptaDir.dir);
                }
            }
           $("#txtIdServicioSolPredISSF_Mac").focus();
        }
    });
    $("#btnAddServicioISSF_Mac").click(function() {
        var selected = $("#txtIdServicioISSF_Mac").val();
        if (selected.length == 0) {
            setMensaje("#mensajeISSF_Mac", "INGRESE EL SERVICIO", MSG.FRACASO);
            $("#txtIdServicioISSF_Mac").focus();
            return;
        }
        addServicioISSF_Mac(selected);
        adPanelBusquedaColateralISSF_Mac(false);
        $("#mensajeISSF_Mac").html("");
        $("#txtIdServicioISSF_Mac").val("");
        $("#txtDescServicioISSF_Mac").val("");
        $("#txtCantServicioISSF_Mac").val("");
        //        actualizarObsISSF_Mac(); PONER DESPUES DE CADA INGRESO  
        obtenerActividadesISSF_Mac(selected);
    });

    $("#btnImpSolISSF_Mac").click(function() {
        var numSolicitud = $("#txtNumSolISSF_Mac").val();
        var listServi = eval($("#listServiciosISSF_Mac").getGridParam('data'));
        var flag = false;
        for (var i in listServi) {
            //apertura de agua o desague
            if (listServi[i].id == SERVICIOS.APERTURA_AGUA || listServi[i].id == SERVICIOS.APERTURA_ALCANTARILLADO || listServi[i].id == SERVICIOS.INCORPORACION_NUEVO_CLIENTE_PARA_SERVICIO_AGUA || listServi[i].id == SERVICIOS.INCORPORACION_NUEVO_CLIENTE_PARA_SERVICIO_ALCANTARILLADO || listServi[i].id == SERVICIOS.INCORPORACION_SERVICIO_AGUA || listServi[i].id == SERVICIOS.INCORPORACION_SERVICIO_ALCANTARILLADO) {
                flag = true;
            }
        }
        if (numSolicitud.length === 0) {
            $("#msjISSF_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD POR IMPRIMIR</span>");
            return;
        }
        var tipo = flag ? 2 : 1;
        $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&nro_solicitud=' + numSolicitud,"btnImpSolISSF_Mac","msjISSF_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//        $.downloadReporte("solicitudAccesoServicios.htm", {
//            numSolicitud: numSolicitud,
//            tipo: flag ? 2 : 1,
//            duplicado: false
//        });
    });

    $("#btnImpRcbISSF_Mac").click(function() {
        var numSolicitud = $("#txtNumSolISSF_Mac").val();
        if (numSolicitud.length == 0) {
            $("#msjISSF_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD POR IMPRIMIR</span>");
            return;
        }
        $("#msjISSF_Mac").html("");
        if ($("#txtHflagFacturaISSF_Mac").val() == 'true') {
//            $.download('GenerarRep_Mac_Comprobante_NumSolitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + numSolicitud, "btnImpRcbISSC_Mac", "mensajeISSC_Mac", "GENERANDO COMPROBANTE", "COMPROBANTE GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR COMPROBANTE");
        } else {
            $.download('GenerarRep_Mac_Recibo_Solitud.htm', 'filename=reporte&format=pdf&nro_solicitud=' + numSolicitud, "btnImpRcbISSF_Mac", "mensajeISSF_Mac", "GENERANDO RECIBO", "RECIBO GENERADO CORRECTAMENTE", "OCURRIO UN ERROR AL GENERAR RECIBO");
        }
        

    });
    $("#txtRefDirSoliISSF_Mac").keyup(function() {
        if ($("#chkMismaProvDistPredISSF_Mac").is(":checked")) $("#txtRefDirPredISSF_Mac").val($("#txtRefDirSoliISSF_Mac").val());        
    });
    depCompDir("#txtDirSoliISSF_Mac", [".clDirSoliISSF_Mac"]);
    depCompDir("#txtDirReprISSF_Mac", [".clDirReprISSF_Mac"]);
    depCompDir("#txtDirPredISSF_Mac", [".clDirPredISSF_Mac"]);
    $("#txtIdServicioISSF_Mac").focus();
    crearTablaUniUsoPred();
}
function seleccionar(lista) {
    if (lista != null || lista != undefined) for (var i = 0; i < lista.length; i++) $(tablaDA_ISSF_Mac).jqGrid('setSelection', lista[i], true);
    $(tablaDA_ISSF_Mac).jqGrid('setSelection', 5, true);
}
function obtenerActividadesISSF_Mac(numServicio,independizacion) {
    limpiarListaActividadesISSF_Mac();
    ajaxGeneral("obtenerActividadesPorServicio.htm", {
        numServicio: numServicio,
        independizacion:independizacion
    },
    function() {
        setMensaje("#mensajeISSF_Mac", "BUSCANDO ACTVIDADES ASOCIADAS...", MSG.INFO);
    },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var data = JSON.parse(datar);
                            llenarListaActividadesISSF_Mac(data);
                            setMensaje("#mensajeISSF_Mac", mensaje, MSG.INFO2);
                            if (data.length > 0) {
                                var idSel = $("#listActividadesISSF_Mac").getGridParam('data')[0].id;
                                var txtPrim = "#" + txtCantActISSF_Mac + idSel;
                                $(txtPrim).focusSelAll();
                            }
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            $("#txtNumContratoISSF_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            $("#txtNumContratoISSF_Mac").focus();
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSF_Mac", errorThrow, 0);
            },
            function() {
            }, false);

}
function getLblInputCantidadActividadISSF_Mac(id, flag_cantidad, uniMedCant) {
    if (flag_cantidad === true && uniMedCant === true) return "<input type=\u0027number\u0027 max=\u00279999\u0027 min=\u00270\u0027 id=\u0027" + id + "\u0027 class=\u0027tdCent\u0027 maxlength=\u00274\u0027  value=\u00270\u0027 style=\u0027width: 40px\u0027  onkeydown=\"return permiteOnkeyDown(event, \'num\')\"/><spam class=\u0027lbinfo\u0027>&#9650;</spam>";
    else return "<input type=\u0027number\u0027 max=\u00271\u0027 min=\u00270\u0027 id=\u0027" + id + "\u0027 class=\u0027tdCent\u0027 maxlength=\u00274\u0027  value=\u00270\u0027 style=\u0027width: 40px\u0027  onkeydown=\"return permiteOnkeyDown(event, \'num\')\"/>";    
}

function llenarListaActividadesISSF_Mac(data) {
    for (var i in data) {
        var txtId = txtCantActISSF_Mac + data[i].id;
        data[i].cantidad = getLblInputCantidadActividadISSF_Mac(txtId, data[i].flag_cantidad, data[i].uniMedCant, false);
    }
    var actividadesFiltradas = $.grep(data, function (actividad) {
        return (serviciosAceptadosISSF_Mac == TIPOSERVICIO.AGUA_DESAGUE || actividad.tserv == serviciosAceptadosISSF_Mac || (actividad.id == SERVICIOS.DERECHO_INSCRIPCION || actividad.id == SERVICIOS.REAPERTURA_CIERRE_SIMPLE_AGUA_NUEVOS_USUARIOS || actividad.id == SERVICIOS.INCORPORACION_NUEVO_CLIENTE_PARA_SERVICIO_AGUA_PROYECTO || actividad.id == SERVICIOS.INCORPORACION_SERVICIO_AGUA_CONEXIONES_MASIVAS || actividad.id == SERVICIOS.INCORPORACION_SERVICIO_ALCANTARILLADO_CONEXIONES_MASIVAS));
    });
    $("#listActividadesISSF_Mac").jqGrid('setGridParam', {
        datatype: 'local',
        data: actividadesFiltradas
    }).trigger("reloadGrid");
    
    for (var ii = 0; ii < data.length; ii++) {
        var txtAct = txtCantActISSF_Mac + data[ii].id;
        var txtPost = "";
        if (ii + 1 === data.length) txtPost = txtCantActISSF_Mac + data[0].id;
        else txtPost = txtCantActISSF_Mac + data[ii + 1].id;        
//        saltoSiguiente("#" + txtAct, "#" + txtPost, 'num', 0, verificaCantidadISSF_Mac, false, true);
        $("#" + txtAct).bind('keyup change click', function(e) {            
            if (!$(this).data("previousValue") || $(this).data("previousValue") !== $(this).val()) {
                verificaCantidadISSF_Mac(e);
                $(this).data("previousValue", $(this).val());
            }
        });
    }
}
function addAsientoServicioValidadoLocalISSF_Mac(servicio) {
    listaAsientoServicioValidadoLocalISSF_Mac.push(servicio);
}
function getServicioAsientoVerificadoISSF_Mac(numServicio) {
    for (var i in listaAsientoServicioValidadoLocalISSF_Mac)
        if (listaAsientoServicioValidadoLocalISSF_Mac[i].numServicio === numServicio) return listaAsientoServicioValidadoLocalISSF_Mac[i];    
    return null;
}

function limpiarListaAsientoServicioValidadoLocalISSF_Mac() {
    listaAsientoServicioValidadoLocalISSF_Mac = [];
}

function resetCantidadISSF_Mac(txtNumber) {
    $(txtNumber).val("0");
    $(txtNumber).focus();
    $(txtNumber).select();
}

function actualizarDependientesISSF_Mac() {
    actualizarPreciosISSF_Mac();
    actualizarObsISSF_Mac();
    activarComponentesVistaISSF_Mac();
}

function verificaCantidadISSF_Mac(e) {
    var txtNumber = "#" + e.target.id;
    var max = $(txtNumber).attr("max");
    var min = $(txtNumber).attr("min");
    var value = $(txtNumber).val();
    if (value > max) {
        setMensaje("#mensajeISSF_Mac", "LA CANTIDAD INGRESADA DEBE ESTAR ENTRE [" + min + " , " + max + "]", MSG.FRACASO, false);
        resetCantidadISSF_Mac(txtNumber);
        actualizarDependientesISSF_Mac();
        return;
    }
    if (value > 0) {
        var numServicio = txtNumber.replace("#" + txtCantActISSF_Mac, "");
        var servicioValidado = getServicioAsientoVerificadoISSF_Mac(numServicio);
        if (servicioValidado === null) {
            verificarActividadISSF_Mac(numServicio);
            if(esSuministroISSF_Mac){
            //VERIFICAR SI SOLICITANTE ES BENEFICIARIO DE CONEXION MASIVA
                solicitanteEsBeneficiarioDeConexionMasiva();
                clienteEncontrado = true;
            }
        } else if (servicioValidado.resultado === true) {
            setMensaje("#mensajeISSF_Mac", mensajeServicioAsiento.OK, MSG.INFO2, false);
            if(esSuministroISSF_Mac){
		//VERIFICAR SI SOLICITANTE ES BENEFICIARIO DE CONEXION MASIVA
                solicitanteEsBeneficiarioDeConexionMasiva();
                clienteEncontrado = true;
            }
        } else {
            setMensaje("#mensajeISSF_Mac", mensajeServicioAsiento.NO_OK, MSG.FRACASO, false);
            resetCantidadISSF_Mac(txtNumber);
        }
    }
    actualizarDependientesISSF_Mac();
}

function vaciarListaActividadesISSF_Mac() {
    $("input[id^='" + txtCantActISSF_Mac + "']").val("0");
    $("input[id^='" + txtCantActISSF_Mac + "']").unbind();
    limpiarListaActividadesISSF_Mac();
}

function verificarActividadISSF_Mac(numServicio) {
    try {
        var o = {
            numServicio: numServicio,
            caption: "#mensajeISSF_Mac",
            exito: function() {},
            error: function() { resetCantidadISSF_Mac("#" + txtCantActISSF_Mac + numServicio); },
            complete: function(servicio) { addAsientoServicioValidadoLocalISSF_Mac(servicio); }
        };
        verificarAsientoActividad_Mac(o);
    } catch (e) {
        console.log(e);
    }
}

function getDocAdjObligatoriosFactISSF_Mac() {
    if (getSolFactISSF_Mac() === false) return [];    
    docadjTabla=[];
    var tipoDocSol = $("#txtIdTipoDocSoliISSF_Mac").val();
    var tipoRepNatural = $("#txtIdTipoDocReprISSF_Mac").val();
    var unidadInmobiliaria = valch("#chkUInidadInmoliariaSoliISSF_Mac");
    var representante = valch("#chkTipoSoliISSF_Mac");
    var juntaPropietariosSi = valch("#rdoJuntaPropSiISSF_Mac");
    var juntaPropietariosNo = valch("#rdoJuntaPropNoISSF_Mac");
    //nuevo
    var tipoConexion = $("#txtIdConexionEspecialPredISSF_Mac").val();
    var representanteEstado = $("#chkTipoSoliISSF_Mac").is("::checked");
    //
    var cantidadDesague = $('#txtCantColISSF_Mac307').val();
    var cantidadAgua = $('#txtCantColISSF_Mac127').val();
    if ((esSuministroISSF_Mac && cantidadDesague == 1)) {  //solo desague y es cliente //SOLO PEDIR DNI SI CLIENTE YA TIENE SUMINISTRO
    //if (esSuministroISSF_Mac && cantidadDesague == 1) {
        //solo presenta dni
        if(tipoDocSol === TIPO_DOCUMENTO.DNI || tipoDocSol === TIPO_DOCUMENTO.CARNET_EXTRANJERIA || tipoDocSol === TIPO_DOCUMENTO.CORRE_PRO_DIS) docadjTabla.push(lista_documentos_adjuntos.documento_id_5);
        if(representanteEstado){
            docadjTabla.push(lista_documentos_adjuntos.documento_id_42);
            if(tipoDocSol==2) docadjTabla.push(lista_documentos_adjuntos.documento_id_53);
            else docadjTabla.push(lista_documentos_adjuntos.documento_id_51); //carte poder            
        }            
    } else {
       if(esSuministroISSF_Mac && cantidadAgua == 1){
            if(tipoDocSol === TIPO_DOCUMENTO.DNI || tipoDocSol === TIPO_DOCUMENTO.CARNET_EXTRANJERIA || tipoDocSol === TIPO_DOCUMENTO.CORRE_PRO_DIS) docadjTabla.push(lista_documentos_adjuntos.documento_id_5);
            if(representanteEstado){
                docadjTabla.push(lista_documentos_adjuntos.documento_id_42);
                if(tipoDocSol==2) docadjTabla.push(lista_documentos_adjuntos.documento_id_53);
                else docadjTabla.push(lista_documentos_adjuntos.documento_id_51); //carte poder            
            }
       }else{
           agregarDocumentosPorPorTipoDocumentoSolicitante(tipoDocSol);
           agregarDocumentosSiHayRepresentante(representanteEstado,tipoRepNatural,tipoDocSol);
       }           
       agregarDocumentosPorTipoConexionLista(tipoConexion);       
        //para  agua,desague, agua y desague 
   //   }
        if (unidadInmobiliaria) {
            if (juntaPropietariosSi) {
              //  docadjTabla.push(lista_documentos_adjuntos.documento_id_30);  //solicitud de acceso y factibilidad
                docadjTabla.push(lista_documentos_adjuntos.documento_id_1);  //Copia simple de la partida registral de inscripci�n de la propiedad del inmueble en la que figure como propietario actual el solicitante
              //  docadjTabla.push(lista_documentos_adjuntos.documento_id_2);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_3);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_4);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_10); //Plano de ubicaci�n o croquis
                docadjTabla.push(lista_documentos_adjuntos.documento_id_50); //otros
                docadjTabla.push(lista_documentos_adjuntos.documento_id_43); //Copia del ticket de pago del servicio colateral correspondiente
                docadjTabla.push(lista_documentos_adjuntos.documento_id_44); //presidente copia simple partida
            }
            if (juntaPropietariosNo) {
              //  docadjTabla.push(lista_documentos_adjuntos.documento_id_30);  //solicitud de acceso y factibilidad
                docadjTabla.push(lista_documentos_adjuntos.documento_id_1);  //Copia simple de la partida registral de inscripci�n de la propiedad del inmueble en la que figure como propietario actual el solicitante
              //  docadjTabla.push(lista_documentos_adjuntos.documento_id_2);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_3);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_4);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_10); //Plano de ubicaci�n o croquis
                docadjTabla.push(lista_documentos_adjuntos.documento_id_50); //otros
                docadjTabla.push(lista_documentos_adjuntos.documento_id_43); //Copia del ticket de pago del servicio colateral correspondiente
                docadjTabla.push(lista_documentos_adjuntos.documento_id_9);   //50% d elos propietarios
            }
        }
        var diametro_agua = $('#txtIdDiametroCoaguaISSF_Mac').val();
        if (diametro_agua > 1 && diametro_agua != undefined) {
            docadjTabla.push(lista_documentos_adjuntos.documento_id_45);   //Memoria descriptiva de instalacion sanitarias internas de agua y desague firmada por ingeniero sanitario colegiado y habilitado
            docadjTabla.push(lista_documentos_adjuntos.documento_id_46);   //Plano de instalaciones sanitarias internas de agua y desague, firmada por ingeniero sanitario colegiado y habilitado
        }

        if (cantidadDesague == 1 && cantidadAgua == 0) {
            docadjTabla.push(lista_documentos_adjuntos.documento_id_47);
            docadjTabla.push(lista_documentos_adjuntos.documento_id_48);
            docadjTabla.push(lista_documentos_adjuntos.documento_id_49);
        }
    }
    
    return docadjTabla;
}

function agregarDocumentosPorTipoConexionLista(tipoConexion){
     switch (tipoConexion) {
            case TIPO_CONEXION_ESPECIAL.COMERCIAL:/*tipoComercial:*/
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_22);
                break;
}
            case TIPO_CONEXION_ESPECIAL.PROPIEDAD_HORIZONTAL:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_23);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_24);

                break;
            }
            case TIPO_CONEXION_ESPECIAL.INDEPENDIZACION_CON_LEY_27157:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_25);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_26);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_27);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_28);
                break;
            }
            case TIPO_CONEXION_ESPECIAL.INDEPENDIZACION_SIN_LEY_27157:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_29);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_30);
                break;
            }
            case TIPO_CONEXION_ESPECIAL.DOS_CONEXIONES_O_MAS:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_31);
                break;
            }
            case TIPO_CONEXION_ESPECIAL.ACUMULACION_PREDIO:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_32);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_33);
                break;
            }
            case TIPO_CONEXION_ESPECIAL.AMPLIACION_DE_DIAMETRO:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_34);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_35);
                break;
            }
            case TIPO_CONEXION_ESPECIAL.REUBICACION_DE_CONEXIONES:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_36);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_37);
                break;
            }
            case TIPO_CONEXION_ESPECIAL.PILETAS_PUBLICAS:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_38);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_39);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_40);
                break;
            }
            case TIPO_CONEXION_ESPECIAL.PARA_SERVICIOS_TEMPORALES:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_41);
                break;
            }
            case TIPO_CONEXION_ESPECIAL.NUEVAS_HABILITACIONES_URBANAS:
            {
                docadjTabla.push(lista_documentos_adjuntos.documento_id_19);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_52);
                break;
            }

        }
}
function agregarDocumentosPorPorTipoDocumentoSolicitante(tipoDocSol){
        console.log("TIPO_SOL: " + tipoDocSol);
         switch (tipoDocSol) {
            case TIPO_DOCUMENTO.CARNET_EXTRANJERIA:
            case TIPO_DOCUMENTO.DNI:
            {  //para persona natural
               // docadjTabla.push(lista_documentos_adjuntos.documento_id_30);  //El propietario o poseedor de la otra parte del predio deber� presentar un solicitud de acceso y factibilidad
                docadjTabla.push(lista_documentos_adjuntos.documento_id_5);  //Copia simple de la partida registral de inscripci�n de la propiedad del inmueble en la que figure como propietario actual el solicitante
                docadjTabla.push(lista_documentos_adjuntos.documento_id_1);  //Copia simple de la partida registral de inscripci�n de la propiedad del inmueble en la que figure como propietario actual el solicitante
               // docadjTabla.push(lista_documentos_adjuntos.documento_id_2);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_3);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_4);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_10); //Plano de ubicaci�n o croquis
                docadjTabla.push(lista_documentos_adjuntos.documento_id_50); //otros
                docadjTabla.push(lista_documentos_adjuntos.documento_id_43); //Copia del ticket de pago del servicio colateral correspondiente
                break;
            }
            case TIPO_DOCUMENTO.RUC:
            { 
               // docadjTabla.push(lista_documentos_adjuntos.documento_id_30);  //El propietario o poseedor de la otra parte del predio deber� presentar un solicitud de acceso y factibilidad
                docadjTabla.push(lista_documentos_adjuntos.documento_id_1);  // documento de propiedad o posesion del predio 1,2,3,4,50
             //   docadjTabla.push(lista_documentos_adjuntos.documento_id_2);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_3);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_4);
                docadjTabla.push(lista_documentos_adjuntos.documento_id_50); //otros
                docadjTabla.push(lista_documentos_adjuntos.documento_id_10); //Plano de ubicaci�n o croquis
                docadjTabla.push(lista_documentos_adjuntos.documento_id_43); //Copia del ticket de pago del servicio colateral correspondiente
                break;
            }
        }
}
function agregarDocumentosSiHayRepresentante(representanteEstado,tipoRepNatural,tipoDocSol){
        if (representanteEstado) {
            if(tipoDocSol==TIPO_DOCUMENTO.RUC){
                    docadjTabla.push(lista_documentos_adjuntos.documento_id_42); //copia del dni del representante
                    docadjTabla.push(lista_documentos_adjuntos.documento_id_53); //sunarp
            }else{
                 if(tipoRepNatural==TIPO_DOCUMENTO.DNI || TIPO_DOCUMENTO.CARNET_EXTRANJERIA==tipoRepNatural){
                    docadjTabla.push(lista_documentos_adjuntos.documento_id_42); //copia del dni del representante
                    docadjTabla.push(lista_documentos_adjuntos.documento_id_51); //carte poder
                 }
            }
        }
}

function crearTablaDA_ISSF_Mac(fecha) {
    var lastSel;
    var boo = false;
    var opciones = {
        datatype: "local",
        url: 'clientArray',
        editurl: 'clientArray',
        cellsubmit: 'clientArray',
        height: 'auto',
        width: '600',
        rowNum: 21,
        rowList: [20, 40],
        colNames: ['Seleccionado','Id', 'Prioridad', 'DPrioridad', 'Descripci&oacute;n', 'Numero', 'Lugar', 'Fecha','Especifique'],
        colModel: [            
            { name: 'flagSeleccionado', index: 'flagSeleccionado', width: 10, hidden: true },
            { name: 'idDato', index: 'id', width: 1, align: 'center', sorttype: "int", hidden: false, key: true}, 
            { name: 'obligatorio', index: 'obligatorio', width: 2, sorttype: "int", hidden: true, align: 'center' }, 
            { name: 'dobligatorio', index: 'dobligatorio', width: 1, editable: true }, 
            { name: 'descripcionDato', index: 'descripcionDato', width: 16, sortable: false, align: 'justify' }, 
            { name: 'numero', index: 'numero', width: 4, hidden: true, align: 'left', sortable: false, editable: true, edittype: 'text', editoptions: { size: 13, maxlength: 50, dataInit: function(elem) { $(elem).addClass('textUpper'); } }, classes: 'textUpper' }, 
            { name: 'lugar', index: 'lugar', width: 6, hidden: true, align: 'left', sortable: false, editable: true, edittype: 'text', editoptions: { size: 20, maxlength: 500, dataInit: function(elem) { $(elem).addClass('textUpper'); } }, classes: 'textUpper' }, 
            { name: 'fecha', index: 'fecha', width: 3, hidden: true, align: 'center', sortable: false, editable: true, edittype: 'text', editoptions: { size: 9, readonly: '', maxlength: 500, dataInit: function(elem) { $(elem).datepicker({ firstDay: 1, maxDate: fecha }); } }, classes: 'textUpper' },
            { name: 'especifiqueDato', index: 'especifiqueDato', width: 4, sortable: false, editable: true, align: 'justify'}],
        multiselect: true,
        onSelectRow: function(id) {
            if ((id && id !== lastSel) || !boo) {
                jQuery(tablaDA_ISSF_Mac).saveRow(lastSel, true, 'clientArray');
                jQuery(tablaDA_ISSF_Mac).editRow(id, true);
                boo = true;
                lastSel = id;
            }
        },
        viewrecords: true,
        grouping: true,
        groupingView: {
            groupField: ['dobligatorio'],
            groupColumnShow: [false]
        },
        gridComplete: function () {
            jQuery('#tablaDocAdjISSF_Mac').jqGrid('groupingToggle', 'tablaDocAdjISSF_Macghead_2');
        },
        pager: "#ptablaDocAdjISSF_Mac",
        sortname: 'obligatorio '
    };
    tableToGrid(tablaDA_ISSF_Mac, opciones);
    $(tablaDA_ISSF_Mac).trigger('reloadGrid');
}

function addServicioPrincipalISSF_Mac(tbServicio) {
    $("#listServiciosISSF_Mac").addRowData($("#listServiciosISSF_Mac").getGridParam('records'), tbServicio, "last");
    $("#listServiciosISSF_Mac").trigger('reloadGrid');
}

function asignarAreaISSF_Mac(tbServicio) {
    asignarValorAC("#txtIdAreaResISSF_Mac", "#txtDescAreaResISSF_Mac", tbServicio.area);
}

function addServicioISSF_Mac(selected) {
    var tbServicio = {};
    tbServicio = getItemFromLisObjtWithID(getListaServiciosISSF_Mac(), selected);
    if (tbServicio !== null) {
        var modo = "";
        tbServicio.cantidad = 1;
        tbServicio.btnEliminar = getBotonEliminarISSF_Mac(selected, false);
        addServicioPrincipalISSF_Mac(tbServicio);
        asignarAreaISSF_Mac(tbServicio);
    } else {
        alert("ERROR SERVICIO NO ENCONTRADO");
    }
}

function getSolFactISSF_Mac() {
    var listaActividades = eval($("#listActividadesISSF_Mac").getGridParam('data'));
    for (var i in listaActividades) {
        if (listaActividades[i].id == SERVICIOS.FACT_AGUA && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_AGUA_1a3UU && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_AGUA_4a100UU && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_AGUA_101a500UU && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_AGUA_500aMasUU && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_DESA && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_DESA_1a3UU && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_DESA_4a100UU && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_DESA_101a500UU && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.FACT_DESA_500aMasUU && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.DERECHO_INSCRIPCION && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
        if (listaActividades[i].id == SERVICIOS.REAPERTURA_CIERRE_SIMPLE_AGUA_NUEVOS_USUARIOS && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) return true;        
    }
    return false;
}

function setEDDiamConAD_ISSF_Mac() {
    var idDisabledDiamAgua = $("#txtIdDiametroCoaguaISSF_Mac").prop('disabled');
    var idDisabledDiamDesa = $("#txtIdDiametroCodesaISSF_Mac").prop('disabled');
    var servAgua = false;
    var servDesa = false;
    var listaActividades = eval($("#listActividadesISSF_Mac").getGridParam('data'));

    for (var i in listaActividades) {
        if ((listaActividades[i].id == SERVICIOS.FACT_AGUA || listaActividades[i].id == SERVICIOS.FACT_AGUA_1a3UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_4a100UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_101a500UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_500aMasUU) && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) servAgua = true;        
        if ((listaActividades[i].id == SERVICIOS.FACT_DESA || listaActividades[i].id == SERVICIOS.FACT_DESA_1a3UU || listaActividades[i].id == SERVICIOS.FACT_DESA_4a100UU || listaActividades[i].id == SERVICIOS.FACT_DESA_101a500UU || listaActividades[i].id == SERVICIOS.FACT_DESA_500aMasUU) && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) servDesa = true;        
        if ((listaActividades[i].id == SERVICIOS.DERECHO_INSCRIPCION || listaActividades[i].id == SERVICIOS.REAPERTURA_CIERRE_SIMPLE_AGUA_NUEVOS_USUARIOS) && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) {
            switch ($("#txtHIdTipoServicioPCISSF_Mac").val()){
                case TIPOSERVICIO.AGUA_DESAGUE:
                    servAgua = servDesa = true;
                    break;
                case TIPOSERVICIO.AGUA:
                    servAgua = true;
                    break;
                case TIPOSERVICIO.DESAGUE:
                    servDesa = true;
                    break;
            }
        }
    }

    if (servAgua === true) {
        if (idDisabledDiamAgua === true) {
            $("#txtIdDiametroCoaguaISSF_Mac").val("");
            $("#txtDescDiametroCoaguaISSF_Mac").val("");
            adco("#txtIdDiametroCoaguaISSF_Mac", true);
        }
    } else {
        $("#txtIdDiametroCoaguaISSF_Mac").val("");
        $("#txtDescDiametroCoaguaISSF_Mac").val("");
        adco("#txtIdDiametroCoaguaISSF_Mac", false);
    }

    if (servDesa === true) {
        if (idDisabledDiamDesa === true) {
            $("#txtIdDiametroCodesaISSF_Mac").val("");
            $("#txtDescDiametroCodesaISSF_Mac").val("");
            adco("#txtIdDiametroCodesaISSF_Mac", true);
        }
    } else {
        $("#txtIdDiametroCodesaISSF_Mac").val("");
        $("#txtDescDiametroCodesaISSF_Mac").val("");
        adco("#txtIdDiametroCodesaISSF_Mac", false);
    }
}

function activarComponentesVistaISSF_Mac() {
    if (getSolFactISSF_Mac() === true) dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.REPRESENTANTE]);
    else dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.REPRESENTANTE, TAB_ISSF_Mac.PREDIO, TAB_ISSF_Mac.COMPLEMENTARIOS, TAB_ISSF_Mac.DOCUMENTOS_ADJUNTOS]);    
    setEDDiamConAD_ISSF_Mac();
}

function buscarSolicitudPorOficioISSF_Mac() {
    var exito = false;
    var NumOficio = $("#txtNumContratoISSF_Mac").val();
    var oficio_numero = Number(NumOficio.split("-")[0]);
    var oficio_annio = Number(NumOficio.split("-")[1]);
    var idCorrZonal = $("#txtIdCorrZonalISSF_Mac").val();
    var dataToSend = {
        oficioNumero: oficio_numero,
        oficioAnnio: oficio_annio,
        idCorrZonal: idCorrZonal
    };
    ajaxGeneral("obtenerSolServFromOficioRpta.htm", dataToSend,
            function() {
                adcoui("#btnBuscarXNumContratoISSF_Mac", false);
                adcoui("#btnBuscarSuministroISSF_Mac", false);
                adcoui("#btnBuscarSolAnteriorISSF_Mac", false);
                adcoui("#btnAceptarISSF_Mac", false);
                setMensaje("#mensajeISSF_Mac", "BUSCANDO OFICIO DE RESPUESTA...", 1);
                $("#lblMensajDistritoISSF_Mac").html("");
            },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var data = JSON.parse(datar);
                            exito = true;
                            procesarDataOficioServiciosISSF_Mac(data);
                            adcoui("#btnAceptarISSF_Mac", true);
                            mdch("#rbtRadioNumOficioISSF_Mac", true);
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            $("#txtNumContratoISSF_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            $("#txtNumContratoISSF_Mac").focus();
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSF_Mac", errorThrow, 0);
            },
            function() {
                adcoui("#btnBuscarXNumContratoISSF_Mac", !exito);
                adcoui("#btnBuscarSuministroISSF_Mac", !exito);
                adcoui("#btnBuscarSolAnteriorISSF_Mac", !exito);
                adco("#txtNumContratoISSF_Mac", !exito);
                adco("#txtIdCorrZonalISSF_Mac", !exito);
                adco("#txtNumInscripcionISSF_Mac", !exito);
                adco("#txtNumSolAnteriorISSF_Mac", !exito);
                adPanelBusquedaColateralISSF_Mac(!exito);
                $('input[name=miRadioSolServicioISSF_Mac]').attr("disabled", exito);
            }, false
            );
}

function buscarSuministroISSF_Mac() {
    var exito = false;
    var dataToSend = {
        numInscripcion: $("#txtNumInscripcionISSF_Mac").val(),
        independizacion:valch("#chkIndependizacionISSF_mac")
    };
    ajaxGeneral("obtenerServiciosFaltantesSuministro.htm", dataToSend,
            function() {
                adcoui("#btnBuscarXNumContratoISSF_Mac", false);
                adcoui("#btnBuscarSuministroISSF_Mac", false);
                adcoui("#btnBuscarSolAnteriorISSF_Mac", false);
                adcoui("#btnAceptarISSF_Mac", false);
                adcoui("#btnSalirISSF_Mac", false);
                adcoui("#btnAsignarTipoUsoPred",false);
                adco('#chkIndependizacionISSF_mac',false)
                setMensaje("#mensajeISSF_Mac", "BUSCANDO SUMINISTRO...", 1);
                $("#lblMensajDistritoISSF_Mac").html("");
            },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            exito = true;
                            var data = JSON.parse(datar);
                            reiniciarFormISSF_Mac();
                            cargaDatosFromSuministroISSF_Mac(data);
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            adcoui("#btnAceptarISSF_Mac", true);
                            adcoui("#btnAsignarTipoUsoPred",true);
                            mdch("#rbtRadioSuministroISSF_Mac", true);
                            $("#txtIdServicioISSF_Mac").focus();
//                            $("#txtIdServicioISSF_Mac").val("500");
//                            $("#btnAddServicioISSF_Mac").click();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            $("#txtNumInscripcionISSF_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            $("#txtNumInscripcionISSF_Mac").focus();
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSF_Mac", errorThrow, 0);
            },
            function() {
                adcoui("#btnBuscarXNumContratoISSF_Mac", !exito);
                adcoui("#btnBuscarSuministroISSF_Mac", !exito);
                adcoui("#btnBuscarSolAnteriorISSF_Mac", !exito);
                adco("#txtNumContratoISSF_Mac", !exito);
                adco("#txtIdCorrZonalISSF_Mac", !exito);
                adco("#txtNumInscripcionISSF_Mac", !exito);
                adco("#txtNumSolAnteriorISSF_Mac", !exito);
                adco('#chkIndependizacionISSF_mac',!exito);
                $('input[name=miRadioSolServicioISSF_Mac]').attr("disabled", exito);
            }
    );
}

function buscarSolAnteriorISSF_Mac() {
    var exito = false;
    var numSolicitud = $("#txtNumSolAnteriorISSF_Mac").val();
    var dataToSend = { numSolicitud: numSolicitud };
    ajaxGeneral("obtenerSolServFromSolAnterior.htm", dataToSend,
            function() {
                adcoui("#btnBuscarXNumContratoISSF_Mac", false);
                adcoui("#btnBuscarSuministroISSF_Mac", false);
                adcoui("#btnBuscarSolAnteriorISSF_Mac", false);
                adcoui("#btnAceptarISSF_Mac", false);
                setMensaje("#mensajeISSF_Mac", "BUSCANDO SOLICITUD...", 1);
                $("#lblMensajDistritoISSF_Mac").html("");
            },
            function(datare) {
                ejecutarSuccessDefault(datare,
                        function(mensaje, datar) {
                            var data = JSON.parse(datar);
                            cargaDatosFromSolAnteriorISSF_Mac(data);
                            exito = true;
                            setMensaje("#mensajeISSF_Mac", "SOLICITUD N\u00B0 " + numSolicitud + " ENCONTRADA", 2);
                            adcoui("#btnAceptarISSF_Mac", true);
                            mdch("#rbtRadioSolAnteriorISSF_Mac", true);
                            $("#btnAceptarISSF_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            $("#txtNumSolAnteriorISSF_Mac").focus();
                        },
                        function(mensaje) {
                            setMensaje("#mensajeISSF_Mac", mensaje, 0);
                            $("#txtNumSolAnteriorISSF_Mac").focus();
                        });
            },
            function(a, b, errorThrow) {
                setMensaje("#mensajeISSF_Mac", errorThrow, 0);
            },
            function() {
                adcoui("#btnBuscarXNumContratoISSF_Mac", !exito);
                adcoui("#btnBuscarSuministroISSF_Mac", !exito);
                adcoui("#btnBuscarSolAnteriorISSF_Mac", !exito);
                adco("#txtNumContratoISSF_Mac", !exito);
                adco("#txtIdCorrZonalISSF_Mac", !exito);
                adco("#txtNumInscripcionISSF_Mac", !exito);
                adco("#txtNumSolAnteriorISSF_Mac", !exito);
                $('input[name=miRadioSolServicioISSF_Mac]').attr("disabled", exito);
            }
    );
}

function procesarDataOficioServiciosISSF_Mac(data) {
    var respuesta = {
        exito: false,
        mensaje: '',
        data: []
    };
    var servSol = data.listOficioRptaDetalleServicioses;
    var agua = false;
    var desague = false;

    for (var i in servSol) {
        if (servSol[i].idTipoServicioT === TIPOSERVICIO.AGUA) agua = true;        
        if (servSol[i].idTipoServicioT === TIPOSERVICIO.DESAGUE) desague = true;       
    }

    if (agua === true && desague === true) {
        var html = "\n\
            <p align='center' id='mensajeTServOficioISSF_Mac'>\n\
                <strong>\n\
                    <span style='font-size:9px' class='textUpper'>\n\
                        SE ENCONTR\u00d3 PRESUPUESTO PARA LA EJECUCI\u00d3N DE AGUA Y ALCANTRARILLADO, SELECCIONE EL PRESUPUESTO A CARGAR<br/>\n\
                    </span>\n\
                </strong>\n\
            </p>\n\
            <p align='left'>\n\
                <input type='radio' id='rdoTServOficio" + TIPOSERVICIO.AGUA + "ISSF_Mac' name='rdoTServOficioISSF_Mac' value='" + TIPOSERVICIO.AGUA + "'/><label for='rdoTServOficio" + TIPOSERVICIO.AGUA + "ISSF_Mac'>AGUA</label><br/>\n\
                <input type='radio' id='rdoTServOficio" + TIPOSERVICIO.DESAGUE + "ISSF_Mac' name='rdoTServOficioISSF_Mac' value='" + TIPOSERVICIO.DESAGUE + "'/><label for='rdoTServOficio" + TIPOSERVICIO.DESAGUE + "ISSF_Mac'>ALCANTARILLADO</label><br/>\n\
                <input type='radio' id='rdoTServOficio" + TIPOSERVICIO.AGUA_DESAGUE + "ISSF_Mac' name='rdoTServOficioISSF_Mac' value='" + TIPOSERVICIO.AGUA_DESAGUE + "'/><label for='rdoTServOficio" + TIPOSERVICIO.AGUA_DESAGUE + "ISSF_Mac'>AGUA Y ALCANTARILLADO</label><br/>\n\
            </p>";
        dataOficioServicios_ISSF_Mac = data;
        $("#dialog-OficioServicioSolicitadosISSF_Mac").dialog('open');
        $("#dialog-OficioServicioSolicitadosISSF_Mac").html(html);
    } else {
        respuesta.exito = true;
        respuesta.mensaje = "OFICIO ENCONTRADO";
        
        esOficioISSF_Mac=true;
        respuesta.data = data;
        procesarDataOficioISSF_Mac(respuesta);
    }
}

function procesarDataOficioISSF_Mac(respuesta) {
    cargaDatosFromContratoISSF_Mac(respuesta.data);
    setMensaje("#mensajeISSF_Mac", respuesta.mensaje, 2);
    $("#btnAceptarISSF_Mac").focus();
    $("#btnAceptarISSF_Mac").button("option", "disabled", false);
    adPanelBusquedaColateralISSF_Mac(false);

    adco("#chkUInidadInmoliariaSoliISSF_Mac", false);
    adco("#txtIdCategoriaISSF_Mac", false);
    adco("#txtIdEdificacionISSF_Mac", false);
    adco("#rdoPredioInformalISSF_Mac", false);
    adco("#rdoPredioFormalISSF_Mac", false);
    adco("#txtIdServicioSolPredISSF_Mac",false);
    adco("#txtIdConexionEspecialPredISSF_Mac",false);
    adco("#txtIdSituacionPredISSF_Mac",false);
    adco("#txtIdCategoriaISSF_Mac",false);
    adco("#txtCantidadISSF_Mac",false);
    adco("#rdoVigenciaConexionPermanenteISS CT_Mac",false);
    adco("#rdoVigenciaConexionTemporalISSCT_Mac",false);
    adco("#txtmesesPredISSF_Mac",false);
    adco("#txtOtherDescripcionPredISSF_Mac",false);
    adcoui("#btnAsignarTipoUsoPred", false);
}

function getBotonEliminarISSF_Mac(id, disabled) {
    var des = "disabled='true'";
    if (disabled === undefined || disabled == null || disabled == false) des = "";    
    return "<button class=\u0027btnatend\u0027 type=\u0027button\u0027 " + des + " id='btnDelISSF_Mac'" + id + " onclick='eliminarFilaISSF_Mac(" + id + ")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
}

function setDatosCompOficioISSF_Mac(solServ, datComp) {
    for (var i in datComp) {
        if (datComp[i].idTipoComplementoSolicitud == "1") {
            var d = datComp[i];
            d.idTipoComprobanteRegistral = solServ.idTipoComprobanteRegistral;
            d.numPartidaRegistral = solServ.numPartidaRegistral
            d.idCategoria = solServ.idCategoria;
            d.descClienteRucEstablecimiento = solServ.descripcionClienteRucEstablecimiento;
            d.idCoaguaDiametro=solServ.idCoaguaDiametro;
            d.idCodesaDiametro=solServ.idCodesaDiametro;
            llenaCamposSoliISSF_Mac(d);
        }
        else if (datComp[i].idTipoComplementoSolicitud == "2") {
            dataReprISSF_Mac = datComp[i];
            dataReprISSF_Mac.ciudad = solServ.ciudad;
            dataReprISSF_Mac.docAvalador = solServ.docAvalador;
            dataReprISSF_Mac.fechaInscripcion = solServ.fechaInscripcion;
            existeReprISSF_Mac = true;
            llenaCamposReprISSF_Mac(dataReprISSF_Mac);
            $("#chkTipoSoliISSF_Mac").attr("checked", existeReprISSF_Mac);
            checkCambiaTieneRepresentanteISSF_Mac();
        }
        else if (datComp[i].idTipoComplementoSolicitud == "3")
            llenaCamposPredISSF_Mac(datComp[i]);
    }
}
function setUnidadUsoPorOficioISSF_Mac(unidades){
    var tiposUnidadesUso=[];
    for (var i in unidades) {
        var descripcion=tipoDes(unidades[i].idTipoUso);
        var tbUnidadesUso={
            idTipoUso:unidades[i].idTipoUso,
            descripcion:descripcion,
            cantidad:unidades[i].cantidad
        };
        tiposUnidadesUso.push(tbUnidadesUso);
    }
    $("#tablaTipoUsoPred").jqGrid('setGridParam', {
        datatype: 'local',
        data: tiposUnidadesUso
    }).trigger("reloadGrid");
}
function tipoDes(id){
    var descripcion="";
    switch(id){
        case 1:
            descripcion="DOMESTICA 1";
            break;
        case 2:
            descripcion="DOMESTICA 2";
            break;
        case 3:
            descripcion:"COMERCIAL";
           break;
        case 4:
            descripcion:"INDUSTRIAL";
            break;
        case 5:
            descripcion:"ESTATAL";
            break;
        case 6:
            descripcion:"SOCIAL";
            break;
    }
    return descripcion;
}
function setServiciosActividadesPorOficioISSF_Mac(servicios) {
    var colaterales = [];
    var actividades = [];
    for (var i in servicios) {
        var tbServicio = {
            id: servicios[i].numServicio,
            descripcion: servicios[i].descripcionServicio,
            cantidad: servicios[i].cantidadMaterial,
            descTipoCliente: "",
            tiempo: servicios[i].num,
            btnEliminar: getBotonEliminarISSF_Mac(servicios[i].numServicio, true),
            precio: servicios[i].montoSinIgv
        };
        for (var j in servicios[i].listaActividades) {
            var tbActividad = {
                id: servicios[i].listaActividades[j].numServicio,
                descripcion: servicios[i].listaActividades[j].descripcionServicio,
                cantidad: servicios[i].listaActividades[j].cantidadMaterial,
                precio: servicios[i].listaActividades[j].montoSinIgv,
                eliminarActividad:getBotonEliminarISSF_Mac(servicios[i].listaActividades[j].numServicio, false)
            };
            actividades.push(tbActividad);
        }
        colaterales.push(tbServicio);
    }

    var actividadesSinRepetir = [];
    for (var i in actividades) {
        var encontrado = false;
        for (var j in actividadesSinRepetir) {
            if (actividades[i].id === actividadesSinRepetir[j].id) {
                encontrado = true;
                actividadesSinRepetir[j].cantidad += actividades[i].cantidad;
                //actividadesSinRepetir[j].precio = actividades[i].precio;
            }
        }
        if (encontrado === false) actividadesSinRepetir.push(actividades[i]);        
    }
    cargarListaColateralesISSF_Mac(colaterales);
    cargarListaActividadesISSF_Mac(actividadesSinRepetir);
    actualizarPreciosISSF_Mac();
}

function cargarListaColateralesISSF_Mac(colaterales) {
    limpiarListaServiciosISSF_Mac();
    $("#listServiciosISSF_Mac").jqGrid('setGridParam', {
        datatype: 'local',
        data: colaterales
    }).trigger("reloadGrid");
}

function cargarListaActividadesISSF_Mac(actividadesSinRepetir) {
    limpiarListaActividadesISSF_Mac();
    $("#listActividadesISSF_Mac").jqGrid('setGridParam', {
        datatype: 'local',
        data: actividadesSinRepetir
    }).trigger("reloadGrid");
}

function cargaDatosFromContratoISSF_Mac(data) {
    var of = $("#txtNumContratoISSF_Mac").val();
    var idCorrZonal = $("#txtIdCorrZonalISSF_Mac").val();
    var descZonal = $("#txtDescZonalISSF_Mac").val();
    reiniciarFormISSF_Mac();
    $("#txtNumContratoISSF_Mac").val(of);
    $("#txtIdCorrZonalISSF_Mac").val(idCorrZonal);
    $("#txtDescZonalISSF_Mac").val(descZonal);
    $(".clServISSF_Mac").attr("disabled", true);
    var oficioRpta = data.oficioRpta;
    $("#txtHNumeroOficioISSF_Mac").val(oficioRpta.numOficio);
    existeReprISSF_Mac = false;
    esOficioISSF_Mac = true;
    var datComp = data.listDatosComplementarios;
    var solServ = data.solicitudServicio;
    var servicios = data.listOficioRptaDetalleServicioses;
    var unidades=data.listaUnidadesUso;
    setServiciosActividadesPorOficioISSF_Mac(servicios);
    setUnidadUsoPorOficioISSF_Mac(unidades);    
    dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.REPRESENTANTE, TAB_ISSF_Mac.DOCUMENTOS_ADJUNTOS]);
    setDatosCompOficioISSF_Mac(solServ, datComp);
}

function cargaDatosFromSuministroISSF_Mac(data) {
    var numInscripcion = data.numInscripcion;
    esSuministroISSF_Mac = true;
    serviciosAceptadosISSF_Mac = (data.faltaAgua === false && data.faltaDesague === false) ? TIPOSERVICIO.SIN_SERVICIO : ((data.faltaAgua === true && data.faltaDesague === false)? TIPOSERVICIO.AGUA:((data.faltaAgua === false && data.faltaDesague === true)?TIPOSERVICIO.DESAGUE:TIPOSERVICIO.AGUA_DESAGUE));
    //serviciosAceptadosISSF_Mac = (data.faltaAgua === true) ? TIPOSERVICIO.AGUA : TIPOSERVICIO.DESAGUE;
    $("#txtNumInscripcionISSF_Mac").val(numInscripcion);
    $("#txtNumInscripcionISSF_Mac").attr("disabled", true);
    var dataTitular = data.cliente;
    dataTitular.dt = data.direccionTitular;
    dataTitular.descEstablecimiento = data.descripcionEstablecimientoCliente;
    var dataPredio = data.direccionPredio;
    llenaCamposSoli2ISSF_Mac(dataTitular);
    llenaCamposPred2ISSF_Mac(dataPredio);
}

function cargarColateralesSolAntISSF_Mac(colateralesSolicitados) {
    colateralesSolicitados.forEach(function(serv) {
        serv.id = serv.numServicio;
        serv.descTipoCliente = "";
        serv.tiempo = "";
        serv.btnEliminar = getBotonEliminarISSF_Mac(serv.numServicio, true);
    });
    cargarListaColateralesISSF_Mac(colateralesSolicitados);
}

function cargarActividadesSolAntISSF_Mac(actividadesSolicitados) {
    actividadesSolicitados.forEach(function(serv) {
        serv.id = serv.numServicio;
    });
    cargarListaActividadesISSF_Mac(actividadesSolicitados);
}

function adPanelBusquedaColateralISSF_Mac(modo) {
    adcoui("#btnAddServicioISSF_Mac", modo);
    adco("#txtIdServicioISSF_Mac", modo);
    adco("#txtDescServicioISSF_Mac", modo);
    adco("#txtCantServicioISSF_Mac", modo);
    if (modo === true) {
        $("#txtCantServicioISSF_Mac").val("1");
    } else {
        $("#txtCantServicioISSF_Mac").val("");
    }

}

function cargarDatosCompFromSolAnteriorISSF_Mac(data) {
    var datosComplementarios = data.listDatosComplementarios;
    var solicitudServicio = data.solicitudServicio;
    for (var i in datosComplementarios) {
        var complemento = datosComplementarios[i];
        switch (complemento.idTipoComplementoSolicitud) {
            case TIPO_COMPLEMENTO_SOLICITUD.SOLICITANTE:
                complemento.idTipoComprobanteRegistral = solicitudServicio.idTipoComprobanteRegistral;
                complemento.numPartidaRegistral = solicitudServicio.numPartidaRegistral;
                complemento.idCategoria = solicitudServicio.idCategoria;
                complemento.descClienteRucEstablecimiento = solicitudServicio.descripcionClienteRucEstablecimiento;
                complemento.idCodesaDiametro = solicitudServicio.idCodesaDiametro;
                complemento.idCoaguaDiametro = solicitudServicio.idCoaguaDiametro;
                llenaCamposSoliISSF_Mac(complemento);
                break;
            case TIPO_COMPLEMENTO_SOLICITUD.REPRESENTANTE:
                dataReprISSF_Mac = complemento;
                dataReprISSF_Mac.ciudad = solicitudServicio.ciudad;
                dataReprISSF_Mac.docAvalador = solicitudServicio.docAvalador;
                dataReprISSF_Mac.fechaInscripcion = solicitudServicio.fechaInscripcion;
                existeReprISSF_Mac = true;
                llenaCamposReprISSF_Mac(dataReprISSF_Mac);
                $("#chkTipoSoliISSF_Mac").attr("checked", existeReprISSF_Mac);
                checkCambiaTieneRepresentanteISSF_Mac();
                break;
            case TIPO_COMPLEMENTO_SOLICITUD.PREDIO:
                llenaCamposPredISSF_Mac(complemento);
                break;
        }
    }

    $("#txtObsISSF_Mac").val(solicitudServicio.observacion);
    asignarValorAC("#txtIdAreaResISSF_Mac", "#txtDescAreaResISSF_Mac", solicitudServicio.idAreaSiguiente);

    adco("#chkUInidadInmoliariaSoliISSF_Mac", false);
    adco("#chkTipoSoliISSF_Mac", false);
    adco("#txtIdCategoriaISSF_Mac", false);
    adco("#txtIdEdificacionISSF_Mac", false);
    adco("#rdoPredioInformalISSF_Mac", false);
    adco("#rdoPredioFormalISSF_Mac", false);
    adco("#txtObsISSF_Mac", false);
    adco("#txtIdAreaResISSF_Mac", false);
    adco("#txtIdDiametroCoaguaISSF_Mac", false);
    adco("#txtIdDiametroCodesaISSF_Mac", false);
}

function cargarDatosOficioRptaISSF_Mac(data) {
    $("#txtNumContratoISSF_Mac").val(data.oficioNumeroLocal + "-" + data.oficioAnio);
    $("#txtHNumeroOficioISSF_Mac").val(data.oficioNumero);
}

function cargaDatosFromSolAnteriorISSF_Mac(data) {
    reiniciarFormISSF_Mac();
    var documentosAdjuntos = data.listDocumentosAdjuntos;
    cargarColateralesSolAntISSF_Mac(data.listaColateralesSolicitados);
    cargarActividadesSolAntISSF_Mac(data.listaActividadesSolicitados);
    dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.REPRESENTANTE, TAB_ISSF_Mac.DOCUMENTOS_ADJUNTOS]);
    cargarDatosCompFromSolAnteriorISSF_Mac(data);
    cargarDatosOficioRptaISSF_Mac(data);
    if (documentosAdjuntos !== null && documentosAdjuntos.length > 0) {
        checkDocumentosAdjuntosISSF_Mac(documentosAdjuntos);
    }
    esOficioISSF_Mac = true;
    actualizarPreciosISSF_Mac();
    adPanelBusquedaColateralISSF_Mac(false);
}

function evaluarFormParaRegistrarISSF_Mac() {
    var evaluacion = evaluarPaginaISSF_Mac();
    if (evaluacion.length > 0) {
        setMensaje("#mensajeISSF_Mac", evaluacion, 3);
        return;
    } 
    var flagPersonaJuridica = ($("#txtIdTipoDocSoliISSF_Mac").val() == '2');
    var ok = "\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO DE FACTIBILIDAD?";
    var personaJuridica = "EL SOLICITANTE ES PERSONA JUR\u00CDDICA, </BR></BR>";
    var preguntarFactura = "\u00BFQU\u00C9 DOCUMENTO DESEA EMITIR: RECIBO COLATERAL O SOLICITAR FACTURA ELECTR&Oacute;NICA?";
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + (flagPersonaJuridica ? personaJuridica : "") + ok + " " + (flagPersonaJuridica ? preguntarFactura : "") + "</span></strong></p>";
    if(esOficioISSF_Mac /*|| esSuministroISSF_Mac*/){
        console.log("Es Oficio");
        verificarFacturaISSF(msj);
    }
    //else if (verificarDocumento50() == false && esOficioISSF_Mac == false && esSuministroISSF_Mac==false) {
    else if ((verificarDocumento50() == false && esOficioISSF_Mac == false && esSuministroISSF_Mac==false) || (verificarDocumento50() == false && esSuministroISSF_Mac)) {        
        if (getSolFactISSF_Mac() === true ) {
            var docsObligatorios = getDocAdjObligatoriosFactISSF_Mac();
            var docsFaltante = getSelDocAdjFaltantesDA_Mac(tablaDA_ISSF_Mac, docsObligatorios);
            var c = 0, dni = false, j = 0;
            for (var i = 0; i < docsFaltante.length; i++) {
                if (docsFaltante[i] == 1 || docsFaltante[i] == 3 || docsFaltante[i] == 4 || docsFaltante[i] == 50) {
                    c++;
                } else if (docsFaltante[i] == 4) {
                    dni = true;
                } else {
                    j++;
                }
            }
            var cadena = "";
            if (docsFaltante.length > 0) {
                if (c == 4) {
                    cadena = "FALTA DOCUMENTO QUE ACREDITE LA PROPIEDAD O POSESION DEL PREDIO Y " + (docsFaltante.length - 4) + " DOCUMENTOS OBLIGATORIOS SECUNDARIOS RESTANTES ";
                } else if (c != 5 && j > 0) {                    
                    cadena = "FALTA RECEPCIONAR ".concat(docsFaltante.length-c) + "  DOCUMENTO(S) OBLIGATORIOS SECUNDARIOS";
                }
                var mdf = "<span class='lbFracaso'> " + cadena + " <span>";
                msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>" + (flagPersonaJuridica ? personaJuridica : "") + ok + " " + (flagPersonaJuridica ? preguntarFactura : "") + ", <br/><br/>" + mdf + "<br/></span></strong></p>";
            }
        }
        verificarFacturaISSF(msj);
    }
}

function verificarFacturaISSF(mensaje) {
    var tipoDocSol = $("#txtIdTipoDocSoliISSF_Mac").val();
    if (tipoDocSol == '2') {
        $("#dialog-GuardarPreguntarFacturaISSF_Mac").text(mensaje);
        $("#dialog-GuardarPreguntarFacturaISSF_Mac").dialog('open');
        $("#dialog-GuardarPreguntarFacturaISSF_Mac").html(mensaje);
    } else {
        $("#dialog-GuardarISSF_Mac").text(mensaje);
        $("#dialog-GuardarISSF_Mac").dialog('open');
        $("#dialog-GuardarISSF_Mac").html(mensaje);
    }
}

function verificarDocumento50() {
    var documentos = $(tablaDA_ISSF_Mac).getGridParam('data');
    var seleccion = $(tablaDA_ISSF_Mac).getGridParam('selarrrow');
    var sigue = false;
    var dni = true;
    var cad = "<span class='lbFracaso'>Especifique el documento que acredite la propiedad<span>";
    
    if(seleccion.length==0){
        //var cad = "<span class='lbFracaso'>" + "FALTA RECEPCIONAR COPIA DEL DNI EN DOCUMENTOS ADJUNTOS" + "<span>";
        var cad = "<span class='lbFracaso'>" + "FALTA RECEPCIONAR LOS DOCUMENTOS ADJUNTOS" + "<span>";
            $("#dialog-informativo").text(cad);
            $("#dialog-informativo").dialog('open');
            $("#dialog-informativo").html(cad);
        return true;
    }
    for (var i in seleccion) {        
        if ($("#txtIdTipoDocSoliISSF_Mac").val() === TIPO_DOCUMENTO.DNI && seleccion[i] == documentos[4].idDato) {  //verificar dni
            dni=false;
        }
        if ($("#txtIdTipoDocSoliISSF_Mac").val() !== TIPO_DOCUMENTO.DNI) {  //verificar dni
            dni=false;
        }
        if (seleccion[i] == documentos[49].idDato) {
            if ((documentos[49].especifiqueDato) != undefined) {
                var descripcion = documentos[49].especifiqueDato;
                if (descripcion.length == 0) {
                    $("#dialog-informativo").text(cad);
                    $("#dialog-informativo").dialog('open');
                    $("#dialog-informativo").html(cad);
                    sigue = true;
                }
            } else {
                $("#dialog-informativo").text(cad);
                $("#dialog-informativo").dialog('open');
                $("#dialog-informativo").html(cad);
                sigue=true;
            }
        }

    }
    if(dni){
           var cad = "<span class='lbFracaso'>" + "FALTA RECEPCIONAR COPIA DEL DNI EN DOCUMENTOS ADJUNTOS" + "<span>";
            $("#dialog-informativo").text(cad);
            $("#dialog-informativo").dialog('open');
            $("#dialog-informativo").html(cad);
            sigue=true;
    }
        
    return sigue;
}
function evaluarCambioChkPDSoliISSF_Mac() {
    $("#txtDirSoliISSF_Mac").val("");
    if ($("#chkMismaProvDistSoliISSF_Mac").is(":checked")) {
        $("#txtIdProvinciaSoliISSF_Mac").val($("#txtHIProvinciaISSF_Mac").val());
        $("#txtDescProvinciaSoliISSF_Mac").val($("#txtHProvinciaISSF_Mac").val());
        $("#txtIdDistritoSoliISSF_Mac").val($("#txtHIDistritoISSF_Mac").val());
        $("#txtDescDistritoSoliISSF_Mac").val($("#txtHDistritoISSF_Mac").val());
        cargaZVDefaultSoliISSF_Mac();
        $(".clPDDepSoliISSF_Mac").attr("disabled", false);
        $(".clPDSoliISSF_Mac").attr("disabled", true);
        $("#txtNumZonaSoliISSF_Mac").focus();
        $(".clPDDepSoliISSF_Mac").val("");
        saltoSiguiente("#txtEmailSolISSF_Mac", "#txtNumZonaSoliISSF_Mac", 'car');
    }
    else {
        $(".clPDSoliISSF_Mac").val("");
        $(".clPDSoliISSF_Mac").attr("disabled", false);
        $(".clPDDepSoliISSF_Mac").val("");
        $(".clPDDepSoliISSF_Mac").attr("disabled", true);
        $("#txtIdProvinciaSoliISSF_Mac").focus();
        saltoSiguiente("#txtEmailSolISSF_Mac", "#txtIdProvinciaSoliISSF_Mac", 'car');
    }
}

function evaluarCambioChkPDReprISSF_Mac() {
    $("#txtDirReprISSF_Mac").val("");
    if ($("#chkMismaProvDistReprISSF_Mac").is(":checked")) {
        $("#txtIdProvinciaReprISSF_Mac").val($("#txtHIProvinciaISSF_Mac").val());
        $("#txtDescProvinciaReprISSF_Mac").val($("#txtHProvinciaISSF_Mac").val());
        $("#txtIdDistritoReprISSF_Mac").val($("#txtHIDistritoISSF_Mac").val());
        $("#txtDescDistritoReprISSF_Mac").val($("#txtHDistritoISSF_Mac").val());
        cargaZVDefaultReprISSF_Mac();
        $(".clPDDepReprISSF_Mac").attr("disabled", false);
        $(".clPDReprISSF_Mac").attr("disabled", true);
        $("#txtNumZonaReprISSF_Mac").focus();
        $(".clPDDepReprISSF_Mac").val("");
        saltoSiguiente("#txtEmailReprISSF_Mac", "#txtNumZonaReprISSF_Mac", 'car');
    } else {
        $(".clPDReprISSF_Mac").val("");
        $(".clPDReprISSF_Mac").attr("disabled", false);
        $(".clPDDepReprISSF_Mac").val("");
        $(".clPDDepReprISSF_Mac").attr("disabled", true);
        $("#txtIdProvinciaReprISSF_Mac").focus();
        saltoSiguiente("#txtEmailReprISSF_Mac", "#txtIdProvinciaReprISSF_Mac", 'car');
    }
}

function evaluarCambioChkPDPredISSF_Mac() {
    if ($("#chkMismaProvDistPredISSF_Mac").is(":checked")) {
        $(".clPDDepPredISSF_Mac").attr("disabled", true);
        $("#txtNumZonaPredISSF_Mac").val($("#txtNumZonaSoliISSF_Mac").val());
        $("#txtTipoZonaPredISSF_Mac").val($("#txtTipoZonaSoliISSF_Mac").val());
        $("#txtDescZonaPredISSF_Mac").val($("#txtDescZonaSoliISSF_Mac").val());
        $("#txtNumViaPredISSF_Mac").val($("#txtNumViaSoliISSF_Mac").val());
        $("#txtTipoViaPredISSF_Mac").val($("#txtTipoViaSoliISSF_Mac").val());
        $("#txtDescViaPredISSF_Mac").val($("#txtDescViaSoliISSF_Mac").val());
        $("#txtIdMznPredISSF_Mac").val($("#txtIdMznSoliISSF_Mac").val());
        $("#txtMznPredISSF_Mac").val($("#txtMznSoliISSF_Mac").val());
        $("#txtLotePredISSF_Mac").val($("#txtLoteSoliISSF_Mac").val());
        $("#txtNumeroPredISSF_Mac").val($("#txtNumeroSoliISSF_Mac").val());
        $("#txtRefDirPredISSF_Mac").val($("#txtRefDirSoliISSF_Mac").val());
        $("#txtDirPredISSF_Mac").val($("#txtDirSoliISSF_Mac").val());
        $("#btnAceptarDirPredISSF_Mac").button("option", "disabled", true);
        $("#txtIdCategoriaISSF_Mac").focus();
    } else {
        $(".clPDDepPredISSF_Mac").attr("disabled", false);
        $(".clPDDepPredISSF_Mac").val("");
        $("#btnAceptarDirPredISSF_Mac").button("option", "disabled", false);
        $("#txtNumZonaPredISSF_Mac").focus();
    }
}

function limpiaCamposChkPDPredISSF_Mac() {
    if ($("#chkMismaProvDistPredISSF_Mac").is(":checked")) {
        $(".clPDDepPredISSF_Mac").attr("disabled", false);
        $(".clPDDepPredISSF_Mac").val("");
        $("#btnAceptarDirPredISSF_Mac").button("option", "disabled", false);
        $("#chkMismaProvDistPredISSF_Mac").attr("checked", false);
    }
}

function crearComponentesISSF_Mac(fecha) {
    $("#rbtRadioNumOficioISSF_Mac").click(function() {
        if ($("#rbtRadioNumOficioISSF_Mac").is(":checked")) {
            $('#div_1_BusquedaOficioISSF_Mac').fadeIn();
            $('#div_2_BusquedaSuministroISSF_Mac').hide();
            $('#div_3_BusquedaSolAnteriorISSF_Mac').hide();
            $('#txtNumContratoISSF_Mac').focus();
            mdch('#chkIndependizacionISSF_mac',false)
            setMensaje("#mensajeISSF_Mac", "INGRESE N\xDAMERO DE OFICIO", 1);
        }
    });
    $("#rbtRadioSuministroISSF_Mac").click(function() {
        if ($("#rbtRadioSuministroISSF_Mac").is(":checked")) {
            mdch('#chkIndependizacionISSF_mac',false)
            $('#div_1_BusquedaOficioISSF_Mac').hide();
            $('#div_2_BusquedaSuministroISSF_Mac').fadeIn();
            $('#div_3_BusquedaSolAnteriorISSF_Mac').hide();
            $('#txtNumInscripcionISSF_Mac').focus();
            setMensaje("#mensajeISSF_Mac", "INGRESE N\xDAMERO DE INSCRIPCI\xD3N", 1);
        }
    });
    $("#rbtRadioSolAnteriorISSF_Mac").click(function() {
        if ($("#rbtRadioSolAnteriorISSF_Mac").is(":checked")) {
            mdch('#chkIndependizacionISSF_mac',false)
            $('#div_1_BusquedaOficioISSF_Mac').hide();
            $('#div_2_BusquedaSuministroISSF_Mac').hide();
            $('#div_3_BusquedaSolAnteriorISSF_Mac').fadeIn();
            $('#txtNumSolAnteriorISSF_Mac').focus();
            setMensaje("#mensajeISSF_Mac", "INGRESE N\xDAMERO DE SOLICITUD", 1);
        }
    });

    $('#tabsISSF_Mac').crearTabs({
        selects: [{
                index: TAB_ISSF_Mac.DOCUMENTOS_ADJUNTOS,
                input: "#xxx",
                event: function() {
                    $("#btnDocAdjISSF_Mac").click();
                }
            }, {
                index: TAB_ISSF_Mac.PREDIO,
                input: "#xxx",
                event: function() {
                    $("#txtNumZonaPredISSF_Mac").focus();
                }
            }]
    });

    crearDialogMensajeConfirmacion("#dialog-NuevoISSF_Mac", null,
            function() {
                reiniciarFormISSF_Mac();
            },
            null, '\u00BFDESEA REALIZAR UNA NUEVA SOLICITUD DE SERVICIO?',250,150);

    crearDialogMensajeConfirmacion("#dialog-OficioServicioSolicitadosISSF_Mac", null,
            function() {
                var seleccion = $('input[name=rdoTServOficioISSF_Mac]:checked').val();
                if (seleccion === undefined) {
                    setMensaje("#mensajeTServOficioISSF_Mac", "SELECCIONE UN PRESUPUESTO", MSG.FRACASO);
                } else {
                    var respuesta = {};
                    if (seleccion !== TIPOSERVICIO.AGUA_DESAGUE) {
                        var servicios = dataOficioServicios_ISSF_Mac.listOficioRptaDetalleServicioses;
                        var serviciosFiltro = [];
                        var listaActividadesFiltro = [];
                        for (var i in servicios) {
                            if (servicios[i].idTipoServicioT == seleccion) serviciosFiltro.push(servicios[i]);                            
                            if(servicios[i].numServicio.toString() === SERVICIOS.ACCESORIOS_CONEXIONES_MASIVAS.toString()){
                                serviciosFiltro.push(servicios[i]);
                                //FILTRAR LOS ACCESORIOS DEL SERVICIO FALTANTE
                                var listaActividadesAccesorio = servicios[i].listaActividades;
                                for(var j in listaActividadesAccesorio) if(listaActividadesAccesorio[j].idTipoServicioT.toString() === seleccion.toString()) listaActividadesFiltro.push(listaActividadesAccesorio[j]);                                                                    
                                dataOficioServicios_ISSF_Mac.listOficioRptaDetalleServicioses[i].listaActividades = listaActividadesFiltro;
                            }
                        }
                        dataOficioServicios_ISSF_Mac.listOficioRptaDetalleServicioses = serviciosFiltro;
                        if (seleccion === TIPOSERVICIO.AGUA) respuesta.mensaje = "OFICIO ENCONTRADO, S&Oacute;LO SE HAN CARGADO LOS SERVICIOS CORRESPONDIENTES AL PRESUPUESTO DE FACTIBILIDAD DE AGUA";
                        else respuesta.mensaje = "OFICIO ENCONTRADO, S&Oacute;LO SE HAN CARGADO LOS SERVICIOS CORRESPONDIENTES AL PRESUPUESTO DE FACTIBILIDAD DE ALCANTARILLADO";                        
                    } else respuesta.mensaje = "OFICIO ENCONTRADO, SE CARGARON LOS SERVICIOS CORRESPONDIENTES AL PRESUPUESTO DE FACTIBILIDAD DE AGUA Y ALCANTARILLADO ";                   
                    respuesta.exito = true;
                    respuesta.data = dataOficioServicios_ISSF_Mac;
                    procesarDataOficioISSF_Mac(respuesta);
                    $("#dialog-OficioServicioSolicitadosISSF_Mac").dialog("close");
                }
            },
            function() {
                reiniciarFormISSF_Mac();
                $("#dialog-OficioServicioSolicitadosISSF_Mac").dialog("close");
            }, '', null, 200, null, null, false, 'SELECCIONE LOS PRESUPUESTOS A CARGAR');

    crearDialogMensajeConfirmacion("#dialog-BuscarOficioISSF_Mac", null,
            function() {
                buscarSolicitudPorOficioISSF_Mac();
            },
            null, '\u00BFDESEA CARGAR SOLICITUD DESDE EL OFICIO DE RESPUESTA? EL BUSCAR EL OFICIO IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340,200);
    crearDialogMensajeConfirmacion("#dialog-BuscarSuministroISSF_Mac", null,
            function() {
                buscarSuministroISSF_Mac();
            },
            null, '\u00BFDESEA CARGAR SUMINISTRO? EL BUSCAR EL SUMINISTRO IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340,200);
    crearDialogMensajeConfirmacion("#dialog-BuscarSolAnteriorISSF_Mac", null,
            function() {
                buscarSolAnteriorISSF_Mac();
            },
            null, '\u00BFDESEA CARGAR SOLICITUD ANTERIOR? EL BUSCAR LA SOLICITUD ANTERIOR IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340,200);
    crearDialogMensajeConfirmacion("#dialog-NuevoReprISSF_Mac", null, function() {
        llenaCamposReprISSF_Mac(dataReprISSF_Mac);
    },
            function() {
                $("#dialog-NuevoReprISSF_Mac").dialog('close');
                llenaCamposReprISSF_Mac(null);
            },
            '\u00BFSE ENCONTR&Oacute; UN REPRESENTANTE, DESEA CARGARLO O ASIGNAR UN NUEVO REPRESENTANTE?', null, null, "CARGAR", "ASIGNAR");
    crearDialogMensajeConfirmacion("#dialog-GuardarISSF_Mac", null,
            function() {
                guardarSolicitudServicioISSF_Mac(false, false);
            },
            null,    '\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO?',300,200);
    crearDialogMensajeConfirmacion("#dialog-CancelarISSF_Mac", null,
            function() {
                cargaDinamicoComercial($("#idFlujoISSF_Mac").val(), "atras", "#ingresarSolicitudServicioFactPadre", {
                    id_provincia: $("#txtHIProvinciaISSF_Mac").val(),
                    id_distrito: $("#txtHIDistritoISSF_Mac").val(),
                    distrito: $("#txtHDistritoISSF_Mac").val(),
                    provincia: $("#txtHProvinciaISSF_Mac").val()
                });
            },
            null, '\u00BFDESEA TERMINAR EL REGISTRO DE SOLICITUD DE FACTIBILIDAD?',300,150);
    crearDialogInformacion("#dialog-informativo", null, 300, 150, "Cerrar", "Alerta");            
    crearDialogProyectoConexionesISSF_Mac();
    crearTablaProyectoConexionesISSF_Mac();
    crearTablaISSF_Mac();
    crearTablaActividadesISSF_Mac();
    crearTablaDA_ISSF_Mac(fecha);
    limitarCajaTexto("#txtObsISSF_Mac", 400);
    limitarCajaTexto("#txtRefDirSoliISSF_Mac", 100);
    limitarCajaTexto("#txtRefDirReprISSF_Mac", 100);
    limitarCajaTexto("#txtRefDirPredISSF_Mac", 100);
}

function reiniciarFormISSF_Mac() {
    cargarServiciosISSF_Mac();
    $('input[name=miRadioSolServicioISSF_Mac]').attr("disabled", false);
    $("#txtNumContratoISSF_Mac").attr("disabled", false);
    $("#txtIdCorrZonalISSF_Mac").attr("disabled", false);
    $("#txtDocReprISSF_Mac").removeAttr("readonly");
    $("#txtNumInscripcionISSF_Mac").attr("disabled", false);
    $("#txtNumSolAnteriorISSF_Mac").attr("disabled", false);
    $("#btnBuscarXNumContratoISSF_Mac").button("option", "disabled", false);
    $("#btnBuscarClienteSoliISSF_Mac").button("option", "disabled", false);
    $("#btnBuscarSuministroISSF_Mac").button("option", "disabled", false);
    $("#btnBuscarSolAnteriorISSF_Mac").button("option", "disabled", false);
    adPanelBusquedaColateralISSF_Mac(true);
    $("#btnBuscarClienteReprISSF_Mac").button("option", "disabled", false);
    $("#chkMismaProvDistPredISSF_Mac").change();
    $("#rbtRadioNumOficioISSF_Mac").click();
    adco(".conexionPredio",true);
    adco('#chkIndependizacionISSF_mac',true)
    adcoui("#btnAsignarTipoUsoPred", true);
    $("#tablaTipoUsoPred").clearGridData();
    $("#tablaTipoUsoPred").trigger('reloadGrid');
    iniciarISSF_Mac();
    actualizarPreciosISSF_Mac();
    gotoHead();
}

function limpiarSoliISSF_Mac() {    
    $(".clDatCliSoliISSF_Mac").val("");//limpia todos los campos soli    
    adco(".clDatCliSoliISSF_Mac", false);//deshabilita todos los campos soli    
    $(".clDocCliSoliISSF_Mac").val("");//limpia campos del documento                   
    adco(".clDocCliSoliISSF_Mac", true);//habilita campos del documento    
    radco("#txtDocSoliISSF_Mac", false);//pone el campo en escritura
    $("#txtDirSoliISSF_Mac").val("");
    adco("#chkUInidadInmoliariaSoliISSF_Mac", true);
    iniciarCheckReprISSF_Mac();
}
function limpiarReprISSF_Mac() {    
    $(".clDatCliReprISSF_Mac").val("");//limpia todos los campos soli    
    adco(".clDatCliReprISSF_Mac", false);//deshabilita todos los campos soli    
    $(".clDocCliReprISSF_Mac").val("");//limpia campos del documento    
    adco(".clDocCliReprISSF_Mac", true);//habilita campos del documento
    radco("#txtDocReprISSF_Mac", false);
}

function limpiarPredISSF_Mac() {
    $(".clPDDepPredISSF_Mac").val("");
    $(".conexionPredio").val("");
    adco(".clDirPredISSF_Mac", true);
    adco(".clDirPDISSF_Mac", false);
    adco("#txtmesesPredISSF_Mac",false);
    adco("#txtOtherDescripcionPredISSF_Mac",false);
    mdch("#rdoVigenciaConexionPermanenteISSCT_Mac",false);
    mdch("#rdoVigenciaConexionTemporalISSCT_Mac",false);
    adco(".chkMismaProvDistPredISSF_Mac", false);
    mdch("#chkMismaProvDistPredISSF_Mac", false);

    adco("#txtIdCategoriaISSF_Mac", true);
    adco("#txtIdEdificacionISSF_Mac", true);
    adco("#rdoPredioInformalISSF_Mac", true);
    adco("#rdoPredioFormalISSF_Mac", true);
  //  limpiaCamposPred();
}

function limpiaCamposPred() {
    $("#txtIdConexionEspecialPredISSF_Mac").val("");
    $("#txtDesConexionEspecialPredISSF_Mac").val("");
    $("#txtIdServicioSolPredISSF_Mac").val("");
    $("#txtDescServicioSolPredISSF_Mac").val("");
    $("#txtIdSituacionPredISSF_Mac").val("");
    $("#txtDesConexionEspecialPredISSF_Mac").val("");
    $("#txtmesesPredISSF_Mac").val("");
    $("#txtDescSituacionPredISSF_Mac").val("");
    $("#txtOtherDescripcionPredISSF_Mac").val("");
    $("#txtIdCategoriaISSF_Mac").val("");
    $("#txtDescCategoriaISSF_Mac").val("");
    $("#txtCantidadISSF_Mac").val("");
    $("#txtIdCategoriaISSF_Mac").val("");
    $("#tablaTipoUsoPred").clearGridData();
    $("#numMedidorInstaladoISSF_Mac").val("");
}

function limpiarComplementariosISSF_Mac() {
    adco("#txtObsISSF_Mac", true);
    adco("#txtIdAreaResISSF_Mac", true);
    $("#txtObsISSF_Mac").val("");
    $("#txtIdAreaResISSF_Mac").val("");
    limpiarDiametrosISSF_Mac();
    limpiarCaracteristicasISSF_Mac();
    iniciarCaracteristicasISSF_Mac();
}

function limpiarDiametrosISSF_Mac() {
    $("#txtIdDiametroCoaguaISSF_Mac").val("");
    $("#txtDescDiametroCoaguaISSF_Mac").val("");
    $("#txtIdDiametroCodesaISSF_Mac").val("");
    $("#txtDescDiametroCodesaISSF_Mac").val("");
}

function limpiarCaracteristicasISSF_Mac() {
    $("#txtIdCategoriaISSF_Mac").val("");
    $("#txtDescCategoriaISSF_Mac").val("");
    $("#txtIdEdificacionISSF_Mac").val("");
    $("#txtDescEdificacionISSF_Mac").val("");
}
function iniciarCaracteristicasISSF_Mac() {
    mdch("#rdoPredioInformalISSF_Mac", false);
    mdch("#rdoPredioFormalISSF_Mac", false);
    mdch("#rdoPredioFormalSiRPISSF_Mac", false);
    mdch("#rdoPredioFormalNoRPISSF_Mac", false);
    $("#rdoPredioFormalSiRPISSF_Mac").hide();
    $("#rdoPredioFormalNoRPISSF_Mac").hide();
    $("#lblPredioFormalISSF_Mac").hide();
    $("#lblPredioFormalSiRPISSF_Mac").hide();
    $("#lblPredioFormalNoRPISSF_Mac").hide();

    mdch("#rdoGranConsumoISSF_Mac", false);
    mdch("#rdoPropiedadHorizontalISSF_Mac", false);
    adco("#rdoGranConsumoISSF_Mac", false);
    adco("#rdoPropiedadHorizontalISSF_Mac", false);
}

function cargarServiciosISSF_Mac() {
    cargaDataAutoComp(getListaServiciosISSF_Mac(), "#txtIdServicioISSF_Mac", "#txtDescServicioISSF_Mac", null, function(id) {
        $("#btnAddServicioISSF_Mac").focus();
    }, 2, null, function() {
        obtenerServiciosISSF_Mac();
        cargarServiciosISSF_Mac();
    });
}

function cargaInicioISSF_Mac() {
    cargarServiciosISSF_Mac();
    verificarCambiosAC("#txtIdProvinciaSoliISSF_Mac", ["#txtDescProvinciaSoliISSF_Mac", "#txtIdDistritoSoliISSF_Mac", "#txtDescDistritoSoliISSF_Mac", ".clPDDepSoliISSF_Mac", "#txtDirSoliISSF_Mac"], function() {
        limpiaCamposChkPDPredISSF_Mac();
        $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
    });
    verificarCambiosAC("#txtIdDistritoSoliISSF_Mac", ["#txtDescDistritoSoliISSF_Mac", ".clPDDepSoliISSF_Mac", "#txtDirSoliISSF_Mac"], function() {
        limpiaCamposChkPDPredISSF_Mac();
        $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
    });
    verificarCambiosAC("#txtNumZonaSoliISSF_Mac", ["#txtTipoZonaSoliISSF_Mac", "#txtDescZonaSoliISSF_Mac", "#txtDirSoliISSF_Mac"], function() {
        limpiaCamposChkPDPredISSF_Mac();
        $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
    });
    verificarCambiosAC("#txtNumViaSoliISSF_Mac", ["#txtTipoViaSoliISSF_Mac", "#txtDescViaSoliISSF_Mac", "#txtDirSoliISSF_Mac"], function() {
        limpiaCamposChkPDPredISSF_Mac();
        $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
    });
    verificarCambiosAC("#txtMznSoliISSF_Mac", ["#txtDirSoliISSF_Mac"], function() {
        limpiaCamposChkPDPredISSF_Mac();
        $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
    });
    verificarCambiosAC("#txtLoteSoliISSF_Mac", ["#txtDirSoliISSF_Mac"], function() {
        limpiaCamposChkPDPredISSF_Mac();
        $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
    });
    verificarCambiosAC("#txtNumeroSoliISSF_Mac", ["#txtDirSoliISSF_Mac"], function() {
        limpiaCamposChkPDPredISSF_Mac();
        $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
    });
    
    $("#btnAsignarTipoUsoPred").click(function () {
        agregarUnidadesUsoPred();
    });
    cargaDataAutoComp(getListaServicioSolPredISSF_Mac(), "#txtIdServicioSolPredISSF_Mac", "#txtDescServicioSolPredISSF_Mac","#rdoVigenciaConexionPermanenteISSCT_Mac",null,null,'9077');
    cargaDataAutoComp(getListaConexionEspecialISSF_Mac(), "#txtIdConexionEspecialPredISSF_Mac", "#txtDesConexionEspecialPredISSF_Mac", "#txtDesConexionEspecialPredISSF_Mac",
            function (idSeleccionado) {
            },null,'9076');
    cargaDataAutoComp(getListaSituacionPredioMacISSF_Mac(), "#txtIdSituacionPredISSF_Mac", "#txtDescSituacionPredISSF_Mac", "#txtDescSituacionPredISSF_Mac",
            function (idSituacion) {
                if (idSituacion == 3) {
                   adco("#txtOtherDescripcionPredISSF_Mac",true);
                } else {
                   adco("#txtOtherDescripcionPredISSF_Mac",false);
                    $("#txtOtherDescripcionPredISSF_Mac").val("");
                }
            },null,'9080');
    
    cargaDataAutoComp(getProvinciasISSF_Mac(), "#txtIdProvinciaSoliISSF_Mac", "#txtDescProvinciaSoliISSF_Mac", "#txtIdDistritoSoliISSF_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoliISSF_Mac", "#txtDescDistritoSoliISSF_Mac", "#txtNumZonaSoliISSF_Mac",
                        function(idDistrito) {
                            $(".clPDDepSoliISSF_Mac").attr("disabled", false);
                            if (idProvincia == $("#txtHIProvinciaISSF_Mac").val() && idDistrito == $("#txtHIDistritoISSF_Mac").val()) {
                                cargaZVDefaultSoliISSF_Mac();
                                return;
                            }
                            obtenerZonas(idProvincia, idDistrito, "#txtNumZonaSoliISSF_Mac", "#txtTipoZonaSoliISSF_Mac", "#txtDescZonaSoliISSF_Mac", "#txtNumViaSoliISSF_Mac");
                            obtenerVias(idProvincia, idDistrito, "#txtNumViaSoliISSF_Mac", "#txtTipoViaSoliISSF_Mac", "#txtDescViaSoliISSF_Mac", "#txtMznSoliISSF_Mac");
                        }, null, true);
            });

    verificarCambiosAC("#txtIdProvinciaReprISSF_Mac", ["#txtDescProvinciaReprISSF_Mac", "#txtIdDistritoReprISSF_Mac", "#txtDescDistritoReprISSF_Mac", ".clPDDepReprISSF_Mac", "#txtDirReprISSF_Mac"]);
    verificarCambiosAC("#txtIdDistritoReprISSF_Mac", ["#txtDescDistritoReprISSF_Mac", ".clPDDepReprISSF_Mac", "#txtDirReprISSF_Mac"]);
    verificarCambiosAC("#txtNumZonaReprISSF_Mac", ["#txtTipoZonaReprISSF_Mac", "#txtDescZonaReprISSF_Mac", "#txtDirReprISSF_Mac"]);
    verificarCambiosAC("#txtNumViaReprISSF_Mac", ["#txtTipoViaReprISSF_Mac", "#txtDescViaReprISSF_Mac", "#txtDirReprISSF_Mac"]);
    verificarCambiosAC("#txtMznReprISSF_Mac", ["#txtDirReprISSF_Mac"]);
    verificarCambiosAC("#txtLoteReprISSF_Mac", ["#txtDirReprISSF_Mac"]);
    verificarCambiosAC("#txtNumeroReprISSF_Mac", ["#txtDirReprISSF_Mac"]);
    cargaDataAutoComp(getProvinciasISSF_Mac(), "#txtIdProvinciaReprISSF_Mac", "#txtDescProvinciaReprISSF_Mac", "#txtIdDistritoReprISSF_Mac",
            function(idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoReprISSF_Mac", "#txtDescDistritoReprISSF_Mac", "#txtNumZonaReprISSF_Mac",
                        function(idDistrito) {
                            $(".clPDDepReprISSF_Mac").attr("disabled", false);
                            if (idProvincia == $("#txtHIProvinciaISSF_Mac").val() && idDistrito == $("#txtHIDistritoISSF_Mac").val()) {
                                cargaZVDefaultReprISSF_Mac();
                                return;
                            }
                            obtenerZonas(idProvincia, idDistrito, "#txtNumZonaReprISSF_Mac", "#txtTipoZonaReprISSF_Mac", "#txtDescZonaReprISSF_Mac", "#txtNumViaReprISSF_Mac");
                            obtenerVias(idProvincia, idDistrito, "#txtNumViaReprISSF_Mac", "#txtTipoViaReprISSF_Mac", "#txtDescViaReprISSF_Mac", "#txtMznReprISSF_Mac");
                        }, null, true);
            });

    verificarCambiosAC("#txtNumZonaPredISSF_Mac", ["#txtTipoZonaPredISSF_Mac", "#txtDescZonaPredISSF_Mac", "#txtDirPredISSF_Mac"]);
    verificarCambiosAC("#txtNumViaPredISSF_Mac", ["#txtTipoViaPredISSF_Mac", "#txtDescViaPredISSF_Mac", "#txtDirPredISSF_Mac"]);
    verificarCambiosAC("#txtMznPredISSF_Mac", ["#txtDirPredISSF_Mac"]);
    verificarCambiosAC("#txtLotePredISSF_Mac", ["#txtDirPredISSF_Mac"]);
    verificarCambiosAC("#txtNumeroPredISSF_Mac", ["#txtDirPredISSF_Mac"]);
    cargaDataAutoCompConTipo(getListaZonasISSF_Mac(), "#txtNumZonaPredISSF_Mac", "#txtDescZonaPredISSF_Mac", "#txtTipoZonaPredISSF_Mac", "#txtNumViaPredISSF_Mac", 2, null, function() {
        obtenerZonas($("#txtIdProvinciaPredISSF_Mac").val(), $("#txtIdDistritoPredISSF_Mac").val(), "#txtNumZonaPredISSF_Mac", "#txtTipoZonaPredISSF_Mac", "#txtDescZonaPredISSF_Mac", "#txtNumViaPredISSF_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSF_Mac(), "#txtNumViaPredISSF_Mac", "#txtDescViaPredISSF_Mac", "#txtTipoViaPredISSF_Mac", "#txtMznPredISSF_Mac", 2, null, function() {
        obtenerVias($("#txtIdProvinciaPredISSF_Mac").val(), $("#txtIdDistritoPredISSF_Mac").val(), "#txtNumViaPredISSF_Mac", "#txtTipoViaPredISSF_Mac", "#txtDescViaPredISSF_Mac", "#txtMznPredISSF_Mac", false);
    });
    cargaDataAutoComp(getListaTipoEdificacionISSF_Mac(), "#txtIdEdificacionISSF_Mac", "#txtDescEdificacionISSF_Mac");
    cargaDataAutoComp(getListaTipoCategoriaISSF_Mac(), "#txtIdCategoriaISSF_Mac", "#txtDescCategoriaISSF_Mac", "#txtIdEdificacionISSF_Mac", function(idCategoria) {
        cargarTipoEdificacionPorTipoUsoISSF_Mac(idCategoria, getListaTipoEdificacionISSF_Mac());
    }, null, '8045');
    cargaDataAutoComp(getListaDiametroConAguaISSF_Mac(), "#txtIdDiametroCoaguaISSF_Mac", "#txtDescDiametroCoaguaISSF_Mac", "#txtIdDiametroCodesaISSF_Mac", null, null, "3015");
    cargaDataAutoComp(getListaDiametroConDesaISSF_Mac(), "#txtIdDiametroCodesaISSF_Mac", "#txtDescDiametroCodesaISSF_Mac", "#txtDescDiametroCodesaISSF_Mac", null, null, "3013");
    cargaDataListAuto(getListaManzanasMunicipalesISSF_Mac(), "#datalistManzanasMuniISSF_Mac", "#txtMznSoliISSF_Mac", "#txtLoteSoliISSF_Mac", "8054", function() {
        verificarCambiosAC("#txtMznSoliISSF_Mac", ["#txtDirSoliISSF_Mac"], function() {
            limpiaCamposChkPDPredISSF_Mac();
            $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
        });
    });
    cargaDataListAuto(getListaManzanasMunicipalesISSF_Mac(), "#datalistManzanasMuniISSF_Mac", "#txtMznReprISSF_Mac", "#txtLoteReprISSF_Mac", "8054", function() {
        verificarCambiosAC("#txtMznReprISSF_Mac", ["#txtDirReprISSF_Mac"]);
    });
    cargaDataListAuto(getListaManzanasMunicipalesISSF_Mac(), "#datalistManzanasMuniISSF_Mac", "#txtMznPredISSF_Mac", "#txtLotePredISSF_Mac", "8054", function() {
        verificarCambiosAC("#txtMznPredISSF_Mac", ["#txtDirPredISSF_Mac"]);
    });
    cargaZVDefaultSoliISSF_Mac();
    cargaDataAutoComp(getListaAreaInicialISSF_Mac(), "#txtIdAreaResISSF_Mac", "#txtDescAreaResISSF_Mac", "#txtObsISSF_Mac", null, 1, "3032");
    cargaDatosCliente(getListaTipoDocISSF_Mac(), "#txtIdTipoDocSoliISSF_Mac", "#txtDescTipoDocSoliISSF_Mac", "#txtDocSoliISSF_Mac", "#btnBuscarClienteSoliISSF_Mac", "#mensajeISSF_Mac", ".clDocCliSoliISSF_Mac", ".clDatCliSoliISSF_Mac",
            function() {
                $("#btnAceptarDirSoliISSF_Mac").button("option", "disabled", true);
                $("#chkMismaProvDistSoliISSF_Mac").attr("checked", false);
                $("#txtIdDistritoSoliISSF_Mac").autocomplete("destroy");
                limpiaCamposChkPDPredISSF_Mac();
                $("#chkMismaProvDistPredISSF_Mac").attr("disabled", true);
                $("#txtEstablecimientoSoliISSF_Mac").attr("disabled", true);
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellSoliISSF_Mac").val(cliente.celularCliente);
                $("#txtTelFijoSoliISSF_Mac").val(cliente.telefonoCliente);
                $("#txtIdProvinciaSoliISSF_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaSoliISSF_Mac").val(dir.descProvincia);
                $("#txtIdDistritoSoliISSF_Mac").val(dir.idDistrito);
                $("#txtDescDistritoSoliISSF_Mac").val(dir.descDistrito);
                $("#txtNumZonaSoliISSF_Mac").val(dir.numZona);
                $("#txtTipoZonaSoliISSF_Mac").val(dir.tipoZona);
                $("#txtDescZonaSoliISSF_Mac").val(dir.descZona);
                $("#txtNumViaSoliISSF_Mac").val(dir.numVia);
                $("#txtTipoViaSoliISSF_Mac").val(dir.tipoVia);
                $("#txtDescViaSoliISSF_Mac").val(dir.descVia);
                $("#txtMznSoliISSF_Mac").val(dir.manzana);
                $("#txtLoteSoliISSF_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroSoliISSF_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirSoliISSF_Mac").val(dir.referencia);
                $("#txtDirSoliISSF_Mac").val(dir.direccionCompleta);
                if (tipoDoc == 2) {
                    $("#txtRazSocialSoliISSF_Mac").val(cliente.nombreCliente);
                    $("#txtEstablecimientoSoliISSF_Mac").removeAttr("disabled");
                    $("#txtEstablecimientoSoliISSF_Mac").removeAttr("readonly");
                    saltoSiguiente("#txtEstablecimientoSoliISSF_Mac", "#chkUInidadInmoliariaSoliISSF_Mac");
                    $("#txtEstablecimientoSoliISSF_Mac").focus();
                }
                else {
                    $("#txtNombresSoliISSF_Mac").val(cliente.nombreCliente);
                    $("#txtApePatSoliISSF_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatSoliISSF_Mac").val(cliente.apellidoMaterno);
                    $("#chkUInidadInmoliariaSoliISSF_Mac").focus();
                }
                if ($("#txtIdProvinciaSoliISSF_Mac").val() == $("#txtHIProvinciaISSF_Mac").val() && $("#txtIdDistritoSoliISSF_Mac").val() == $("#txtHIDistritoISSF_Mac").val()) {
                    $("#chkMismaProvDistPredISSF_Mac").attr("disabled", false);
                }
                solicitanteEsBeneficiarioDeConexionMasiva();
                clienteEncontrado = true;
            },
            function(tipoDoc) {
                $("#btnAceptarDirSoliISSF_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresSoliISSF_Mac").attr("disabled", estado);
                $("#txtApePatSoliISSF_Mac").attr("disabled", estado);
                $("#txtApeMatSoliISSF_Mac").attr("disabled", estado);
                $("#txtRazSocialSoliISSF_Mac").attr("disabled", !estado);
                $("#txtEstablecimientoSoliISSF_Mac").attr("disabled", true);
                $("#chkMismaProvDistSoliISSF_Mac").attr("checked", true);
                evaluarCambioChkPDSoliISSF_Mac();
                if (estado) {
                    saltoSiguiente("#txtEstablecimientoSoliISSF_Mac", "#txtTelCellSoliISSF_Mac");
                    $("#txtRazSocialSoliISSF_Mac").focus();
                }
                else $("#txtNombresSoliISSF_Mac").focus();                
                solicitanteEsBeneficiarioDeConexionMasiva();
                clienteEncontrado = false;
            }, ".trPersonaSoliISSF_Mac", ".trInstitucionSoliISSF_Mac",
            function () {
                dhTabs("#tabsISSF_Mac", []);
                dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.REPRESENTANTE]);
                mdch('#chkTipoSoliISSF_Mac',false);
                adco('#chkTipoSoliISSF_Mac',true);
                $("#chkTipoSoliISSF_Mac").attr("checked", existeReprISSF_Mac);
                if($("#txtIdTipoDocSoliISSF_Mac").val()=='2'){ 
                    $("#chkTipoSoliISSF_Mac").click();
                    adco('#chkTipoSoliISSF_Mac',false);
                    
                }  
            });
    cargaDataAutoComp(getListaZonalesISSF_Mac(), "#txtIdCorrZonalISSF_Mac", "#txtDescZonalISSF_Mac", "#btnBuscarXNumContratoISSF_Mac");
    var arrListaTipoDocRepr = getListaTipoDocISSF_Mac();
    arrListaTipoDocRepr.splice(1, 1);

    cargaDatosCliente(arrListaTipoDocRepr, "#txtIdTipoDocReprISSF_Mac", "#txtDescTipoDocReprISSF_Mac", "#txtDocReprISSF_Mac", "#btnBuscarClienteReprISSF_Mac", "#mensajeISSF_Mac", ".clDocCliReprISSF_Mac ", ".clDatCliReprISSF_Mac",
            function() {
                $("#btnAceptarDirReprISSF_Mac").button("option", "disabled", true);
                estilizaBoton("#btnAceptarDirReprISSF_Mac", BTN.ACEPTAR);
                $("#chkMismaProvDistReprISSF_Mac").attr("checked", false);
                $("#txtIdDistritoReprISSF_Mac").autocomplete("destroy");
            },
            function(cliente, tipoDoc) {
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellReprISSF_Mac").val(cliente.celularCliente);
                $("#txtTelFijoReprISSF_Mac").val(cliente.telefonoCliente);
                $("#txtIdProvinciaReprISSF_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaReprISSF_Mac").val(dir.descProvincia);
                $("#txtIdDistritoReprISSF_Mac").val(dir.idDistrito);
                $("#txtDescDistritoReprISSF_Mac").val(dir.descDistrito);
                $("#txtNumZonaReprISSF_Mac").val(dir.numZona);
                $("#txtTipoZonaReprISSF_Mac").val(dir.tipoZona);
                $("#txtDescZonaReprISSF_Mac").val(dir.descZona);
                $("#txtNumViaReprISSF_Mac").val(dir.numVia);
                $("#txtTipoViaReprISSF_Mac").val(dir.tipoVia);
                $("#txtDescViaReprISSF_Mac").val(dir.descVia);
                $("#txtMznReprISSF_Mac").val(dir.manzana);
                $("#txtLoteReprISSF_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroReprISSF_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirReprISSF_Mac").val(dir.referencia);
                $("#txtDirReprISSF_Mac").val(dir.direccionCompleta);
                if (tipoDoc == 2) {
                    $("#txtRazSocialReprISSF_Mac").val(cliente.nombreCliente);
                }
                else {
                    $("#txtNombresReprISSF_Mac").val(cliente.nombreCliente);
                    $("#txtApePatReprISSF_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatReprISSF_Mac").val(cliente.apellidoMaterno);
                }
            },
            function(tipoDoc) {
                $("#btnAceptarDirReprISSF_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresReprISSF_Mac").attr("disabled", estado);
                $("#txtApePatReprISSF_Mac").attr("disabled", estado);
                $("#txtApeMatReprISSF_Mac").attr("disabled", estado);
                $("#txtRazSocialReprISSF_Mac").attr("disabled", !estado);
                $("#chkMismaProvDistReprISSF_Mac").attr("checked", true);
                evaluarCambioChkPDReprISSF_Mac();
                if (estado) {
                    $("#txtRazSocialReprISSF_Mac").focus();
                } else {
                    $("#txtNombresReprISSF_Mac").focus();
                }
            }
    );
    $("#trMedidorFuente").hide();
}

function cargaZVDefaultSoliISSF_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSF_Mac(), "#txtNumZonaSoliISSF_Mac", "#txtDescZonaSoliISSF_Mac", "#txtTipoZonaSoliISSF_Mac", "#txtNumViaSoliISSF_Mac", 2, null, function() {
        obtenerZonas($("#txtIdProvinciaSoliISSF_Mac").val(), $("#txtIdDistritoSoliISSF_Mac").val(), "#txtNumZonaSoliISSF_Mac", "#txtTipoZonaSoliISSF_Mac", "#txtDescZonaSoliISSF_Mac", "#txtNumViaSoliISSF_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSF_Mac(), "#txtNumViaSoliISSF_Mac", "#txtDescViaSoliISSF_Mac", "#txtTipoViaSoliISSF_Mac", "#txtMznSoliISSF_Mac", 2, null, function() {
        obtenerVias($("#txtIdProvinciaSoliISSF_Mac").val(), $("#txtIdDistritoSoliISSF_Mac").val(), "#txtNumViaSoliISSF_Mac", "#txtTipoViaSoliISSF_Mac", "#txtDescViaSoliISSF_Mac", "#txtMznSoliISSF_Mac", false);
    });
}


function cargaZVDefaultReprISSF_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSF_Mac(), "#txtNumZonaReprISSF_Mac", "#txtDescZonaReprISSF_Mac", "#txtTipoZonaReprISSF_Mac", "#txtNumViaReprISSF_Mac", 2, null, function() {
        obtenerZonas($("#txtIdProvinciaReprISSF_Mac").val(), $("#txtIdDistritoReprISSF_Mac").val(), "#txtNumZonaReprISSF_Mac", "#txtTipoZonaReprISSF_Mac", "#txtDescZonaReprISSF_Mac", "#txtNumViaReprISSF_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSF_Mac(), "#txtNumViaReprISSF_Mac", "#txtDescViaReprISSF_Mac", "#txtTipoViaReprISSF_Mac", "#txtMznReprISSF_Mac", 2, null, function() {
        obtenerVias($("#txtIdProvinciaReprISSF_Mac").val(), $("#txtIdDistritoReprISSF_Mac").val(), "#txtNumViaReprISSF_Mac", "#txtTipoViaReprISSF_Mac", "#txtDescViaReprISSF_Mac", "#txtMznReprISSF_Mac", false);
    });
}

function getListaServiciosISSF_Mac() {
    return "";
}

function getListaZonasISSF_Mac() {
    return "";
}

function getListaViasISSF_Mac() {
    return "";
}

function iniciarBotonesISSF_Mac() {
    adPanelBusquedaColateralISSF_Mac(true);
    $("#btnAceptarDirReprISSF_Mac").button("option", "disabled", true);
    $("#btnImpSolISSF_Mac").button("option", "disabled", true);
    $("#btnImpRcbISSF_Mac").button("option", "disabled", true);
    //    $("#btnNuevoISSF_Mac").button("option","disabled",true);
    $("#btnAceptarISSF_Mac").button("option", "disabled", false);
    $("#btnBuscarClienteSoliISSF_Mac").attr("value", "BUSCAR");
}

function limpiarListaServiciosISSF_Mac() {
    $("#listServiciosISSF_Mac").clearGridData();
    $("#listServiciosISSF_Mac").trigger('reloadGrid');
}

function limpiarListaActividadesISSF_Mac() {
    $("#listActividadesISSF_Mac").clearGridData();
    $("#listActividadesISSF_Mac").trigger('reloadGrid');
}

function iniciarTabsISSF_Mac() {
    selTab("#tabsISSF_Mac", TAB_ISSF_Mac.SERVICIOS);
    dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.SOLICITANTE, TAB_ISSF_Mac.REPRESENTANTE, TAB_ISSF_Mac.PREDIO, TAB_ISSF_Mac.COMPLEMENTARIOS, TAB_ISSF_Mac.DOCUMENTOS_ADJUNTOS]);
}

function iniciarCheckReprISSF_Mac() {
    mdch("#chkTipoSoliISSF_Mac", false);
    adco("#chkTipoSoliISSF_Mac", true);
}

function iniciarUnidadInmobiliariaISSF_Mac() {
    adco("#chkUInidadInmoliariaSoliISSF_Mac", true);
    mdch("#chkUInidadInmoliariaSoliISSF_Mac", false);
    $("#tdJPISSF_Mac").hide();
    mdch("#rdoJuntaPropSiISSF_Mac", false);
    mdch("#rdoJuntaPropNoISSF_Mac", false);
}

function iniciarValoresISSF_Mac() {
    existeReprISSF_Mac = false;
    esSuministroISSF_Mac = false;
    serviciosAceptadosISSF_Mac = TIPOSERVICIO.AGUA_DESAGUE;
    esOficioISSF_Mac = false;
    clienteEncontrado = false;
    $("#mensajeISSF_Mac").html("");
    $('#txtNumSolISSF_Mac').val("");
    $('#txtNumContratoISSF_Mac').val("");
    $('#txtIdCorrZonalISSF_Mac').val("");
    $('#txtDescZonalISSF_Mac').val("");
    $('#txtHNumeroOficioISSF_Mac').val("");
    $('#txtNumInscripcionISSF_Mac').val("");
    $('#txtNumSolAnteriorISSF_Mac').val("");
    $('#txtHIdTipoServicioPCISSF_Mac').val("-1");
    $('#txtHIdNumPredioISSF_Mac').val("");
}

function iniciarISSF_Mac() {
    adco("#txtIdServicioISSF_Mac", true);
    iniciarBotonesISSF_Mac();
    limpiarListaServiciosISSF_Mac();
    limpiarListaActividadesISSF_Mac();
    iniciarTabsISSF_Mac();
    limpiarSoliISSF_Mac();
    limpiarReprISSF_Mac();
    limpiarPredISSF_Mac();
    limpiarComplementariosISSF_Mac();
    iniciarUnidadInmobiliariaISSF_Mac();
    reiniciarTablaDA_Mac(tablaDA_ISSF_Mac);
    iniciarValoresISSF_Mac();
    $("#txtIdServicioISSF_Mac").focus();
}

function obtenerDatosFaltantesSolicitudISSF_Mac() {
    ajaxGeneral("obtenerServiciosFactibilidad.htm", {}, function() {
        setMensaje("#mensajeISSF_Mac", "Cargando Servicios ...", 1);
        $("#tabsISSF_MacDatosIniciales").block(
                {
                    message: "<span class=\"lbinfo\">Cargando Listas Necesarias</span>",
                    css: {
                        backgroundColor: '#B0C4DE',
                        opacity: 0.4
                    }
                }
        );
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaServiciosISSF_Mac = function() {
                        return eval(data);
                    };
                    obtenerZonasViasISSF_Mac();
                },
                function(mensaje) {
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, true);
}

function obtenerServiciosISSF_Mac() {
    ajaxGeneral("obtenerServiciosFactibilidad.htm", {}, function() {
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaServiciosISSF_Mac = function() {
                        return eval(data);
                    };
                },
                function(mensaje) {
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, false);
}

function obtenerZonasViasISSF_Mac() {
    ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia: $("#txtHIProvinciaISSF_Mac").val(),
        idDistrito: $("#txtHIDistritoISSF_Mac").val(),
        todos: false
    },
    function() {
        setMensaje("#mensajeISSF_Mac", "Cargando Zonas ...", 1);
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    getListaZonasISSF_Mac = function() {
                        return eval(data);
                    };
                    ajaxGeneral("obtenerViasPorProvinciaDistrito.htm", {
                        idProvincia: $("#txtHIProvinciaISSF_Mac").val(),
                        idDistrito: $("#txtHIDistritoISSF_Mac").val(),
                        todos: false
                    },
                    function() {
                        setMensaje("#mensajeISSF_Mac", "Cargando Vias ...", 1);
                    }, function(datar) {
                        ejecutarSuccessDefault(datar,
                                function(mensaje, data) {
                                    getListaViasISSF_Mac = function() {
                                        return eval(data);
                                    }
                                    cargaInicioISSF_Mac();
                                    setMensaje("#mensajeISSF_Mac", "INGRESE EL SERVICIO Y LUEGO SUS ACTIVIDADES", MSG.INFO2);
                                    $("#tabsISSF_MacDatosIniciales").unblock();
                                },
                                function(mensaje) {
                                    setMensaje("#mensajeISSF_Mac", ".: Error Al cargar Vias, no se puede continuar :.", 3);
                                }, function(mensaje) {
                        });
                    }, function() {
                    }, function() {
                    }, true);
                },
                function(mensaje) {
                    setMensaje("#mensajeISSF_Mac", ".: Error Al cargar Zonas, no se puede continuar :.", 3);
                }, function(mensaje) {
        });
    }, function() {
    }, function() {
    }, true);
}

function checkCambiaTieneRepresentanteISSF_Mac() {
    dhTabs("#tabsISSF_Mac", []);
    if ($("#chkTipoSoliISSF_Mac").is(":checked")) {
        if (esOficioISSF_Mac === true) {
            dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.DOCUMENTOS_ADJUNTOS]);
            if (existeReprISSF_Mac === true) $("#dialog-NuevoReprISSF_Mac").dialog("open");            
        }
    }
    else {
        if (esOficioISSF_Mac === true) dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.REPRESENTANTE, TAB_ISSF_Mac.DOCUMENTOS_ADJUNTOS]);
        else  dhTabs("#tabsISSF_Mac", [TAB_ISSF_Mac.REPRESENTANTE]);        
    }
}

function getDocumentosCompletosISSF_Mac(docsObligatorios) {
    var documentosCompletos = true;
    var contador=0,j=0;
    if (getSolFactISSF_Mac() === true && esOficioISSF_Mac === false) {
        documentosCompletos = false;
        var docsFaltante = getSelDocAdjFaltantesDA_Mac(tablaDA_ISSF_Mac, docsObligatorios);
        for (var i in docsFaltante) {
            if(docsFaltante[i]==1 || docsFaltante[i]==3 || docsFaltante[i]==4 || docsFaltante[i]==50){
                 documentosCompletos=false; 
                 contador++;
            }else j++;            
        }
        if(contador==4||j>0) documentosCompletos=false;
        else documentosCompletos = true;        
    }
    return documentosCompletos;
}

function getIdTipoSolicitanteISSF_Mac() {
    var idTipoSolicitanteT;
    if ($("#chkTipoSoliISSF_Mac").is(":checked")) {
        idTipoSolicitanteT = TIPO_SOLICITANTE.REPRESENTANTE;
    } else {
        idTipoSolicitanteT = TIPO_SOLICITANTE.TITULAR;
    }
    return idTipoSolicitanteT;
}

function getNumOficioISSF_Mac() {
    var data = {};
    var NumOficio = $("#txtNumContratoISSF_Mac").val();
    var numCorrOficio = $("#txtHNumeroOficioISSF_Mac").val();
    if ($.trim(NumOficio).length > 0 && $.trim(numCorrOficio).length > 0) {
        data.oficioNumero = Number(numCorrOficio);
        data.oficioAnio = Number(NumOficio.split("-")[1]);
    } else {
        data.oficioNumero = "";
        data.oficioAnio = "";
    }
    return data;
}

function getDataParaEnvioFactISSF_Mac(flagFactura) {
    var data = {};
    var arrayServicios = getDataFromServiciosISSF_Mac();
    var objDatSoli = getDataFromSoliISSF_Mac();
    var objDatRepr = getDataFromReprISSF_Mac();
    var objDatPred = getDataFromPredISSF_Mac();
    var arraySSUnidadUso = getDataFromTipoUniUsoISSF_Mac();
    var docsObligatorios = getDocAdjObligatoriosFactISSF_Mac();
    var arrayDocumentos = getDataToSendDA_Mac(tablaDA_ISSF_Mac, docsObligatorios);
    var numOficio = getNumOficioISSF_Mac();
    data.oficioNumero = numOficio.oficioNumero;
    data.oficioAnio = numOficio.oficioAnio;
    data.idProvincia = $("#txtHIProvinciaISSF_Mac").val();
    data.idDistrito = $("#txtHIDistritoISSF_Mac").val();
    data.idCategoria = objDatPred.cat;
    data.idTipoSolicitanteT = getIdTipoSolicitanteISSF_Mac();
    data.observacion = $("#txtObsISSF_Mac").val();
    data.areaDerivar = $("#txtIdAreaResISSF_Mac").val();
    data.idCoaguaDiametroT = $("#txtIdDiametroCoaguaISSF_Mac").val();
    data.idCodesaDiametroT = $("#txtIdDiametroCodesaISSF_Mac").val();
    data.documentosCompletos = getDocumentosCompletosISSF_Mac(docsObligatorios);
    data.datosComplementariosSolicitante = objDatSoli;
    data.flagIndependizacion=valch("#chkIndependizacionISSF_mac");
    if ($("#chkTipoSoliISSF_Mac").is(":checked")) {
        data.datosComplementariosRepresentante = objDatRepr;
    }
    data.datosComplementariosPredio = objDatPred;
    data.listaServicios = arrayServicios;
    data.listaDocumentosAdjuntos = arrayDocumentos;
    data.listaTiposUso = arraySSUnidadUso;
    data.porOficio = esOficioISSF_Mac;
    if (esSuministroISSF_Mac === true) {
        data.numInscripcion = $("#txtNumInscripcionISSF_Mac").val();
    }
    data.numPredio = $("#txtHIdNumPredioISSF_Mac").val();
    data.idTipoServicioT = $("#txtHIdTipoServicioPCISSF_Mac").val();
    data.flagFactura = flagFactura;
    return data;
}

function guardarSolicitudServicioFactISSF_Mac(formFactura, flagFactura) {
    var exito = false;
    var data = getDataParaEnvioFactISSF_Mac(flagFactura);
    var url = "registrarSolicitudServicioFact.htm";

    ajaxGeneral(url, {
        datos: JSON.stringify(data)
    }, function() {
        $("#mensajeISSF_Mac").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnAceptarISSF_Mac").button("option", "disabled", true);
        $("#txtNumContratoISSF_Mac").attr("disabled", true);
        $("#txtIdCorrZonalISSF_Mac").attr("disabled", true);
        $("#txtNumInscripcionISSF_Mac").attr("disabled", true);
        $("#txtNumSolAnteriorISSF_Mac").attr("disabled", true);
        $("#btnBuscarXNumContratoISSF_Mac").button("option", "disabled", true);
        $("#btnBuscarSuministroISSF_Mac").button("option", "disabled", true);
        $("#btnBuscarSolAnteriorISSF_Mac").button("option", "disabled", true);
        $("#btnSalirISSF_Mac").button("option", "disabled", true);
        $("#txtHflagFacturaISSF_Mac").val(flagFactura);
        if (formFactura) {
            adBotonesDialogPreguntarFacturaISSF(false);
        }
    }, function(datar) {
        ejecutarSuccessDefault(datar,
                function(mensaje, data) {
                    exito = true;
                    $("#btnImpSolISSF_Mac").button("option", "disabled", false);
                    var dataJSON = JSON.parse(data);
                    $("#txtNumSolISSF_Mac").val(dataJSON.numSolicitud);
                    adcoui("#btnImpRcbISSF_Mac", !flagFactura);
                    $("#mensajeISSF_Mac").html(mensaje);
                    $("#btnImpSolISSF_Mac").focus();
                }, function(mensaje) {
            $("#mensajeISSF_Mac").html(mensaje);
            $("#btnAceptarISSF_Mac").focus();
        }, function(mensaje) {
            $("#mensajeISSF_Mac").html(mensaje);
            $("#btnAceptarISSF_Mac").focus();
        });
    },
            function(a, b, errorThrow) {
                $("#mensajeISSF_Mac").html(errorThrow);
            },
            function() {
                if (formFactura) {
                    if (exito) {
                        $("#dialog-GuardarPreguntarFacturaISSF_Mac").dialog("close");
                    } else {
                        adBotonesDialogPreguntarFacturaISSF(true);
                    }
                }
                $("#btnAceptarISSF_Mac").button("option", "disabled", exito);
                $("#btnBuscarXNumContratoISSF_Mac").button("option", "disabled", exito);
                $("#btnBuscarSuministroISSF_Mac").button("option", "disabled", exito);
                $("#btnBuscarSolAnteriorISSF_Mac").button("option", "disabled", exito);
                //        $("#btnNuevoISSF_Mac").button("option","disabled",!exito);
                $("#btnSalirISSF_Mac").button("option", "disabled", false);
            }
    );
}

function guardarSolicitudServicioISSF_Mac(formFactura, flagFactura) {
    guardarSolicitudServicioFactISSF_Mac(formFactura, flagFactura);
    console.log("flagFactura" + flagFactura);
}

function crearTablaISSF_Mac() {
    jQuery("#listServiciosISSF_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: "auto",
        width: 650,
        rowNum: 5,
        rowList: [5, 7],
        colNames: ['N&deg;', 'Servicio', 'Cant.', 'Cliente', 'Tiempo', '<img src=\u0027resources/imagenes/delete_icon.png\u0027/>', 'Costo'],
        colModel: [
		{ name: 'id', index: 'id', width: 2, align: 'left', key: true, sortable: false },
		{ name: 'descripcion', index: 'descripcion', width: 18, align: 'left', sortable: false },
		{ name: 'cantidad', index: 'cantidad', width: 2, sorttype: "int", align: 'left', hidden: true, sortable: false },
		{ name: 'descTipoCliente', index: 'descTipoCliente', width: 6, align: 'left', sortable: false },
		{ name: 'tiempo', index: 'tiempo', width: 4, align: 'center', sortable: false },
		{ name: 'btnEliminar', index: 'btnEliminar', width: 2, align: 'center', sortable: false },
		{ name: 'precio', index: 'precio', width: 4, sorttype: "int", align: 'right', formatter: 'number', formatoptions:{ decimalPlaces: 2, decimalSeparator: "." }, sortable: false, hidden: true }
        ],
        //        pager: "#plistServiciosISSF_Mac",
        viewrecords: true,
        hidegrid: false,
        caption: "Servicios",
        sortname: 'sublote'
    });
    $.addBtnImprimir("#listServiciosISSF_Mac");
}

function crearTablaActividadesISSF_Mac() {
    jQuery("#listActividadesISSF_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        height: "auto",
        width: 450,
        //        rowNum: 3,
        //        rowList: [3,5],
        colNames: ['N&deg;', 'Actividad', 'Costo', 'Cantidad','<img src=\u0027resources/imagenes/delete_icon.png\u0027/>'],
        colModel: [
                { name: 'id', index: 'id', width: 2, align: 'left', key: true, sortable: false },
		{ name: 'descripcion', index: 'descripcion', width: 18, align: 'left', sortable: false },
		{ name: 'precio', index: 'precio', width: 4, sorttype: "int", align: 'right', formatter: 'number', formatoptions: { decimalPlaces: 2, decimalSeparator: "." }, sortable: false },
		{ name: 'cantidad', index: 'cantidad', width: 4, align: 'center', sortable: false },
		{ name: 'eliminarActividad',   /*se iba a considerar eliminar las actividades*/ index: 'eliminarActividad', width: 4, align: 'center', sortable: false, hidden:true }            
        ],
        //        pager: "#plistActividadesISSF_Mac",
        viewrecords: true,
        caption: "Actividades",
        hidegrid: false,
        sortname: 'sublote'
    });
}

function eliminarFilaISSF_Mac(numServicio) {
    var dataTmp = [];
    $("#listServiciosISSF_Mac").delRowData(numServicio);
    $("#listServiciosISSF_Mac").trigger('reloadGrid');
    dataTmp = eval($("#listServiciosISSF_Mac").getGridParam('data'));
    if (dataTmp.length === 0) {
        $("#txtIdAreaResISSF_Mac").val("");
        $("#txtDescAreaResISSF_Mac").val("");
    }
    vaciarListaActividadesISSF_Mac();
    actualizarPreciosISSF_Mac();
    actualizarObsISSF_Mac();
    activarComponentesVistaISSF_Mac();
    adPanelBusquedaColateralISSF_Mac(true);
    setMensaje("#mensajeISSF_Mac", "INGRESE EL SERVICIO Y LUEGO SUS ACTIVIDADES", MSG.INFO2);
    $("#txtIdServicioISSF_Mac").focus();
}
function eliminarRegistroTablaGOR_Mac(id, idTabla, txtTotal) {
    jQuery(idTabla).delRowData(id);
    $(idTabla).trigger('reloadGrid');
    actualizarImporteTotal(idTabla, txtTotal);
}

function actualizarObsISSF_Mac() {
    var listaServicios = eval($("#listServiciosISSF_Mac").getGridParam("data"));
    var listaActividades = eval($("#listActividadesISSF_Mac").getGridParam('data'));
    var msjObservacion = "";
    if (listaServicios.length > 0) {
        msjObservacion = "SERVICIO SOLICITADO: ";
        for (var i in listaServicios) {
            msjObservacion = msjObservacion + " " + listaServicios[i].descripcion + ", ";
        }
    }
    if (listaActividades.length > 0) {
        msjObservacion = msjObservacion + "\u000A" + "ACTIVIDADES AGREGADAS: ";
        for (var i in listaActividades) {
            if (Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) {
                msjObservacion = msjObservacion + " " + listaActividades[i].descripcion + ", ";
            }
        }
    }
    $("#txtObsISSF_Mac").val(msjObservacion);
}

//MODO SE UTILIZA TRUE CUANDO EL PRECIO DE LA GRILLA YA POSE EL IGV
function actualizarPreciosISSF_Mac() {
    var dataTmp = [];
    var importe = Number(0);
    var igvH = $("#txtHIGVISSF_Mac").val();
    var imp = "#txtImporteISSF_Mac";
    var red = "#txtRedondeoISSF_Mac";
    var tot = "#txtTotalISSF_Mac";
    var igv = "#txtIGVISSF_Mac";

    dataTmp = eval($("#listActividadesISSF_Mac").getGridParam('data'));
    igvH = Number(igvH);

    if (esOficioISSF_Mac === true) {
        for (var i in dataTmp) importe = importe + Number(redondea((dataTmp[i].precio * dataTmp[i].cantidad), 2));  
    } else {
        $("input[id^='" + txtCantActISSF_Mac + "']").each(function(id, input) {
            if (isNumeric($(input).val())) {
                if (importe <= 0) {
                    importe = importe + Number(dataTmp[id].precio * $(input).val());
                }
            }            
        });
    }
    importe = Number(importe);
    var montos = getMontosCalculados(importe, igvH);
    $(imp).val(montos.importeR);
    $(igv).val(montos.igvR);
    $(red).val(montos.redondeo);
    $(tot).val(montos.total);
}

function evaluarPaginaISSF_Mac() {
    //EN SERVICIOS
    var listServ = [];
    listServ = eval($("#listServiciosISSF_Mac").getGridParam('data'));
    if (listServ.length === 0) {
        selTab("#tabsISSF_Mac", TAB_ISSF_Mac.SERVICIOS);
        $("#txtIdServicioISSF_Mac").focus();
        return "NO SE HAN ELEGIDO SERVICIOS";
    }
    //EN ACTIVIDADES
    var listaActividades = eval($("#listActividadesISSF_Mac").getGridParam('data'));
    var hayActividadesSele = false;
    if (esOficioISSF_Mac === true) {
        hayActividadesSele = true;
    } else {
        for (var i in listaActividades) {
            if (Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) hayActividadesSele = true;
        }
    }
    
    if (hayActividadesSele === false) {
        selTab("#tabsISSF_Mac", TAB_ISSF_Mac.SERVICIOS);
        $("#" + txtCantActISSF_Mac + listaActividades[0].id).focus();
        return "NO SE HAN ELEGIDO ACTIVIDADES";
    }
    //EN SOLICITANTE
    var compSoli = [];
    compSoli.push({
        id: "#txtDocSoliISSF_Mac",
        descripcion: "NUM_DOC"
    });

    if ($("#txtIdTipoDocSoliISSF_Mac").val() != 2) {
        compSoli.push(
                { id: "#txtNombresSoliISSF_Mac", descripcion: "NOMBRES" }, 
                { id: "#txtApePatSoliISSF_Mac", descripcion: "APELLIDO_PATERNO" }, 
                { id: "#txtApeMatSoliISSF_Mac", descripcion: "APELLIDO_MATERNO" }
        );
    } else {
        compSoli.push({
            id: "#txtRazSocialSoliISSF_Mac", descripcion: "RAZON_SOCIAL"
        });
        if ($("#txtEstablecimientoSoliISSF_Mac").is(":disabled") !== true)
        {
            compSoli.push({
                id: "#txtEstablecimientoSoliISSF_Mac",
                descripcion: "ESTABLECIMIENTO"
            });
        }
    }
    compSoli.push({
        id: "#txtDirSoliISSF_Mac",
        descripcion: "DIRECCI&Oacute;N"
    });
    if ($("#txtNumInscripcionISSF_Mac").attr("disabled")) {
        compSoli.pop();
        compSoli.pop();
    }

    var mensajeSoli = evaluarCamposVacios(compSoli);
    if ($.trim(mensajeSoli).length !== 0) {
        selTab("#tabsISSF_Mac", TAB_ISSF_Mac.SOLICITANTE);
        return "CAMPOS FALTANTES EN SOLICITANTE: " + mensajeSoli;
    }

    if ($("#txtIdTipoDocSoliISSF_Mac").val() == 2) {
        if (!$("#chkTipoSoliISSF_Mac").is(":checked")) {
            selTab("#tabsISSF_Mac", TAB_ISSF_Mac.SOLICITANTE);
            return "SOLICITANTE: EL SOLICITANTE NO ES PERSONA NATURAL, NECESITA INGRESAR EL REPRESENTANTE";
        }
    }

    if (getSolFactISSF_Mac() === true) {
        var isUnidadInmo = valch("#chkUInidadInmoliariaSoliISSF_Mac");
        if (isUnidadInmo === true) {
            var siJunta = valch("#rdoJuntaPropSiISSF_Mac");
            var noJunta = valch("#rdoJuntaPropNoISSF_Mac");
            if (siJunta === false && noJunta === false) return "SOLICITANTE: ESPECIFICAR SI EXISTE JUNTA DE PROPIETARIOS DE LA UNIDAD INMOBILIARIA";
        }
    }

    if (($.trim($("#txtEmailSolISSF_Mac").val()).length != 0)) {
        if (!valida_email($("#txtEmailSolISSF_Mac").val())) {
            var salida = "";
            salida = salida + "CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
            $("#txtEmailSolISSF_Mac").focus();
            return "" + salida;
        }
    }

    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirSoliISSF_Mac",
            descripcion: "DIRECCI&Oacute;N"
        }])).length !== 0) {
        selTab("#tabsISSF_Mac", TAB_ISSF_Mac.SOLICITANTE);
        return "CAMPOS FALTANTES EN SOLICITANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }
    //VERIFICAR SI SOLICITANTE EN BENEFICIARIO DE CONEXION MASIVA
    if(solicitaConexionMasiva()){
        if(!isNotVacio($("#txtHIdNumPredioISSF_Mac").val())){
            selTab("#tabsISSF_Mac", TAB_ISSF_Mac.SOLICITANTE);
            return "EL SOLICITANTE INGRESADO NO ES BENEFICIARIO DE NING\xDAN PROYECTO DE CONEXI\xD3N MASIVA EN ESTE DISTRITO";
        }
    }
    //EN REPRESENTANTE
    if ($("#chkTipoSoliISSF_Mac").is(":checked")) {
        if ($.trim(evaluarCamposVacios([{
                id: "#txtDirReprISSF_Mac",
                descripcion: "DIRECCION"
            }])).length !== 0) {
            return "CAMPOS FALTANTES EN REPRESENTANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
        }
        var compRepr = [
		{ id: "#txtIdTipoDocReprISSF_Mac", descripcion: "TIPO_DOCUMENTO" },
		{ id: "#txtDocReprISSF_Mac", descripcion: "NUM_DOC" },
		{ id: "#txtNombresReprISSF_Mac", descripcion: "NOMBRES" },
		{ id: "#txtApePatReprISSF_Mac", descripcion: "APELLIDO_PATERNO" },
		{ id: "#txtApeMatReprISSF_Mac", descripcion: "APELLIDO_MATERNO" },
		{ id: "#txtDirReprISSF_Mac", descripcion: "DIRECCI&Oacute;N" }
            ];
        var mensajeRepr = evaluarCamposVacios(compRepr);
        if ($.trim(mensajeRepr).length !== 0) {
            selTab("#tabsISSF_Mac", TAB_ISSF_Mac.REPRESENTANTE);
            return "CAMPOS FALTANTES EN REPRESENTANTE: " + mensajeRepr;
        }
    }
    //EN PREDIO
    
    if (getSolFactISSF_Mac() === true) {
        var dataCamposPredio = [{ id: "#txtDirPredISSF_Mac", descripcion: "DIRECCI&Oacute;N_(LLENE_LOS_CAMPOS_NECESARIOS_Y_ACEPTE_DIRECCI&Oacute;N)" }];
        /* SIMPLIFICAR FORMULARIO
        dataCamposPredio.push(
                { id: "#txtIdServicioSolPredISSF_Mac", descripcion: "TIPO_SERVICIO" }, 
                { id: "#txtIdSituacionPredISSF_Mac", descripcion: "ESTADO_PREDIO" }
        );
       //nuevo 
        var listaUnidad = eval($("#tablaTipoUsoPred").getGridParam('data'));
        var hayUnidadesSele = false;
        
        if (esOficioISSF_Mac === true) hayUnidadesSele = true;
        else 
        if (listaUnidad.length > 0) hayUnidadesSele = true;        
        if (hayUnidadesSele == false) {
            selTab("#tabsISSF_Mac", TAB_ISSF_Mac.PREDIO);
            return "NO SE HAN ELEGIDO UNIDADES DE USO";
        }       
        if ($("#rdoVigenciaConexionPermanenteISSCT_Mac").is(":checked") == false && $("#rdoVigenciaConexionTemporalISSCT_Mac").is(":checked") == false) {
            selTab("#tabsISSF_Mac", TAB_ISSF_Mac.PREDIO);
            return "DEBE SELECCIONAR LA VIGENCIA DE LA CONEXI&Oacute;N";
        }
        var tipoServicioPre = $("#txtIdSituacionPredISSF_Mac").val();
        if (tipoServicioPre == 9) {
            if (($("#txtOtherDescripcionPredISSF_Mac").val()).length == 0) {
                return "ESPECIFIQUE LA SITUACI&Oacute;N DEL PREDIO";
            }
        }
        if ($("#rdoVigenciaConexionTemporalISSCT_Mac").is(":checked")) {
            var meses = $("#txtmesesPredISSF_Mac").val();
            if (meses.length == 0) {
                return "INGRESE NUMERO DE MESES PARA LA VIGENCIA DE LA CONEXI&Oacute;N";
            }
        }*/       
        var mensajePredio = evaluarCamposVacios(dataCamposPredio);
        if ($.trim(mensajePredio).length !== 0) {
            selTab("#tabsISSF_Mac", TAB_ISSF_Mac.PREDIO);
            return "CAMPOS FALTANTES EN PREDIO: " + mensajePredio;
        }
    }

    //SI ES QUE SE HA SELECCIONADO DIR SOLICITANTE = DIR PREDIO
    if ($("#chkMismaProvDistPredISSF_Mac").is(":checked"))
        if ($("#txtDirPredISSF_Mac").val() != $("#txtDirSoliISSF_Mac").val()) return "LA DIRECCI&Oacute;N DEL PREDIO DEBE SER IGUAL A LA DEL SOLICITANTE. RESUELVA Y ACEPTE DIRECCIONES";
    //EN COMPLEMENTARIOS
    var compComp = [
        {
            id: "#txtIdAreaResISSF_Mac",
            descripcion: "AREA_RESPONSABLE"
        }
    ];
    
    if (getSolFactISSF_Mac() === true) {
        var listaServicios = eval($("#listActividadesISSF_Mac").getGridParam('data'));
        var conAgua = false;
        var conDesa = false;
        for (var i in listaActividades) {
            if ((listaActividades[i].id == SERVICIOS.FACT_AGUA || listaActividades[i].id == SERVICIOS.FACT_AGUA_1a3UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_4a100UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_101a500UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_500aMasUU) && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) conAgua = true;
            if ((listaActividades[i].id == SERVICIOS.FACT_DESA || listaActividades[i].id == SERVICIOS.FACT_DESA_1a3UU || listaActividades[i].id == SERVICIOS.FACT_DESA_4a100UU || listaActividades[i].id == SERVICIOS.FACT_DESA_101a500UU || listaActividades[i].id == SERVICIOS.FACT_DESA_500aMasUU) && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) conDesa = true;
            if ((listaActividades[i].id == SERVICIOS.DERECHO_INSCRIPCION || listaActividades[i].id == SERVICIOS.REAPERTURA_CIERRE_SIMPLE_AGUA_NUEVOS_USUARIOS) && Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val()) > 0) {
                switch ($("#txtHIdTipoServicioPCISSF_Mac").val()){
                    case TIPOSERVICIO.AGUA_DESAGUE:
                        conAgua = conDesa = true;
                        break;
                    case TIPOSERVICIO.AGUA:
                        conAgua = true;
                        break;
                    case TIPOSERVICIO.DESAGUE:
                        conDesa = true;
                        break;
                }
            }
        }

        if (conAgua === true && $("#txtIdDiametroCoaguaISSF_Mac").val().length === 0) {
            compComp.push({
                id: "#txtIdDiametroCoaguaISSF_Mac",
                descripcion: "DIAMETRO_CONEXION_AGUA"
            });
        }
        if (conDesa === true && $("#txtIdDiametroCodesaISSF_Mac").val().length === 0) {
            compComp.push({
                id: "#txtIdDiametroCodesaISSF_Mac",
                descripcion: "DIAMETRO_CONEXION_DESAGUE"
            });
        }
    }

    var mensajeComp = evaluarCamposVacios(compComp);
    if ($.trim(mensajeComp).length !== 0) {
        selTab("#tabsISSF_Mac", TAB_ISSF_Mac.COMPLEMENTARIOS);
        return "CAMPOS COMPLEMENTARIO: " + mensajeComp;
    }
    //EN DOCUMENTOS ADJUNTOS
    if (getSolFactISSF_Mac() === true) {
        if (esOficioISSF_Mac === false) {
           // $("#btnDocAdjISSF_Mac").click();
            return "";
        }
        return "";
    }
    return "";
}

function getDataFromServiciosISSF_Mac() {
    var listTmp = [];
    listTmp = eval($("#listServiciosISSF_Mac").getGridParam('data'));
    var list = [];
    for (var i in listTmp) {   
        var srv = {};
        srv.numServicio = listTmp[i].id;
        srv.cantidad = 1;
        srv.costo = listTmp[i].precio;
        srv.listaActividades = JSON.stringify(getDataFromActividadesISSF_Mac());
        list.push(srv);
    }
    return list;
}

function getDataFromActividadesISSF_Mac() {
    var listaActividades = [];
    listaActividades = eval($("#listActividadesISSF_Mac").getGridParam('data'));
    var list = [];
    var flagSolicitaAgua = false;
    var flagSolicitaDesague = false;
    var flagAguaDesague = false;
    for (var i in listaActividades) {
        var cantidad = Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val());
        if (cantidad > 0) {
            if (listaActividades[i].id == SERVICIOS.FACT_AGUA_1a3UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_4a100UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_101a500UU || listaActividades[i].id == SERVICIOS.FACT_AGUA_500aMasUU)
            {
                flagSolicitaAgua = true;
            }
            if (listaActividades[i].id == SERVICIOS.FACT_DESA_1a3UU || listaActividades[i].id == SERVICIOS.FACT_DESA_4a100UU || listaActividades[i].id == SERVICIOS.FACT_DESA_101a500UU || listaActividades[i].id == SERVICIOS.FACT_DESA_500aMasUU)
            {
                flagSolicitaDesague = true;
            }
        }
    }
    flagAguaDesague = (flagSolicitaAgua && flagSolicitaDesague);
    for (var i in listaActividades) {
        var cantidad = Number($("#" + txtCantActISSF_Mac + listaActividades[i].id).val());
        if (cantidad > 0) {     
            var srv = {};
            srv.numServicio = listaActividades[i].id;
            srv.cantidad = cantidad;
            srv.costo = (flagAguaDesague && listaActividades[i].tserv == TIPOSERVICIO.AGUA ? listaActividades[i].precio : (flagAguaDesague && listaActividades[i].tserv == TIPOSERVICIO.DESAGUE ? 0 : listaActividades[i].precio));
            list.push(srv);
        }
    }
    return list;
}

function getDataFromSoliISSF_Mac() {
    var objDatComp = {};
    if ($("#txtIdTipoDocSoliISSF_Mac").val() === TIPO_DOCUMENTO.RUC) {
        objDatComp.nombre = $("#txtRazSocialSoliISSF_Mac").val();
        objDatComp.establecimiento = $("#txtEstablecimientoSoliISSF_Mac").val();
        objDatComp.apeMat = "";
        objDatComp.apePat = "";
    } else {
        objDatComp.nombre = $("#txtNombresSoliISSF_Mac").val();
        objDatComp.apeMat = $("#txtApeMatSoliISSF_Mac").val();
        objDatComp.apePat = $("#txtApePatSoliISSF_Mac").val();
        objDatComp.establecimiento = "";
    }
    objDatComp.apeMat = $("#txtApeMatSoliISSF_Mac").val();
    objDatComp.apePat = $("#txtApePatSoliISSF_Mac").val();
    objDatComp.codigo = $("#txtDocSoliISSF_Mac").val();
    objDatComp.dir = $("#txtDirSoliISSF_Mac").val();
    objDatComp.dist = $("#txtIdDistritoSoliISSF_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaSoliISSF_Mac").val();
    objDatComp.tipoComp = TIPO_COMPLEMENTO_SOLICITUD.SOLICITANTE;
    objDatComp.tipoDoc = $("#txtIdTipoDocSoliISSF_Mac").val();
    objDatComp.lote = $("#txtLoteSoliISSF_Mac").val();
    objDatComp.mzn = $("#txtMznSoliISSF_Mac").val();
    objDatComp.numMun = $("#txtNumeroSoliISSF_Mac").val();
    objDatComp.numVia = $("#txtNumViaSoliISSF_Mac").val();
    objDatComp.numZona = $("#txtNumZonaSoliISSF_Mac").val();
    objDatComp.telcel = $("#txtTelCellSoliISSF_Mac").val();
    objDatComp.telfijo = $("#txtTelFijoSoliISSF_Mac").val();
    objDatComp.email = $("#txtEmailSolISSF_Mac").val();
    objDatComp.ref = $("#txtRefDirSoliISSF_Mac").val();
    objDatComp.tipoUso = "";
    objDatComp.unidadInmobiliaria = $("#chkUInidadInmoliariaSoliISSF_Mac").is(":checked");
    objDatComp.juntaPropietarios = $("#rdoJuntaPropSiISSF_Mac").is(":checked");
    objDatComp.predioFormal = false;
    objDatComp.inscritoSunarp = false;
    objDatComp.unidadGranConsumo = false;
    objDatComp.propiedadHorizontal = false;
    objDatComp.edif = "";
    return objDatComp;
}
function getDataFromTipoUniUsoISSF_Mac() {

    var listUnidadesUso = [];
    listUnidadesUso = eval($("#tablaTipoUsoPred").getGridParam('data'));
    var list = [];
    for (var i in listUnidadesUso) {
        var srv = {};
        srv.idTipoUso = Number((listUnidadesUso[i].idTipoUso).toString());
        srv.cantidad = Number((listUnidadesUso[i].cantidad).toString());
        list.push(srv);
    }
    return list;
}
function getDataFromReprISSF_Mac() {
    var objDatComp = {};
    objDatComp.apeMat = $("#txtApeMatReprISSF_Mac").val();
    objDatComp.apePat = $("#txtApePatReprISSF_Mac").val();
    objDatComp.codigo = $("#txtDocReprISSF_Mac").val();
    objDatComp.dir = $("#txtDirReprISSF_Mac").val();
    objDatComp.dist = $("#txtIdDistritoReprISSF_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaReprISSF_Mac").val();
    objDatComp.tipoComp = TIPO_COMPLEMENTO_SOLICITUD.REPRESENTANTE;
    objDatComp.tipoDoc = $("#txtIdTipoDocReprISSF_Mac").val();
    objDatComp.lote = $("#txtLoteReprISSF_Mac").val();
    objDatComp.mzn = $("#txtMznReprISSF_Mac").val();
    objDatComp.nombre = $("#txtNombresReprISSF_Mac").val();
    objDatComp.numMun = $("#txtNumeroReprISSF_Mac").val();
    objDatComp.numVia = $("#txtNumViaReprISSF_Mac").val();
    objDatComp.numZona = $("#txtNumZonaReprISSF_Mac").val();
    objDatComp.telcel = $("#txtTelCellReprISSF_Mac").val();
    objDatComp.telfijo = $("#txtTelFijoReprISSF_Mac").val();
    objDatComp.email = $("#txtEmailReprISSF_Mac").val();
    objDatComp.ref = $("#txtRefDirReprISSF_Mac").val();
    objDatComp.ref = $("#txtRefDirReprISSF_Mac").val();
    objDatComp.tipoUso = "";
    objDatComp.unidadInmobiliaria = false;
    objDatComp.juntaPropietarios = false;
    objDatComp.predioFormal = false;
    objDatComp.inscritoSunarp = false;
    objDatComp.unidadGranConsumo = false;
    objDatComp.propiedadHorizontal = false;
    objDatComp.establecimiento = "";
    objDatComp.edif = "";
    return objDatComp;
}

function getDataFromPredISSF_Mac() {
    var objDatComp = {};
    objDatComp.apeMat = "";
    objDatComp.apePat = "";
    objDatComp.codigo = "";
    objDatComp.establecimiento = "";
    objDatComp.dir = $("#txtDirPredISSF_Mac").val();
    objDatComp.dist = $("#txtIdDistritoPredISSF_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaPredISSF_Mac").val();
    objDatComp.tipoComp = TIPO_COMPLEMENTO_SOLICITUD.PREDIO;
    objDatComp.tipoDoc = "";
    objDatComp.lote = $("#txtLotePredISSF_Mac").val();
    objDatComp.mzn = $("#txtMznPredISSF_Mac").val();
    objDatComp.nombre = "";
    objDatComp.numMun = $("#txtNumeroPredISSF_Mac").val();
    objDatComp.numVia = $("#txtNumViaPredISSF_Mac").val();
    objDatComp.numZona = $("#txtNumZonaPredISSF_Mac").val();
    objDatComp.telcel = "";
    objDatComp.telfijo = "";
    objDatComp.email = "";
    objDatComp.ref = $("#txtRefDirPredISSF_Mac").val();
    objDatComp.cat = $("#txtIdCategoriaISSF_Mac").val();
    objDatComp.edif = $("#txtIdEdificacionISSF_Mac").val();
    objDatComp.tipoUso = $("#txtIdCategoriaISSF_Mac").val();
    objDatComp.unidadInmobiliaria = false;
    objDatComp.juntaPropietarios = false;
    objDatComp.predioFormal = $("#rdoPredioFormalISSF_Mac").is(":checked");
    objDatComp.inscritoSunarp = $("#rdoPredioFormalSiRPISSF_Mac").is(":checked");
    objDatComp.unidadGranConsumo = $("#rdoGranConsumoISSF_Mac").is(":checked");
    objDatComp.propiedadHorizontal = $("#rdoPropiedadHorizontalISSF_Mac").is(":checked");
    //nuevo
    objDatComp.idConexionEspecial = $("#txtIdConexionEspecialPredISSF_Mac").val();
     objDatComp.idTipoServicioPredio = $("#txtIdServicioSolPredISSF_Mac").val();
    objDatComp.idSituacionPredio = $("#txtIdSituacionPredISSF_Mac").val();
    objDatComp.descOtroSituacionPredio = $("#txtOtherDescripcionPredISSF_Mac").val(); //descripcion en caso que el idSituacionPred sea 9
    objDatComp.flagVigenciaConexion = $("#rdoVigenciaConexionPermanenteISSCT_Mac").is(":checked");
    objDatComp.mesesVigenciaConexion = Number($("#txtmesesPredISSF_Mac").val());
    objDatComp.numMedidorInstalado = $("#numMedidorInstaladoISSF_Mac").val();
    return objDatComp;
}

function llenaCamposSoliISSF_Mac(data) {
    $("#txtDocSoliISSF_Mac").val(data.codigoCliente);
    asignarValorAC("#txtIdTipoDocSoliISSF_Mac", "#txtDescTipoDocSoliISSF_Mac", data.idTipoDocumento);
    $("#txtTelCellSoliISSF_Mac").val(data.telefono);
    $("#txtTelFijoSoliISSF_Mac").val(data.telefono);
    $("#txtIdProvinciaSoliISSF_Mac").val(data.idProvincia);
    $("#txtDescProvinciaSoliISSF_Mac").val(data.descripcionProvincia);
    $("#txtIdDistritoSoliISSF_Mac").val(data.idDistrito);
    $("#txtDescDistritoSoliISSF_Mac").val(data.descripcionDistrito);
    $("#txtNumZonaSoliISSF_Mac").val(data.zona.numZona);
    $("#txtTipoZonaSoliISSF_Mac").val(data.zona.idTipoZonaT);
    $("#txtDescZonaSoliISSF_Mac").val(data.zona.descripcionZona);
    $("#txtNumViaSoliISSF_Mac").val(data.via.numVia);
    $("#txtTipoViaSoliISSF_Mac").val(data.via.idTipoViaT);
    $("#txtDescViaSoliISSF_Mac").val(data.via.descripcionVia);
    $("#txtMznSoliISSF_Mac").val(data.manzana);
    $("#txtLoteSoliISSF_Mac").val(data.lote == "0" ? "" : data.lote);
    $("#txtNumeroSoliISSF_Mac").val(data.nroMunicipal == "0" ? "" : data.nroMunicipal);
    $("#txtRefDirSoliISSF_Mac").val(data.referencia);
    $("#txtDirSoliISSF_Mac").val(data.direccion);
//    asignarValorAC("#txtIdCategoriaISSF_Mac", "#txtDescCategoriaISSF_Mac", data.idCategoria);
    if (data.idTipoDocumento == "2") {
        $("#txtRazSocialSoliISSF_Mac").val(data.nombre);
        $("#txtEstablecimientoSoliISSF_Mac").val(data.descClienteRucEstablecimiento);
    }
    else {
        $("#txtNombresSoliISSF_Mac").val(data.nombre);
        $("#txtApePatSoliISSF_Mac").val(data.apellidoPaterno);
        $("#txtApeMatSoliISSF_Mac").val(data.apellidoMaterno);
    }
    if (data.idCoaguaDiametro != null)
        asignarValorAC("#txtIdDiametroCoaguaISSF_Mac", "#txtDescDiametroCoaguaISSF_Mac", data.idCoaguaDiametro);
    if (data.idCodesaDiametro != null)
        asignarValorAC("#txtIdDiametroCodesaISSF_Mac", "#txtDescDiametroCodesaISSF_Mac", data.idCodesaDiametro);
    verificarTipoDocCliente(data.idTipoDocumento, "#txtDocSoliISSF_Mac", ".trPersonaSoliISSF_Mac", ".trInstitucionSoliISSF_Mac");
    $(".clDatCliSoliISS").attr("disabled", true);
    $(".clPDDepSoliISSF_Mac").attr("disabled", true);
    $(".clPDSoliISSF_Mac").attr("disabled", true);
    $(".clDocCliSoliISSF_Mac").attr("disabled", true);

    $("#btnBuscarClienteSoliISSF_Mac").button("option", "disabled", true);
    $("#btnAceptarDirSoliISSF_Mac").button("option", "disabled", true);
}

function llenaCamposSoli2ISSF_Mac(data) {
    $("#txtDocSoliISSF_Mac").val(data.tbClientePK.idCliente);
    asignarValorAC("#txtIdTipoDocSoliISSF_Mac", "#txtDescTipoDocSoliISSF_Mac", data.tbClientePK.idTipoDocumentoT);
    $("#txtTelCellSoliISSF_Mac").val(data.telefonoCliente);
    $("#txtTelFijoSoliISSF_Mac").val(data.telefonoCliente);
    if (data.tbClientePK.idTipoDocumentoT == "2") {
        $("#txtRazSocialSoliISSF_Mac").val(data.nombreCliente);
        $("#txtEstablecimientoSoliISSF_Mac").val(data.descEstablecimiento);
        verificarTipoDocCliente(data.tbClientePK.idTipoDocumentoT, "#txtDocSoliISSF_Mac", ".trPersonaSoliISSF_Mac", ".trInstitucionSoliISSF_Mac");
    }
    else {
        $("#txtNombresSoliISSF_Mac").val(data.nombreCliente);
        $("#txtApePatSoliISSF_Mac").val(data.apellidoPaterno);
        $("#txtApeMatSoliISSF_Mac").val(data.apellidoMaterno);
    }

    $("#txtIdProvinciaSoliISSF_Mac").val(data.dt.idProvincia);
    $("#txtDescProvinciaSoliISSF_Mac").val(data.dt.descProvincia);
    $("#txtIdDistritoSoliISSF_Mac").val(data.dt.idDistrito);
    $("#txtDescDistritoSoliISSF_Mac").val(data.dt.descDistrito);
    $("#txtNumZonaSoliISSF_Mac").val(data.dt.numZona);
    $("#txtTipoZonaSoliISSF_Mac").val(data.dt.tipoZona);
    $("#txtDescZonaSoliISSF_Mac").val(data.dt.descZona);
    $("#txtNumViaSoliISSF_Mac").val(data.dt.numVia);
    $("#txtTipoViaSoliISSF_Mac").val(data.dt.tipoVia);
    $("#txtDescViaSoliISSF_Mac").val(data.dt.descVia);
    $("#txtMznSoliISSF_Mac").val(data.dt.manzana);
    $("#txtLoteSoliISSF_Mac").val(data.dt.lote);
    $("#txtNumeroSoliISSF_Mac").val(data.dt.numero);
    $("#txtRefDirSoliISSF_Mac").val(data.dt.referencia);
    $("#txtDirSoliISSF_Mac").val(data.dt.direccionCompleta);

    $(".clPDDepSoliISSF_Mac").attr("disabled", true);
    $(".clPDSoliISSF_Mac").attr("disabled", true);
    $(".clDocCliSoliISSF_Mac").attr("disabled", true);
    $("#btnBuscarClienteSoliISSF_Mac").button("option", "disabled", true);
}

function llenaCamposPred2ISSF_Mac(data) {
    verificarProvinciaDistritoPredioISSF_Mac(data.idProvincia, data.descProvincia, data.idDistrito, data.descDistrito);
    $("#txtIdProvinciaPredISSF_Mac").val(data.idProvincia);
    $("#txtDescProvinciaPredISSF_Mac").val(data.descProvincia);
    $("#txtIdDistritoPredISSF_Mac").val(data.idDistrito);
    $("#txtDescDistritoPredISSF_Mac").val(data.descDistrito);
    $("#txtNumZonaPredISSF_Mac").val(data.numZona);
    $("#txtTipoZonaPredISSF_Mac").val(data.tipoZona);
    $("#txtDescZonaPredISSF_Mac").val(data.descZona);
    $("#txtNumViaPredISSF_Mac").val(data.numVia);
    $("#txtTipoViaPredISSF_Mac").val(data.tipoVia);
    $("#txtDescViaPredISSF_Mac").val(data.descVia);
    $("#txtMznPredISSF_Mac").val(data.manzana);
    $("#txtLotePredISSF_Mac").val(data.lote);
    $("#txtNumeroPredISSF_Mac").val(data.numero);
    $("#txtIdConexionEspecialPredISSF_Mac").val(data.idConexionEspecial);
    $("#txtRefDirPredISSF_Mac").val(data.referencia);
    $("#txtDirPredISSF_Mac").val(data.direccionCompleta);
    $(".clPDDepPredISSF_Mac").attr("disabled", true);
    $("#btnAceptarDirPredISSF_Mac").button("option", "disabled", true);
}

function llenaCamposReprISSF_Mac(data) {
    if (data !== null) {
        $("#txtDocReprISSF_Mac").val(data.codigoCliente);
        asignarValorAC("#txtIdTipoDocReprISSF_Mac", "#txtDescTipoDocReprISSF_Mac", data.idTipoDocumento);
        $("#txtTelCellReprISSF_Mac").val(data.telefono);
        $("#txtTelFijoReprISSF_Mac").val(data.telefono);
        $("#txtIdProvinciaReprISSF_Mac").val(data.idProvincia);
        $("#txtDescProvinciaReprISSF_Mac").val(data.descripcionProvincia);
        $("#txtIdDistritoReprISSF_Mac").val(data.idDistrito);
        $("#txtDescDistritoReprISSF_Mac").val(data.descripcionDistrito);
        $("#txtNumZonaReprISSF_Mac").val(data.zona.numZona);
        $("#txtTipoZonaReprISSF_Mac").val(data.zona.idTipoZonaT);
        $("#txtDescZonaReprISSF_Mac").val(data.zona.descripcionZona);
        $("#txtNumViaReprISSF_Mac").val(data.via.numVia);
        $("#txtTipoViaReprISSF_Mac").val(data.via.idTipoViaT);
        $("#txtDescViaReprISSF_Mac").val(data.via.descripcionVia);
        $("#txtMznReprISSF_Mac").val(data.manzana);
        $("#txtLoteReprISSF_Mac").val(data.lote == "0" ? "" : data.lote);
        $("#txtNumeroReprISSF_Mac").val(data.nroMunicipal == "0" ? "" : data.nroMunicipal);
        $("#txtRefDirReprISSF_Mac").val(data.referencia);
        $("#txtDirReprISSF_Mac").val(data.direccion);
        if (data.idTipoDocumento == "2") {
            $("#txtRazSocialReprISSF_Mac").val(data.nombre);
            verificarTipoDocCliente(data.idTipoDocumento, "#txtDocReprISSF_Mac", ".trPersonaReprISSF_Mac", ".trInstitucionSoliISSF_Mac");
        }
        else {
            $("#txtNombresReprISSF_Mac").val(data.nombre);
            $("#txtApePatReprISSF_Mac").val(data.apellidoPaterno);
            $("#txtApeMatReprISSF_Mac").val(data.apellidoMaterno);
        }
        $(".clPDDepReprISSF_Mac").attr("disabled", true);
        $(".clPDReprISSF_Mac").attr("disabled", true);
        $(".clDocCliReprISSF_Mac ").attr("disabled", true);
        $(".clDatCompReprISS").attr("disabled", true);
        $("#btnBuscarClienteReprISSF_Mac").button("option", "disabled", true);
        $("#btnAceptarDirReprISSF_Mac").button("option", "disabled", true);
    } else {
        $("#divReprISSF_Mac :[type=text], :[type=textarea] ").val("");
        $(".clPDDepReprISSF_Mac").attr("disabled", true);
        $(".clPDReprISSF_Mac").attr("disabled", true);
        $(".clDocCliReprISSF_Mac ").attr("disabled", false);
        $(".clDatCompReprISS").attr("disabled", false);
        $("#btnBuscarClienteReprISSF_Mac").button("option", "disabled", false);
        $("#btnAceptarDirReprISSF_Mac").button("option", "disabled", true);
    }
}

function llenaCamposPredISSF_Mac(data) {
    verificarProvinciaDistritoPredioISSF_Mac(data.idProvincia,data.descripcionProvincia,data.idDistrito,data.descripcionDistrito);
    $("#txtIdProvinciaPredISSF_Mac").val(data.idProvincia);
    $("#txtDescProvinciaPredISSF_Mac").val(data.descripcionProvincia);
    $("#txtIdDistritoPredISSF_Mac").val(data.idDistrito);
    $("#txtDescDistritoPredISSF_Mac").val(data.descripcionDistrito);
    $("#txtNumZonaPredISSF_Mac").val(data.zona.numZona);
    $("#txtTipoZonaPredISSF_Mac").val(data.zona.idTipoZonaT);
    $("#txtDescZonaPredISSF_Mac").val(data.zona.descripcionZona);
    $("#txtNumViaPredISSF_Mac").val(data.via.numVia);
    $("#txtTipoViaPredISSF_Mac").val(data.via.idTipoViaT);
    $("#txtDescViaPredISSF_Mac").val(data.via.descripcionVia);
    $("#txtMznPredISSF_Mac").val(data.manzana);
    $("#txtLotePredISSF_Mac").val(data.lote == "0" ? "" : data.lote);
    $("#txtNumeroPredISSF_Mac").val(data.nroMunicipal == "0" ? "" : data.nroMunicipal);
    $("#txtRefDirPredISSF_Mac").val(data.referencia);
    $("#txtIdConexionEspecialPredISSF_Mac").val(data.idConexionEspecial);
    $("#txtIdServicioSolPredISSF_Mac").val(data.idTipoServicioPredio);
    $("#txtIdSituacionPredISSF_Mac").val(data.idSituacionPredio);
    $("#txtOtherDescripcionPredISSF_Mac").val(data.descOtroSituacionPredio);
//    asignarValorAC("#txtIdServicioSolPredISSF_Mac","#txtDescServicioSolPredISSF_Mac",data.idTipoServicioPredio);
//    asignarValorAC("#txtIdConexionEspecialPredISSF_Mac","#txtDesConexionEspecialPredISSF_Mac",data.idConexionEspecial);
//    asignarValorAC("#txtIdSituacionPredISSF_Mac","#txtDescSituacionPredISSF_Mac",data.idSituacionPredio);
   (data.flagVigenciaConexion)?(mdch("#rdoVigenciaConexionPermanenteISSCT_Mac",true)):mdch("#rdoVigenciaConexionTemporalISSCT_Mac",true);
    if(data.flagVigenciaConexion==false){
        $("#txtMeses").show();
        $("#txtmesesPredISSF_Mac").show();
        $("#txtmesesPredISSF_Mac").val(data.mesesVigenciaConexion);
    }
    if(data.idSituacionPredio==9){
        $("#txtEspeficificar").show();
        $("#txtOtherDescripcionPredISSF_Mac").show();
    }
    $("#txtDirPredISSF_Mac").val(data.direccion);
    if (data.idTipoEdificacion != null) asignarValorAC('#txtIdEdificacionISSF_Mac', '#txtDescEdificacionISSF_Mac', data.idTipoEdificacion, null);
    if (data.predioFormal != null) {
        if (data.predioFormal) {
            $('#rdoPredioFormalISSF_Mac').attr("checked", true);
            $('#rdoPredioFormalISSF_Mac').click();
            data.predioInscritoSunarp ? $('#rdoPredioFormalSiRPISSF_Mac').attr("checked", true) : $('#rdoPredioFormalNoRPISSF_Mac').attr("checked", true);
        } else $('#rdoPredioInformalISSF_Mac').attr("checked", true);
    }
    $(".clPDDepPredISSF_Mac").attr("disabled", true);
    $("#btnAceptarDirPredISSF_Mac").button("option", "disabled", true);
}
function cargarTipoEdificacionPorTipoUsoISSF_Mac(idTipoUso, listaTipoEdificacion) {
    var nuevaListaTipoEdificacion;
    asignarValorAC("#txtIdEdificacionISSF_Mac", "#txtDescEdificacionISSF_Mac", "");
    $("#rdoGranConsumoISSF_Mac").attr("checked", false);
    $("#rdoPropiedadHorizontalISSF_Mac").attr("checked", false);
    switch (idTipoUso) {
        case TIPOUSO.DOMESTICO:
            nuevaListaTipoEdificacion = $.grep(listaTipoEdificacion, function(tipoEdificacion) {
                if (tipoEdificacion.id === TIPOEDIFICACION.LOCAL_UNICO || tipoEdificacion.id === TIPOEDIFICACION.MULTILOCAL || tipoEdificacion.id === TIPOEDIFICACION.UNICA) return false;
                else return true;                
            });
            break;
        case TIPOUSO.COMERCIAL:
        case TIPOUSO.INDUSTRIAL:
        case TIPOUSO.ESTATAL:
        case TIPOUSO.SOCIAL:
            nuevaListaTipoEdificacion = $.grep(listaTipoEdificacion, function(tipoEdificacion) {
                if (tipoEdificacion.id === TIPOEDIFICACION.UNIFAMILIAR || tipoEdificacion.id === TIPOEDIFICACION.MULTIFAMILIAR || tipoEdificacion.id === TIPOEDIFICACION.CONJUNTO_HABITACIONAL || tipoEdificacion.id === TIPOEDIFICACION.UNICA)  return false;
                else return true;
            });
            break;
        case TIPOUSO.TEMPORAL:
        case TIPOUSO.PILETA:
            nuevaListaTipoEdificacion = $.grep(listaTipoEdificacion, function(tipoEdificacion) {
                if (tipoEdificacion.id === TIPOEDIFICACION.UNICA) return true;
                else return false;                
            });
            break;
    }
    cargaDataAutoComp(nuevaListaTipoEdificacion, "#txtIdEdificacionISSF_Mac", "#txtDescEdificacionISSF_Mac", "#rdoPredioInformalISSF_Mac", function(idTipoEdificacion) {
        checkarUnidadGranConsumoISSF_Mac(idTipoEdificacion);
    });
}
function checkarUnidadGranConsumoISSF_Mac(idTipoEdificacion) {
    $("#rdoGranConsumoISSF_Mac").attr("checked", false);
    $("#rdoPropiedadHorizontalISSF_Mac").attr("checked", false);
    if (idTipoEdificacion === TIPOEDIFICACION.MULTIFAMILIAR || idTipoEdificacion === TIPOEDIFICACION.CONJUNTO_HABITACIONAL) {
        $("#rdoGranConsumoISSF_Mac").attr("checked", true);
        $("#rdoPropiedadHorizontalISSF_Mac").attr("checked", true);
        return;
    } else {
        var idTipoUso = $("#txtIdCategoriaISSF_Mac").val();
        if (idTipoUso === TIPOUSO.COMERCIAL || idTipoUso === TIPOUSO.INDUSTRIAL || idTipoUso === TIPOUSO.ESTATAL) {
            $("#rdoGranConsumoISSF_Mac").attr("checked", true);
        }
    }
}

function checkDocumentosAdjuntosISSF_Mac(docAdj) {
    for (var i in docAdj) if (docAdj[i].flagRecibido) $(tablaDA_ISSF_Mac).setSelection(docAdj[i].idDato, true);    
}

function solicitanteEsBeneficiarioDeConexionMasiva(){
    var continuar = solicitaConexionMasiva();
    if(continuar){
        ajaxGeneral("obtenerProyectoConexionesDeBeneficiario.htm", {
            idTipoDocumentoT: $("#txtIdTipoDocSoliISSF_Mac").val(),
            numDocumento: $("#txtDocSoliISSF_Mac").val(),
            idProvincia: $("#txtHIProvinciaISSF_Mac").val(),
            idDistrito: $("#txtHIDistritoISSF_Mac").val()
        },
        function() {
            setMensaje("#mensajeISSF_Mac", "VERIFICANDO SI SOLICITANTE ES BENEFICIARIO DE CONEXION MASIVA...", MSG.INFO);
        },
        function(datare) {
            ejecutarSuccessDefault(datare,
                function(mensaje, datar) {
                    var data = JSON.parse(datar);
                    mostrarProyectosConexionMasivaISSF_Mac(data);
                    setMensaje("#mensajeISSF_Mac", mensaje, MSG.INFO2);
                },
                function(mensaje) {
                    setMensaje("#mensajeISSF_Mac", mensaje, 0);
                },
                function(mensaje) {
                    setMensaje("#mensajeISSF_Mac", mensaje, 0);
                });
        },
        function(a, b, errorThrow) {
            setMensaje("#mensajeISSF_Mac", errorThrow, 0);
        },
        function() {
        }, false);
    }
}

function cargarDatosBeneficiarioPCISSF_Mac(){
    ajaxGeneral("obtenerDatosBeneficiarioProyectoConexiones.htm", {
        numPredio: $("#txtHIdNumPredioISSF_Mac").val()
    },
    function() {
        setMensaje("#mensajeISSF_Mac", "CARGANDO DATOS DEL BENEFICIARIO DE CONEXION MASIVA...", MSG.INFO);
    },
    function(datare) {
        ejecutarSuccessDefault(datare,
            function(mensaje, datar) {
                var data = JSON.parse(datar);
                llenarDatosBeneficiarioConexionMasivaISSF_Mac(data, clienteEncontrado);
                setMensaje("#mensajeISSF_Mac", mensaje, MSG.INFO2);
            },
            function(mensaje) {
                setMensaje("#mensajeISSF_Mac", mensaje, 0);
            },
            function(mensaje) {
                setMensaje("#mensajeISSF_Mac", mensaje, 0);
            });
    },
    function(a, b, errorThrow) {
        setMensaje("#mensajeISSF_Mac", errorThrow, 0);
    },
    function() {
        adcoui("#btnAceptarDPCISSF_Mac", true);
        adcoui("#btnCerrarDPCISSF_Mac", true);
        if($("#dialog-ListaProyectoConexionesISSF_Mac").dialog("isOpen"))$("#dialog-ListaProyectoConexionesISSF_Mac").dialog("close");
    }, false);
}

function llenarDatosBeneficiarioConexionMasivaISSF_Mac(data, clienteEncontrado){
    if(!clienteEncontrado){
        if (data.idTipoDocumentoT === TIPO_DOCUMENTO.RUC) {
            $("#txtRazSocialSoliISSF_Mac").val(data.nombres);
            $("#txtEstablecimientoSoliISSF_Mac").removeAttr("disabled");
            $("#txtEstablecimientoSoliISSF_Mac").removeAttr("readonly");
            saltoSiguiente("#txtEstablecimientoSoliISSF_Mac", "#chkUInidadInmoliariaSoliISSF_Mac");
            $("#txtEstablecimientoSoliISSF_Mac").focus();
        }
        else {
            $("#txtNombresSoliISSF_Mac").val(data.nombres);
            $("#txtApePatSoliISSF_Mac").val(data.apellidoPaterno);
            $("#txtApeMatSoliISSF_Mac").val(data.apellidoMaterno);
            $("#chkUInidadInmoliariaSoliISSF_Mac").focus();
        }
        if ($("#txtIdProvinciaSoliISSF_Mac").val() == $("#txtHIProvinciaISSF_Mac").val() && $("#txtIdDistritoSoliISSF_Mac").val() == $("#txtHIDistritoISSF_Mac").val()) {
            $("#chkMismaProvDistPredISSF_Mac").attr("disabled", false);
        }
    }
    var toDir = data.toDireccion;
    asignarValorACConTipo("#txtNumZonaSoliISSF_Mac", "#txtDescZonaSoliISSF_Mac", "#txtTipoZonaSoliISSF_Mac", toDir.numZona);
    asignarValorACConTipo("#txtNumViaSoliISSF_Mac", "#txtDescViaSoliISSF_Mac", "#txtTipoViaSoliISSF_Mac", toDir.numVia);
    $("#txtMznSoliISSF_Mac").val(toDir.manzana);
    $("#txtLoteSoliISSF_Mac").val(toDir.lote == "0" ? "" : toDir.lote);
    $("#txtNumeroSoliISSF_Mac").val(toDir.numero == "0" ? "" : toDir.numero);
    $("#txtRefDirSoliISSF_Mac").val(toDir.referencia);
    $("#txtDirSoliISSF_Mac").val(toDir.direccionCompleta);
    $("#chkMismaProvDistPredISSF_Mac").click();
    setEDDiamConAD_ISSF_Mac();
}

function crearDialogProyectoConexionesISSF_Mac(){
    crearDialog({
        div: "#dialog-ListaProyectoConexionesISSF_Mac",
        escape: true,
        titulo: "PROYECTOS DE CONEXIONES MASIVAS",
        funcionOpen: null,
        ancho: 650,
        alto: 430,
        mostrarBotonClose: true,
        botones: [{
            id: "btnAceptarDPCISSF_Mac",
            text: "ACEPTAR",
            click: function(){
                    cargarDatosBeneficiarioAPartirProyectoSelISSF_Mac();
            }
        },{
            id: "btnCerrarDPCISSF_Mac",
            text: "CERRAR",
            click: function() {
                $("#dialog-ListaProyectoConexionesISSF_Mac").dialog("close");
            }
        }]
    });
}

function mostrarProyectosConexionMasivaISSF_Mac(data){
    if(data.length > 1){
        setMensaje("#mensajeDialogPCISSF_Mac", "SELECCIONE UN PROYECTO DE CONEXI\xD3N", MSG.INFO);
        setDataProyectoConexionesISSF_Mac(data);
        $("#listProyectoConexionesISSF_Mac").jqGrid('setGridParam', {
            data: data
        });
        $("#listProyectoConexionesISSF_Mac").trigger('reloadGrid');
        $("#dialog-ListaProyectoConexionesISSF_Mac").dialog("open");
    }else{
        $("#txtHIdNumPredioISSF_Mac").val(data[0].numPredio);
        $("#txtHIdTipoServicioPCISSF_Mac").val(data[0].idTipoServicioT);
        cargarAutomaticamenteDatosBeneficiarioISSF_Mac(data[0].numPredio);
    }
}

function cargarAutomaticamenteDatosBeneficiarioISSF_Mac(numPredio){
    $("#txtHIdNumPredioISSF_Mac").val(numPredio);
    cargarDatosBeneficiarioPCISSF_Mac();
}

function crearTablaUniUsoPred() {
    jQuery("#tablaTipoUsoPred").jqGrid({
        datatype: "local",
        height: 'auto',
        width: '650',
        rowNum: 15,
        rowList: [15],
        colNames: ['ID UNIDAD DE USO', 'DESCRIPCI&Oacute;N', 'CANTIDAD', 'ELIMINAR'],
        colModel: [
            { name: 'idTipoUso', index: 'idTipoUso', width: 100, search: false, align: 'center' },
            { name: 'descripcion', index: 'descripcion', width: 250, align: 'left', search: true },
            { name: 'cantidad', index: 'cantidad', width: 200, align: 'center' },
            { name: 'opcion', index: 'opcion', width: 100, align: 'center' }
        ],
        pager: "#ptablaTipoUsoPred",
        viewrecords: true,
        sortname: 'idTipoUso',
        caption: "UNIDADES DE USO"
    });
    //
    //
    //
//$.addBtnImprimir("#tablaNPCU_Seg");
    // $.addFuncBuscar("#tablaNPCU_Seg");
}

function crearTablaProyectoConexionesISSF_Mac(){
    var lastSel;
    $("#listProyectoConexionesISSF_Mac").jqGrid({
        datatype: "local",
        url: 'clientArray',
        cellsubmit: 'clientArray',
        editurl: 'clientArray',
        width: 590,
        height: "200px",
        rowNum: 10,
        rowList: [10, 20],
        colNames: ['id','Id Proyecto', 'Nombre Proyecto', 'Servicio', 'IdServicio', 'numPredio','&iquest;Select?'],
        colModel: [
		{ name: 'id', index: 'id', hidden: true, key: true },
		{ name: 'idCorrProyectoConexiones', index: 'idCorrProyectoConexiones', width: 3, align: 'center', sortable: false },
		{ name: 'nombreProyecto', index: 'nombreProyecto', width: 18, align: 'left', sortable: false },
		{ name: 'descServicio', index: 'descServicio', width: 5, align: 'center', sortable: false },
		{ name: 'idTipoServicioT', index: 'idTipoServicioT', hidden: true },
		{ name: 'numPredio', index: 'numPredio', width: 3, align: 'center' },            
                {
                name: 'seleccionado',
                index: 'seleccionado',
                width: 3,
                align: 'center',
                editable: true,
                sortable: false,
                edittype: "checkbox",
                editoptions: {
                    value: "SI:NO",
                    dataEvents: [
                        {
                            type:'click',
                            fn:function(e) {
                                var proyecto = $("#listProyectoConexionesISSF_Mac").getRowData(lastSel);
                                if($(e.target).is(':checked')){
                                    var msje = verificarSeleccionProyectoConexionISSF_Mac(proyecto);
                                    if(!isNotVacio(msje.error)){
                                        if(isNotVacio(msje.ayuda)){
                                            setMensaje("#mensajeDialogPCISSF_Mac", msje.ayuda, MSG.INFO);
                                        }else if(isNotVacio(msje.exito)){
                                            setMensaje("#mensajeDialogPCISSF_Mac", msje.exito, MSG.INFO2);
                                            adcoui("#btnAceptarDPCISSF_Mac", false);
                                            adcoui("#btnCerrarDPCISSF_Mac", false);
                                            setTimeout(function(){
                                                cargarDatosBeneficiarioPCISSF_Mac();
                                            }, T_NORMAL);
                                        }
                                    }else{
                                        mdch($(e.target), false);
                                        setMensaje("#mensajeDialogPCISSF_Mac", msje.error, MSG.FRACASO);
                                    }
                                }else{
                                    setMensaje("#mensajeDialogPCISSF_Mac", "", MSG.INFO);
                                }
                                $("#listProyectoConexionesISSF_Mac").saveRow(lastSel,true,'clientArray');
                            }
                        },{
                            type:'blur',
                            fn:function(e) {
                                $("#listProyectoConexionesISSF_Mac").saveRow(lastSel,true,'clientArray');
                            }
                        }]
                },
                search: false
            }
        ],
        onSelectRow: function(id) {
            if (id && id !== lastSel) $("#listProyectoConexionesISSF_Mac").saveRow(lastSel, true, 'clientArray');
            $("#listProyectoConexionesISSF_Mac").editRow(id, true);
            lastSel = id;
        },
        viewrecords: true,
        hidegrid: false,
        caption: "Proyectos Conexiones Masivas",
        sortname: 'idCorrProyectoConexiones',
        pager: "#pListProyectoConexionesISSF_Mac",
        loadtext: 'Cargando ... ',
        emptyrecords: 'No hay resultados'
    });
    $.addBtnImprimir("#listProyectoConexionesISSF_Mac");
    $.addFuncBuscar("#listProyectoConexionesISSF_Mac");
    $("#gbox_listProyectoConexionesISSF_Mac").addClass("centro");
}

function setDataProyectoConexionesISSF_Mac(data){
    for(var i in data){
        data[i].seleccionado = 'NO';
        data[i].id = data[i].idCorrProyectoConexiones+''+data[i].numPredio;
    }
}

function verificarSeleccionProyectoConexionISSF_Mac(proyecto){
    var listaProyectos = $("#listProyectoConexionesISSF_Mac").getGridParam('data');
    var mensajes = {};
    var proyectoSeleccionado = obtenerProyectoSeleccionadoISSF_Mac(listaProyectos);
    if(proyectoSeleccionado !== null){
        var servicioFaltante = proyectoSeleccionado.idTipoServicioT === TIPOSERVICIO.AGUA ? TIPOSERVICIO.DESAGUE : TIPOSERVICIO.AGUA;
        if(proyecto.numPredio.toString() !== proyectoSeleccionado.numPredio.toString()){
            mensajes.error = "DEBE SELECCIONAR UN PROYECTO QUE BENEFICIE AL MISMO PREDIO";
        }else if(proyecto.idTipoServicioT.toString() !== servicioFaltante.toString()){
            mensajes.error = "EL PROYECTO SELECCIONADO NO OTORGA EL SERVICIO FALTANTE";
        }else{
            $("#txtHIdNumPredioISSF_Mac").val(proyecto.numPredio);
            $("#txtHIdTipoServicioPCISSF_Mac").val(TIPOSERVICIO.AGUA_DESAGUE);
            mensajes.exito = "ESPERE SE PROCEDER\xC1 A CARGAR LOS DATOS DEL BENEFICIARIO. Cargando...";
        }
    }else if(proyecto.idTipoServicioT.toString() === TIPOSERVICIO.AGUA_DESAGUE){
        $("#txtHIdNumPredioISSF_Mac").val(proyecto.numPredio);
        $("#txtHIdTipoServicioPCISSF_Mac").val(proyecto.idTipoServicioT);
        mensajes.exito = "ESPERE SE PROCEDER\xC1 A CARGAR LOS DATOS DEL BENEFICIARIO. Cargando...";
    }else mensajes.ayuda = "PUEDE SELECCIONAR OTRO PROYECTO QUE OTORGE EL SERVICIO FALTANTE Y QUE BENEFICIE AL MISMO PREDIO";   
    return mensajes;
}

function obtenerProyectoSeleccionadoISSF_Mac(listaProyectos){
    for(var i in listaProyectos) if(listaProyectos[i].seleccionado === 'SI') return listaProyectos[i];            
    return null;
}

function cargarDatosBeneficiarioAPartirProyectoSelISSF_Mac(){
    var listaProyectos = $("#listProyectoConexionesISSF_Mac").getGridParam('data');
    var proyectoSeleccionado = obtenerProyectoSeleccionadoISSF_Mac(listaProyectos);
    if(proyectoSeleccionado !== null){
        $("#txtHIdNumPredioISSF_Mac").val(proyectoSeleccionado.numPredio);
        $("#txtHIdTipoServicioPCISSF_Mac").val(proyectoSeleccionado.idTipoServicioT);
        cargarDatosBeneficiarioPCISSF_Mac();
    }else setMensaje("#mensajeDialogPCISSF_Mac", "DEBE SELECCIONAR AL MENOS UN PROYECTO DE LA LISTA", MSG.FRACASO);
}

function solicitaConexionMasiva(){
    var listaActividades = eval($("#listActividadesISSF_Mac").getGridParam('data'));
    for (var i in listaActividades)
        if ((listaActividades[i].id.toString() === SERVICIOS.DERECHO_INSCRIPCION.toString() || listaActividades[i].id.toString() === SERVICIOS.REAPERTURA_CIERRE_SIMPLE_AGUA_NUEVOS_USUARIOS.toString()) && !esOficioISSF_Mac)
            return true;
    return false;
}

function verificarProvinciaDistritoPredioISSF_Mac(idProvincia, descProvincia, idDistrito, descDistrito) {
    if ($("#txtHIProvinciaISSF_Mac").val() != idProvincia || $("#txtHIDistritoISSF_Mac").val() != idDistrito) {
        var mensaje = "\xA0\xA0\xA0\xA0\xA0\xA0\xA0" + "SE CAMBI\xD3 INGRESO DE SOLICITUD A PROVINCIA " + descProvincia + ", DISTRITO " + descDistrito;
        setMensaje("#lblMensajDistritoISSF_Mac", mensaje, MSG.INFO);
        $("#tituloSolFactISSF_Mac").html("INGRESO DE SOLICITUD DE FACTIBILIDAD PARA " + descProvincia + " - " + descDistrito);
        $("#txtHIProvinciaISSF_Mac").val(idProvincia);
        $("#txtHIDistritoISSF_Mac").val(idDistrito);
        $("#txtHProvinciaISSF_Mac").val(descProvincia);
        $("#txtHDistritoISSF_Mac").val(descDistrito);
    }
}
function agregarUnidadesUsoPred() {
    var idTipoUso = $("#txtIdCategoriaISSF_Mac").val();
    var descripcion = $("#txtDescCategoriaISSF_Mac").val();
    var cantidad = $("#txtCantidadISSF_Mac").val();
    var dataGrid = $("#tablaTipoUsoPred").getGridParam('data');
    if (buscarElementoEnTablaTipoUsoPred(idTipoUso) == -1) {
        var comp = [{
                id: "#txtIdCategoriaISSF_Mac",
                descripcion: "Tipo_de_uso"
            }, {
                id: "#txtCantidadISSF_Mac",
                descripcion: "Cantidad"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSF_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: " + mensaje + "</span>");
        } else {
            var data_de_grid = [];
            for (var i in dataGrid) {
                var obj = new Object();
                obj.idTipoUso = dataGrid[i].idTipoUso;
                obj.descripcion = dataGrid[i].descripcion;
                obj.opcion = dataGrid[i].opcion;
                obj.cantidad = dataGrid[i].cantidad;
                data_de_grid.push(obj);
            }
            var objnew = new Object();
            objnew.idTipoUso = idTipoUso;
            objnew.descripcion = descripcion;
            objnew.opcion = '<input type="button" id="btnEliminarUso" value="QUITAR" onclick="quitarTipoUsoPred(' + idTipoUso + ');" class="btnx120e"/>';
            objnew.cantidad = cantidad;
            data_de_grid.push(objnew);
            arrayTipoUsoPred = data_de_grid.slice(0);

            $("#tablaTipoUsoPred").clearGridData();
            $("#tablaTipoUsoPred").setDataJQrid(data_de_grid);
            $("#tablaTipoUsoPred").trigger('reloadGrid');
            $(".btnx120e").button();
            estilizaBoton(".btnx120e", BTN.ELIMINAR);
            setMensaje("#mensajeISSF_Mac", "SE AGREG&Oacute; EL TIPO DE USO " + descripcion + " A LA LISTA", 1);
            $("#txtIdCategoriaISSF_Mac").val("");
            $("#txtCantidadISSF_Mac").val("");
            $("#txtDescCategoriaISSF_Mac").val("");
        }
    } else setMensaje("#mensajeISSF_Mac", "EL TIPO DE USO " + descripcion + " YA FUE AGREGADO A LA LISTA", 3);    
}

function buscarElementoEnTablaTipoUsoPred(id_elemento) {
    var dataGrid = $("#tablaTipoUsoPred").getGridParam('data');
    var indice = -1;
    for (var i in dataGrid) {
        if (dataGrid[i].idTipoUso == id_elemento) {
            indice = i;
            break;
        }
    }
    return indice;
}
function quitarTipoUsoPred(idTipoUso) {
    arrayTipoUsoPred.splice(buscarElementoEnTablaTipoUsoPred(idTipoUso), 1);
    $("#tablaTipoUsoPred").clearGridData();
    $("#tablaTipoUsoPred").setDataJQrid(arrayTipoUsoPred);
    $("#tablaTipoUsoPred").trigger('reloadGrid');
    $(".btnx120e").button();
    estilizaBoton(".btnx120e", BTN.ELIMINAR);
}

function crearDialogFactura_ISSF() {
    crearDialog({
        div: "#dialog-GuardarPreguntarFacturaISSF_Mac",
        escape: true,
        titulo: "SOLICITUD DE FACTIBILIDAD",
        funcionOpen: null,
        ancho: 480,
        alto: 200,
        contenido: "<center>EL SOLICITANTE ES PERSONA JUR&Iacute;DICA, </BR> &#191; DESEA GUARDAR LA SOLICITUD DE SERVICIO DE FACTIBILIDAD? &#191; QU\xC9 DOCUMENTO DESEA EMITIR: RECIBO COLATERAL O SOLICITAR FACTURA ELECTR&Oacute;NICA?</BR></BR><label id='lblMensajePreguntaFacturaISSF'></label></center>",
        botones: [
            {
                text: "SI, RECIBO COLATERAL",
                click: function () {
                    guardarSolicitudServicioISSF_Mac(true, false);
                }
            },
            {
                text: "SI, SOLICITAR FACTURA ELECTRONICA",
                click: function () {
                    guardarSolicitudServicioISSF_Mac(true, true);
                }
            }, {
                text: "NO, CANCELAR",
                click: function () {
                    $("#dialog-GuardarPreguntarFacturaISSF_Mac").dialog('close');
                }
            }
        ],
        funcionClose: function() {
            adBotonesDialogPreguntarFacturaISSF(true);
        }
    });
}


function adBotonesDialogPreguntarFacturaISSF(modo) {
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSF_Mac",
        buttonText: "SI, RECIBO COLATERAL",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSF_Mac",
        buttonText: "SI, SOLICITAR FACTURA ELECTRONICA",
        habilitado: modo
    });
    adButtonDialog({
        dialog: "#dialog-GuardarPreguntarFacturaISSF_Mac",
        buttonText: "NO, CANCELAR",
        habilitado: modo
    });
}
