function iniciaRecuperoDesagueIndustrialNoFacturadoRDINF_VMA(){
    crearComponentesRDINF_VMA();
    asignarEventosRDINF_VMA();    
    iniciarRDINF_VMA();
}

function crearComponentesRDINF_VMA(){
    $("#btnBuscarRDINF_VMA").button();
    estilizaBoton("#btnBuscarRDINF_VMA", BTN.BUSCAR);
    $("#btnGuardarRDINF_VMA").button();
    estilizaBoton("#btnGuardarRDINF_VMA", BTN.GUARDAR);
    $("#btnCerrarRDINF_VMA").button();
    estilizaBoton("#btnCerrarRDINF_VMA", BTN.CANCELAR);
    
    crearDialogMensajeConfirmacion("#dialog-confirmaRecuperoRDINF_VMA",null,
        function(){
                guardarRecuperoRDINF_VMA();
        },
        null ,"&#191; DESA CARGAR RECUPERO DE DESAG\xDCE INDUSTRIAL NO FACTURADO?" );
        
    crearDialogMensajeConfirmacion("#dialog-salirRecuperoRDINF_VMA", null,function(){
         cerrarPestania();
    },null,"&#191; DESEA SALIR DE RECUPERO DESAG\xDCE INDUSTRIAL NO FACTURADO?");
}

function asignarEventosRDINF_VMA(){
    $("#btnBuscarRDINF_VMA").click(function(){        
        setMensaje("#mensajeRDINF_VMA","","");
        if($("#txtNumInscripcionRDINF_VMA").val().length===0){
            setMensaje("#mensajeRDINF_VMA","INGRESE SUMINISTRO", MSG.FRACASO);
            $("#txtNumInscripcionRDINF_VMA").focus();
            return;
        }else{
            buscarSuministroRecuperoDesIndNoFacturadoRDINF_VMA();            
        }      
    });
    $("#btnGuardarRDINF_VMA").click(function(){
        if($("#txtMontoRecuperoRDINF_VMA").val().length===0){
            setMensaje("#mensajeRDINF_VMA","INGRESE MONTO A RECUPERAR", MSG.FRACASO);
            $("#txtMontoRecuperoRDINF_VMA").focus();
            return;
        }
        $("#dialog-confirmaRecuperoRDINF_VMA").dialog("open");
    });
        
    saltoSiguiente("#txtNumInscripcionRDINF_VMA","#btnBuscarRDINF_VMA", 'num');
    saltoSiguiente("#txtMontoRecuperoRDINF_VMA","#btnGuardarRDINF_VMA", 'num', 2);
    
    buscaEscogeSuministro({
        input:"#txtNumInscripcionRDINF_VMA",
        btn:"#btnBuscarRDINF_VMA"
    });
    $("#btnCerrarRDINF_VMA").click(function(){
        $("#dialog-salirRecuperoRDINF_VMA").dialog("open");
    });
}

function iniciarRDINF_VMA(){
    $("#txtNumInscripcionRDINF_VMA").focus();
    adcoui("#btnGuardarRDINF_VMA", false);
    adco("#txtMontoRecuperoRDINF_VMA", false);
}

function buscarSuministroRecuperoDesIndNoFacturadoRDINF_VMA(){
    ajaxGeneral("buscarSuministroEmitirInspeccionVMA.htm",  {
        numInscripcion:$("#txtNumInscripcionRDINF_VMA").val()
    },
    function(){
        adcoui("#btnBuscarRDINF_VMA", false);
        adcoui("#btnGuardarRDINF_VMA", false);
        limpiarCamposRDINF_VMA();
        setMensaje("#mensajeRDINF_VMA","BUSCANDO SUMINISTRO ...",1);                            
    }, function(datare){
        ejecutarSuccessDefault(datare, 
            function(mensaje, datare){
                var datar=JSON.parse(datare);
                $("#mensajeRDINF_VMA").html(mensaje);
                llenarCamposSuministroRDINF_VMA(datar);
                $("#btnGuardarRDINF_VMA").button("option","disabled",false);
                adco("#txtMontoRecuperoRDINF_VMA", true);
                $("#txtMontoRecuperoRDINF_VMA").focus();
            }, function(mensaje){
                $("#txtNumInscripcionRDINF_VMA").focus();
                $("#mensajeRDINF_VMA").html(mensaje);
            }, function(mensaje){
                $("#txtNumInscripcionRDINF_VMA").focus();
                $("#mensajeRDINF_VMA").html(mensaje);
            });
    }, 
    function(jqXHR, textStatus, mensaje){
        $("#mensajeRDINF_VMA").html(mensaje);
    }, 
    function(){ 
        $("#btnBuscarRDINF_VMA").button("option","disabled",false); 
    });
}

function llenarCamposSuministroRDINF_VMA(datar){
    $("#txtnum_inscripcionRDINF_VMA").val(datar.numInscripcion);
    $("#txtNombreRDINF_VMA").val(datar.nombreCliente);
    $("#txtTipoSuministroRDINF_VMA").val(datar.idTipoSuministro+" - "+datar.descTipoSuministro);
    $("#txtDirRDINF_VMA").val(datar.direccionPredio);
    $("#txtTipoServicioRDINF_VMA").val(datar.idTipoServicio+" - "+datar.descTipoServicio);
    $("#txtCodCatRDINF_VMA").val(datar.codCatastral);
}

function limpiarCamposRDINF_VMA(){
    $("#txtnum_inscripcionRDINF_VMA").val("");
    $("#txtNombreRDINF_VMA").val("");
    $("#txtTipoSuministroRDINF_VMA").val("");
    $("#txtDirRDINF_VMA").val("");
    $("#txtTipoServicioRDINF_VMA").val("");
    $("#txtCodCatRDINF_VMA").val("");
}

function guardarRecuperoRDINF_VMA(){
    var numInscripcion = $("#txtnum_inscripcionRDINF_VMA").val();
    var montoRecupero = $("#txtMontoRecuperoRDINF_VMA").val();
    var exito = false;
    ajaxGeneral("guardarRecuperoDesIndNoFacturado.htm",{
        numInscripcion: numInscripcion,
        montoRecupero: montoRecupero
    },function(){
        limpiarCamposRDINF_VMA();
        setMensaje("#mensajeRDINF_VMA","REGISTRANDO RECUPERO ... ",1);        
        adcoui("#btnBuscarRDINF_VMA", false);
        adcoui("#btnGuardarRDINF_VMA", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeRDINF_VMA").html(mensaje);            
            exito = true;
        },function(mensaje){
            $("#mensajeRDINF_VMA").html(mensaje);
        },function(mensaje){
            $("#mensajeRDINF_VMA").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeRDINF_VMA").html(mensaje);
    },function(){                
        $("#txtNumInscripcionRDINF_VMA").focus();
        adcoui("#btnBuscarRDINF_VMA", true);
        adcoui("#btnGuardarRDINF_VMA", !exito);
    });
}