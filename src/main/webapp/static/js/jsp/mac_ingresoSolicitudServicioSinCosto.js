var dataReprISSSC_Mac;
var existeReprISSSC_Mac= false;
var listaServiciosISSSC_Mac; //guarda los servicios que solo pueden ser solicitados por un SUMINISTRO determinado
var usarProvDistrSuministroISSSC_Mac = false;
var TAB_ISSSC_Mac = {
    SERVICIOS: 0,
    SOLICITANTE: 1,
    REPRESENTANTE: 2,
    PREDIO: 3,
    COMPLEMENTARIOS: 4
};
function inicia_ISSSC_Mac(){     
    dataReprISSSC_Mac=null;
    existeReprISSSC_Mac= false;
    crearComponentesISSSC_Mac();
    asignarEventosISSSC_Mac();
    cargarDatosInicioISSSC_Mac();
    iniciarISSSC_Mac();    
}

function crearComponentesISSSC_Mac(){    
    $("#btnNuevoISSSC_Mac").button();
    $("#btnAceptarISSSC_Mac").button();
    $("#btnImpSolISSSC_Mac").button();
    $("#btnSalirISSSC_Mac").button();
    $("#btnBuscarSuministroISSSC_Mac").button();
    $("#btnBuscarClienteSoliISSSC_Mac").button();
    $("#btnBuscarClienteReprISSSC_Mac").button();
    $("#btnAceptarDirSoliISSSC_Mac").button();
    $("#btnAceptarDirReprISSSC_Mac").button();
    $("#btnAceptarDirPredISSSC_Mac").button();
          
    estilizaBoton("#btnNuevoISSSC_Mac", BTN.NUEVO);
    estilizaBoton("#btnAceptarISSSC_Mac", BTN.GUARDAR);
    estilizaBoton("#btnImpSolISSSC_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnSalirISSSC_Mac", BTN.ATRAS_REGRESAR); 
    estilizaBoton("#btnBuscarSuministroISSSC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteSoliISSSC_Mac", BTN.BUSCAR);
    estilizaBoton("#btnBuscarClienteReprISSSC_Mac", BTN.BUSCAR);    
    estilizaBoton("#btnAceptarDirSoliISSSC_Mac", BTN.ACEPTAR);
    estilizaBoton("#btnAceptarDirReprISSSC_Mac", BTN.ACEPTAR); 
    estilizaBoton("#btnAceptarDirPredISSSC_Mac", BTN.ACEPTAR); 
    
    $('#tabsISSSC_Mac').crearTabs({
        selects:[]
    });  
    
    crearDialogMensajeConfirmacion("#dialog-BuscarSuministroISSSC_Mac", null,            
        function(){
            buscarSuministroISSSC_Mac();
        },
        null,'\u00BFDESEA CARGAR SUMINISTRO? EL BUSCAR EL SUMINISTRO IMPLICA DESHACER LOS CAMBIOS REALIZADOS EN LA SOLICITUD ACTUAL.', 340);
    
    crearDialogMensajeConfirmacion("#dialog-NuevoISSSC_Mac", null,
        function(){
            reiniciarFormISSSC_Mac();            
        },
        null,'\u00BFDESEA REALIZAR UNA NUEVA SOLICITUD DE SERVICIO?');       
    
    crearDialogMensajeConfirmacion("#dialog-NuevoReprISSSC_Mac", null, function(){
        llenaCamposReprISSSC_Mac(null);
    }, null, '\u00BFSE ENCONTR&Oacute; UN REPRESENTANTE, DESEA CARGARLO O ASIGNAR UN NUEVO REPRESENTANTE?',null,null,"CARGAR","ASIGNAR");
    
    crearDialogMensajeConfirmacion("#dialog-GuardarISSSC_Mac", null,
        function(){            
            guardarSolicitudServicioISSSC_Mac();            
        },
        null,'\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO SIN COSTO ?');
        
    crearDialogMensajeConfirmacion("#dialog-CancelarISSSC_Mac", null,
        function(){
            cargaDinamicoComercial($("#idFlujoISSSC_Mac").val(), "atras", "#ingresarSolicitudServicioSinCostoPadre");
        },
        null,'\u00BFDESEA TERMINAR EL REGISTRO DE LA SOLICITUD DE SERVICIO SIN COSTO ?');
        
    limitarCajaTexto("#txtObservacionISSSC_Mac", 400);
    limitarCajaTexto("#txtRefDirSoliISSSC_Mac", 100);
    limitarCajaTexto("#txtRefDirReprISSSC_Mac", 100);
    
    cargaDatosCliente(getListaTipoDocISSSC_Mac(), "#txtIdTipoDocSoliISSSC_Mac","#txtDescTipoDocSoliISSSC_Mac","#txtDocSoliISSSC_Mac","#btnBuscarClienteSoliISSSC_Mac","#mensajeISSSC_Mac",".clDocCliSoliISSSC_Mac",".clDatCliSoliISSSC_Mac",
        function(){
            $("#btnAceptarDirSoliISSSC_Mac").button("option","disabled",true);            
            $("#txtIdDistritoSoliISSSC_Mac").autocomplete("destroy");
            $("#txtEstablecimientoSoliISSSC_Mac").attr("disabled",true);
        }, 
        function(cliente,tipoDoc){                
            var dir= cliente.to_ClienteDireccion;
            $("#txtTelCellSoliISSSC_Mac").val(cliente.celularCliente);
            $("#txtTelFijoSoliISSSC_Mac").val(cliente.telefonoCliente);
            $("#txtIdProvinciaSoliISSSC_Mac").val(dir.idProvincia);
            $("#txtDescProvinciaSoliISSSC_Mac").val(dir.descProvincia);
            $("#txtIdDistritoSoliISSSC_Mac").val(dir.idDistrito);
            $("#txtDescDistritoSoliISSSC_Mac").val(dir.descDistrito);
            $("#txtNumZonaSoliISSSC_Mac").val(dir.numZona);
            $("#txtTipoZonaSoliISSSC_Mac").val(dir.tipoZona);
            $("#txtDescZonaSoliISSSC_Mac").val(dir.descZona);
            $("#txtNumViaSoliISSSC_Mac").val(dir.numVia);
            $("#txtTipoViaSoliISSSC_Mac").val(dir.tipoVia);
            $("#txtDescViaSoliISSSC_Mac").val(dir.descVia);
            $("#txtMznSoliISSSC_Mac").val(dir.manzana);
            $("#txtLoteSoliISSSC_Mac").val(dir.lote=="0"?"":dir.lote);
            $("#txtNumeroSoliISSSC_Mac").val(dir.numero=="0"?"":dir.numero);
            $("#txtRefDirSoliISSSC_Mac").val(dir.referencia);
            $("#txtDirSoliISSSC_Mac").val(dir.direccionCompleta);                   
            if(tipoDoc==2){
                $("#txtRazSocialSoliISSSC_Mac").val(cliente.nombreCliente);
                $("#txtEstablecimientoSoliISSSC_Mac").removeAttr("disabled");
                $("#txtEstablecimientoSoliISSSC_Mac").removeAttr("readonly");
                saltoSiguiente("#txtEstablecimientoSoliISSSC_Mac","#chkUInidadInmoliariaSoliISSSC_Mac");
                $("#txtEstablecimientoSoliISSSC_Mac").focus();                
            } 
            else{
                $("#txtNombresSoliISSSC_Mac").val(cliente.nombreCliente);
                $("#txtApePatSoliISSSC_Mac").val(cliente.apellidoPaterno);
                $("#txtApeMatSoliISSSC_Mac").val(cliente.apellidoMaterno);
                $("#chkUInidadInmoliariaSoliISSSC_Mac").focus();
            }            
        },            
        function(tipoDoc){ 
            $("#btnAceptarDirSoliISSSC_Mac").button("option","disabled",false);
            var estado =tipoDoc==2;
            $("#txtNombresSoliISSSC_Mac").attr("disabled",estado);
            $("#txtApePatSoliISSSC_Mac").attr("disabled",estado);
            $("#txtApeMatSoliISSSC_Mac").attr("disabled",estado);
            $("#txtRazSocialSoliISSSC_Mac").attr("disabled",!estado);
            $("#txtEstablecimientoSoliISSSC_Mac").attr("disabled",true);            
            if(estado){
                saltoSiguiente("#txtEstablecimientoSoliISSSC_Mac","#txtTelCellSoliISSSC_Mac");
                $("#txtRazSocialSoliISSSC_Mac").focus();
            }
            else{
                $("#txtNombresSoliISSSC_Mac").focus();
            }
        },".trPersonaSoliISSSC_Mac",".trInstitucionSoliISSSC_Mac");
    
    var arrListaTipoDocRepr = getListaTipoDocISSSC_Mac();
    arrListaTipoDocRepr.splice(1, 1); 

    cargaDatosCliente(arrListaTipoDocRepr, "#txtIdTipoDocReprISSSC_Mac","#txtDescTipoDocReprISSSC_Mac","#txtDocReprISSSC_Mac","#btnBuscarClienteReprISSSC_Mac","#mensajeISSSC_Mac",".clDocCliReprISSSC_Mac",".clDatCliReprISSSC_Mac",
        function(){
            $("#btnAceptarDirReprISSSC_Mac").button("option","disabled",true);
            estilizaBoton("#btnAceptarDirReprISSSC_Mac", BTN.ACEPTAR);            
            $("#txtIdDistritoReprISSSC_Mac").autocomplete("destroy");
        }, 
        function(cliente,tipoDoc){                
            var dir= cliente.to_ClienteDireccion;
            $("#txtTelCellReprISSSC_Mac").val(cliente.celularCliente);
            $("#txtTelFijoReprISSSC_Mac").val(cliente.telefonoCliente);
            $("#txtIdProvinciaReprISSSC_Mac").val(dir.idProvincia);
            $("#txtDescProvinciaReprISSSC_Mac").val(dir.descProvincia);
            $("#txtIdDistritoReprISSSC_Mac").val(dir.idDistrito);
            $("#txtDescDistritoReprISSSC_Mac").val(dir.descDistrito);
            $("#txtNumZonaReprISSSC_Mac").val(dir.numZona);
            $("#txtTipoZonaReprISSSC_Mac").val(dir.tipoZona);
            $("#txtDescZonaReprISSSC_Mac").val(dir.descZona);
            $("#txtNumViaReprISSSC_Mac").val(dir.numVia);
            $("#txtTipoViaReprISSSC_Mac").val(dir.tipoVia);
            $("#txtDescViaReprISSSC_Mac").val(dir.descVia);
            $("#txtMznReprISSSC_Mac").val(dir.manzana);
            $("#txtLoteReprISSSC_Mac").val(dir.lote=="0"?"":dir.lote);
            $("#txtNumeroReprISSSC_Mac").val(dir.numero=="0"?"":dir.numero);
            $("#txtRefDirReprISSSC_Mac").val(dir.referencia);
            $("#txtDirReprISSSC_Mac").val(dir.direccionCompleta);              
            if(tipoDoc==2){
                $("#txtRazSocialReprISSSC_Mac").val(cliente.nombreCliente);
            } 
            else{
                $("#txtNombresReprISSSC_Mac").val(cliente.nombreCliente);
                $("#txtApePatReprISSSC_Mac").val(cliente.apellidoPaterno);
                $("#txtApeMatReprISSSC_Mac").val(cliente.apellidoMaterno);
            }            
        },            
        function(tipoDoc){ 
            $("#btnAceptarDirReprISSSC_Mac").button("option","disabled",false);
            var estado =tipoDoc==2;
            $("#txtNombresReprISSSC_Mac").attr("disabled",false);
            $("#txtApePatReprISSSC_Mac").attr("disabled",false);
            $("#txtApeMatReprISSSC_Mac").attr("disabled",false);
            $("#txtNombresReprISSSC_Mac").focus();
        }
        );
            

}

