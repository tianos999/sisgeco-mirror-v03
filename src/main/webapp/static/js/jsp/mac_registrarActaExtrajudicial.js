var globalReclamo;
var varTxtBase = "por medio";
var varTxtBaseModificada = varTxtBase;
var cartaModificada="";
function inicializar_mac_registrarActaExtrajudicial(listaTipoDocSolicitante){
    if(globalReclamo!==undefined && globalReclamo!=null && globalReclamo!=''){
        $("#txtNroReclamoRAE_Mac").val(globalReclamo);
        setTimeout(function(){
            $("#btnBuscarRAE_Mac").click();
        },T_SMALL);
        globalReclamo='';
    }
    crearComponentesRAE_Mac(listaTipoDocSolicitante);
    asignarEventosRAE_Mac();          
}

function crearComponentesRAE_Mac(listaTipoDocSolicitante){
    $("#btnBuscarRAE_Mac").button();    
    $("#btnGuardarRAE_Mac").button();    
    $("#btnImprimirActaExtrajudicialRAE_Mac").button();
    $("#btnBuscarClienteReprRAE_Mac").button();
    estilizaBoton("#btnBuscarRAE_Mac", BTN.BUSCAR);
    estilizaBoton("#btnGuardarRAE_Mac", BTN.GUARDAR);
    estilizaBoton("#btnImprimirActaExtrajudicialRAE_Mac", BTN.IMPRIMIR);
    estilizaBoton("#btnBuscarClienteReprRAE_Mac", BTN.BUSCAR);
    
    crearDialogMensajeConfirmacion("#dialog-ConfirmaGuardarRAE_Mac", null,function(){
        guardarActaExtrajudicialRAE_Mac();     
        
    },null,"&#191;DESEA REGISTRAR EL ACTA EXTRAJUDICIAL?");
    $("#tabsRAE_Mac").crearTabs();
    $("#tabsRAE_Mac").tabs({disabled:[0,1]});
    $(".clDocCliSoliRAE_Mac").attr("disabled", true);
    $(".clDatCliSoliRAE_Mac").attr("disabled", true);
    
    
    var arrListaTipoDocRepr = listaTipoDocSolicitante;
    arrListaTipoDocRepr.splice(1, 3);

    cargaDatosCliente(arrListaTipoDocRepr, "#txtIdTipoDocReprRAE_Mac", "#txtDescTipoDocReprRAE_Mac", "#txtDocReprRAE_Mac", "#btnBuscarClienteReprRAE_Mac", "#mensajeRAE_Mac", ".clDocCliReprRAE_Mac ", ".clDatCliReprRAE_Mac",
            function() { // funcion buscar              
                $("#btnAceptarDirReprRAE_Mac").button("option", "disabled", true);
                estilizaBoton("#btnAceptarDirReprRAE_Mac", BTN.ACEPTAR);
                $("#chkMismaProvDistReprRAE_Mac").attr("checked", false);
                $("#txtIdDistritoReprRAE_Mac").autocomplete("destroy");
                if($("#chkRepresentanteRAE_Mac").is(":checked"))
                    if($.trim(cartaModificada).length>0) $("#divCartaDesistimientoRAE_Mac").html(cartaModificada.replace(varTxtBaseModificada, varTxtBase));
                $("#txtDocReprRAE_Mac,#txtNombresReprRAE_Mac,#txtApePatReprRAE_Mac,#txtApeMatReprRAE_Mac").unbind("keyup");                
            },
            function(cliente, tipoDoc) { //funcion exito
                console.log("test2");
                var dir = cliente.to_ClienteDireccion;
                $("#txtTelCellReprRAE_Mac").val(cliente.celularCliente);
                $("#txtTelFijoReprRAE_Mac").val(cliente.telefonoCliente);
                /*$("#txtIdProvinciaReprRAE_Mac").val(dir.idProvincia);
                $("#txtDescProvinciaReprRAE_Mac").val(dir.descProvincia);
                $("#txtIdDistritoReprRAE_Mac").val(dir.idDistrito);
                $("#txtDescDistritoReprRAE_Mac").val(dir.descDistrito);
                $("#txtNumZonaReprRAE_Mac").val(dir.numZona);
                $("#txtTipoZonaReprRAE_Mac").val(dir.tipoZona);
                $("#txtDescZonaReprRAE_Mac").val(dir.descZona);
                $("#txtNumViaReprRAE_Mac").val(dir.numVia);
                $("#txtTipoViaReprRAE_Mac").val(dir.tipoVia);
                $("#txtDescViaReprRAE_Mac").val(dir.descVia);
                $("#txtMznReprRAE_Mac").val(dir.manzana);
                $("#txtLoteReprRAE_Mac").val(dir.lote == "0" ? "" : dir.lote);
                $("#txtNumeroReprRAE_Mac").val(dir.numero == "0" ? "" : dir.numero);
                $("#txtRefDirReprRAE_Mac").val(dir.referencia);
                $("#txtDirReprRAE_Mac").val(dir.direccionCompleta);*/
                if (tipoDoc == 2) {
                    $("#txtRazSocialReprRAE_Mac").val(cliente.nombreCliente);
                }
                else {
                    $("#txtNombresReprRAE_Mac").val(cliente.nombreCliente);
                    $("#txtApePatReprRAE_Mac").val(cliente.apellidoPaterno);
                    $("#txtApeMatReprRAE_Mac").val(cliente.apellidoMaterno);
                    actualizarRepresentanteCartaRAE_Mac(1);                   
                }                
            },
            function(tipoDoc) { //funcion fracaso
                console.log("test3");
                $("#btnAceptarDirReprRAE_Mac").button("option", "disabled", false);
                var estado = tipoDoc == 2;
                $("#txtNombresReprRAE_Mac").attr("disabled", estado);
                $("#txtApePatReprRAE_Mac").attr("disabled", estado);
                $("#txtApeMatReprRAE_Mac").attr("disabled", estado);
                $("#txtRazSocialReprRAE_Mac").attr("disabled", !estado);
                $("#chkMismaProvDistReprRAE_Mac").attr("checked", true);                
                if (estado) {
                    $("#txtRazSocialReprRAE_Mac").focus();
                } else {
                    $("#txtNombresReprRAE_Mac").focus();                    
                }
                //ADD REP CUANDO NO EXISTE COMO CLIENTE
                actualizarRepresentanteCartaRAE_Mac(2);                
            }
    );

}
 
