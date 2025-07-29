/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

var tablaRecibosRRDP_Mac = "#listaRecibosRRDP_Mac";
var tablaPruebasRRDP_Mac = "#listaPruebasRRDP_Mac";
//var listaTipoReclamoParticularComercialRF=[];
//var listaTipoReclamoParticularComercialNRF=[];
var flagIdTipoProblemaReclamoCargadoCorrectamente;
var datosProblemaRRDP;
var flagSeEncontroSuministro=false;

function inicializar_mac_registrarReclamoDesdeProblema(listas){
    crearComponentesRRDP_Mac(listas);
    asignarEventosRRDP_Mac();
    iniciarFormularioRRDP_Mac();    
}
function crearComponentesRRDP_Mac(listas){
    //listasTipoReclamoComercialRF=listas.tipoReclamoComercialRF;
    //listasTipoReclamoComercialNRF=listas.tipoReclamoComercialNRF;
   
    $("#btnBuscarProblemaRRDP_Mac").button();
    $("#btnRecargarRRDP_Mac").button();
    $("#btnRegistrarRRDP_Mac").button();
    $("#btnDescargarRRDP_Mac").button();
    $("#btnAceptarDirRRDPDOPR_Mac").button();
    $("#btnAgregarRRDP_Mac").button();
    $("#btnBuscarClienteSoliRRDPS_Mac").button();
    $("#btnBuscarSuministroRRDPS_Mac").button();
    
    estilizaBoton("#btnBuscarProblemaRRDP_Mac", BTN.BUSCAR);
    estilizaBoton("#btnRecargarRRDP_Mac", BTN.ACTUALIZAR_RECARGAR);
    estilizaBoton("#btnRegistrarRRDP_Mac", BTN.GUARDAR);
    estilizaBoton("#btnDescargarRRDP_Mac", BTN.DESCARGAR_ARCHIVO);
    estilizaBoton("#btnAceptarDirRRDPDOPR_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAgregarRRDP_Mac", BTN.AGREGAR);
    estilizaBoton("#btnBuscarClienteSoliRRDPS_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarSuministroRRDPS_Mac", BTN.BUSCAR); 
    
    saltoSiguiente("#txtNombresSoliRRDPS_Mac", "#txtApePatSoliRRDPS_Mac");
    saltoSiguiente("#txtApePatSoliRRDPS_Mac", "#txtApeMatSoliRRDPS_Mac");
    saltoSiguiente("#txtApeMatSoliRRDPS_Mac", "#txtTelCellSoliRRDPS_Mac");
    saltoSiguiente("#txtTelCellSoliRRDPS_Mac", "#txtTelFijoSoliRRDPS_Mac");
    saltoSiguiente("#txtTelFijoSoliRRDPS_Mac", "#txtEmailRRDPS_Mac");
    saltoSiguiente("#txtEmailRRDPS_Mac", "#tPredioSuministroRRDP_Mac",null,null,function(){
        if(!valida_email($("#txtEmailRRDPS_Mac").val())){
            $("#lblMsjeEmailRRDPS_Mac").html("EMAIL NO V&Aacute;LIDO");
            $("#txtEmailRRDPS_Mac").focus();
            return;            
        }else{
            $("#lblMsjeEmailRRDPS_Mac").html("");
        } 
    });
    saltoSiguiente("#txtRazSocialSoliRRDPS_Mac", "#txtTelCellSoliRRDPS_Mac");
    
    saltoSiguiente("#txtNumInsRRDPS_Mac", "#btnBuscarSuministroRRDPS_Mac");
    saltoSiguiente("#txtPruebaRRDP_Mac", "#btnAgregarRRDP_Mac");
    saltoSiguiente("#txtIdTipoSolicitanteRRDPS_Mac", "#txtIdTipoDocSoliRRDPS_Mac");
    limitarCajaTexto("#txtFundamentoReclamo_RRDPI_Mac", 1024);
    
    crearDialogMensajeConfirmacion("#dialog-registrarRRDP_Mac", null,function(){
        registrarReclamoRRDP_Mac();
        $("#dialog-registrarRRDP_Mac").dialog("close");
    },null,"&#191; SEGURO QUE DESEA REGISTRAR EL RECLAMO?");
        
    cargaDatosCliente([listas.listaTipoDocSolicitante[0]], "#txtIdTipoDocSoliRRDPS_Mac","#txtDescTipoDocSoliRRDPS_Mac","#txtDocSoliRRDPS_Mac","#btnBuscarClienteSoliRRDPS_Mac","#mensajeRRDP_Mac",".clDocCliSoliISS_RRDPS_Mac",".clDatCliSoliISS_RRDPS_Mac",
        function(){
        }, 
        function(cliente,tipoDoc){
            //console.log("cliente: " + cliente.toSource());
            $("#txtNombresSoliRRDPS_Mac").val(cliente.nombreCliente);
            $("#txtApePatSoliRRDPS_Mac").val(cliente.apellidoPaterno);
            $("#txtApeMatSoliRRDPS_Mac").val(cliente.apellidoMaterno);
            $("#txtRazSocialSoliRRDPS_Mac").val(cliente.nombreCliente);
            $("#txtTelCellSoliRRDPS_Mac").val(cliente.telefonoCliente);
            $("#txtTelFijoSoliRRDPS_Mac").val(cliente.telefonoCliente);
            $("#txtEmailRRDPS_Mac").val(cliente.emailCliente);
        },            
        function(tipoDoc){
            var estado = tipoDoc === TIPO_DOCUMENTO.RUC;
            $("#txtNombresSoliRRDPS_Mac").attr("disabled",estado);
            $("#txtApePatSoliRRDPS_Mac").attr("disabled",estado);
            $("#txtApeMatSoliRRDPS_Mac").attr("disabled",estado);
            $("#txtRazSocialSoliRRDPS_Mac").attr("disabled",!estado);
            if(estado) $("#txtRazSocialSoliRRDPS_Mac").focus();
            else $("#txtNombresSoliRRDPS_Mac").focus();
            
        },".trPersonaSoliRRDPS_Mac",".trInstitucionSoliRRDPS_Mac");
    
    $("#tabsRRDP_Mac").tabs('select',0);
    $('#tabsRRDP_Mac').tabs({disabled: [1,2,3,4,5,6]});
    cargaDataAutoComp(listas.listaTipoProblema, "#txtIdTipoProblema_RRDPI_Mac", "#txtDesTipoProblema_RRDPI_Mac", "#txtFundamentoReclamo_RRDPI_Mac", 
        function(idTipoProblema) {
            getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA, idTipoProblema, "#txtIdProblema_RRDPI_Mac", "#txtDesProblema_RRDPI_Mac", "#txtIdModAtencion_RRDPI_Mac",null);
        }, 1, '9010'
    );
    cargaDataAutoComp(listas.listaTipoFrecuenciaServicio, "#txtIdFrecuenciaServicio_RRDPDA", "#txtDesFrecuenciaServicio_RRDPDA", "#txtIdContinuidadServicio_RRDPDA", null, 1, '8060');
    cargaDataAutoComp(listas.listaTipoContinuidadServicio, "#txtIdContinuidadServicio_RRDPDA", "#txtDesContinuidadServicio_RRDPDA", "#btnRegistrarRRDP_Mac", null, 1, '8061');    
    cargaDataAutoComp(listas.listaTipoSolicitanteReclamo, "#txtIdTipoSolicitanteRRDPS_Mac", "#txtDescTipoSolicitanteRRDPD_Mac", "#txtIdTipoSolicitanteRRDPS_Mac", null, 
        function(){
            /*
            function(){
            
            if($("#txtIdTipoSolicitanteRRDPS_Mac").val()!== TIPO_SOLICITANTE_RECLAMO.TITULAR_CONEXION){
                $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", false);
                $(".clDatCliSoliISS_RRDPS_Mac").attr("disabled", false);
                $(".clDocCliSoliISS_RRDPS_Mac").val("");
                $(".clDatCliSoliISS_RRDPS_Mac").val("");
                $("#txtIdTipoDocSoliRRDPS_Mac").focus();
                adcoui("#btnBuscarClienteSoliRRDPS_Mac", true);
            }else{
                $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", true);
                $(".clDatCliSoliISS_RRDPS_Mac").attr("disabled", true);
                adcoui("#btnBuscarClienteSoliRRDPS_Mac", false);
                asignarValorAC("#txtIdTipoDocSoliRRDPS_Mac", "#txtDescTipoDocSoliRRDPS_Mac", TIPO_DOCUMENTO.DNI);
                if(datosProblemaRRDP != null){
                    $("#txtDocSoliRRDPS_Mac").val(datosProblemaRRDP.dniSolicitante);
                    $("#txtNombresSoliRRDPS_Mac").val(datosProblemaRRDP.nombresSolicitante);
                    $("#txtApePatSoliRRDPS_Mac").val(datosProblemaRRDP.apellidoPaterno);
                    $("#txtApeMatSoliRRDPS_Mac").val(datosProblemaRRDP.apellidoMaterno);
                    $("#txtRazSocialSoliRRDPS_Mac").val(datosProblemaRRDP.razonSocial);
                    $("#txtTelCellSoliRRDPS_Mac").val(datosProblemaRRDP.telefonoSolicitante);
                    $("#txtTelFijoSoliRRDPS_Mac").val(datosProblemaRRDP.telefonoSolicitante);
                    $("#txtEmailRRDPS_Mac").val(datosProblemaRRDP.emailSolicitante);                      
                }
            }
       }
             
             */
        },
    1, '8057');
    crearTablaRecibosRRDP_Mac();
    crearTablaPruebasRRDP_Mac();        
}
function asignarEventosRRDP_Mac(){    
    saltoSiguiente("#txtNumProblemaRRDP_Mac", "#btnBuscarProblemaRRDP_Mac", 'num');
    $("#btnBuscarProblemaRRDP_Mac").click(function(){
        buscarProblemaRRDP_Mac();
    });
    $("#btnRecargarRRDP_Mac").click(function(){
        cargaDinamicoComercial($("#idFlujoRRDP_Mac").val(),"recargar","#divPadreRRDP_Mac");
    });
    $("#btnRegistrarRRDP_Mac").click(function(){
        verificarDatosRRDP_Mac();
    });
    
    $("#chkMismaProvDistRRDPDOPR_Mac").change(function(){        
        evaluarCambioChkPDPredRRDPDOPR_Mac();
    });    
    $("#btnAceptarDirRRDPDOPR_Mac").click(function(){
        var comp = [{
            id:"#txtNumZonaRRDPDOPR_Mac",
            descripcion:"ZONA"
        },{
            id:"#txtNumViaRRDPDOPR_Mac",
            descripcion:"V&Iacute;A"
        }];
        var mensaje = evaluarCamposVacios(comp);
        if($.trim(mensaje).length!=0){
            $("#mensajeRRDP_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: "+mensaje+"</span>");
        }
        else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaRRDPDOPR_Mac").val(), $("#txtDescZonaRRDPDOPR_Mac").val(), $("#txtTipoViaRRDPDOPR_Mac").val(),
                $("#txtDescViaRRDPDOPR_Mac").val(),$("#txtMznRRDPDOPR_Mac").val(), $("#txtLoteRRDPDOPR_Mac").val(), $("#txtNumeroRRDPDOPR_Mac").val());
            if(rptaDir.error!=null){
                $("#mensajeRRDP_Mac").html("<span class='lbFracaso'>PREDIO:  "+rptaDir.error+"</span>");
                $("#txtDirRRDPDOPR_Mac").val("");
            }else{
                if(rptaDir.dir!=null){
                    $("#mensajeRRDP_Mac").html("");
                    $("#txtDirRRDPDOPR_Mac").val(rptaDir.dir);
                }                
            }
        }       
    });
    $("#btnAgregarRRDP_Mac").click(function(){
        agregarPruebaRRDP_Mac();
    });
    $("#btnBuscarSuministroRRDPS_Mac").click(function(){
        if(flagSeEncontroSuministro){
            $("#txtNumInsRRDPS_Mac").attr("readonly",false);
            $("#txtNumInsRRDPS_Mac").focus();
            $("#btnBuscarSuministroRRDPS_Mac").attr("value", "Verificar");
            flagSeEncontroSuministro=false;
        }
        else verificarNumSuministroRRDP_Mac();        
    });
     $("#btnDescargarRRDP_Mac").click(function(){
        var numReclamo = $("#txtHHNumReclamoRRDP_Mac").val();         
        //Desde la impresion de reporte se consultara los parametros
        //var flagRequiereInspeccion=$("#txtHHFlagRequiereInspeccion").val();
        //(var flagReclamoRelativoFacturacion = getReclamoRelativoFacturacionRRDP_Mac();
        $.download('GenerarRepMacReclamo.htm','filename=reporte&format=pdf&idCorrReclamo=' + numReclamo,"btnDescargarRRDP_Mac","mensajeRRDP_Mac", "GENERANDO REPORTE RECLAMO",
            "REPORTE GENERADO CORRECTAMENTE","OCURRI&Oacute; UN ERROR AL GENERAR REPORTE");        
    });
    
    cargaDataListAuto(getListaManzanasMunicipalesRRDP_Mac(),"#datalistManzanasMuniRRDP_Mac","#txtMznRRDPDOPR_Mac","#txtLoteRRDPDOPR_Mac","8054",function(){
        verificarCambiosAC("#txtMznRRDPDOPR_Mac", ["#txtDirRRDPDOPR_Mac"]);
    });
    
    buscaEscogeDocumento({
        input:"#txtNumProblemaRRDP_Mac",
        btn:"#btnBuscarProblemaRRDP_Mac",
        tipo:TIPO_DOC_BED.PROBLEMA
    });
    
    buscaEscogeSuministro({
        input:"#txtNumInsRRDPS_Mac",
        btn:"#btnBuscarSuministroRRDPS_Mac"
    });
}
function iniciarFormularioRRDP_Mac(){    
    adcoui("#btnBuscarProblemaRRDP_Mac", true);
    adcoui("#btnRegistrarRRDP_Mac", false);
    adcoui("#btnDescargarRRDP_Mac", false);
    adcoui("#btnBuscarClienteSoliRRDPS_Mac", false);
    adcoui("#btnBuscarSuministroRRDPS_Mac",false);
    limpiarFormularioRRDP_Mac();
    setMensaje("#mensajeRRDP_Mac", "INGRESE NUMERO DE PROBLEMA", 1);
    gotoHead();    
    $("#txtNumProblemaRRDP_Mac").focus();        
}   
function buscarProblemaRRDP_Mac(){
    var numProblema=$.trim($('#txtNumProblemaRRDP_Mac').val());
    var solonum=/[^0-9]/;
    if($.trim(numProblema) =='' || numProblema.match(solonum) || $.trim(numProblema) =='-1'){
        $("#txtNumProblemaRRDP_Mac").focus();
        return;
    }
    limpiarDatosRRDP_Mac();
    iniciarFormularioRRDP_Mac();
    
    var dataPost = {
        numProblema : numProblema
    };
    var exito = false;
    ajaxGeneral("buscarDatosProblemaParaRegistrarReclamo.htm", dataPost, function(){                
        $("#txtHHNumProblemaRRDP_Mac").val("");
        adcoui("#btnBuscarProblemaRRDP_Mac", false);
        setMensaje("#mensajeRRDP_Mac", "BUSCANDO PROBLEMA...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            exito = true;
            var dataProblema = JSON.parse(data);
            var suministroHeader = dataProblema.suministroHeader;
            var problema =dataProblema.problema;
            var predioSuministro=dataProblema.predioSuministro;
            var recibos=dataProblema.listaReciboFacturacion;
            var categorias = dataProblema.listaCategorias;
            var categoriaSuministro = getCategoriasFromListTO(categorias);
            llenarIdProvinciaDistritoRRDP_Mac(predioSuministro, problema);
            llenarCabeceraReclamoRRDP_Mac(suministroHeader, problema);
            llenarFichaReclamoRRDP_Mac(problema);            
            llenarFichaSolicitanteRRDP_Mac(problema, suministroHeader);
            llenarFichaPredioSuministroRRDP_Mac(predioSuministro);
            llenarFichaDomicilioProcesalRRDP_Mac(predioSuministro);            
            //llenarFichaPruebasRRDP_Mac(suministroHeader); no hay nada que llenar
            llenarFichaRecibosRRDP_Mac(recibos);
            $("#txtHHIdDocumentoTitularSumiRRDP_Mac").val((suministroHeader !== null)? suministroHeader.dni_cliente: problema.dniSolicitante);
            $("#txtHHFlagRequiereInspeccion").val(problema.flagRequiereInspeccion);
            $("#txtDescCategoriaRRDP_Mac").html(categoriaSuministro);
            $(".infoReclamo_RRDPI_Mac").attr("disabled", false);
            $('#tabsRRDP_Mac').tabs({
                disabled: false
            });
            console.log("flagIdTipoProblemaReclamoCargadoCorrectamente3: " + flagIdTipoProblemaReclamoCargadoCorrectamente);
            console.log("mensaje: " + mensaje);
            if(flagIdTipoProblemaReclamoCargadoCorrectamente == true) {
                setMensaje("#mensajeRRDP_Mac", mensaje , 2);
                adcoui("#btnRegistrarRRDP_Mac", true);
                $("#txtFundamentoReclamo_RRDPI_Mac").focus();
            }else $("#txtNumProblemaRRDP_Mac").focus();
            
        }, function(mensaje){
            setMensaje("#mensajeRRDP_Mac", mensaje, 3);
        }, function(mensaje){
            setMensaje("#mensajeRRDP_Mac", mensaje, 4);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#mensajeRRDP_Mac", errorThrow, 4);
    }, function(){
        adcoui("#btnBuscarProblemaRRDP_Mac",true);
    });
}
function llenarCabeceraReclamoRRDP_Mac(suministroHeader, problema){
    $("#txtHProvinciaDistritoRRDP_Mac").html(problema.descripcionProvincia + " - " + problema.descripcionDistrito);    
    if(suministroHeader !== null){
        $("txtHHFlagTieneSuministro").val(true);
        $("#txtHNumInscripcionRRDP_Mac").html(suministroHeader.numInscripcion);
        $("#txtHDescTiposervicioRRDP_Mac").html(suministroHeader.descTipoServicio);
        $("#txtHDescTipoSolicitanteRRDP_Mac").html((suministroHeader.dni_cliente === problema.dniSolicitante)?"TITULAR":"NO TITULAR");
        $("#txtHNombreRRDP_Mac").html(suministroHeader.nombreCliente);
        $("#txtHCodCatRRDP_Mac").html(suministroHeader.codCatastral);
        $("#txtHDirRRDP_Mac").html(suministroHeader.direccionPredio);
        $("#chkMismaProvDistRRDPDOPR_Mac").attr("disabled", false);        
    }else{
        $("txtHHFlagTieneSuministro").val(false);
        $("#txtHNumInscripcionRRDP_Mac").html("");
        $("#txtHDescTipoSolicitanteRRDP_Mac").html("SIN TITULAR");
        $("#chkMismaProvDistRRDPDOPR_Mac").attr("disabled", true);        
    }        
}
function llenarFichaReclamoRRDP_Mac(problema){
    //idTipoReclamoT 1) Comercial NRF 2) Comercial RF 3) Operacional 4) General
    $("#txtHHNumProblemaRRDP_Mac").val(problema.idCorrTbProblemas);    
    asignarValorAC("#txtIdTipoProblema_RRDPI_Mac", "#txtDesTipoProblema_RRDPI_Mac", problema.idTipoProblemaT);
    getListaReclamoProblemaPorTipo(RECLAMO_PROBLEMA.PROBLEMA, problema.idTipoProblemaT, "#txtIdProblema_RRDPI_Mac", "#txtDesProblema_RRDPI_Mac", "#txtIdModAtencion_RRDPI_Mac", null);
    asignarValorAC("#txtIdProblema_RRDPI_Mac", "#txtDesProblema_RRDPI_Mac", problema.idCorrTipoReclamoProblema);
    //DEspues de llenar el problema verificar si esta dentro de la nueva clasificacion
    if($("#txtIdProblema_RRDPI_Mac").val()==""){
        $("#btnRegistrarRRDP_Mac").button("option", "disabled", true);
        setMensaje("#mensajeRRDP_Mac", "NO EXISTE ID PROBLEMA "+ problema.idCorrTipoReclamoProblema +" PARA EL TIPO "+ problema.idTipoProblemaT, 3);
        flagIdTipoProblemaReclamoCargadoCorrectamente = false;        
    }else{
        $("#btnRegistrarRRDP_Mac").button("option", "disabled", false);
        setMensaje("#mensajeRRDP_Mac", "", 3);
        flagIdTipoProblemaReclamoCargadoCorrectamente = true;        
    }    
    $("#lblPlazoAtencion_RRDPI_Mac").html(problema.plazoAtencionComoProblema +" " + problema.descTipoDiasTProblema);
    $("#lblCaracteristica_RRDPI_Mac").html(problema.flagRequiereInspeccion===true?"GENERAR&Aacute; INSPECCI&Oacute;N":"");    
    //$("#lblCaracteristica_RRDPI_Mac").html(problema.flagRequiereInspeccion===true?"GENERAR&Aacute; INSPECCI&Oacute;N":"");    
    mostrarFlagRequiereInspeccionRRDP_Mac(problema.flagRequiereInspeccion);
    $("#txtIdModAtencion_RRDPI_Mac").val(problema.idModalidadProblemaReclamoT);
    $("#txtDesModAtencion_RRDPI_Mac").val(problema.descripcionModalidadProblemaReclamo);
    $("#txtFundamentoReclamo_RRDPI_Mac").val(problema.descripcionProblema);    
    if(problema.idCorrTipoReclamoProblema == ID_TIPO_RECLAMO_PROBLEMA.CONSUMO_MEDIDO || problema.idSubtipoFacturacion === ID_SUBTIPO_FACTURACION.CONSUMO_MEDIDO){
        $(".css_contrastacion_RRDP_Mac").show();        
    }else{
        $("#chkSolicitaContrastacion_RRDPI_Mac").attr("checked", false);
        $(".css_contrastacion_RRDP_Mac").hide();
    }
    if($("#txtIdTipoProblema_RRDPI_Mac").val()=="1"){
        $("#listaRecibos_RRDP_Mac").hide();
    }else{
        $("#listaRecibos_RRDP_Mac").show();
    }

}

function mostrarFlagRequiereInspeccionRRDP_Mac(flagRequiereInspeccion) {
    $("#lblInspeccion_RRDPI_Mac").html("");
    if (flagRequiereInspeccion === null) {
        $("#lblInspeccion_RRDPI_Mac").html("OPCIONAL");
        $("#chkSolicitaInspeccion_RRDPI_Mac").attr("checked", false);
        $(".css_inspeccion_RRDP_Mac").show();
    } else {        
        if (flagRequiereInspeccion) {
            $("#lblInspeccion_RRDPI_Mac").html("S&Iacute");
            $("#chkSolicitaInspeccion_RRDPI_Mac").attr("checked", true);
        }
        else {
            $("#lblInspeccion_RRDPI_Mac").html("NO");
            $("#chkSolicitaInspeccion_RRDPI_Mac").attr("checked", false);            
        }
        $(".css_inspeccion_RRDP_Mac").hide();
    }
}

function llenarFichaSolicitanteRRDP_Mac(problema, suministroHeader){    
    var dniCliente="";
    $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", true);
    $(".clDatCliSoliISS_RRDPS_Mac").attr("disabled", true);
    $("#txtNumInsRRDPS_Mac").attr("disabled", true);
    $("#txtIdTipoSolicitanteRRDPS_Mac").attr("disabled", true);
    datosProblemaRRDP = problema;
    
    if(suministroHeader === null){
        $("#txtNumInsRRDPS_Mac").val("");
        $("#txtNumInsRRDPS_Mac").attr("readonly", false);
        $("#txtNumInsRRDPS_Mac").focus();
        adcoui("#btnBuscarSuministroRRDPS_Mac",true);
        //cargaDataAutoCompTipoSolicitante(listasTipoSolicitanteReclamo);
    }else{
        dniCliente = suministroHeader.dni_cliente;
        $("#txtNumInsRRDPS_Mac").val(suministroHeader.numInscripcion);
        $("#txtNumInsRRDPS_Mac").attr("readonly", true);
        $("#txtIdTipoSolicitanteRRDPS_Mac").focus();
        adcoui("#btnBuscarSuministroRRDPS_Mac",false);
        //cargaDataAutoCompTipoSolicitante(listasTipoSolicitanteReclamo);
    }
    $("#txtDocSoliRRDPS_Mac").val(problema.dniSolicitante);   
    if($.trim(problema.razonSocial).length !== 0){
        $(".trInstitucionSoliRRDPS_Mac").show();
        $("#txtRazSocialSoliRRDPS_Mac").val(problema.razonSocial);        
    }
    //verificarTipoDocCliente(TIPO_DOCUMENTO.DNI, "#txtDocSoliRRDPS_Mac",".trPersonaSoliRRDPS_Mac",".trInstitucionSoliRRDPS_Mac");    
    //asignarValorAC("#txtIdTipoSolicitanteRRDPS_Mac", "#txtDescTipoSolicitanteRRDPD_Mac", (dniCliente == problema.dniSolicitante) ? TIPO_SOLICITANTE_RECLAMO.TITULAR_CONEXION: "");
    //asignarValorAC("#txtIdTipoDocSoliRRDPS_Mac", "#txtDescTipoDocSoliRRDPS_Mac", TIPO_DOCUMENTO.DNI);
    asignarValorAC("#txtIdTipoSolicitanteRRDPS_Mac", "#txtDescTipoSolicitanteRRDPD_Mac", problema.idTipoSolicitanteProblemaT);
    asignarValorAC("#txtIdTipoDocSoliRRDPS_Mac", "#txtDescTipoDocSoliRRDPS_Mac", problema.idTipoDocumentoT);    
    $("#txtNombresSoliRRDPS_Mac").val(problema.nombresSolicitante);
    $("#txtApePatSoliRRDPS_Mac").val(problema.apellidoPaterno);
    $("#txtApeMatSoliRRDPS_Mac").val(problema.apellidoMaterno);
    $("#txtRazSocialSoliRRDPS_Mac").val(problema.razonSocial);
    $("#txtTelCellSoliRRDPS_Mac").val(problema.telefonoSolicitante);
    $("#txtTelFijoSoliRRDPS_Mac").val(problema.telefonoSolicitante);
    $("#txtEmailRRDPS_Mac").val(problema.emailSolicitante);
}
/*
function llenarDatosSolicitanteRRDP_Mac(solicitante){
    $("#txtNombresSoliRRDPS_Mac").val(solicitante.nombresSolicitante);
    $("#txtApePatSoliRRDPS_Mac").val(solicitante.apellidoPaterno);
    $("#txtApeMatSoliRRDPS_Mac").val(solicitante.apellidoMaterno);
    $("#txtRazSocialSoliRRDPS_Mac").val(solicitante.razonSocial);
    $("#txtTelCellSoliRRDPS_Mac").val(solicitante.telefonoSolicitante);
    $("#txtTelFijoSoliRRDPS_Mac").val(solicitante.telefonoSolicitante);
    $("#txtEmailRRDPS_Mac").val(solicitante.emailSolicitante);
}
*/
function llenarFichaPredioSuministroRRDP_Mac(predioSuministro){
    if(predioSuministro !== null){
        $("#txtIdProvinciaRRDPDP_Mac").val(predioSuministro.idProvincia);
        $("#txtDescProvinciaRRDPDP_Mac").val(predioSuministro.descripcionProvincia);
        $("#txtIdDistritoRRDPDP_Mac").val(predioSuministro.idDistrito);
        $("#txtDescDistritoRRDPDP_Mac").val(predioSuministro.descripcionDistrito);
        $("#txtMznRRDPDP_Mac").val(predioSuministro.manzana);
        $("#txtLoteRRDPDP_Mac").val(predioSuministro.loteD);
        $("#txtNumZonaRRDPDP_Mac").val(predioSuministro.numZona);
        $("#txtTipoZonaRRDPDP_Mac").val(predioSuministro.idTipoZonaT);
        $("#txtDescZonaRRDPDP_Mac").val(predioSuministro.descripcionZona);
        $("#txtNumeroRRDPDP_Mac").val(predioSuministro.numeroMunicipal === 0?"":predioSuministro.numeroMunicipal);
        $("#txtNumViaRRDPDP_Mac").val(predioSuministro.numVia);
        $("#txtTipoViaRRDPDP_Mac").val(predioSuministro.idTipoViaT);
        $("#txtDescViaRRDPDP_Mac").val(predioSuministro.descripcionVia);
        $("#txtDirRRDPDP_Mac").val(predioSuministro.direccion);
    }
}    
function llenarFichaDomicilioProcesalRRDP_Mac(predioSuministro){
    //Domicilio Procesal
    if(predioSuministro !== null){
        $("#txtIdProvinciaRRDPDOPR_Mac").val(predioSuministro.idProvincia);
        $("#txtDescProvinciaRRDPDOPR_Mac").val(predioSuministro.descripcionProvincia);
        $("#txtIdDistritoRRDPDOPR_Mac").val(predioSuministro.idDistrito);
        $("#txtDescDistritoRRDPDOPR_Mac").val(predioSuministro.descripcionDistrito);        
        obtenerZonas(predioSuministro.idProvincia, predioSuministro.idDistrito,"#txtNumZonaRRDPDOPR_Mac" ,"#txtTipoZonaRRDPDOPR_Mac", "#txtDescZonaRRDPDOPR_Mac", "#txtNumViaRRDPDOPR_Mac");
        obtenerVias(predioSuministro.idProvincia, predioSuministro.idDistrito,"#txtNumViaRRDPDOPR_Mac", "#txtTipoViaRRDPDOPR_Mac" ,"#txtDescViaRRDPDOPR_Mac", "#txtMznRRDPDOPR_Mac");
    }    
}

function llenarIdProvinciaDistritoRRDP_Mac(predioSuministro, problema){
    if(predioSuministro === null)
        if(problema !== null){
            $("#txtHHIdProvincia").val(problema.idProvincia);
            $("#txtHHIdDistrito").val(problema.idDistrito);      
            $("#txtIdProvinciaRRDPDOPR_Mac").val(problema.idProvincia);
            $("#txtDescProvinciaRRDPDOPR_Mac").val(problema.descripcionProvincia);
            $("#txtIdDistritoRRDPDOPR_Mac").val(problema.idDistrito);
            $("#txtDescDistritoRRDPDOPR_Mac").val(problema.descripcionDistrito);
            obtenerZonas(problema.idProvincia, problema.idDistrito,"#txtNumZonaRRDPDOPR_Mac" ,"#txtTipoZonaRRDPDOPR_Mac", "#txtDescZonaRRDPDOPR_Mac", "#txtNumViaRRDPDOPR_Mac");
            obtenerVias(problema.idProvincia, problema.idDistrito,"#txtNumViaRRDPDOPR_Mac", "#txtTipoViaRRDPDOPR_Mac" ,"#txtDescViaRRDPDOPR_Mac", "#txtMznRRDPDOPR_Mac");
        }
}

function llenarFichaPruebasRRDP_Mac(suministroHeader){
    
}
function llenarFichaRecibosRRDP_Mac(recibos){   
    for(var i in recibos){     
        if(recibos[i].reciboPreferencia=="1"){//rf
            recibos[i].id = recibos[i].idCorrRecFac;
            recibos[i].montoTotal = Number(recibos[i].montoTotal).toFixed(2);
            recibos[i].montoPendiente = Number(recibos[i].montoPendiente).toFixed(2);
            recibos[i].reciboFact = recibos[i].codigoRecibo;
            recibos[i].reciboNota = "";
        }else if(recibos[i].reciboPreferencia=="3"){ //nota
            recibos[i].id = recibos[i].idCorrNota;
            recibos[i].montoTotal = Number(recibos[i].montoTotalNota).toFixed(2);
            recibos[i].montoPendiente = Number(recibos[i].montoPendienteNota).toFixed(2);
            recibos[i].reciboFact = recibos[i].codigoRecibo;
            recibos[i].reciboNota = recibos[i].codigoNota;
        }        
        recibos[i].estado = recibos[i].descEstadoReciboT;        
        recibos[i].periodoFact = recibos[i].anioFacturacion+"-"+(recibos[i].mesFacturacion<10?"0"+recibos[i].mesFacturacion:recibos[i].mesFacturacion);
        recibos[i].sel = "NO";        
    }        
    var cant = recibos.length-1;
    $(tablaRecibosRRDP_Mac).setDataJQrid(recibos);    
    $(tablaRecibosRRDP_Mac).setSelection(cant, true);
}

function limpiarDatosRRDP_Mac(){

    $("#txtHHIdDocumentoTitularSumiRRDP_Mac").val("");
    $(".infoReclamo_RRDPI_Mac").attr("disabled", true);
    $(".css_contrastacion_RRDP_Mac").hide();            
    $("#chkMismaProvDistRRDPDOPR_Mac").attr("checked", false);
    evaluarCambioChkPDPredRRDPDOPR_Mac();
}
function evaluarCambioChkPDPredRRDPDOPR_Mac(){
    if($("#chkMismaProvDistRRDPDOPR_Mac").is(":checked")){
        $(".clDirDomicilioProcesalRRDPDOPR_Mac").attr("disabled",true);
        $("#txtNumZonaRRDPDOPR_Mac").val($("#txtNumZonaRRDPDP_Mac").val());
        $("#txtTipoZonaRRDPDOPR_Mac").val($("#txtTipoZonaRRDPDP_Mac").val());
        $("#txtDescZonaRRDPDOPR_Mac").val($("#txtDescZonaRRDPDP_Mac").val());
        $("#txtNumViaRRDPDOPR_Mac").val($("#txtNumViaRRDPDP_Mac").val());
        $("#txtTipoViaRRDPDOPR_Mac").val($("#txtTipoViaRRDPDP_Mac").val());
        $("#txtDescViaRRDPDOPR_Mac").val($("#txtDescViaRRDPDP_Mac").val());
        $("#txtMznRRDPDOPR_Mac").val($("#txtMznRRDPDP_Mac").val());
        $("#txtLoteRRDPDOPR_Mac").val($("#txtLoteRRDPDP_Mac").val());
        $("#txtNumeroRRDPDOPR_Mac").val($("#txtNumeroRRDPDP_Mac").val());        
        $("#txtDirRRDPDOPR_Mac").val($("#txtDirRRDPDP_Mac").val());
        $("#btnAceptarDirRRDPDOPR_Mac").button("option","disabled",true);
    }else{
        $(".clDirDomicilioProcesalRRDPDOPR_Mac").attr("disabled",false);
        $(".clDirDomicilioProcesalRRDPDOPR_Mac").val("");
        $("#btnAceptarDirRRDPDOPR_Mac").button("option","disabled",false);
        $("#txtNumZonaRRDPDOPR_Mac").focus();
    }
}
function delPruebaRRDP_Mac(id){
    $(tablaPruebasRRDP_Mac).delRowData(id);
    $(tablaPruebasRRDP_Mac).trigger('reloadGrid');
    $("#txtPruebaRRDP_Mac").focus();
}
function agregarPruebaRRDP_Mac(){    
    var prueba = $("#txtPruebaRRDP_Mac").val();
    if(prueba.length==0){
        setMensaje("#mensajeRRDP_Mac","INGRESE PRUEBA",3);
        $("#txtPruebaRRDP_Mac").focus();
        return;
    }
    
    var data = $(tablaPruebasRRDP_Mac).getGridParam('data');    
    var nextIndex = 1+data.length;
    var btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaRRDP_Mac("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id:nextIndex,
        descripcion:prueba.toUpperCase(),
        eliminar:btnEliminar
    };
    data.push(obj);
    $(tablaPruebasRRDP_Mac).setDataJQrid(data);
    $("#txtPruebaRRDP_Mac").val("");
    $("#txtPruebaRRDP_Mac").focus();
}
function verificarDatosRRDP_Mac(){
    var campos = [];        
    campos = [
    {
        id:"#txtIdTipoDocSoliRRDPS_Mac",
        descripcion:"TIPO_DOCUMENTO"
    },

    {
        id:"#txtDocSoliRRDPS_Mac",
        descripcion:"DOCUMENTO"
    }
    ];
    var salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeRRDP_Mac", "CAMPOS FALTANTES EN SOLICITANTE: "+salida, 3);
        return;
    }
    campos = [
    {
        id:"#txtIdProblema_RRDPI_Mac",
        descripcion:"TIPO_RECLAMO"
    },{
        id:"#txtFundamentoReclamo_RRDPI_Mac",
        descripcion:"FUNDAMENTO_RECLAMO"
    },{
        id:"#txtIdModAtencion_RRDPI_Mac",
        descripcion:"MODO_ATENCI&Oacute;N"
    }
    ];
    salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeRRDP_Mac", "CAMPOS FALTANTES EN RECLAMO: "+salida, 3);
        return;
    }
    var tipoDoc = $("#txtIdTipoDocSoliRRDPS_Mac").val();
    if(tipoDoc === "2"){
        campos = [
        {
            id:"#txtRazSocialSoliRRDPS_Mac",
            descripcion:"RAZON SOCIAL"
        }
        ];
    }else{
        campos = [
        {
            id:"#txtNombresSoliRRDPS_Mac",
            descripcion:"NOMBRES"
        },

        {
            id:"#txtApePatSoliRRDPS_Mac",
            descripcion:"APELLIDO_PATERNO"
        },

        {
            id:"#txtApeMatSoliRRDPS_Mac",
            descripcion:"APELLIDO_MATERNO"
        }
        ];
    }
    var emailIsObligatorio = false;
    if($("#txtIdModAtencion_RRDPI_Mac").val()==3){
        emailIsObligatorio = true;
        campos.push({
            id:"#txtEmailRRDPS_Mac",
            descripcion:"CORREO_ELECTRONICO"
        });
    }
    salida = evaluarCamposVacios(campos);
    
    if($.trim(salida).length!=0){
        setMensaje("#mensajeRRDP_Mac", "CAMPOS FALTANTES EN SOLICITANTE: "+salida, 3);
        return;
    }
    if(emailIsObligatorio ||($.trim($("#txtEmailRRDPS_Mac").val()).length>0)){
        if(!valida_email($("#txtEmailRRDPS_Mac").val())){
            salida= "";
            salida=salida+"CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
            $("#txtEmailRRDPS_Mac").focus();
            gotoHead();
            $("#mensajeRRDP_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+salida+" </span>");
            return;
        }
    }
    campos = [{
        id:"#txtDirRRDPDOPR_Mac",
        descripcion:"DOMICILIO_PROCESAL_(LLENE_LOS_CAMPOS_NECESARIOS_Y_ACEPTE_DIRECCI&Oacute;N)"
    }];    
    salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeRRDP_Mac", "CAMPOS FALTANTES EN DOMICILIO PROCESAL: "+salida, 3);
        return;
    }
    campos = [{
        id:"#txtIdTipoSolicitanteRRDPS_Mac",
        descripcion:"SOLICITANTE"
    }]
    salida = evaluarCamposVacios(campos);
    if($.trim(salida).length!=0){
        setMensaje("#mensajeRRDP_Mac", "CAMPOS FALTANTES: "+salida, 3);
        return;
    }
    //if($("#rdoRelativoFactu_RRI").is(":checked")){
    //SE COMENTA PORQUE SE ASUME QUE NO HABR�N RECIBOS.
