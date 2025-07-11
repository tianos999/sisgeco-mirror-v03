var llamadas_ajax_PF=null;
function crearComponentesCSAF_Fac(objPeriodo){
    $("#btnProcesarCSAF_Fac").button();
    estilizaBoton("#btnProcesarCSAF_Fac", BTN.GENERAR);
    //$("#isPrefacturacion_CSAF_Fac").hide();
    $("#btnEliminarCSAF_Fac").button();
    estilizaBoton("#btnEliminarCSAF_Fac", BTN.ELIMINAR);    
    crearPeriodo("#txtMesCSAF_Fact","#txtHPeriodoCSAF_Fact","#txtAnioCSAF_Fact", "#txtHPeriodoCSAF_Fact",objPeriodo, null, true); 
     
    crearDialogMensajeConfirmacion("#dialog-procesar_CSAF_Fac", null,
        function(){
            $("#dialog-procesar_CSAF_Fac").dialog("close");
            ProcesarCSAF_Fac();            
        },
        null,
        "&#191; SE REALIZARA EL COBRO DE RECIBOS PARA LOS SUMINISTROS CON SALDO A FAVOR?"); 
}

function asignarComponentesCSAF_Fac(){
    $("#btnProcesarCSAF_Fac").click(function(){
        var compCSAF_Fac = [{
            id:"#txtIdProvinciaCSAF_Fac" , 
            descripcion : "ID_PROVINCIA"
        },
        {
            id:"#txtIdDistritoCSAF_Fac" , 
            descripcion : "ID_DISTRITO"
        },{
            id:"#txtIdCicloCSAF_Fac" , 
            descripcion : "ID_CICLO"
        },{
            id:"#txtMesCSAF_Fact" , 
            descripcion : "MES"
        },{
            id:"#txtAnioCSAF_Fact" , 
            descripcion : "A&Ntilde;O"
        }];
        var mensaje = evaluarCamposVacios(compCSAF_Fac);
        if($.trim(mensaje).length!=0){
            $("#mensajeCSAF_Fac").html("<span class='lbFracaso'>CAMPOS FALTANTES: "+mensaje+"</span>");
            $("#txtIdProvinciaCSAF_Fac").focus();
        }
        else {
            $("#dialog-procesar_CSAF_Fac").dialog("open");
        }
    });
   
}


function ProcesarCSAF_Fac(){
     
    
         
    var data={
        id_provincia:$("#txtIdProvinciaCSAF_Fac").val(),
        id_distrito:$("#txtIdDistritoCSAF_Fac").val(),
        id_ciclo:$("#txtIdCicloCSAF_Fac").val(),
        mes:$("#txtMesCSAF_Fact").val(),
        anio:$("#txtAnioCSAF_Fact").val()                
    };
    ajaxGeneral("generarCobroSaldoAFavor.htm",data,
        function(){
            $("#mensajeCSAF_Fac").html("<span class='lbinfo2'>PROCESANDO...</span>");
            $("#btnProcesarCSAF_Fac").button("option","disabled",true);
        }, 
        function(datar){
            ejecutarSuccessDefault(datar,
                function(msg,datat){
                    $("#mensajeCSAF_Fac").html(msg);
                    $("#btnProcesarCSAF_Fac").button("option","disabled",false);
                       
                },
                function(msg){
                    $("#mensajeCSAF_Fac").html(msg);
                        
                },
                function(msg){
                    $("#mensajeCSAF_Fac").html(msg);
                });
        },
        function(){},
        function(){},false);
   
}


function inicializar_fac_cobro_SaldoAFavor(listaProvincias,usuarioProvincia,usuarioDistrito,objPeriodo){
    $("#id_avance_CSAF_Fac").hide();
    $("#id_valor_avance_CSAF_Fac").hide();
    crearComponentesCSAF_Fac(objPeriodo);
    var dataAutoSeleccionaProvinciaDistrito = { 
        listaProvincias: listaProvincias,
        usuarioProvincia: usuarioProvincia,
        usuarioDistrito: usuarioDistrito,
        idCompProvincia : "#txtIdProvinciaCSAF_Fac",
        descCompProvincia : "#txtDescProvinciaCSAF_Fac",
        idCompDistrito : "#txtIdDistritoCSAF_Fac",
        descCompDistrito : "#txtDescDistritoCSAF_Fac",
        idCompSiguiente : "#txtIdCicloCSAF_Fac",
        funcionDistrito : funcionDistritoAutoCompFac_CASF_Fac
    }    
    autoSeleccionaProvinciaDistrito(dataAutoSeleccionaProvinciaDistrito);
}
function funcionDistritoAutoCompFac_CASF_Fac(idProvincia){
    return  function(idDistrito){
        obtenerCiclos(idProvincia, idDistrito, "#txtIdCicloCSAF_Fac", "#txtDescCicloCSAF_Fac", "#btnProcesarCSAF_Fac",
            function(idCiclo){});
    }
}