function asignarEventosRAE_Mac(){
    $("#txtNroReclamoRAE_Mac").focus();
    saltoSiguiente("#txtNroReclamoRAE_Mac", "#btnBuscarRAE_Mac",'num');            
    saltoSiguiente("#txtArticuloPrimeroRAE_Mac", "#btnGuardarRAE_Mac");    
    buscaEscogeDocumento({
        input:"#txtNroReclamoRAE_Mac",
        btn:"#btnBuscarRAE_Mac",
        tipo:TIPO_DOC_BED.RECLAMO
    });
    $(".textRAE_Mac").attr("disabled", true);
    $("#btnBuscarRAE_Mac").click(function(){        
        limpiarRAE_Mac();
        if($.trim($("#txtNroReclamoRAE_Mac").val())!=='') buscarReclamoRAE_Mac();        
        else{
            $("#msjRAE_Mac").html("<span class='lbinfo'>Ingrese el N\u00B0 de RECLAMO</span>"); 
            $("#txtNroReclamoRAE_Mac").focus();
        }         
    });  
    $("#btnImprimirActaExtrajudicialRAE_Mac").click(function(){        
        imprimirActaExtrajudicialRAE_Mac();
    });  
    
    $("#btnGuardarRAE_Mac").click(function(){
        var data = [];
        if($("#rdoAcuerdoRAE_Mac").is(":checked")){
            data= [
                {id: "#txtArticuloPrimeroRAE_Mac",descripcion: "ARTICULO_PRIMERO"},
                {id: "#txtArticuloSegundoRAE_Mac",descripcion: "ARTICULO_PRIMERO"}
            ];
        }
        else{
            if($("#chkRepresentanteRAE_Mac").is(":checked")){
                data= [
                    {id: "#txtIdTipoDocReprRAE_Mac",descripcion: "TIPO_DOCUMENTO"},
                    {id: "#txtDocReprRAE_Mac",descripcion: "NUMERO_DOCUMENTO"},
                    {id: "#txtNombresReprRAE_Mac",descripcion: "NOMBRES_REPRESENTANTE"},
                    {id: "#txtApePatReprRAE_Mac",descripcion: "APELLIDO_PATERNO_REPRESENTANTE"},
                    {id: "#txtApeMatReprRAE_Mac",descripcion: "APELLIDO_MATERNO_REPRESENTANTE"}
                ];
            }            
        }
        var mensaje = evaluarCamposVacios(data);
        if($.trim(mensaje).length!==0){  
            $("#msjRAE_Mac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");     
            return;
        }else{            
            $("#dialog-ConfirmaGuardarRAE_Mac").dialog("open");        
        }
        
    });
    $("#rdoAcuerdoRAE_Mac").click(function(){        
        //$("#tabsRAE_Mac").tabs({disabled:[0,1]});
        $('#tabsRAE_Mac').tabs("enable",0);
        $('#tabsRAE_Mac').tabs("option","selected",0);
        $('#tabsRAE_Mac').tabs("disable",1);
        $("#chkRepresentanteRAE_Mac").attr("disabled", true);
        $(".clDatCliSoliRAE_Mac").attr("disabled", true);
        $(".clDocCliReprRAE_Mac").attr("disabled", true);
    });
    $("#rdoDesistimientoRAE_Mac").click(function(){       
       //$("#tabsRAE_Mac").tabs({disabled:[0,1]});
       $('#tabsRAE_Mac').tabs("enable",1);
       $('#tabsRAE_Mac').tabs("option","selected",1);
       $('#tabsRAE_Mac').tabs("disable",0);
       $("#chkRepresentanteRAE_Mac").attr("disabled", false);
       $(".clDocCliReprRAE_Mac").attr("disabled", true);
       $(".clDatCliReprRAE_Mac").attr("disabled", true);      
    });
    $("#chkRepresentanteRAE_Mac").click(function(){
        if($("#chkRepresentanteRAE_Mac").is(":checked")){            
            $("#txtIdTipoDocReprRAE_Mac").attr("disabled", false);
            $("#txtDocReprRAE_Mac").attr("disabled", false);
            $("#txtDocReprRAE_Mac").attr("readonly", false);
            $("#txtIdTipoDocReprRAE_Mac").focus();
            $("#btnBuscarClienteReprRAE_Mac").button("option", "disabled", false);
        }else{
            $(".clDocCliReprRAE_Mac").attr("disabled", true);
            $(".clDocCliReprRAE_Mac").val("");
            $(".clDatCliReprRAE_Mac").val("");
            $(".clDatCliReprRAE_Mac").attr("disabled",true);
            $("#btnBuscarClienteReprRAE_Mac").button("option", "disabled", true);
            if($.trim(cartaModificada).length>0) $("#divCartaDesistimientoRAE_Mac").html(cartaModificada.replace(varTxtBaseModificada, varTxtBase));
        }
       
    }); 
    
    $(".clRadioDesistimientoRAE_Mac").attr("hidden", (paramDesistimiento == 0 ? true : false));
    
//    $("#chkEditarDesistimientoRAE_Mac").click(function(){
//       if($("#chkEditarDesistimientoRAE_Mac").is(":checked")){
//           $("#divCartaDesistimientoRAE_Mac").attr("readonly", false);
//       }else
//           $("#divCartaDesistimientoRAE_Mac").attr("readonly", true);
//    });
}