function asignarEventosISSSC_Mac(){    
    saltoSiguiente("#txtNumInscripcionISSSC_Mac", "#btnBuscarSuministroISSSC_Mac",'num');
    // solicitante
    saltoSiguiente("#txtNombresSoliISSSC_Mac" , "#txtApePatSoliISSSC_Mac", 'car');
    saltoSiguiente("#txtApePatSoliISSSC_Mac" , "#txtApeMatSoliISSSC_Mac", 'car');
    saltoSiguiente("#txtApeMatSoliISSSC_Mac" , "#txtTelCellSoliISSSC_Mac", 'car');
    saltoSiguiente("#txtRazSocialSoliISSSC_Mac" , "#txtTelCellSoliISSSC_Mac", 'car');
    saltoSiguiente("#txtTelCellSoliISSSC_Mac" , "#txtTelFijoSoliISSSC_Mac", 'car');
    saltoSiguiente("#txtTelFijoSoliISSSC_Mac" , "#txtEmailSolISSSC_Mac", 'car');
    saltoSiguiente("#txtEmailSolISSSC_Mac" , "#txtIdProvinciaSoliISSSC_Mac", null,null,function(){
        if(isNotVacio($("#txtEmailSolISSSC_Mac").val())){
            if(!valida_email($("#txtEmailSolISSSC_Mac").val())){
                $("#lblMsjeEmailSolISSSC_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailSolISSSC_Mac").focus();
                return;            
            }else{
                $("#lblMsjeEmailSolISSSC_Mac").html("");
            }
        }
    });
    saltoSiguiente("#txtMznSoliISSSC_Mac" , "#txtLoteSoliISSSC_Mac", 'car');    
    saltoSiguiente("#txtLoteSoliISSSC_Mac" , "#txtNumeroSoliISSSC_Mac", 'car',null,function(){
        var texto=$('#txtLoteSoliISSSC_Mac').val();
        if(texto.length==1){
            if(!isNaN(texto)){
                if(texto>0)
                    $('#txtLoteSoliISSSC_Mac').val('0'+texto);
                else
                    $('#txtLoteSoliISSSC_Mac').val('');
            }            
        }        
    });
    saltoSiguiente("#txtNumeroSoliISSSC_Mac" , "#txtRefDirSoliISSSC_Mac");     
    saltoSiguiente("#txtRefDirSoliISSSC_Mac" , "#btnAceptarDirSoliISSSC_Mac", 'car');
    
    //representante
    saltoSiguiente("#txtNombresReprISSSC_Mac" , "#txtApePatReprISSSC_Mac", 'car');
    saltoSiguiente("#txtApePatReprISSSC_Mac" , "#txtApeMatReprISSSC_Mac", 'car');
    saltoSiguiente("#txtApeMatReprISSSC_Mac" , "#txtTelCellReprISSSC_Mac", 'car');
    saltoSiguiente("#txtTelCellReprISSSC_Mac" , "#txtTelFijoReprISSSC_Mac", 'car');
    saltoSiguiente("#txtTelFijoReprISSSC_Mac" , "#txtEmailReprISSSC_Mac", 'car');
    saltoSiguiente("#txtEmailReprISSSC_Mac" , "#txtIdProvinciaReprISSSC_Mac", 'car',null,function(){
        if(isNotVacio($("#txtEmailReprISSSC_Mac").val())){
            if(!valida_email($("#txtEmailReprISSSC_Mac").val())){
                $("#lblMsjeEmailReprISSSC_Mac").html("EMAIL NO V&Aacute;LIDO");
                $("#txtEmailReprISSSC_Mac").focus();
                return;            
            }else{
                $("#lblMsjeEmailReprISSSC_Mac").html("");
            }
        }        
    });
    saltoSiguiente("#txtLoteReprISSSC_Mac" , "#txtNumeroReprISSSC_Mac", 'car');    
    saltoSiguiente("#txtNumeroReprISSSC_Mac" , "#txtRefDirReprISSSC_Mac");
    saltoSiguiente("#txtRefDirReprISSSC_Mac" , "#btnAceptarDirReprISSSC_Mac", 'car');    
    
    //    registrarFechasDependientes("txt_fecha_vencimiento_ISSSC_Mac",null, null,null ,null, false);
    
    buscaEscogeSuministro({
        input:"#txtNumInscripcionISSSC_Mac",
        btn:"#btnBuscarSuministroISSSC_Mac"
    });
    
    $("#chkTipoSoliISSSC_Mac").change(function(){
        checkCambiaTieneRepresentanteISSSC_Mac();
    });     

    $("#btnBuscarSuministroISSSC_Mac").click(function(){
        $("#txtNumInscripcionISSSC_Mac").val($.trim($("#txtNumInscripcionISSSC_Mac").val()));
        if($("#txtNumInscripcionISSSC_Mac").val().length==0 || !isNumeric($("#txtNumInscripcionISSSC_Mac").val())){
            $("#txtNumInscripcionISSSC_Mac").focus();
            setMensaje("#mensajeISSSC_Mac", "SOLO N&Uacute;MEROS EN EL CAMPO SUMINISTRO", 3);
            return;
        }
        $("#dialog-BuscarSuministroISSSC_Mac").dialog("open");
    });
   
        
    $("#btnAceptarDirSoliISSSC_Mac").click(function(){
        var comp = [{
            id:"#txtNumZonaSoliISSSC_Mac",
            descripcion:"ZONA"
        },{
            id:"#txtNumViaSoliISSSC_Mac",
            descripcion:"V&Iacute;A"
        }];
        var mensaje = evaluarCamposVacios(comp);
        if($.trim(mensaje).length!=0){
            $("#mensajeISSSC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN SOLICITANTE: "+mensaje+"</span>");
        }
        else
        {   
            var rptaDir = evaluaDireccion($("#txtTipoZonaSoliISSSC_Mac").val(), $("#txtDescZonaSoliISSSC_Mac").val(), $("#txtTipoViaSoliISSSC_Mac").val(),
                $("#txtDescViaSoliISSSC_Mac").val(),$("#txtMznSoliISSSC_Mac").val(), $("#txtLoteSoliISSSC_Mac").val(), $("#txtNumeroSoliISSSC_Mac").val());
            if(rptaDir.error!=null){
                $("#mensajeISSSC_Mac").html("<span class='lbFracaso'>EN SOLICITANTE,  "+rptaDir.error+"</span>");
                $("#txtDirSoliISSSC_Mac").val("");
                gotoHead();
            }
            else{
                if(rptaDir.dir!=null){
                    $("#mensajeISSSC_Mac").html("");
                    $("#txtDirSoliISSSC_Mac").val(rptaDir.dir);
                }                
            }             
        }       
    });
    
    $("#btnAceptarDirReprISSSC_Mac").click(function(){
        var comp = [{
            id:"#txtNumZonaReprISSSC_Mac",
            descripcion:"ZONA"
        },{
            id:"#txtNumViaReprISSSC_Mac",
            descripcion:"V&Iacute;A"
        }];
        var mensaje = evaluarCamposVacios(comp);
        if($.trim(mensaje).length!=0){
            $("#mensajeISSSC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN REPRESENTANTE: "+mensaje+"</span>");
        }
        else
        {   
            var rptaDir = evaluaDireccion($("#txtTipoZonaReprISSSC_Mac").val(), $("#txtDescZonaReprISSSC_Mac").val(), $("#txtTipoViaReprISSSC_Mac").val(),
                $("#txtDescViaReprISSSC_Mac").val(),$("#txtMznReprISSSC_Mac").val(), $("#txtLoteReprISSSC_Mac").val(), $("#txtNumeroReprISSSC_Mac").val());
            if(rptaDir.error!=null){
                $("#mensajeISSSC_Mac").html("<span class='lbFracaso'>REPRESENTANTE:  "+rptaDir.error+"</span>");
                $("#txtDirReprISSSC_Mac").val("");
            }else{
                if(rptaDir.dir!=null){
                    $("#mensajeISSSC_Mac").html("");
                    $("#txtDirReprISSSC_Mac").val(rptaDir.dir);
                }                
            }            
        }       
    });
    
    $("#btnAceptarDirPredISSSC_Mac").click(function () {
        var comp = [{
                id: "#txtIdProvinciaPredISSSC_Mac",
                descripcion: "PROVINCIA"
            }, {
                id: "#txtIdDistritoPredISSSC_Mac",
                descripcion: "DISTRITO"
            }, {
                id: "#txtNumZonaPredISSSC_Mac",
                descripcion: "ZONA"
            }, {
                id: "#txtNumViaPredISSSC_Mac",
                descripcion: "V&Iacute;A"
            }];
        var mensaje = evaluarCamposVacios(comp);
        if ($.trim(mensaje).length != 0) {
            $("#mensajeISSSC_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES EN PREDIO: " + mensaje + "</span>");
        } else
        {
            var rptaDir = evaluaDireccion($("#txtTipoZonaPredISSSC_Mac").val(), $("#txtDescZonaPredISSSC_Mac").val(), $("#txtTipoViaPredISSSC_Mac").val(),
                    $("#txtDescViaPredISSSC_Mac").val(), $("#txtMznPredISSSC_Mac").val(), $("#txtLotePredISSSC_Mac").val(), $("#txtNumeroPredISSSC_Mac").val());
            if (rptaDir.error != null) {
                $("#mensajeISSSC_Mac").html("<span class='lbFracaso'>EN PREDIO,  " + rptaDir.error + "</span>");
                $("#txtDirPredISSSC_Mac").val("");
                gotoHead();
            } else {
                if (rptaDir.dir != null) {
                    $("#mensajeISSSC_Mac").html("");
                    $("#txtDirPredISSSC_Mac").val(rptaDir.dir);
                }
            }
        }
    });
    
    $("#btnNuevoISSSC_Mac").click(function(){
        $( "#dialog-NuevoISSSC_Mac" ).dialog('open');
    });  
    
    $("#btnAceptarISSSC_Mac").click(function(){
        evaluarFormParaRegistrarISSSC_Mac();
    });
    
    $("#btnSalirISSSC_Mac").click(function(){
        $( "#dialog-CancelarISSSC_Mac" ).dialog('open');
    });
    
    $("#btnImpSolISSSC_Mac").click(function(){                
        var numSolicitud = $("#txtNumSolISSSC_Mac").val();
        if(numSolicitud.length==0){
            $("#msjISSSC_Mac").html("<span class='lbinfo2'> NO HAY SOLICITUD DE SERVICIO SIN COSTO POR IMPRIMIR</span>");
            return;
        }    
        var tipo = 2;
        console.log($("#txtHIdServicioISSSC_Mac").val());
        var tipoServicio = $("#txtHIdServicioISSSC_Mac").val();
        $.download('GenerarRep_Mac_Solitud_Servicios_Jasper.htm','filename=SolicitudServicio&tipo='+tipo+'&format=pdf&duplicado=false&numServicio=' + tipoServicio + '&nro_solicitud=' + numSolicitud,"btnImpSolISSSC_Mac","msjISSSC_Mac", "GENERANDO SOLICITUD","SOLICITUD GENERADA CORRECTAMENTE","OCURRIO UN ERROR EL GENERAR RECIBO");
//        $.downloadReporte("solicitudAccesoServicios.htm", {
//            numSolicitud:numSolicitud,
//            tipo:2,
//            duplicado:false
//        });                      
    });
    
    verificarCambiosAC("#txtIdProvinciaSoliISSSC_Mac", ["#txtDescProvinciaSoliISSSC_Mac","#txtIdDistritoSoliISSSC_Mac","#txtDescDistritoSoliISSSC_Mac",".clPDDepSoliISSSC_Mac","#txtDirSoliISSSC_Mac"], null);
    verificarCambiosAC("#txtIdDistritoSoliISSSC_Mac", ["#txtDescDistritoSoliISSSC_Mac",".clPDDepSoliISSSC_Mac","#txtDirSoliISSSC_Mac"],null);
    verificarCambiosAC("#txtNumZonaSoliISSSC_Mac", ["#txtTipoZonaSoliISSSC_Mac","#txtDescZonaSoliISSSC_Mac","#txtDirSoliISSSC_Mac"], null);
    verificarCambiosAC("#txtNumViaSoliISSSC_Mac", ["#txtTipoViaSoliISSSC_Mac","#txtDescViaSoliISSSC_Mac","#txtDirSoliISSSC_Mac"], null);
    verificarCambiosAC("#txtMznSoliISSSC_Mac", ["#txtDirSoliISSSC_Mac"], null);
    verificarCambiosAC("#txtLoteSoliISSSC_Mac", ["#txtDirSoliISSSC_Mac"], null);
    verificarCambiosAC("#txtNumeroSoliISSSC_Mac", ["#txtDirSoliISSSC_Mac"],null);
    
    verificarCambiosAC("#txtIdProvinciaReprISSSC_Mac", ["#txtDescProvinciaReprISSSC_Mac","#txtIdDistritoReprISSSC_Mac","#txtDescDistritoReprISSSC_Mac",".clPDDepReprISSSC_Mac","#txtDirReprISSSC_Mac"]);
    verificarCambiosAC("#txtIdDistritoReprISSSC_Mac", ["#txtDescDistritoReprISSSC_Mac",".clPDDepReprISSSC_Mac","#txtDirReprISSSC_Mac"]);        
    verificarCambiosAC("#txtNumZonaReprISSSC_Mac", ["#txtTipoZonaReprISSSC_Mac","#txtDescZonaReprISSSC_Mac","#txtDirReprISSSC_Mac"]);
    verificarCambiosAC("#txtNumViaReprISSSC_Mac", ["#txtTipoViaReprISSSC_Mac","#txtDescViaReprISSSC_Mac","#txtDirReprISSSC_Mac"]);
    verificarCambiosAC("#txtMznReprISSSC_Mac", ["#txtDirReprISSSC_Mac"]);
    verificarCambiosAC("#txtLoteReprISSSC_Mac", ["#txtDirReprISSSC_Mac"]);
    verificarCambiosAC("#txtNumeroReprISSSC_Mac", ["#txtDirReprISSSC_Mac"]);
    
    verificarCambiosAC("#txtIdProvinciaPredISSSC_Mac", ["#txtDescProvinciaPredISSSC_Mac", "#txtIdDistritoPredISSSC_Mac", "#txtDescDistritoPredISSSC_Mac", ".clDirPDISSSC_Mac", "#txtDirPredISSSC_Mac"]);
    verificarCambiosAC("#txtIdDistritoPredISSSC_Mac", ["#txtDescDistritoPredISSSC_Mac", ".clDirPDISSSC_Mac", "#txtDirPredISSSC_Mac"]);
    verificarCambiosAC("#txtNumZonaPredISSSC_Mac", ["#txtTipoZonaPredISSSC_Mac", "#txtDescZonaPredISSSC_Mac", "#txtDirPredISSSC_Mac"]);
    verificarCambiosAC("#txtNumViaPredISSSC_Mac", ["#txtTipoViaPredISSSC_Mac", "#txtDescViaPredISSSC_Mac", "#txtDirPredISSSC_Mac"]);
    verificarCambiosAC("#txtMznPredISSSC_Mac", ["#txtDirPredISSSC_Mac"]);
    verificarCambiosAC("#txtLotePredISSSC_Mac", ["#txtDirPredISSSC_Mac"]);
    verificarCambiosAC("#txtNumeroPredISSSC_Mac", ["#txtDirPredISSSC_Mac"]);

    depCompDir("#txtDirSoliISSSC_Mac", [".clDirSoliISSSC_Mac"]);
    depCompDir("#txtDirReprISSSC_Mac", [".clDirReprISSSC_Mac"]); 
    depCompDir("#txtDirPredISSSC_Mac", [".clDirPredISSSC_Mac"]);
    
    $("#chkMismaProvDistPredISSSC_Mac").change(function () {
        if (valch("#chkMismaProvDistPredISSSC_Mac")) {//se copiaran los campos de solicitante
            $(".clPDDepPredISSSC_Mac").attr("disabled", true);
            $("#txtIdProvinciaPredISSSC_Mac").val($("#txtIdProvinciaSoliISSSC_Mac").val());
            $("#txtDescProvinciaPredISSSC_Mac").val($("#txtDescProvinciaSoliISSSC_Mac").val());
            $("#txtIdDistritoPredISSSC_Mac").val($("#txtIdDistritoSoliISSSC_Mac").val());
            $("#txtDescDistritoPredISSSC_Mac").val($("#txtDescDistritoSoliISSSC_Mac").val());
            $("#txtNumZonaPredISSSC_Mac").val($("#txtNumZonaSoliISSSC_Mac").val());
            $("#txtTipoZonaPredISSSC_Mac").val($("#txtTipoZonaSoliISSSC_Mac").val());
            $("#txtDescZonaPredISSSC_Mac").val($("#txtDescZonaSoliISSSC_Mac").val());
            $("#txtNumViaPredISSSC_Mac").val($("#txtNumViaSoliISSSC_Mac").val());
            $("#txtTipoViaPredISSSC_Mac").val($("#txtTipoViaSoliISSSC_Mac").val());
            $("#txtDescViaPredISSSC_Mac").val($("#txtDescViaSoliISSSC_Mac").val());
            $("#txtMznPredISSSC_Mac").val($("#txtMznSoliISSSC_Mac").val());
            $("#txtLotePredISSSC_Mac").val($("#txtLoteSoliISSSC_Mac").val());
            $("#txtNumeroPredISSSC_Mac").val($("#txtNumeroSoliISSSC_Mac").val());
            $("#txtRefDirPredISSSC_Mac").val($("#txtRefDirSoliISSSC_Mac").val());
            $("#txtDirPredISSSC_Mac").val($("#txtDirSoliISSSC_Mac").val());
            $("#btnAceptarDirPredISSSC_Mac").button("option", "disabled", true);
        } else {
            $(".clPDDepPredISSSC_Mac").attr("disabled", false);
            $(".clPDDepPredISSSC_Mac").val("");
            $("#btnAceptarDirPredISSSC_Mac").button("option", "disabled", false);
            $("#txtIdProvinciaPredISSSC_Mac").focus();
        }
    });
    saltoSiguiente("#txtMznPredISSSC_Mac","#txtLotePredISSSC_Mac");
    saltoSiguiente("#txtLotePredISSSC_Mac","#txtNumeroPredISSSC_Mac");
    saltoSiguiente("#txtNumeroPredISSSC_Mac","#btnAceptarDirPredISSSC_Mac");       
}

