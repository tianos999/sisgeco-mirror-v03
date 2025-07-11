/* 
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
function inicializar_mac_liquidarDespachoAgua(listaPozosAgua){
    crearComponentesLDA_Mac(listaPozosAgua);
    asignarEventosLDA_Mac();    
    iniciarLDA_Mac(listaPozosAgua);
}

function crearComponentesLDA_Mac(listaPozosAgua){
    $("#btnBuscarLDA_Mac").button();
    estilizaBoton("#btnBuscarLDA_Mac", BTN.ACEPTAR);
    $("#btnLiquidarLDA_Mac").button();
    estilizaBoton("#btnLiquidarLDA_Mac", BTN.ACEPTAR);
    $("#btnCerrarLDA_Mac").button();
    estilizaBoton("#btnCerrarLDA_Mac", BTN.CANCELAR);
    cargaDataAutoComp(listaPozosAgua, "#txtIdPozoDespachoLDA_Mac", "#txtDescPozoDespachoLDA_Mac", "#btnBuscarLDA_Mac", function(){});
    crearDialogMensajeConfirmacion("#dialog-confirmaLDA_Mac",null,
        function(){
            liquidarDespachosDeAguaLDA_Mac();
        },
        null ,"&#191; EST\xC1 SEGURO DE LIQUIDAR LOS DESPACHOS DE AGUA RESPECTIVOS ?" );  
    crearDialogMensajeConfirmacion("#dialog-CancelarLDA_Mac", null, function(){
        cerrarPestania();
    }, null,"&#191; EST\xC1 SEGURO DE CERRAR LA PESTA\xD1A LIQUIDAR DESPACHO DE AGUA ?");    
}

function iniciarLDA_Mac(listaPozosAgua){
    if(listaPozosAgua.length==0){
        adco("#txtIdPozoDespachoLDA_Mac", false);
        adcoui("#btnBuscarLDA_Mac", false);        
        setMensaje("#mensajeLDA_Mac", "NO TIENE DESPACHOS DE AGUA POR LIQUIDAR", 3);
    }else{
        if(listaPozosAgua.length==1){
            asignarValorAC("#txtIdPozoDespachoLDA_Mac", "#txtDescPozoDespachoLDA_Mac", listaPozosAgua[0].id);
            adco("#txtIdPozoDespachoLDA_Mac", false);            
            $("#btnBuscarLDA_Mac").click();
        }else{
            $("#txtIdPozoDespachoLDA_Mac").focus();
        }        
    }
    adcoui("#btnLiquidarLDA_Mac", false);
}

function asignarEventosLDA_Mac(){
    $("#btnBuscarLDA_Mac").click(function(){        
        setMensaje("#mensajeLDA_Mac","","");
        if($("#txtIdPozoDespachoLDA_Mac").val().length==0){
            setMensaje("#mensajeLDA_Mac","SELECCIONE UN POZO DE AGUA",3);
            $("#txtIdPozoDespachoLDA_Mac").focus();
            return;
        }else{
            buscarDatosPozoADespacharLDA_Mac();
        }      
    });
    $("#btnLiquidarLDA_Mac").click(function(){
        var campos=[];
        campos.push(
            {
                id:"#txtPozoDespachoLDA_Mac",
                descripcion:"ESTACI\xD3N_DESPACHO"
            },
            {
                id:"#txtDespachadorLDA_Mac",
                descripcion:"DESPACHADOR"
            },
            {
                id:"#txtLecturaInicialLDA_Mac",
                descripcion:"LECTURA INICIAL"
            },
            {
                id:"#txtLecturaFinalLDA_Mac",
                descripcion:"LECTURA_FINAL"
            }
        );
        var mensaje = evaluarCamposVacios(campos);
        if($.trim(mensaje).length!==0){
            setMensaje("#mensajeLDA_Mac","CAMPOS FALTANTES: "+mensaje,3);
            return;
        }
        $("#dialog-confirmaLDA_Mac").dialog("open");
    });
    $("#btnCerrarLDA_Mac").click(function(){
        $("#dialog-CancelarLDA_Mac").dialog("open");
    });
}

function buscarDatosPozoADespacharLDA_Mac(){
    var exito = false;
    var idCorrPozo = $("#txtIdPozoDespachoLDA_Mac").val();
    ajaxGeneral("buscarDatosPozoADespachar.htm",{
        idCorrPozo: idCorrPozo
    },function(){
        limpiarDatosLDA_Mac();
        setMensaje("#mensajeLDA_Mac","BUSCANDO DATOS ...",1);        
        adcoui("#btnBuscarLDA_Mac", false);
        adcoui("#btnLiquidarLDA_Mac", false);
    },function(datar){
        ejecutarSuccessDefault(datar, function(mensaje,datare){
            $("#mensajeLDA_Mac").html(mensaje);
            var data = JSON.parse(datare);            
            llenarDatosLDA_Mac(data);
            exito = true;            
        },function(mensaje){
            $("#mensajeLDA_Mac").html(mensaje);
        },function(mensaje){
            $("#mensajeLDA_Mac").html(mensaje);
        })  
    },function(jqXHR, textStatus, mensaje){
        $("#mensajeLDA_Mac").html(mensaje);
    },function(){
        adcoui("#btnBuscarLDA_Mac", true);        
        adcoui("#btnLiquidarLDA_Mac", exito);
        $("#txtIdPozoDespachoLDA_Mac").focus();
    });
}

function limpiarDatosLDA_Mac(){
    $("#txtPozoDespachoLDA_Mac").val("");
    $("#txtDespachadorLDA_Mac").val("");
    $("#txtLecturaInicialLDA_Mac").val("");
    $("#txtLecturaFinalLDA_Mac").val("");
}

function llenarDatosLDA_Mac(data){
    $("#txtPozoDespachoLDA_Mac").val(data.idCorrPozo+" - "+data.descPozo);
    $("#txtDespachadorLDA_Mac").val(data.dniDespachador+" - "+data.nombreDespachador);
    $("#txtLecturaInicialLDA_Mac").val(data.lecturaInicial+" m3");
    $("#txtLecturaFinalLDA_Mac").val(data.lecturaFinal+" m3");
    $("#txtHNumDespachadosLDA_Mac").val(data.numDespachos);
}

function liquidarDespachosDeAguaLDA_Mac(){
    var pozoAgua = $("#txtPozoDespachoLDA_Mac").val();
    var idCorrPozo=$.trim(pozoAgua.split("-")[0]);
    var descPozo=$.trim(pozoAgua.split("-")[1]);
    var despachador=$("#txtDespachadorLDA_Mac").val();
    var dniDespachador=$.trim(despachador.split("-")[0]);
    var nombreDespachador=$.trim(despachador.split("-")[1]);
    var lecturaInicial=$.trim($("#txtLecturaInicialLDA_Mac").val().split("m3")[0]);
    var lecturaFinal=$.trim($("#txtLecturaFinalLDA_Mac").val().split("m3")[0]);    
    var dataPost={
        filename: "reporte",
        format: "pdf",
        idCorrPozo: idCorrPozo,
        descPozo: descPozo,
        dniDespachador: dniDespachador,
        nombreDespachador: nombreDespachador,
        lecturaInicial: lecturaInicial,
        lecturaFinal: lecturaFinal
    };
     $.download('liquidarDespachosDeAgua.htm',$.param(dataPost),"btnLiquidarLDA_Mac","mensajeLDA_Mac", "LIQUIDANDO DESPACHO DE AGUA ...",
                                "HA LIQUIDADO "+$("#txtHNumDespachadosLDA_Mac").val()+" DESPACHO(S) DE AGUA EN EL  "+descPozo,"OCURRI&Oacute; UN ERROR AL GENERAR LIQUIDAR DESPACHO DE AGUA");
     setTimeout(function(){adcoui("#btnLiquidarLDA_Mac", false);},T_ESPERA_MSJ);
}