function buscarReclamoRAE_Mac(){
   
    var url = "buscarDatosReclamoParaRegistrarActaExtrajudicial.htm";
    var numReclamo = $("#txtNroReclamoRAE_Mac").val();    
    ajaxGeneral(url, {
        numReclamo:numReclamo
    }, function(){        
        adcoui("#btnBuscarRAE_Mac", false);
        setMensaje("#msjRAE_Mac", "BUSCANDO RECLAMO...", 1);               
        limpiarComponentesRAE_Mac();
        $("#btnBuscarRAE_Mac").blur();
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var dataJSON = JSON.parse(data);
            console.log("dataJSON :"+ dataJSON);
            completaDatosRAE_Mac(dataJSON);
            $("#hddNroReclamoRAE_Mac").val($("#txtNroReclamoRAE_Mac").val());
            $("#btnGuardarRAE_Mac").button("option","disabled",false);
            setMensaje("#msjRAE_Mac", mensaje, 2);           
            $(".textRAE_Mac").attr("disabled", false);                        
            $("#txtArticuloPrimeroRAE_Mac").focus();
            $("#rdoAcuerdoRAE_Mac").attr("disabled", false);
            $("#rdoDesistimientoRAE_Mac").attr("disabled", false);
        }, function(mensaje){
            setMensaje("#msjRAE_Mac", mensaje, 3);
            $("#txtArticuloSegundoRAE_Mac").html("");
            $("#txtNroReclamoRAE_Mac").focus();
        }, function(mensaje){
            setMensaje("#msjRAE_Mac", mensaje, 4);
            $("#txtArticuloSegundoRAE_Mac").html("");
            $("#txtNroReclamoRAE_Mac").focus();
        });         
    }, function(a,b,errorThrow){
        setMensaje("#msjRAE_Mac", errorThrow, 4);
    }, function(){
        adcoui("#btnBuscarRAE_Mac", true);

    });  
}
function guardarActaExtrajudicialRAE_Mac(){        

    var data = {
        numReclamo : $("#hddNroReclamoRAE_Mac").val(),
        idProvincia : $("#hddIdProvinciaRAE_Mac").val(),
        idDistrito : $("#hddIdDistritoRAE_Mac").val()
    };
    
    if($("#rdoAcuerdoRAE_Mac").is(":checked")){
        data.flagAcuerdo = true;
        data.flagDesistimiento = false;
        data.acuerdo = "<u><b>PRIMERO</b></u><br/>La EPS SEDACUSCO S.A. "+$("#txtArticuloPrimeroRAE_Mac").val()+"<br/><br/><u><b>SEGUNDO</b></u><br/>"+ $("#txtArticuloSegundoRAE_Mac").val();        
    }else{
        data.flagAcuerdo = false;
        data.flagDesistimiento = true; 
        if($("#chkRepresentanteRAE_Mac").is(":checked")){                             
            data.idTipoDocumentoRepresentante = $("#hddIdTipoDocumentoRepresentante").val();
            data.idRepresentante = $("#hddIdRepresentanteRAE_Mac").val();
            data.nombreRepresentante = $("#hddNombreRepresentanteRAE_Mac").val();        
        }
        data.desistimiento = $("#divCartaDesistimientoRAE_Mac").html();
    }
                
    ajaxGeneral("registrarActaExtrajudicial.htm", data, function(){        
        adcoui("#btnBuscarRAE_Mac", false);
        adcoui("#btnGuardarRAE_Mac", false);
        setMensaje("#msjRAE_Mac", "GUARDANDO ACTA EXTRAJUDICIAL...", 1);  
        
    }, function(datar){
        ejecutarSuccessDefault(datar, function(mensaje, data){
            var dataJSON = JSON.parse(data);
            console.log(" hddIdCorrActaExtrajudicialRAE_Mac :" + dataJSON);
            $("#hddIdCorrActaExtrajudicialRAE_Mac").val(dataJSON);
            setMensaje("#msjRAE_Mac", mensaje, 2);  
            $("#btnImprimirActaExtrajudicialRAE_Mac").button("option","disabled",false);
            $(".clRadioRAE_Mac").attr("disabled", true);
        }, function(mensaje){
            setMensaje("#msjRAE_Mac", mensaje, 3);
            adcoui("#btnGuardarRAE_Mac", true);
        }, function(mensaje){
            setMensaje("#msjRAE_Mac", mensaje, 4);
            adcoui("#btnGuardarRAE_Mac", true);
        });         
    }, function(a,b,errorThrow){
        setMensaje("#msjRAE_Mac", errorThrow, 4);
    }, function(){
        adcoui("#btnBuscarRAE_Mac", true);
    });  
}