function iniciarISSSC_Mac(){        
    existeReprISSSC_Mac= false;
    
    $("#mensajeISSSC_Mac").html("");    
    $(".clServISSSC_Mac").attr("disabled",false);
    $(".clDatCompSoliISSSC_Mac").attr("disabled",false);
    $(".clDatCompReprISSSC_Mac").attr("disabled",false);
    $(".clDatCliReprISSSC_Mac").attr("disabled",true);
    
    adcoui("#btnBuscarSuministroISSSC_Mac", true);
    adcoui("#btnAceptarDirReprISSSC_Mac", false);
    adcoui("#btnImpSolISSSC_Mac", false);
    adcoui("#btnAceptarISSSC_Mac", true);
        
    $("#tabsISSSC_Mac").tabs("option", "selected", 0 );
    $("#tabsISSSC_Mac").tabs({
        disabled: false
    });
    $("#tabsISSSC_Mac").tabs({
        disabled: [TAB_ISSSC_Mac.REPRESENTANTE, TAB_ISSSC_Mac.COMPLEMENTARIOS]
    });
    $(".clDocCliSoliISSSC_Mac").attr("disabled", false);
    
    $(".clDocCliReprISSSC_Mac").attr("disabled", false);
    $(".clDocCliReprISSSC_Mac").attr("disabled", false);
    $("#btnBuscarClienteSoliISSSC_Mac").attr("value","BUSCAR");
    $("#txtDocSoliISSSC_Mac").attr("readonly",false);
   
    mdch("#chkTipoSoliISSSC_Mac", false);
    adco("#chkTipoSoliISSSC_Mac", true);
    mdch("#chkTipoSoliISSSC_Mac", false);    
    
    $('#txtNumSolISSSC_Mac').val("");        
    $('#txtDescZonalISSSC_Mac').val("");    
    $('#txtNumInscripcionISSSC_Mac').val("");
    
    $(".tdOculto").each(function(){
        $(this).hide();
    });
}