//    if($("#txtIdTipoProblema_RRDPI_Mac").val() === TIPO_PROBLEMA_RECLAMO.COMERCIAL_RF){
//        var tieneSeleccionados = tieneElementosSeleccRRDP_Mac();
//        if(tieneSeleccionados == false){
//            setMensaje("#mensajeRRDP_Mac", "DEBE SELECCIONAR AL MENOS UN RECIBO DE LA TABLA", 3);
//            return;
//        }
//    }
    
    var dataList=$(tablaPruebasRRDP_Mac).getGridParam('data');    
    if(dataList.length===0){
        setMensaje("#mensajeRRDP_Mac", "DEBE INGRESAR AL MENOS UNA PRUEBA", 3);
        $("#tabsRRDP_Mac").tabs({
            selected: 4
        });    
        $("#txtPruebaRRDP_Mac").focus();
        return;
    }
    
    $("#dialog-registrarRRDP_Mac").dialog("open");
}
function tieneElementosSeleccRRDP_Mac(){
    var data = $(tablaRecibosRRDP_Mac).getGridParam('data');    
    var array = [];    
    for(var i in data){
        if(data[i].sel == "SI"){
            array.push(data[i].id);
        }
    }
    if(array.length >0){
        return true;
    }
    else {
        return false;
    }
}
function actualizarMontoRRDP_Mac(){
    var montoTotal = 0.00;
    var listaRecibos = $(tablaRecibosRRDP_Mac).getGridParam('data');
    var cantSel = 0;
    
    for(var i in listaRecibos){
        if(listaRecibos[i].sel=="SI"){
            montoTotal = parseFloat(montoTotal)+parseFloat(listaRecibos[i].montoTotal);
            cantSel++;
        }
    }    
    montoTotal = Number(montoTotal).toFixed(2);
    $("#txtMontoAReclamarRRDP_Mac").html(montoTotal);
    $("#txtMontoAConvenirTRRDP_Mac").html(montoTotal);
    $("#txtCantRecibosRRDP_Mac").html(cantSel);
}
function registrarReclamoRRDP_Mac (){
    var dataPost = obtenerDataAEnviarRRDP_Mac();
    ajaxGeneral("registrarReclamo.htm", dataPost, function(){
        setMensaje("#mensajeRRDP_Mac","REGISTRANDO RECLAMO...", 1);
        adcoui("#btnRegistrarRRDP_Mac", false);
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            setMensaje("#mensajeRRDP_Mac", mensaje, 2);
            $("#txtHNumReclamoRRDP_Mac").html(data);
            $("#txtHHNumReclamoRRDP_Mac").val(data);
            adcoui("#btnDescargarRRDP_Mac", true);
        }, function(mensaje){
            setMensaje("#mensajeRRDP_Mac",mensaje, 3);
            adcoui("#btnRegistrarRRDP_Mac", true);
        }, function(mensaje){
            setMensaje("#mensajeRRDP_Mac",mensaje, 3);    
            adcoui("#btnRegistrarRRDP_Mac", true);
        });
    }, function(a,b,error){
        setMensaje("#mensajeRRDP_Mac",error, 4);
        adcoui("#btnRegistrarRRDP_Mac", true);
    }, function(){
    });
}
function obtenerDataAEnviarRRDP_Mac(){

    var tipoDoc = $("#txtIdTipoDocSoliRRDPS_Mac").val();
    var dataListCompleta=$(tablaPruebasRRDP_Mac).getGridParam('data');
    var dataList = [];
    for(var i in dataListCompleta){
        var miObjetoPrueba = {};
        miObjetoPrueba.descripcion = dataListCompleta[i].descripcion
        dataList.push(miObjetoPrueba);
    }
    var listaRecibosFactu = $(tablaRecibosRRDP_Mac).getGridParam('data');    
    var recibosSelecc = [];
    if($("#txtIdTipoProblema_RRDPI_Mac").val() == TIPO_PROBLEMA_RECLAMO.COMERCIAL_RF){//$("#rdoRelativoFactu_RRI").is(":checked")
        for(var i in listaRecibosFactu){
            if(listaRecibosFactu[i].sel === "SI"){
                var miObjetoRecibo = {};
                miObjetoRecibo.id=listaRecibosFactu[i].id;
                miObjetoRecibo.reciboPreferencia=listaRecibosFactu[i].reciboPreferencia;
                miObjetoRecibo.reciboFact=listaRecibosFactu[i].reciboFact;
                miObjetoRecibo.reciboNota=listaRecibosFactu[i].reciboNota;
                miObjetoRecibo.idEstadoReciboT=listaRecibosFactu[i].idEstadoReciboT;
                miObjetoRecibo.estado=listaRecibosFactu[i].estado;                
                miObjetoRecibo.periodoFact=listaRecibosFactu[i].periodoFact;
                miObjetoRecibo.fechaVencimiento=listaRecibosFactu[i].fechaVencimiento;
                miObjetoRecibo.montoTotal=listaRecibosFactu[i].montoTotal;
                miObjetoRecibo.volumenFacturado=listaRecibosFactu[i].volumenFacturado;
                recibosSelecc.push(miObjetoRecibo);
            }
        }        
    }    
    var dataToJSON = {
        idTipoPlataformaT: TIPO_PLATAFORMA.SISGECO,
        idCorrProblemaOriginal : $("#txtHHNumProblemaRRDP_Mac").val(),
        idCorrTipoReclamoProblema :$("#txtIdProblema_RRDPI_Mac").val() ,
        flagSolicitaContrastacion:$("#chkSolicitaContrastacion_RRDPI_Mac").is(":checked"),
        flagEntregaCartilla:$("#chkCartilla_RRDPI_Mac").is(":checked"),
        flagSolicitaInspeccion: $("#chkSolicitaInspeccion_RRDPI_Mac").is(":checked"), //$("#txtHHFlagRequiereInspeccion").val(),        
        flagImprimirFormatosAdicionales: $("#chkImprimirFormatosAdicionales_RRDP_Mac").is(":checked"),
        fundamentoReclamo:esn($("#txtFundamentoReclamo_RRDPI_Mac").val()),
        idDocumentoIdentidadTitular:$("#txtHHIdDocumentoTitularSumiRRDP_Mac").val(),
        idTipoSolicitanteReclamo :$("#txtIdTipoSolicitanteRRDP_Mac").val() ,
        numInscripcion:$("#txtHNumInscripcionRRDP_Mac").html() ,        
        objSolicitante :JSON.stringify({
            numInscripcion:$("#txtHNumInscripcionRRDP_Mac").html(),
            idCliente:$("#txtDocSoliRRDPS_Mac").val(),
            idTipoDocumentoT:$("#txtIdTipoDocSoliRRDPS_Mac").val(),            
            apellidoPaterno:esn($("#txtApePatSoliRRDPS_Mac").val()),
            apellidoMaterno:esn($("#txtApeMatSoliRRDPS_Mac").val()),
            nombreCliente:tipoDoc === TIPO_DOCUMENTO.RUC  ? esn($("#txtRazSocialSoliRRDPS_Mac").val()):esn($("#txtNombresSoliRRDPS_Mac").val()),
            razon_social:tipoDoc === TIPO_DOCUMENTO.RUC ? esn($("#txtRazSocialSoliRRDPS_Mac").val()):null,
            emailCliente:esn($("#txtEmailRRDPS_Mac").val(),true),
            telefonoCliente:esn($("#txtTelFijoSoliRRDPS_Mac").val()),
            celularCliente:esn($("#txtTelCellSoliRRDPS_Mac").val()),
            id_provincia:$("#txtIdProvinciaRRDPDP_Mac").val(),
            id_distrito:$("#txtIdDistritoRRDPDP_Mac").val(),
            num_zona:$("#txtNumZonaRRDPDP_Mac").val(),
            tipo_zona:$("#txtTipoZonaRRDPDP_Mac").val(),
            descripciom_zona:$("#txtDescZonaRRDPDP_Mac").val(),
            zona:($("#txtTipoZonaRRDPDP_Mac").val()+" "+$("#txtDescZonaRRDPDP_Mac").val()),
            num_via:$("#txtNumViaRRDPDP_Mac").val(),
            tipo_via:$("#txtTipoViaRRDPDP_Mac").val(),
            descripcion_via:$("#txtDescViaRRDPDP_Mac").val(),            
            via:($("#txtTipoViaRRDPDP_Mac").val()+" "+$("#txtDescViaRRDPDP_Mac").val()),
            manzana:esn($("#txtMznRRDPDP_Mac").val()),
            lote:esn($("#txtLoteRRDPDP_Mac").val()),
            numero:esn($("#txtNumeroRRDPDP_Mac").val()),
            direccionPredio: $.trim($("#txtDirRRDPDP_Mac").val()) === "" ? $("#txtDirRRDPDOPR_Mac").val() : $("#txtDirRRDPDP_Mac").val(),
            id_provincia_procesal:$("#txtIdProvinciaRRDPDOPR_Mac").val(),
            id_distrito_procesal:$("#txtIdDistritoRRDPDOPR_Mac").val(),
            num_via_procesal:$("#txtNumViaRRDPDOPR_Mac").val(),
            tipo_via_procesal:$("#txtTipoViaRRDPDOPR_Mac").val(),
            descripcion_via_procesal:$("#txtDescViaRRDPDOPR_Mac").val(),
            via_procesal:($("#txtTipoViaRRDPDOPR_Mac").val()+" "+$("#txtDescViaRRDPDOPR_Mac").val()),
            num_zona_procesal:$("#txtNumZonaRRDPDOPR_Mac").val(),
            tipo_zona_procesal:$("#txtTipoZonaRRDPDOPR_Mac").val(),
            descripcion_zona_procesal:$("#txtDescZonaRRDPDOPR_Mac").val(),
            zona_procesal:($("#txtTipoZonaRRDPDOPR_Mac").val()+" "+$("#txtDescZonaRRDPDOPR_Mac").val()),
            manzana_procesal:esn($("#txtMznRRDPDOPR_Mac").val()),
            lote_procesal:esn($("#txtLoteRRDPDOPR_Mac").val()),
            numero_procesal:esn($("#txtNumeroRRDPDOPR_Mac").val()),
            direccion_procesal: $("#txtDirRRDPDOPR_Mac").val(),
            email_procesal:esn($("#txtEmailRRDPS_Mac").val(),true),
            celular_procesal:esn($("#txtTelCellSoliRRDPS_Mac").val()),
            idTipoSolicitanteReclamoT:$("#txtIdTipoSolicitanteRRDPS_Mac").val(),            
            titularSuministro: esn($("#txtApePatSoliRRDPS_Mac").val()) + " " + esn($("#txtApeMatSoliRRDPS_Mac").val()) + " " + esn($("#txtNombresSoliRRDPS_Mac").val())
        }),
        pruebas: JSON.stringify(dataList),
        recibosSele: JSON.stringify(recibosSelecc),
        idTipoFrecuenciaServicio: $("#txtIdFrecuenciaServicio_RRDA").val(),
        idTipoContinuidadServicio: $("#txtIdContinuidadServicio_RRDA").val(),
        flagPredioFactibleDeuda: false,
        flagAceptaNotificadoEmail:false
    };
    return dataToJSON;
}
/*flagRequiereInspeccion lo seteamos al traer los datos
function getFlagRequiereInspeccionRRDP_Mac(){
    var ri = ($("#txtIdTipoProblema_RRDPI_Mac")==idTipoProblemaReclamo_RF)? flagRequiereInspeccion($("#txtIdProblema_RRDPI_Mac").val(), listaTipoReclamoParticularComercialRF):flagRequiereInspeccion($("#txtIdProblema_RRDPI_Mac").val(), listaTipoReclamoParticularComercialNRF);
    return ri;
}*/
function getReclamoRelativoFacturacionRRDP_Mac(){
    if($("#txtIdTipoProblema_RRDPI_Mac").val() == TIPO_PROBLEMA_RECLAMO.COMERCIAL_RF){//$("#rdoRelativoFactu_RRI").is(":checked")
        return true;
    }
    return false;
}
function tieneElementosSeleccRRDP_Mac(){
    var data = $(tablaRecibosRRDP_Mac).getGridParam('data');    
    var array = [];    
    for(var i in data){
        if(data[i].sel == "SI"){
            array.push(data[i].id);
        }
    }
    if(array.length >0){
        return true;
    }
    else {
        return false;
    }
}
function agregarPruebaRRPD_Mac(){    
    var prueba = $("#txtPruebaRRDP_Mac").val();
    if(prueba.length==0){
        setMensaje("#mensajeRRPD_Mac","INGRESE PRUEBA",3);
        $("#txtPruebaRRDP_Mac").focus();
        return;
    }
    
    var data = $(tablaPruebasRRPD_Mac).getGridParam('data');    
    var nextIndex = 1+data.length;
    var btnEliminar="<button class=\u0027btnatend\u0027 type=\u0027button\u0027 onclick='delPruebaRRPD_Mac("+nextIndex+")' ><img src=\u0027resources/imagenes/delete_icon.png\u0027 width=\u002716px\u0027 height=\u002716px\u0027 /></button>";
    var obj = {
        id:nextIndex,
        descripcion:prueba.toUpperCase(),
        eliminar:btnEliminar
    }
    data.push(obj);
    $(tablaPruebasRRPD_Mac).setDataJQrid(data);
    $("#txtPruebaRRDP_Mac").val("");
    $("#txtPruebaRRDP_Mac").focus();
}
function delPruebaRRPD_Mac(id){
    $(tablaPruebasRRPD_Mac).delRowData(id);
    $(tablaPruebasRRPD_Mac).trigger('reloadGrid');
    $("#txtPruebaRRDP_Mac").focus();
}
function verificarNumSuministroRRDP_Mac(){
        
    if($.trim($("#txtNumInsRRDPS_Mac").val())!=""){
        setMensaje("#mensajeRRDP_Mac", "", 0)
        ajaxGeneral("verificarNumeroSuministroPasarProblemaAReclamo.htm",{
            numSuministro: $("#txtNumInsRRDPS_Mac").val(),
            idProvincia: $("#txtHHIdProvincia").val(),
            idDistrito: $("#txtHHIdDistrito").val()
        },
        function(){
            adcoui("#btnBuscarSuministroRRDPS_Mac",false);
            setMensaje("#mensajeRRDP_Mac","BUSCANDO SUMINISTRO...",1);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar, function(msg,data){
                //setMensaje("#mensajeVerificarNumSuministro_SAP", msg, 0);
                var predioSuministro=JSON.parse(data);
                llenarFichaPredioSuministroRRDP_Mac(predioSuministro);
                llenarFichaDomicilioProcesalRRDP_Mac(predioSuministro);
                $("#mensajeRRDP_Mac").html(msg);
                $("#txtNumInsRRDPS_Mac").attr("readonly",true);
                $("#txtIdTipoSolicitanteRRDPS_Mac").focus();
                $("#btnBuscarSuministroRRDPS_Mac").attr("value", "OTRO");
                flagSeEncontroSuministro=true;
            },
            function(msg){
                setMensaje("#mensajeRRDP_Mac", msg, 0);
                $("#txtNumInsRRDPS_Mac").focus();
                flagSeEncontroSuministro=false;
            },
            function(msg){
                setMensaje("#mensajeRRDP_Mac", msg, 0);
                $("#txtNumInsRRDPS_Mac").focus();
                flagSeEncontroSuministro=false;
            });            
        }, 
        function(a,b,errorThrow){
            setMensaje("#mensajeRRDP_Mac",errorThrow,0);
        },
        function(){
            adcoui("#btnBuscarSuministroRRDPS_Mac",true);
        });
        
    }else{
        setMensaje("#mensajeRRDP_Mac", "INGRESE UN NUMERO DE INSCRIPCION", 3)
        $("#txtNumInsRRDPS_Mac").focus();
    }
}
function cargaDataAutoCompTipoSolicitante(listaTipoSolicitante){
    cargaDataAutoComp(listaTipoSolicitante, "#txtIdTipoSolicitanteRRDPS_Mac", "#txtDescTipoSolicitanteRRDPD_Mac", "#txtIdTipoSolicitanteRRDPS_Mac", 
        function(){            
            if($("#txtIdTipoSolicitanteRRDPS_Mac").val() === TIPO_SOLICITANTE_RECLAMO.TITULAR_CONEXION){
                $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", true);
                $(".clDatCliSoliISS_RRDPS_Mac").attr("disabled", true);
                adcoui("#btnBuscarClienteSoliRRDPS_Mac", false);
                asignarValorAC("#txtIdTipoDocSoliRRDPS_Mac", "#txtDescTipoDocSoliRRDPS_Mac", TIPO_DOCUMENTO.DNI);
                if(datosProblemaRRDP != null){
                    $("#txtDocSoliRRDPS_Mac").val(datosProblemaRRDP.dniSolicitante);
                    $("#txtNombresSoliRRDPS_Mac").val(datosProblemaRRDP.nombresSolicitante);
                    $("#txtApePatSoliRRDPS_Mac").val(datosProblemaRRDP.apellidoPaterno);
                    $("#txtApeMatSoliRRDPS_Mac").val(datosProblemaRRDP.apellidoMaterno);
                    $("#txtRazSocialSoliRRDPS_Mac").val(datosProblemaRRDP.razonSocial);
                    $("#txtTelCellSoliRRDPS_Mac").val(datosProblemaRRDP.telefonoSolicitante);
                    $("#txtTelFijoSoliRRDPS_Mac").val(datosProblemaRRDP.telefonoSolicitante);
                    $("#txtEmailRRDPS_Mac").val(datosProblemaRRDP.emailSolicitante);
                }                                
            }else{
                $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", false);
                $(".clDatCliSoliISS_RRDPS_Mac").attr("disabled", false);
                $(".clDocCliSoliISS_RRDPS_Mac").val("");
                $(".clDatCliSoliISS_RRDPS_Mac").val("");
                $("#txtIdTipoDocSoliRRDPS_Mac").focus();
                adcoui("#btnBuscarClienteSoliRRDPS_Mac", true);
            }
        }, 1, '8057', null);
}
function crearTablaRecibosRRDP_Mac(){    
    var c = ['id','preferencia','Recibo Fact.','Nota','Estado','Periodo','Fecha Venc.','Monto','Monto Pend.','Volumen','&iquest;Select?'];
    var cm = [
    {
        name:'id',
        index:'id', 
        width:80, 
        align:'center', 
        sortable:false,
        hidden:true,
        key:true
    },
    {
        name:'reciboPreferencia',
        index:'reciboPreferencia', 
        width:80, 
        align:'center', 
        sortable:false,
        hidden:true,
        key:true
    },{
        name:'reciboFact',
        index:'reciboFact', 
        width:130, 
        align:'center', 
        sortable:false
    },{
        name:'reciboNota',
        index:'reciboNota', 
        width:80, 
        align:'center', 
        sortable:false,
        hidden: true // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
    },
    {
        name:'estado', 
        index:'estado',
        width:130,//90
        align:'center', 
        sortable:false
    },
    {
        name:'periodoFact',
        index:'periodoFact',
        width:90, //60
        align:'center', 
        sortable:false
    },
    {
        name:'fechaVencimiento', 
        index:'fechaVencimiento', 
        width:90, //70
        align:'center' , 
        sortable:false
    },
    {
        name:'montoTotal',
        index:'montoTotal', 
        width:70,        
        align:'right', 
        sortable:false
    },
    {
        name:'montoPendiente',
        index:'montoPendiente', 
        width:70,        
        align:'right', 
        sortable:false, 
        hidden: true // NO SE VA A MOSTRAR EN LA TABLA POR QUE SOLO ENTRAN LOS RECIBOS DE FACTURACION  NO PAGAGADOS
    },
    {
        name:'volumenFacturado',
        index:'volumenFacturado', 
        width:70,        
        align:'right', 
        sortable:false
    },{
        name:'sel',
        index:'sel', 
        width:50,
        align:'center', 
        editable:true, 
        sortable:false,
        edittype:"checkbox", 
        editoptions: {
            value:"SI:NO",
            dataEvents:[dataEventsChkJqgrid(tablaRecibosRRDP_Mac,{
                'id':'0',
                'reciboPreferencia':'',
                'reciboFact':'',
                'reciboNota':'',
                'estado':'',
                'periodoFact':'',
                'fechaVencimiento':'',
                'montoTotal':'',     
                'montoPendiente':'',     
                'sel':''
            }, function(){
                actualizarMontoRRDP_Mac();
            })]
        }
    }];
    var data = [];
    var lastSel;
    jQuery(tablaRecibosRRDP_Mac).jqGrid({
        data: data,
        datatype: "local",
        url:"clientArray",
        cellsubmit:'clientArray',
        editurl:'clientArray',
        height: '140px',
        width:685,
        rowNum:100000,
        //        rownumbers: true,
        colNames:c,
        scrollrows : true,
        colModel:cm,
        pager: "#pListaRecibosRRDP_Mac",
        viewrecords: true,
        sortname: 'periodoFact',
        sortorder: 'desc',
        caption:"LISTADO DE RECIBOS",
        onSelectRow: function(id){
            if(id && id!==lastSel){                    
                jQuery(tablaRecibosRRDP_Mac).saveRow(lastSel,true,'clientArray');   
                jQuery(tablaRecibosRRDP_Mac).editRow(id,true);
            }  
            lastSel=id
        },
        groupingView : {
            groupField : ['numAuto']
        },
        shrinkToFit:false,
        pgbuttons: false,
        forceFit:false,
        pgtext: null    
    });         
    $(tablaRecibosRRDP_Mac +" .ui-jqgrid .ui-jqgrid-bdiv").css({
        "position": "relative", 
        "margin": "0em" , 
        padding:"0" ,  
        "overflow-x":"hidden",  
        "overflow-y":"visible", 
        "text-align":"left"
    });
    $(tablaRecibosRRDP_Mac).setSelection(9, false);
    $(tablaRecibosRRDP_Mac).resetSelection(9);
    $.addBtnImprimir(tablaRecibosRRDP_Mac);
    $("#gbox_listRRDP_Mac").addClass("centro");
}
function crearTablaPruebasRRDP_Mac(){    
    jQuery(tablaPruebasRRDP_Mac).jqGrid({            
        datatype: "local",
        url: 'clientArray',
        cellsubmit:'clientArray',            
        height: 'auto',
        rownumbers: true,
        width:650,
        rowNum: 5,
        rowList: [5,10],   
        caption:"LISTA DE PRUEBAS",
        colNames:['Numero','Descripcion','Eliminar'],
        colModel:[
        {
            name:'id',
            index:'id',
            width:2,
            sorttype:"int",
            align:'center', 
            hidden:true
        },
        {
            name:'descripcion',
            index:'descripcion',
            width:20,
            align:'left'
        },
        {
            name:'eliminar',
            index:'eliminar',
            width:2,
            align:'center'
        }
        ],
        pager: "#pListaPruebasRRDP_Mac",
        viewrecords: true
    });
}