function completaDatosRAE_Mac(data){
    $("#lblNumReclamoRAE_Mac").html(data.numReclamo);
    $("#lblNumNegociacionAE_Mac").html(data.numNegociacion==0?"--":data.numNegociacion);
    $("#lblNumApelacionRAE_Mac").html(data.numApelacion==0?"--":data.numApelacion);    
    $("#lblEstadoReclamoRAE_Mac").html(data.descEstadoReclamo);
    $("#lblNumInscripcionRAE_Mac").html(data.numInscripcion);        
    $("#lblFechaReclamoRAE_Mac").html(data.fechaHora);    
    //$("#lblResImpugRAE_Mac").html(data.numReclamoResolucion);
    $("#lblSolicitanteRAE_Mac").html(data.numDocSolicitante+" - "+data.nombreSolicitante);
    $("#lblTitularRepresentanteSA_Mac").html(data.idTipoSolicitanteReclamoT +" - "+ data.descTipoSolicitanteReclamoT);
    $("#lblTipoProblemaRAE_Mac").html(data.idTipoReclamoProblema+" - "+data.descTipoReclamoProblema);           
    $("#lblFundamentoReclamoRAE_Mac").html(data.fundamentoReclamo);
    $("#txtArticuloPrimeroRAE_Mac").val(data.articuloPrimero);
    $("#txtArticuloSegundoRAE_Mac").val(data.articuloSegundo);
    $("#hddIdProvinciaRAE_Mac").val(data.idProvincia);
    $("#hddIdDistritoRAE_Mac").val(data.idDistrito);
    $("#divCartaDesistimientoRAE_Mac").html(data.cartaDesestimiento);
}

function limpiarComponentesRAE_Mac(){
    $(".textRAE_Mac").attr("disabled", true);
    $(".textRAE_Mac").val("");
    $(".textRAE_Mac").html("");    
    $("#btnGuardarRAE_Mac").button("option","disabled",true);
    $("#btnImprimirActaExtrajudicialRAE_Mac").button("option","disabled",true);
}