function cargarDatosInicioISSSC_Mac(){        
    cargaServiciosISSSC_Mac();
    cargaDataAutoComp(getListaAreaInicialISSSC_Mac(), "#txtIdAreaResISSSC_Mac", "#txtDescAreaResISSSC_Mac", "#txtObservacionISSSC_Mac",function(id){
        $("#txtHIdAreaResISSSC_Mac").val(id);
        $("#txtObservacionISSSC_Mac").focus();
    }, 1, "3032");
    
    cargaDataAutoComp(getProvinciasISSSC_Mac(), "#txtIdProvinciaSoliISSSC_Mac", "#txtDescProvinciaSoliISSSC_Mac", "#txtIdDistritoSoliISSSC_Mac", 
        function(idProvincia){
            obtenerDistritos(idProvincia, "0", "#txtIdDistritoSoliISSSC_Mac", "#txtDescDistritoSoliISSSC_Mac", "#txtNumZonaSoliISSSC_Mac", 
                function(idDistrito){
                    $(".clPDDepSoliISSSC_Mac").attr("disabled",false);
                    obtenerZonasViasISSSC_Mac(idProvincia, idDistrito, cargaZVDefaultSoliISSSC_Mac);
                    $("#txtNumZonaSoliISSSC_Mac").focus();
                }, null, true);
        });
        
    cargaDataAutoComp(getProvinciasISSSC_Mac(), "#txtIdProvinciaReprISSSC_Mac", "#txtDescProvinciaReprISSSC_Mac", "#txtIdDistritoReprISSSC_Mac", 
        function(idProvincia){
            obtenerDistritos(idProvincia, "0", "#txtIdDistritoReprISSSC_Mac", "#txtDescDistritoReprISSSC_Mac", "#txtNumZonaReprISSSC_Mac",
                function(idDistrito){
                    $(".clPDDepReprISSSC_Mac").attr("disabled",false);
                    obtenerZonasViasISSSC_Mac(idProvincia, idDistrito, cargaZVDefaultReprISSSC_Mac);
                    $("#txtNumZonaReprISSSC_Mac").focus();
                }, null,  true);
        });
        

    cargaDataListAuto(getListaManzanasMunicipalesISSSC_Mac(),"#datalistManzanasMuniISSSC_Mac","#txtMznSoliISSSC_Mac","#txtLoteSoliISSSC_Mac","8054",function(){
        verificarCambiosAC("#txtMznSoliISSSC_Mac", ["#txtDirSoliISSSC_Mac"]);
    });    

    cargaDataListAuto(getListaManzanasMunicipalesISSSC_Mac(),"#datalistManzanasMuniISSSC_Mac","#txtMznReprISSSC_Mac","#txtLoteReprISSSC_Mac","8054",function(){
        verificarCambiosAC("#txtMznReprISSSC_Mac", ["#txtDirReprISSSC_Mac"]);
    }); 
    
    cargaDataAutoComp(getProvinciasISSSC_Mac(), "#txtIdProvinciaPredISSSC_Mac", "#txtDescProvinciaPredISSSC_Mac", "#txtIdDistritoPredISSSC_Mac",
            function (idProvincia) {
                obtenerDistritos(idProvincia, "0", "#txtIdDistritoPredISSSC_Mac", "#txtDescDistritoPredISSSC_Mac", "#txtNumZonaPredISSSC_Mac",
                        function (idDistrito) {
                            $(".clDirPDISSSC_Mac").attr("disabled", false);
                            obtenerZonasViasISSSC_Mac(idProvincia, idDistrito, cargaZVDefaultPredISSSC_Mac);
                            $("#txtNumZonaPredISSSC_Mac").focus();
                        }, null, true);
            });
}

function getListaServiciosISSSC_Mac(){
    return "";
}

function evaluarFormParaRegistrarISSSC_Mac(){
    var evaluacion = evaluarPaginaISSSC_Mac();
    if(evaluacion.length>0){
        setMensaje("#mensajeISSSC_Mac",evaluacion, 3 );
        return;
    }
    var ok = "\u00BFDESEA GUARDAR LA SOLICITUD DE SERVICIO SIN COSTO?";    
    var msj = "<p></p><p align='center'><strong><span class='textUpper' style='font-size:9px'>"+ok+"</span></strong></p>";
    
    
    $("#dialog-GuardarISSSC_Mac").dialog('open'); 
    $("#dialog-GuardarISSSC_Mac").html(msj);    
}