function limpiarFormularioRRDP_Mac() {
    $(".css_contrastacion_RRDP_Mac").hide();
    $("#txtDesTipoProblema_RRDPI_Mac").val("");    
    $("#txtDesProblema_RRDPI_Mac").val("");
    $("#txtDesModAtencion_RRDPI_Mac").val("");
    $(".clDatosOcultosRRDP_Mac").val("");    
    $(".infoReclamo_RRDPI_Mac").val("");
    $(".infoReclamo_RRDPI_Mac").html("");
    $(".infoReclamo_RRDPI_Mac").attr("disabled", true);
    $(".clReclamoInformacionTDCheck_RRDP_Mac").hide();
    $(".clReclamoInformacionCheckVariables_RRDP_Mac").attr("checked",false);
    $(".clDocCliSoliISS_RRDPS_Mac").attr("disabled", false);
    $(".clDocCliSoliISS_RRDPS_Mac").val("");
    $(".clDatCliSoliISS_RRDPS_Mac").val("");
    $(".clDirPredioSuministroRRDPDP_Mac").val("");
    $(".clDirPredioSuministroRRDP_Mac").val("");
    $("#txtIdTipoSolicitanteRRDPS_Mac").val("");
    $("#txtDescTipoSolicitanteRRDPD_Mac").val("");
    $("#txtNumInsRRDPS_Mac").val("");    
    $("#txtHNumInscripcionRRDP_Mac").html("");
    $("#txtHCodCatRRDP_Mac").html("");
    $("#txtHNombreRRDP_Mac").html("");
    $("#txtHDirRRDP_Mac").html("");    
    $("#txtHDescTiposervicioRRDP_Mac").html("");
    $("#txtHDescTipoSolicitanteRRDP_Mac").html("");
    $("#txtMontoAReclamarRRDP_Mac").html("0.00");
    $("#txtMontoAConvenirTRRDP_Mac").html("0.00");
    $("#txtCantRecibosRRDP_Mac").html("0");
    $("#txtHNumReclamoRRDP_Mac").html("POR GENERAR");
    $("#txtHHNumReclamoRRDP_Mac").val("");
    $("#txtPruebaRRDP_Mac").val("");
    $(tablaRecibosRRDP_Mac).clearGridData();
    $(tablaPruebasRRDP_Mac).clearGridData();
    $('#tabsRRDP_Mac').tabs({disabled: [1,2,3,4,5,6]});
}