function imprimirActaExtrajudicialRAE_Mac(){
    var numActaExtrajudicial = $("#hddIdCorrActaExtrajudicialRAE_Mac").val();    
    if(numActaExtrajudicial !== null){        
        $.download('generarActaExtrajudicial.htm','filename=reporte&format=pdf&numActaExtrajudicial='+numActaExtrajudicial+"&duplicado=false","btnImprimirActaExtrajudicialRAE_Mac","msjRAE_Mac","IMPRIMIENDO ACTA EXTRAJUDICIAL...","FORMATO IMPRESO CORRECTAMENTE", "OCURRIO UN ERROR");
    }else{
        setMensaje("#mensajeNego_Mac", "DEBE REGISTRAR UNA NEGOCIACION", 3);        
    }
}

function actualizarRepresentanteCartaRAE_Mac(caso){
    //actualizar carta con datos de representante de acuerdo a los valores encontrados
    cartaModificada= "";
    if(caso===1){//Cuando se encuentra cliente
        $("#hddIdTipoDocumentoRepresentante").val($("#txtIdTipoDocReprRAE_Mac").val());
        $("#hddIdRepresentanteRAE_Mac").val($("#txtDocReprRAE_Mac").val());
        $("#hddNombreRepresentanteRAE_Mac").val($("#txtNombresReprRAE_Mac").val() + " " + $("#txtApePatReprRAE_Mac").val() + " " + $("#txtApeMatReprRAE_Mac").val());
        var carta = $("#divCartaDesistimientoRAE_Mac").html();
        var repPlantilla = "debidamente representado por NOMBRE_REPRESENTANTE con DNI N\xB0 NUM_DOC_REPRESENTANTE, por medio";
        var repPlantillaModificada = (repPlantilla.replace("NOMBRE_REPRESENTANTE", $("#hddNombreRepresentanteRAE_Mac").val())).replace("NUM_DOC_REPRESENTANTE",$("#hddIdRepresentanteRAE_Mac").val());                    
        cartaModificada = carta.replace(varTxtBase, repPlantillaModificada); //"por medio"
        varTxtBaseModificada = repPlantillaModificada;
        $("#divCartaDesistimientoRAE_Mac").html(cartaModificada);        
    }
    if(caso===2){//Cuando no se encuentra cliente
        varTxtBaseModificada = varTxtBase;
        $("#txtDocReprRAE_Mac,#txtNombresReprRAE_Mac,#txtApePatReprRAE_Mac,#txtApeMatReprRAE_Mac").keyup(function(event) {
              if(event.which!==13){                
                var varNomRep = "NOMBRE_REPRESENTANTE";
                var varDNIRep = "NUM_DOC_REPRESENTANTE";            
                var carta = $("#divCartaDesistimientoRAE_Mac").html();
                var dniRep = $("#txtDocReprRAE_Mac").val();            
                var nombresRep = $.trim(($("#txtNombresReprRAE_Mac").val() + " " + $("#txtApePatReprRAE_Mac").val() + " " + $("#txtApeMatReprRAE_Mac").val()).toUpperCase());                
                var repPlantilla = "debidamente representado por "+ varNomRep +" con DNI N\xB0 " + varDNIRep + ", por medio";
                var repPlantillaModificada = (repPlantilla.replace(varNomRep, nombresRep)).replace(varDNIRep, dniRep);
                $("#hddIdTipoDocumentoRepresentante").val($("#txtIdTipoDocReprRAE_Mac").val());
                $("#hddIdRepresentanteRAE_Mac").val(dniRep);
                $("#hddNombreRepresentanteRAE_Mac").val(nombresRep);
                cartaModificada = carta.replace(varTxtBaseModificada, repPlantillaModificada);
                varTxtBaseModificada = repPlantillaModificada;                
                $("#divCartaDesistimientoRAE_Mac").html(cartaModificada);            
              }
        });        
    }
}

function limpiarRAE_Mac(){
    $("#msjRAE_Mac").text("");
    $(".clRadioRAE_Mac").attr("disabled", false);
    $("#rdoAcuerdoRAE_Mac").click();
    $(".clDocCliReprRAE_Mac").attr("disabled", true);
    $(".clDocCliReprRAE_Mac").val("");
    $(".clDatCliReprRAE_Mac").attr("disabled", true);
    $(".clDatCliReprRAE_Mac").val("");
    $("#textRAE_Mac").html("");
    $("#chkRepresentanteRAE_Mac").attr("checked", false);
}