function reiniciarFormISSSC_Mac(){
    $("#formISSSC_Mac").get(0).reset();
    $("#txtHNumInscripcionISSSC_Mac").val("");    
    $("#txtHCodMedidorISSSC_Mac").val("");    
    $("#txtNumInscripcionISSSC_Mac").attr("disabled",false);                
    $("#btnBuscarClienteSoliISSSC_Mac").button("option","disabled",false);
    $("#btnBuscarSuministroISSSC_Mac").button("option","disabled",false);
    $("#btnAddServicioISSSC_Mac").button("option","disabled",false);
    $("#btnBuscarClienteReprISSSC_Mac").button("option","disabled",false);        
    iniciarISSSC_Mac();    
    cargaServiciosISSSC_Mac();//Recargar la lista de servicios
    gotoHead();
     //reiniciamos campos predio
    $(".clPDDepPredISSSC_Mac").attr("disabled", false);
    $(".clPDDepPredISSSC_Mac").val("");
    $("#btnAceptarDirPredISSSC_Mac").button("option", "disabled", false);
    $("#txtIdProvinciaPredISSSC_Mac").focus();
    $("#chkMismaProvDistPredISSSC_Mac").attr("disabled", false);
    $("#txtLugarSolISSSC_Mac").html("SOLICITUD SE REGISTRAR&Aacute; EN " + $("#txtHDescProvinciaSolicitudISSSC_Mac").val() + " - " + $("#txtHDescDistritoSolicitudISSSC_Mac").val());
    usarProvDistrSuministroISSSC_Mac = false;
}

    
function cargaZVDefaultSoliISSSC_Mac(){
    cargaDataAutoCompConTipo(getListaZonasISSSC_Mac(), "#txtNumZonaSoliISSSC_Mac", "#txtDescZonaSoliISSSC_Mac","#txtTipoZonaSoliISSSC_Mac", "#txtNumViaSoliISSSC_Mac",2, null, function(){
        obtenerZonas($("#txtIdProvinciaSoliISSSC_Mac").val(), $("#txtIdDistritoSoliISSSC_Mac").val(), "#txtNumZonaSoliISSSC_Mac", "#txtTipoZonaSoliISSSC_Mac","#txtDescZonaSoliISSSC_Mac", "#txtNumViaSoliISSSC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSSC_Mac(), "#txtNumViaSoliISSSC_Mac", "#txtDescViaSoliISSSC_Mac","#txtTipoViaSoliISSSC_Mac", "#txtMznSoliISSSC_Mac",2, null, function(){
        obtenerVias($("#txtIdProvinciaSoliISSSC_Mac").val(), $("#txtIdDistritoSoliISSSC_Mac").val(), "#txtNumViaSoliISSSC_Mac", "#txtTipoViaSoliISSSC_Mac","#txtDescViaSoliISSSC_Mac", "#txtMznSoliISSSC_Mac", false);
    });
}


function cargaZVDefaultReprISSSC_Mac(){
    cargaDataAutoCompConTipo(getListaZonasISSSC_Mac(), "#txtNumZonaReprISSSC_Mac", "#txtDescZonaReprISSSC_Mac","#txtTipoZonaReprISSSC_Mac", "#txtNumViaReprISSSC_Mac",2, null, function(){
        obtenerZonas($("#txtIdProvinciaReprISSSC_Mac").val(), $("#txtIdDistritoReprISSSC_Mac").val(), "#txtNumZonaReprISSSC_Mac", "#txtTipoZonaReprISSSC_Mac","#txtDescZonaReprISSSC_Mac", "#txtNumViaReprISSSC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSSC_Mac(), "#txtNumViaReprISSSC_Mac", "#txtDescViaReprISSSC_Mac","#txtTipoViaReprISSSC_Mac", "#txtMznReprISSSC_Mac",2, null, function(){
        obtenerVias($("#txtIdProvinciaReprISSSC_Mac").val(), $("#txtIdDistritoReprISSSC_Mac").val(), "#txtNumViaReprISSSC_Mac", "#txtTipoViaReprISSSC_Mac","#txtDescViaReprISSSC_Mac", "#txtMznReprISSSC_Mac", false);
    });        
}

function cargaZVDefaultPredISSSC_Mac() {
    cargaDataAutoCompConTipo(getListaZonasISSSC_Mac(), "#txtNumZonaPredISSSC_Mac", "#txtDescZonaPredISSSC_Mac", "#txtTipoZonaPredISSSC_Mac", "#txtNumViaPredISSSC_Mac", 2, null, function () {
        obtenerZonas($("#txtIdProvinciaPredISSSC_Mac").val(), $("#txtIdDistritoPredISSSC_Mac").val(), "#txtNumZonaPredISSSC_Mac", "#txtTipoZonaPredISSSC_Mac", "#txtDescZonaPredISSSC_Mac", "#txtNumViaPredISSSC_Mac", false);
    });
    cargaDataAutoCompConTipo(getListaViasISSSC_Mac(), "#txtNumViaPredISSSC_Mac", "#txtDescViaPredISSSC_Mac", "#txtTipoViaPredISSSC_Mac", "#txtMznPredISSSC_Mac", 2, null, function () {
        obtenerVias($("#txtIdProvinciaPredISSSC_Mac").val(), $("#txtDescViaPredISSSC_Mac").val(), "#txtNumViaPredISSSC_Mac", "#txtTipoViaPredISSSC_Mac", "#txtDescViaPredISSSC_Mac", "#txtMznPredISSSC_Mac", false);
    });
}

function getListaServiciosISSSC_Mac(){
    return "";
}

function getListaZonasISSSC_Mac(){
    return "";
}

function getListaViasISSSC_Mac(){
    return "";
}

function obtenerZonasViasISSSC_Mac(t_idProvincia, t_idDistrito, funcionLLenado){
    ajaxGeneral("obtenerZonasPorProvinciaDistrito.htm", {
        idProvincia:t_idProvincia,
        idDistrito: t_idDistrito, 
        todos: false
    },                     
    function(){
        setMensaje("#mensajeISSSC_Mac", "Cargando Zonas ...", 1);
    }, function(datar){                        
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){                            
                getListaZonasISSSC_Mac = function(){
                    return eval(data);
                }; 
                ajaxGeneral("obtenerViasPorProvinciaDistrito.htm", {
                    idProvincia:t_idProvincia,
                    idDistrito: t_idDistrito, 
                    todos: false
                }, 
                function(){
                    setMensaje("#mensajeISSSC_Mac", "Cargando Vias ...", 1);
                }, function(datar){
                    ejecutarSuccessDefault(datar, 
                        function(mensaje, data){
                            getListaViasISSSC_Mac = function(){
                                return eval(data);
                            }
                            setMensaje("#mensajeISSSC_Mac", "Carga Completa", 2);
                            funcionLLenado();
                        }, 
                        function(mensaje){
                            setMensaje("#mensajeISSSC_Mac", ".: Error Al cargar Vias, no se puede continuar :.", 3);
                        }, function(mensaje){});
                }, function(){}, function(){}, true);
            }, 
            function(mensaje){
                setMensaje("#mensajeISSSC_Mac", ".: Error Al cargar Zonas, no se puede continuar :.", 3);
            }, function(mensaje){});
    }, function(){
        }, function(){}, true);
}

function checkCambiaTieneRepresentanteISSSC_Mac(){    
    if($("#chkTipoSoliISSSC_Mac").is(":checked")){
        $("#tabsISSSC_Mac").tabs("enable",TAB_ISSSC_Mac.REPRESENTANTE);
        if(existeReprISSSC_Mac === true){
            $("#tabsISSSC_Mac").tabs({
                disabled: [5]
            });                
            $("#dialog-NuevoReprISSSC_Mac").dialog("open");
        }
    }            
    else{
        $("#tabsISSSC_Mac").tabs("disable",TAB_ISSSC_Mac.REPRESENTANTE);
    }
}

function evaluarPaginaISSSC_Mac(){
    //EN SERVICIOS    
    if(!isNotVacio($("#txtDescServicioISSSC_Mac").val())){
        $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.SERVICIOS );
        $("#txtIdServicioISSSC_Mac").focus();
        return "NO SE HA ELEGIDO SERVICIO";
    }
    
    var numServicio = parseInt($("#txtIdServicioISSSC_Mac").val());
    for(var i in listaServiciosISSSC_Mac){
        if(listaServiciosISSSC_Mac[i].id === numServicio){
            if(listaServiciosISSSC_Mac[i].idTipoCliente===TIPO_CLIENTE.CLIENTE){
                var numInscripcion = $("#txtHNumInscripcionISSSC_Mac").val();
                if(numInscripcion.length===0){
                    $("#txtNumInscripcionISSSC_Mac").focus();
                    return "SERVICIO ELEGIDO ES S&Oacute;LO PARA CLIENTES, INGRESE UN SUMINISTRO";
                    break;
                }
            }
        }
    }
    
    if($("#txtDescAreaResISSSC_Mac").val().length===0){
        $("#txtIdAreaResISSSC_Mac").focus();
        return "INGRESE AREA RESPONSABLE";
    }

    //EN SOLICITANTE
    var compSoli = [];
    compSoli.push({
        id:"#txtDocSoliISSSC_Mac",
        descripcion:"NUM_DOC"
    });
    
    if($("#txtIdTipoDocSoliISSSC_Mac").val()!==TIPO_DOCUMENTO.RUC){   
        compSoli.push({
            id:"#txtNombresSoliISSSC_Mac",
            descripcion:"NOMBRES"
        },{
            id:"#txtApePatSoliISSSC_Mac",
            descripcion:"APELLIDO_PATERNO"
        },{
            id:"#txtApeMatSoliISSSC_Mac",
            descripcion:"APELLIDO_MATERNO"
        });
    }else{
        compSoli.push({
            id:"#txtRazSocialSoliISSSC_Mac",
            descripcion:"RAZON_SOCIAL"
        });
        if($("#txtEstablecimientoSoliISSSC_Mac").is(":disabled")!== true)
        {
            compSoli.push({
                id:"#txtEstablecimientoSoliISSSC_Mac",
                descripcion:"ESTABLECIMIENTO"
            });
        }
    }    
    
    var mensajeSoli = evaluarCamposVacios(compSoli);
    if($.trim(mensajeSoli).length !==0){  
        $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.SOLICITANTE );
        return "CAMPOS FALTANTES EN SOLICITANTE: "+mensajeSoli;
    }
    
    if($("#txtIdTipoDocSoliISSSC_Mac").val()==2){
        if(!$("#chkTipoSoliISSSC_Mac").is(":checked")){
            $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.SOLICITANTE );
            return "SOLICITANTE: EL SOLICITANTE NO ES PERSONA NATURAL, NECESITA INGRESAR EL REPRESENTANTE";
        }        
    }
    
    if(isNotVacio($("#txtEmailSolISSSC_Mac").val())){    
        if(!valida_email($("#txtEmailSolISSSC_Mac").val())){
            var salida= "";
            salida=salida+"CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
            $("#txtEmailSolISSSC_Mac").focus();            
            return ""+salida;
        }
    }
    
    if($.trim(evaluarCamposVacios([{
        id:"#txtDirSoliISSSC_Mac",
        descripcion:"DIRECCI&Oacute;N"
    }])).length !==0){
        $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.SOLICITANTE );
        $("#txtIdProvinciaSoliISSSC_Mac").val();
        return "CAMPOS FALTANTES EN SOLICITANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }
    
    //EN REPRESENTANTE        
    if($("#chkTipoSoliISSSC_Mac").is(":checked")){
        if($.trim(evaluarCamposVacios([{
            id:"#txtDirReprISSSC_Mac",
            descripcion:"DIRECCION"
        }])).length !==0){
            return "CAMPOS FALTANTES EN REPRESENTANTE: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
        }       
        
        if(isNotVacio($("#txtEmailReprISSSC_Mac").val())){
            if(!valida_email($("#txtEmailReprISSSC_Mac").val())){
                var salida= "";
                salida=salida+"CORREO ELECTR&Oacute;NICO NO V&Aacute;LIDO";
                $("#txtEmailReprISSSC_Mac").focus();            
                return ""+salida;
            }        
        }
        
        var compRepr = [
        {
            id:"#txtIdTipoDocReprISSSC_Mac",
            descripcion:"TIPO_DOCUMENTO"
        },

        {
            id:"#txtDocReprISSSC_Mac",
            descripcion:"NUM_DOC"
        },

        {
            id:"#txtNombresReprISSSC_Mac",
            descripcion:"NOMBRES"
        },

        {
            id:"#txtApePatReprISSSC_Mac",
            descripcion:"APELLIDO_PATERNO"
        },

        {
            id:"#txtApeMatReprISSSC_Mac",
            descripcion:"APELLIDO_MATERNO"
        },

        {
            id:"#txtDirReprISSSC_Mac",
            descripcion:"DIRECCI&Oacute;N"
        }];
    
        var mensajeRepr = evaluarCamposVacios(compRepr);
        if($.trim(mensajeRepr).length !==0){  
            $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.REPRESENTANTE);
            return "CAMPOS FALTANTES EN REPRESENTANTE: "+mensajeRepr;
        }
    }
    //EN PREDIO
    if ($.trim(evaluarCamposVacios([{
            id: "#txtDirPredISSSC_Mac",
            descripcion: "DIRECCI&Oacute;N"
        }])).length !== 0) {
        $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.PREDIO);
        $("#txtIdProvinciaPredISSSC_Mac").val();
        return "CAMPOS FALTANTES EN PREDIO: DIRECCI&Oacute;N, LLENE LOS CAMPOS NECESARIOS Y ACEPTE DIRECCI&Oacute;N";
    }
    //EN COMPLEMENTARIOS
    var numServicio = $("#txtHIdServicioISSSC_Mac").val();
    if(numServicio.toString()===SERVICIOS.DENUNCIA_POR_ROBO_MEDIDOR_AGUA.toString()){
        if(!isNotVacio($("#txtHCodMedidorISSSC_Mac").val())){
            return "EL SUMINISTRO NO TIENE MEDIDOR ASIGNADO";
        }
        var compCompl = [
        {
            id: "#txtIdMedidorCompISSSC_Mac",
            descripcion: "COD._MEDIDOR"
        },{
            id: "#txtFechaRobadoMedidorCompISSSC_Mac",
            descripcion: "FECHA_ROBADO"
        }];
        var pestSelec = $("#tabsISSSC_Mac").tabs("option", "selected" );
        $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.COMPLEMENTARIOS);
        var mensajeComp = evaluarCamposVacios(compCompl);
        if($.trim(mensajeComp).length !==0){  
            $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.COMPLEMENTARIOS);
            return "CAMPOS FALTANTES EN COMPLEMENTARIOS: "+mensajeComp;
        }
        $("#tabsISSSC_Mac").tabs("option", "selected", pestSelec);
    }
    if(numServicio.toString()===SERVICIOS.SOLICITUD_VERIFICACION_POSTERIOR.toString()){
        var compCompl = [
        {
            id: "#txtNumTipoUvmSoliISSSC_Mac",
            descripcion: "TIPO_UVM"
        },{
            id: "#txtMontoUvmCompISSSC_Mac",
            descripcion: "MONTO_UVM"
        }];
        var pestSelec = $("#tabsISSSC_Mac").tabs("option", "selected" );
        $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.COMPLEMENTARIOS);
        var mensajeComp = evaluarCamposVacios(compCompl);
        if($.trim(mensajeComp).length !==0){  
            $("#tabsISSSC_Mac").tabs("option", "selected", TAB_ISSSC_Mac.COMPLEMENTARIOS);
            return "CAMPOS FALTANTES EN COMPLEMENTARIOS: "+mensajeComp;
        }
        $("#tabsISSSC_Mac").tabs("option", "selected", pestSelec);
    }
    return "";
}

function getDataFromServiciosISSSC_Mac(){    
    var list = [{
        numServicio : $("#txtHIdServicioISSSC_Mac").val(),
        cantidad : 1,
        costo : 0
    }];
    return list;
}

function getIdTipoSolicitanteISSSC_Mac(){
    var idTipoSolicitanteT;
    if($("#chkTipoSoliISSSC_Mac").is(":checked")){
        idTipoSolicitanteT=TIPO_SOLICITANTE.REPRESENTANTE;
       
    }else{
        idTipoSolicitanteT=TIPO_SOLICITANTE.TITULAR;
    }   
    return idTipoSolicitanteT;
}


function guardarSolicitudServicioISSSC_Mac(){    
    var data = {};    
    var arrayServicios = getDataFromServiciosISSSC_Mac();    
    var objDatSoli = getDataFromSoliISSSC_Mac();
    var objDatRepr = getDataFromReprISSSC_Mac();
    var objDatPred = getDataFromPredISSSC_Mac();
        
    data.idProvincia = usarProvDistrSuministroISSSC_Mac ? $("#txtIdProvinciaPredISSSC_Mac").val() : $("#txtHIdProvinciaSolicitudISSSC_Mac").val();
    data.idDistrito = usarProvDistrSuministroISSSC_Mac ? $("#txtIdDistritoPredISSSC_Mac").val() : $("#txtHIdDistritoSolicitudISSSC_Mac").val();
    data.idTipoSolicitanteT=getIdTipoSolicitanteISSSC_Mac();
    data.observacion=$("#txtObservacionISSSC_Mac").val();
    data.areaDerivar=$("#txtHIdAreaResISSSC_Mac").val(); 
    data.datosComplementariosSolicitante=objDatSoli;
    if($("#chkTipoSoliISSSC_Mac").is(":checked")){
        data.datosComplementariosRepresentante=objDatRepr;       
    }    
    data.datosComplementariosPredio=objDatPred;   
    data.listaServicios=arrayServicios;    
    data.numInscripcion=$("#txtHNumInscripcionISSSC_Mac").val();
    if($("#txtHIdServicioISSSC_Mac").val() == SERVICIOS.DENUNCIA_POR_ROBO_MEDIDOR_AGUA.toString()){
        data.idMedidorRobado = $("#txtHCodMedidorISSSC_Mac").val(),
        data.fechaRobado = $("#txtFechaRobadoMedidorCompISSSC_Mac").val(),
        data.complementarios = true;
    }
    if($("#txtHIdServicioISSSC_Mac").val() == SERVICIOS.SOLICITUD_VERIFICACION_POSTERIOR.toString()){
        data.idCorrUVM=$("#txtNumTipoUvmSoliISSSC_Mac").val();
        data.montoUVM=$("#txtMontoUvmCompISSSC_Mac").val();
    }
    var exito = false;    
    var url = "registrarSolicitudServicioSinCosto.htm";   
   
    ajaxGeneral(url,  {
        datos:JSON.stringify(data)
    }, function(){
        $("#mensajeISSSC_Mac").html("<span class='lbinfo'>GUARDANDO...</span>");
        $("#btnAceptarISSSC_Mac").button("option","disabled",true);
        $("#txtIdCorrZonalISSSC_Mac").attr("disabled",true);        
        $("#txtNumInscripcionISSSC_Mac").attr("disabled",true);
        $("#txtNumSolAnteriorISSSC_Mac").attr("disabled",true);
        $("#btnBuscarXNumContratoISSSC_Mac").button("option","disabled",true);
        $("#btnBuscarSuministroISSSC_Mac").button("option","disabled",true);
        $("#btnBuscarSolAnteriorISSSC_Mac").button("option","disabled",true);
        $("#btnSalirISSSC_Mac").button("option","disabled",true);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){
                exito=true;
                $("#btnImpSolISSSC_Mac").button("option","disabled",false);                
                var dataJSON = JSON.parse(data);
                $("#txtNumSolISSSC_Mac").val(dataJSON.numSolicitud); 
                if(dataJSON.generaRecibo===true){
                    adcoui("#btnImpRcbISSSC_Mac", true);
                }
                $("#mensajeISSSC_Mac").html(mensaje);
                $("#btnImpSolISSSC_Mac").focus();
            }, function(mensaje){
                $("#mensajeISSSC_Mac").html(mensaje);
                $("#btnAceptarISSSC_Mac").focus();
            }, function(mensaje){
                $("#mensajeISSSC_Mac").html(mensaje);
                $("#btnAceptarISSSC_Mac").focus();
            });
    }, 
    function(a,b,errorThrow){
        $("#mensajeISSSC_Mac").html(errorThrow);
    }, 
    function(){
        $("#btnAceptarISSSC_Mac").button("option","disabled",exito);        
        $("#btnBuscarXNumContratoISSSC_Mac").button("option","disabled",exito);
        $("#btnBuscarSuministroISSSC_Mac").button("option","disabled",exito);
        $("#btnBuscarSolAnteriorISSSC_Mac").button("option","disabled",exito);
        adcoui("#btnSalirISSSC_Mac", true);
    }
    );
}    

function getDataFromSoliISSSC_Mac(){
    var objDatComp={};       
    if($("#txtIdTipoDocSoliISSSC_Mac").val()==2){
        objDatComp.nombre=$("#txtRazSocialSoliISSSC_Mac").val();
        objDatComp.establecimiento=$("#txtEstablecimientoSoliISSSC_Mac").val();
        objDatComp.apeMat="";
        objDatComp.apePat="";
    }else{
        objDatComp.nombre=$("#txtNombresSoliISSSC_Mac").val();
        objDatComp.apeMat=$("#txtApeMatSoliISSSC_Mac").val();
        objDatComp.apePat=$("#txtApePatSoliISSSC_Mac").val();
        objDatComp.establecimiento="";
    }
    objDatComp.apeMat=$("#txtApeMatSoliISSSC_Mac").val();
    objDatComp.apePat=$("#txtApePatSoliISSSC_Mac").val();
    objDatComp.codigo=$("#txtDocSoliISSSC_Mac").val();
    objDatComp.dir=$("#txtDirSoliISSSC_Mac").val();
    objDatComp.dist=$("#txtIdDistritoSoliISSSC_Mac").val();
    objDatComp.prov=$("#txtIdProvinciaSoliISSSC_Mac").val();
    objDatComp.tipoComp="1";
    objDatComp.tipoDoc=$("#txtIdTipoDocSoliISSSC_Mac").val();
    objDatComp.lote=$("#txtLoteSoliISSSC_Mac").val();
    objDatComp.mzn=$("#txtMznSoliISSSC_Mac").val();        
    objDatComp.numMun=$("#txtNumeroSoliISSSC_Mac").val();
    objDatComp.numVia=$("#txtNumViaSoliISSSC_Mac").val();
    objDatComp.numZona=$("#txtNumZonaSoliISSSC_Mac").val();
    objDatComp.telcel=$("#txtTelCellSoliISSSC_Mac").val();
    objDatComp.telfijo=$("#txtTelFijoSoliISSSC_Mac").val();        
    objDatComp.email=$("#txtEmailSolISSSC_Mac").val();
    objDatComp.ref=$("#txtRefDirSoliISSSC_Mac").val();
    return objDatComp;
}

function getDataFromPredISSSC_Mac(){
    var objDatComp = new Object();
    objDatComp.nombre = "";
    objDatComp.establecimiento = "";
    objDatComp.apeMat = "";
    objDatComp.apePat = "";
    objDatComp.tipoComp = "3";

    objDatComp.codigo = "";
    objDatComp.dir = $("#txtDirPredISSSC_Mac").val();
    objDatComp.dist = $("#txtIdDistritoPredISSSC_Mac").val();
    objDatComp.prov = $("#txtIdProvinciaPredISSSC_Mac").val();
    objDatComp.tipoDoc = "";
    objDatComp.lote = $("#txtLotePredISSSC_Mac").val();
    objDatComp.mzn = $("#txtMznPredISSSC_Mac").val();
    objDatComp.numMun = $("#txtNumeroPredISSSC_Mac").val();
    objDatComp.numVia = $("#txtNumViaPredISSSC_Mac").val();
    objDatComp.numZona = $("#txtNumZonaPredISSSC_Mac").val();
    objDatComp.telcel = "";
    objDatComp.telfijo = "";
    objDatComp.email = "";
    objDatComp.ref = $("#txtRefDirPredISSSC_Mac").val();
    return objDatComp;
}

function getDataFromReprISSSC_Mac(){
    var objDatComp= {}; 
    objDatComp.apeMat=$("#txtApeMatReprISSSC_Mac").val();
    objDatComp.apePat=$("#txtApePatReprISSSC_Mac").val();
    objDatComp.codigo=$("#txtDocReprISSSC_Mac").val();
    objDatComp.dir=$("#txtDirReprISSSC_Mac").val();
    objDatComp.dist=$("#txtIdDistritoReprISSSC_Mac").val();
    objDatComp.prov=$("#txtIdProvinciaReprISSSC_Mac").val();
    objDatComp.tipoComp="2";
    objDatComp.tipoDoc=$("#txtIdTipoDocReprISSSC_Mac").val();
    objDatComp.lote=$("#txtLoteReprISSSC_Mac").val();
    objDatComp.mzn=$("#txtMznReprISSSC_Mac").val();
    objDatComp.nombre=$("#txtNombresReprISSSC_Mac").val();
    objDatComp.numMun=$("#txtNumeroReprISSSC_Mac").val();
    objDatComp.numVia=$("#txtNumViaReprISSSC_Mac").val();
    objDatComp.numZona=$("#txtNumZonaReprISSSC_Mac").val();
    objDatComp.telcel=$("#txtTelCellReprISSSC_Mac").val();
    objDatComp.telfijo=$("#txtTelFijoReprISSSC_Mac").val();
    objDatComp.email=$("#txtEmailReprISSSC_Mac").val();
    objDatComp.ref=$("#txtRefDirReprISSSC_Mac").val();
    return objDatComp;
}

function getDataFromComplISSSC_Mac(numServicio){
    var objDatCompl = {};    
    switch(numServicio){
        case SERVICIOS.DENUNCIA_POR_ROBO_MEDIDOR_AGUA.toString():
            objDatCompl.idMedidor = $("#txtHCodMedidorISSSC_Mac").val(),
            objDatCompl.fechaRobado = $("#txtFechaRobadoMedidorCompISSSC_Mac").val()    
            break;
    }    
    return objDatCompl;
}
//
function buscarSuministroISSSC_Mac(){ 
    var exito= false;
    ajaxGeneral("obtenerDatosSuministro.htm", {
        numInscripcion:$("#txtNumInscripcionISSSC_Mac").val()
    }, 
    function(){
        $("#btnBuscarSuministroISSSC_Mac").button("option","disabled",true);
        $("#btnAceptarISSSC_Mac").button("option","disabled",true);
        $("#btnSalirISSSC_Mac").button("option","disabled",true);
        setMensaje("#mensajeISSSC_Mac","BUSCANDO SUMINISTRO...",1);
    }, 
    function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje,datar){ 
                var data = JSON.parse(datar);
                reiniciarFormISSSC_Mac();
                cargaDatosFromSuministroISSSC_Mac(data);
                setMensaje("#mensajeISSSC_Mac",mensaje,0);                
                exito = true;                
                $("#txtIdServicioISSSC_Mac").focus();                
            }, 
            function(mensaje){
                setMensaje("#mensajeISSSC_Mac",mensaje,0);
                $("#txtNumInscripcionISSSC_Mac").focus();
            },
            function(mensaje){
                setMensaje("#mensajeISSSC_Mac",mensaje,0);                 
                $("#txtNumInscripcionISSSC_Mac").focus();
            });
    }, 
    function(a,b,errorThrow){
        setMensaje("#mensajeISSSC_Mac",errorThrow,0);
    }, 
    function(){
        $("#btnBuscarSuministroISSSC_Mac").button("option","disabled",exito);
        $("#txtNumInscripcionISSSC_Mac").attr("disabled",exito);
        adcoui("#btnAceptarISSSC_Mac", true);
        adcoui("#btnSalirISSSC_Mac", true);
    }
    );
}

function cargaDatosFromSuministroISSSC_Mac(data){    
    var numInscripcion= data.numInscripcion;    
    $("#txtNumInscripcionISSSC_Mac").val(numInscripcion);
    $("#txtHNumInscripcionISSSC_Mac").val(numInscripcion);    
    $("#txtNumInscripcionISSSC_Mac").attr("disabled",true);
    $("#txtHCodMedidorISSSC_Mac").val(data.idMedidor);
    
    var dataTitular = data.titular;
    //dataTitular.dt = data.direccionTitular;
    dataTitular.descEstablecimiento = data.descripcionEstablecimientoCliente;
    //var dataPredio = data.direccionPredio;
    var dataDireccionTitular = data.direccionTitular;
    llenaCamposSoliISSSC_Mac(dataTitular, dataDireccionTitular); 
    llenarDatosPredio_ISSSC_Mac(data.direccionPredio);
    dhTabs("#tabsISSSC_Mac", [TAB_ISSSC_Mac.REPRESENTANTE,TAB_ISSSC_Mac.COMPLEMENTARIOS]);
}

function llenaCamposSoliISSSC_Mac(dataTitular, dataDireccionTitular){    
    
    $("#txtDocSoliISSSC_Mac").val(dataTitular.tbClientePK.idCliente); 
    asignarValorAC("#txtIdTipoDocSoliISSSC_Mac", "#txtDescTipoDocSoliISSSC_Mac", dataTitular.tbClientePK.idTipoDocumentoT);
    if(dataTitular.tbClientePK.idTipoDocumentoT.toString() === TIPO_DOCUMENTO.RUC){
        $("#txtRazSocialSoliISSSC_Mac").val(dataTitular.nombreCompletoCliente);
        $("#txtEstablecimientoSoliISSSC_Mac").val(dataTitular.descEstablecimiento);
    } 
    else{
        $("#txtNombresSoliISSSC_Mac").val(dataTitular.nombreCliente);
        $("#txtApePatSoliISSSC_Mac").val(dataTitular.apellidoPaterno);
        $("#txtApeMatSoliISSSC_Mac").val(dataTitular.apellidoMaterno);
    }
    
    $("#txtTelCellSoliISSSC_Mac").val(dataTitular.celularCliente);
    $("#txtTelFijoSoliISSSC_Mac").val(dataTitular.telefonoCliente);
    $("#txtEmailSolISSSC_Mac").val(dataTitular.emailCliente);
    
    $("#txtIdProvinciaSoliISSSC_Mac").val(dataDireccionTitular.idProvincia);
    $("#txtDescProvinciaSoliISSSC_Mac").val(dataDireccionTitular.descProvincia);
    $("#txtIdDistritoSoliISSSC_Mac").val(dataDireccionTitular.idDistrito);
    $("#txtDescDistritoSoliISSSC_Mac").val(dataDireccionTitular.descDistrito);    
    $("#txtNumZonaSoliISSSC_Mac").val(dataDireccionTitular.numZona);
    $("#txtTipoZonaSoliISSSC_Mac").val(dataDireccionTitular.tipoZona);
    $("#txtDescZonaSoliISSSC_Mac").val(dataDireccionTitular.descZona);
    $("#txtNumViaSoliISSSC_Mac").val(dataDireccionTitular.numVia);
    $("#txtTipoViaSoliISSSC_Mac").val(dataDireccionTitular.tipoVia);
    $("#txtDescViaSoliISSSC_Mac").val(dataDireccionTitular.descVia);
    $("#txtMznSoliISSSC_Mac").val(dataDireccionTitular.manzana);
    $("#txtLoteSoliISSSC_Mac").val(dataDireccionTitular.lote=="0"?"":dataDireccionTitular.lote);
    $("#txtNumeroSoliISSSC_Mac").val(dataDireccionTitular.numero=="0"?"":dataDireccionTitular.numero);
    $("#txtRefDirSoliISSSC_Mac").val(dataDireccionTitular.referencia);
    $("#txtDirSoliISSSC_Mac").val(dataDireccionTitular.direccionCompleta);
        
    verificarTipoDocCliente(dataTitular.tbClientePK.idTipoDocumentoT,"#txtDocSoliISSSC_Mac",".trPersonaSoliISSSC_Mac",".trInstitucionSoliISSSC_Mac");
    
    $(".clDatCliSoliISSSC_Mac").attr("disabled",false);
    adcoui("#btnAceptarDirSoliISSSC_Mac", true);
    $(".clDocCliSoliISSSC_Mac").attr("disabled",true);
    $(".clCliSoliISSSC_Mac").attr("disabled",true);    
    $("#btnBuscarClienteSoliISSSC_Mac").button("option", "disabled",true);
}

function cargaServiciosISSSC_Mac(){
    ajaxGeneral("obtenerServiciosSinCosto.htm",{},function(){
        setMensaje("#mensajeISSSC_Mac", "Cargando Servicios sin costos...", 1);
    }, function(datar){
        ejecutarSuccessDefault(datar, 
            function(mensaje, data){
                getListaServiciosISSSC_Mac=function(){
                    return eval(data);
                };
                setMensaje("#mensajeISSSC_Mac", "", 1);
                listaServiciosISSSC_Mac=$("#txtHNumInscripcionISSSC_Mac").val()!==""?getListaServiciosISSSC_Mac()
                :$.grep(getListaServiciosISSSC_Mac(),function(servicio){
                    return !(servicio.id===SERVICIOS.DENUNCIA_POR_ROBO_MEDIDOR_AGUA);
                });
                cargaDataAutoComp(listaServiciosISSSC_Mac, "#txtIdServicioISSSC_Mac", "#txtDescServicioISSSC_Mac", "#txtIdAreaResISSSC_Mac", function(id){        
                    var tbServicio ={};
                    tbServicio = getItemFromLisObjtWithID(getListaServiciosISSSC_Mac(),id);
                    asignarValorAC("#txtIdAreaResISSSC_Mac", "#txtDescAreaResISSSC_Mac", tbServicio.area);
                    $("#txtIdAreaResISSSC_Mac").focus();
                    $("#txtHIdServicioISSSC_Mac").val(id);
                    $("#txtHIdAreaResISSSC_Mac").val(tbServicio.area);                    
                    verificarServicioSeleccionadoISSSC_Mac(id);
                },2, null, function(){
                    cargaServiciosISSSC_Mac();
                });
                $("#txtNumInscripcionISSSC_Mac").focus();
            }, 
            function(mensaje){}, function(mensaje){});
    }, function(){}, function(){}, true);
}

function verificarServicioSeleccionadoISSSC_Mac(numServicio){
    //Verificar si el servicio seleccionado es ROBO DE MEDIDOR   
    var parametros = [];
    if(numServicio.toString()===SERVICIOS.DENUNCIA_POR_ROBO_MEDIDOR_AGUA.toString()){
        $(".tdOculto").each(function(){
            $(this).show();
        });
        if(isNotVacio($("#txtHCodMedidorISSSC_Mac").val())){
            parametros = [{
                key: "idMedidor",
                value: $("#txtHCodMedidorISSSC_Mac").val(),
                tipoDato: TIPO_DATO.STRING
            }];
        }        
        ajaxGeneral("viewComplementariosSolicitudServicio.htm", {
            numServicio: numServicio.toString(),
            parametros:JSON.stringify(parametros)
        }, function(){}, function(d,e){
            $("#tabsCompISSSC_Mac").html(d);
            $("#tabsISSSC_Mac").tabs("enable", TAB_ISSSC_Mac.COMPLEMENTARIOS);
        },function(){},function(){}, true);
    }else if(numServicio.toString()===SERVICIOS.SOLICITUD_VERIFICACION_POSTERIOR.toString()){
         ajaxGeneral("viewComplementariosSolicitudServicio.htm", {
            numServicio: numServicio.toString(),
            tiposUVM:JSON.stringify(getListaUVMMac())
        }, function(){}, function(d,e){
            $("#tabsCompISSSC_Mac").html(d);
            $("#tabsISSSC_Mac").tabs("enable", TAB_ISSSC_Mac.COMPLEMENTARIOS);
        },function(){},function(){}, true);   
    }else{
        $("#tabsCompISSSC_Mac").html("");
        $("#tabsISSSC_Mac").tabs("disable", TAB_ISSSC_Mac.COMPLEMENTARIOS);
    }
}

function llenarDatosPredio_ISSSC_Mac(direccionPredio) {
    $(".clPDDepPredISSSC_Mac").attr("disabled", true);
    $("#chkMismaProvDistPredISSSC_Mac").attr("disabled", true);
    $("#txtIdProvinciaPredISSSC_Mac").val(direccionPredio.idProvincia);
    $("#txtDescProvinciaPredISSSC_Mac").val(direccionPredio.descProvincia);
    $("#txtIdDistritoPredISSSC_Mac").val(direccionPredio.idDistrito);
    $("#txtDescDistritoPredISSSC_Mac").val(direccionPredio.descDistrito);
    $("#txtNumZonaPredISSSC_Mac").val(direccionPredio.numZona);
    $("#txtTipoZonaPredISSSC_Mac").val(direccionPredio.tipoZona);
    $("#txtDescZonaPredISSSC_Mac").val(direccionPredio.descZona);
    $("#txtNumViaPredISSSC_Mac").val(direccionPredio.numVia);
    $("#txtTipoViaPredISSSC_Mac").val(direccionPredio.tipoVia);
    $("#txtDescViaPredISSSC_Mac").val(direccionPredio.descVia);
    $("#txtMznPredISSSC_Mac").val(direccionPredio.manzana);
    $("#txtLotePredISSSC_Mac").val(direccionPredio.lote);
    $("#txtNumeroPredISSSC_Mac").val(direccionPredio.numero);
    $("#txtRefDirPredISSSC_Mac").val(direccionPredio.referencia);
    $("#txtDirPredISSSC_Mac").val(direccionPredio.direccionCompleta);
    $("#btnAceptarDirPredISSSC_Mac").button("option", "disabled", true);
    //cambiamos mensaje de lugar de registro de solicitud
    if (direccionPredio.idProvincia != $("#txtHIdProvinciaSolicitudISSSC_Mac").val() || direccionPredio.idDistrito != $("#txtHIdDistritoSolicitudISSSC_Mac").val()) {
        usarProvDistrSuministroISSSC_Mac = true;
        $("#txtLugarSolISSSC_Mac").html("AL SELECCIONAR SUMINISTRO, LA <strong>SOLICITUD SE REGISTRAR&Aacute; EN " + direccionPredio.descProvincia + " - " + direccionPredio.descDistrito + "</strong>");
    }
}
